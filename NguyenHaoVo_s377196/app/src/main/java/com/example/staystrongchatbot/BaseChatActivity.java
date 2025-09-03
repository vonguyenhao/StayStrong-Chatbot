package com.example.staystrongchatbot;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;

import androidx.annotation.LayoutRes;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public abstract class BaseChatActivity extends AppCompatActivity {

    @LayoutRes
    protected abstract int getBodyLayoutRes();

    protected String getTitleText() { return "Stay Strong Bot"; }

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.chat_shell);

        LayoutInflater.from(this).inflate(
                getBodyLayoutRes(),
                findViewById(R.id.bodyContainer),
                true
        );

        TextView title = findViewById(R.id.title);
        if (title != null) title.setText(getTitleText());

        View maybeMoodTag = findViewById(R.id.moodTag);
        View maybeChangeBtn = findViewById(R.id.btnChangeMood);
        if (maybeMoodTag != null) maybeMoodTag.setVisibility(View.GONE);
        if (maybeChangeBtn != null) maybeChangeBtn.setVisibility(View.GONE);

        View root = findViewById(R.id.chatRoot);
        if (root != null) {
            ViewCompat.setOnApplyWindowInsetsListener(root, (v, insets) -> {
                Insets bars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
                v.setPadding(v.getPaddingLeft(), bars.top, v.getPaddingRight(), bars.bottom);
                return insets;
            });
        }

    }
}
