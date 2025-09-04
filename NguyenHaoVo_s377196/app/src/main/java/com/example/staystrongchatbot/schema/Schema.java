package com.example.staystrongchatbot.schema;

import java.util.List;

public class Schema {
    public String version;
    public List<IntentDef> intents;

    // check intent based on name
    public IntentDef find(String name) {
        if (intents == null) return null;
        for (IntentDef it : intents) if (name.equals(it.intent)) return it;
        return null;
    }

    public static class IntentDef {
        public String intent;
        public String group;
        public String priority;
        public String goal;
        public String preconditions;
        public String prompt;   // from JSON: "prompt"
        public String next;     // from JSON: "next"
        public List<Slot> slots;
        public List<String> examples;
        public List<String> keywords;
    }

    public static class Slot {
        public String name;
        public boolean required;
        public String type;     // "enum", "string", "integer", ...
        public String format;   // for example "time_expression"
        public List<String> options; // if type == "enum"
    }
}
