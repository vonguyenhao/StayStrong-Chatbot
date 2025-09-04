package com.example.staystrongchatbot.plan;

import java.util.ArrayList;
import java.util.List;
import java.util.StringJoiner;

public class PlanStore {
    public static class Person { public String name, relation, role; }
    public static class Strength { public String category, detail; }
    public static class Worry { public String category, detail; }
    public static class Step { public String what, who, when, why; }
    public static class Goal {
        public String title, reason;
        public final List<Step> steps = new ArrayList<>();
    }

    public final List<Person> people = new ArrayList<>();
    public final List<Strength> strengths = new ArrayList<>();
    public final List<Worry> worries = new ArrayList<>();
    public Goal goal; // 1 small goal is enough for phase 1

    public String toSummaryText() {
        StringBuilder sb = new StringBuilder();

        sb.append("• People: ");
        if (people.isEmpty()) sb.append("(none)");
        else {
            StringJoiner j = new StringJoiner(", ");
            for (Person p : people) j.add(p.name + (p.relation != null && !p.relation.isEmpty() ? " ("+p.relation+")" : ""));
            sb.append(j);
        }

        sb.append("\n• Strengths: ");
        if (strengths.isEmpty()) sb.append("(none)");
        else {
            StringJoiner j = new StringJoiner(", ");
            for (Strength s : strengths) j.add(s.detail);
            sb.append(j);
        }

        sb.append("\n• Worries: ");
        if (worries.isEmpty()) sb.append("(none)");
        else {
            StringJoiner j = new StringJoiner(", ");
            for (Worry w : worries) j.add(w.detail);
            sb.append(j);
        }

        sb.append("\n• Goal: ");
        if (goal == null || goal.title == null || goal.title.isEmpty()) sb.append("(none)");
        else {
            sb.append(goal.title);
            if (!goal.steps.isEmpty()) {
                sb.append("\n  Steps:");
                for (Step st : goal.steps) {
                    sb.append("\n   - ").append(st.what != null ? st.what : "");
                    if (st.who  != null && !st.who.isEmpty())  sb.append(" (with ").append(st.who).append(")");
                    if (st.when != null && !st.when.isEmpty()) sb.append(" @ ").append(st.when);
                    if (st.why  != null && !st.why.isEmpty())  sb.append(" — ").append(st.why);
                }
            }
        }
        return sb.toString();
    }
}
