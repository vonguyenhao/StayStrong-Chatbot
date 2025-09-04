package com.example.staystrongchatbot.nlu;

import com.example.staystrongchatbot.schema.Schema;
import java.util.Locale;

public class IntentMatcher {
    private final Schema schema;
    public IntentMatcher(Schema schema) { this.schema = schema; }

    public String match(String userText) {
        if (userText == null) return "FALLBACK";
        String t = userText.toLowerCase(Locale.ROOT).trim();

        // 1) check emergency first
        for (Schema.IntentDef in : schema.intents) {
            if ("CRISIS_SELF_HARM".equals(in.intent) || "RISK_TO_OTHERS".equals(in.intent)) {
                if (hit(t, in)) return in.intent;
            }
        }
        // 2) the rest
        for (Schema.IntentDef in : schema.intents) if (hit(t, in)) return in.intent;

        return "FALLBACK";
    }

    private boolean hit(String t, Schema.IntentDef in) {
        if (in.examples != null)
            for (String ex : in.examples)
                if (ex != null && !ex.isEmpty() && t.contains(ex.toLowerCase(Locale.ROOT))) return true;

        if (in.keywords != null)
            for (String kw : in.keywords)
                if (kw != null && !kw.isEmpty() && t.contains(kw.toLowerCase(Locale.ROOT))) return true;

        return false;
    }
}
