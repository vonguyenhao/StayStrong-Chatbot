package com.example.staystrongchatbot.engine;

import com.example.staystrongchatbot.nlu.IntentMatcher;
import com.example.staystrongchatbot.plan.PlanStore;
import com.example.staystrongchatbot.schema.Schema;

public class ConversationManagement {

    public static class BotReply {
        public final String intent, text, next;
        public BotReply(String intent, String text, String next) {
            this.intent = intent; this.text = text; this.next = next;
        }
    }

    private final Schema schema;
    private final IntentMatcher matcher;
    private final PlanStore plan = new PlanStore();

    // expect step
    private String expected = "CONSENT_OPEN";
    private String lastPrompt = "";

    public ConversationManagement(Schema schema) {
        this.schema = schema;
        this.matcher = new IntentMatcher(schema);
        if (schema.find(expected) == null) expected = "GREETING_RAPPORT";
    }

    public PlanStore getPlan() { return plan; }

    public String firstPrompt() {
        lastPrompt = promptOf(expected);
        return lastPrompt;
    }

    // ---- helpers ----
    private static boolean isSpecialNext(String next) {
        return next == null || next.isEmpty()
                || next.startsWith("(");  // (continue), (stay_on_current_step), (stop_flow...), (end_or_follow_up)
    }

    private String promptOf(String name) {
        Schema.IntentDef d = schema.find(name);
        if (d != null && d.prompt != null && !d.prompt.isEmpty()) return d.prompt;
        Schema.IntentDef fb = schema.find("FALLBACK");
        if (fb != null && fb.prompt != null && !fb.prompt.isEmpty())
            return fb.prompt;
        return "Could you share one thing that keeps you strong lately?";
    }

    /** Process 1 user's response: match -> write plan -> decide next -> answer prompt */
    public BotReply onUser(String message) {
        // 1) match intent
        String intent = matcher.match(message);
        if ("FALLBACK".equals(intent)) intent = expected; // stay at this step if don't understand

        // 2) save current step
        record(expected, message);

        // 3) take definition
        Schema.IntentDef def = schema.find(intent);
        if (def == null) def = schema.find("FALLBACK");
        String next = (def != null && def.next != null && !def.next.isEmpty()) ? def.next : expected;

        // 4) decide prompt
        String send;
        if ("CRISIS_SELF_HARM".equals(intent) || "RISK_TO_OTHERS".equals(intent)) {
            // if have emergency, stop prompt
            send = (def != null && def.prompt != null) ? def.prompt : "If you’re in danger, call 000.";
        } else if (!isSpecialNext(next)) {
            // >>> change to Next prompt
            expected = next;
            send = promptOf(next);
        } else {
            send = (def != null && def.prompt != null) ? def.prompt : promptOf("FALLBACK");
        }

        if ("SUMMARY_PLAN".equals(intent) || "SUMMARY_PLAN".equals(expected)) {
            send = plan.toSummaryText();
            next = "(end_or_follow_up)";
        }

        lastPrompt = send;
        android.util.Log.d("CM","matched="+intent+" next="+next+" expectedAfter="+expected);

        return new BotReply(intent, send, next);
    }

    private void record(String step, String msg) {
        if (msg == null || msg.trim().isEmpty()) return;
        switch (step) {
            case "FAMILY_SUPPORT":
                for (String part : msg.split("(,| and )")) {
                    String name = part.trim();
                    if (name.isEmpty()) continue;
                    PlanStore.Person p = new PlanStore.Person();
                    p.name = name;
                    plan.people.add(p);
                }
                break;
            case "STRENGTHS":
                for (String part : msg.split(",")) {
                    String s = part.trim(); if (s.isEmpty()) continue;
                    PlanStore.Strength st = new PlanStore.Strength();
                    st.detail = s;
                    plan.strengths.add(st);
                }
                break;
            case "WORRIES":
                for (String part : msg.split(",")) {
                    String w = part.trim(); if (w.isEmpty()) continue;
                    PlanStore.Worry ww = new PlanStore.Worry();
                    ww.detail = w;
                    plan.worries.add(ww);
                }
                break;
            case "GOAL_SMART":
                if (plan.goal == null) plan.goal = new PlanStore.Goal();
                if (plan.goal.title == null || plan.goal.title.isEmpty()) {
                    plan.goal.title = msg.trim();
                } else {
                    PlanStore.Step st = new PlanStore.Step();
                    st.what = msg.trim();
                    plan.goal.steps.add(st);
                }
                break;
        }
    }
}