package com.example.staystrongchatbot;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    @Override protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ImageView chatHead = findViewById(R.id.chatHead);
        if (chatHead != null) {
            chatHead.setOnClickListener(v ->
                    startActivity(new Intent(MainActivity.this, ChatActivity.class))
            );
        }
    }
}
