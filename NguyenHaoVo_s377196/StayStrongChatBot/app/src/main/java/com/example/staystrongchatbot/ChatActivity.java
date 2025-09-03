package com.example.staystrongchatbot;

import android.os.Bundle;
import android.view.View;
import android.widget.*;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import android.os.Handler;
import android.os.Looper;

public class ChatActivity extends BaseChatActivity {
    private final ExecutorService executor = Executors.newSingleThreadExecutor();
    private final Handler main = new Handler(Looper.getMainLooper());
    private LinearLayout messages; private ScrollView scroll; private EditText input;
    private String mood;

    @Override protected int getBodyLayoutRes() { return R.layout.body_chat_conversation; }

    @Override protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);      // Base: set shell + header + mood label
        messages = findViewById(R.id.messages);
        scroll   = findViewById(R.id.scroll);
        input    = findViewById(R.id.input);
        Button btnSend = findViewById(R.id.btnSend);


        btnSend.setOnClickListener(v -> {
            String t = input.getText().toString().trim();
            if (t.isEmpty()) return;
            appendUser(t); input.setText(""); replyAsync(t);
        });
    }

    private void appendUser(String text){ messages.addView(bubble(text,true)); scroll.post(() -> scroll.fullScroll(View.FOCUS_DOWN)); }
    private void appendBot (String text){ messages.addView(bubble(text,false)); scroll.post(() -> scroll.fullScroll(View.FOCUS_DOWN)); }

    private TextView bubble(String t, boolean user){
        TextView tv=new TextView(this); tv.setText(t); tv.setTextSize(14f);
        int pad=Math.round(10*getResources().getDisplayMetrics().density);
        tv.setPadding(pad,pad,pad,pad);
        LinearLayout.LayoutParams lp=new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.WRAP_CONTENT, LinearLayout.LayoutParams.WRAP_CONTENT);
        lp.topMargin=pad/2; lp.gravity=user?android.view.Gravity.END:android.view.Gravity.START;
        tv.setBackgroundColor(user?0xFFDFE6FF:0xFFF1F1F1); tv.setLayoutParams(lp); return tv;
    }

    private void replyAsync(String userText){
        executor.execute(() -> {
            try { Thread.sleep(500);} catch (InterruptedException ignored) {}
            String t=userText.toLowerCase(Locale.US);
            String r=t.contains("help")? "You're not alone. Want nearby resources or a short breathing exercise?"
                    : "I hear you. Tell me more, or type 'help' for options.";
            main.post(() -> appendBot(r));
        });
    }
    @Override protected void onDestroy(){ super.onDestroy(); executor.shutdownNow(); }
}
