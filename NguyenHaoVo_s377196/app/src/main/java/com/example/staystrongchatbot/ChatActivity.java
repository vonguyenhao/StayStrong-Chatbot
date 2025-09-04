package com.example.staystrongchatbot;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

import com.example.staystrongchatbot.engine.ConversationManagement;
import com.example.staystrongchatbot.engine.ConversationManagement.BotReply;
import com.example.staystrongchatbot.schema.Schema;
import com.example.staystrongchatbot.schema.SchemaLoader;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ChatActivity extends BaseChatActivity {
    private final ExecutorService executor = Executors.newSingleThreadExecutor();
    private final Handler main = new Handler(Looper.getMainLooper());

    private LinearLayout messages;
    private ScrollView scroll;
    private EditText input;

    private Schema schema;
    private ConversationManagement conv;

    @Override protected int getBodyLayoutRes() { return R.layout.body_chat_conversation; }

    @Override protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        messages = findViewById(R.id.messages);
        scroll   = findViewById(R.id.scroll);
        input    = findViewById(R.id.input);
        Button btnSend = findViewById(R.id.btnSend);

        // Load schema & create conversation management
        schema = SchemaLoader.load(this);              // read assets/staystrongintent.json
        conv   = new ConversationManagement(schema);

        // greetings (CONSENT_OPEN or GREETING_RAPPORT if missing)
        appendBot(conv.firstPrompt());

        btnSend.setOnClickListener(v -> {
            String t = input.getText().toString().trim();
            if (t.isEmpty()) return;
            appendUser(t);
            input.setText("");
            replyAsync(t);
        });
    }

    private void replyAsync(String userText){
        executor.execute(() -> {
            try { Thread.sleep(300);} catch (InterruptedException ignored) {}

            BotReply r = conv.onUser(userText);

            main.post(() -> {
                appendBot(r.text);

                // TODO: fix crisis UI if needed
                // if ("CRISIS_SELF_HARM".equals(r.intent) || "RISK_TO_OTHERS".equals(r.intent)) {
                //     showCrisisSheet(); // open sheet với 000 / Lifeline 131 144
                // }
            });
        });
    }

    private void appendUser(String text){
        messages.addView(bubble(text,true));
        scroll.post(() -> scroll.fullScroll(View.FOCUS_DOWN));
    }
    private void appendBot (String text){
        messages.addView(bubble(text,false));
        scroll.post(() -> scroll.fullScroll(View.FOCUS_DOWN));
    }

    private TextView bubble(String t, boolean user){
        TextView tv = new TextView(this);
        tv.setText(t);
        tv.setTextSize(14f);
        int pad = Math.round(10 * getResources().getDisplayMetrics().density);
        tv.setPadding(pad,pad,pad,pad);
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.WRAP_CONTENT, LinearLayout.LayoutParams.WRAP_CONTENT);
        lp.topMargin = pad/2;
        lp.gravity = user ? android.view.Gravity.END : android.view.Gravity.START;
        tv.setBackgroundColor(user ? 0xFFDFE6FF : 0xFFF1F1F1);
        tv.setLayoutParams(lp);
        return tv;
    }

    @Override protected void onDestroy(){
        super.onDestroy();
        executor.shutdownNow();
    }
}
