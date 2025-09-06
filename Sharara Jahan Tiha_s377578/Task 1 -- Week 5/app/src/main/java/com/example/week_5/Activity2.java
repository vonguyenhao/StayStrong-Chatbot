/**
 * Activity2 displays a welcome message to the user, allows generating a number of content lines,
 * and provides a logout button to return to the main activity.
 *
 * Features:
 * - Shows the logged-in user's name and type.
 * - Lets the user enter a number to generate that many content lines.
 * - Allows the user to log out and go back to the main screen.
 */
package com.example.week_5;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;

public class Activity2 extends AppCompatActivity {

    private TextView lblUser;
    private EditText txtNoOfViews;
    private LinearLayout containerLL;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_2);

        // Views
        lblUser     = findViewById(R.id.lbluser);
        txtNoOfViews= findViewById(R.id.txtNoofViews);
        containerLL = findViewById(R.id.ll);

        // Show who logged in (values sent from MainActivity)
        String name = getIntent().getStringExtra("user_name");
        String type = getIntent().getStringExtra("user_type");
        if (name == null) name = "User";
        if (type == null) type = "Unknown";

        // IMPORTANT: Use the resource string so it matches the unit test text exactly
        lblUser.setText(getString(R.string.welcome_message, name, type));

        // Logout button
        Button btnLogout = findViewById(R.id.btnLogout);
        if (btnLogout != null) {
            btnLogout.setOnClickListener(v -> {
                Intent i = new Intent(Activity2.this, MainActivity.class);
                i.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
                startActivity(i);
                finish();
            });
        }
    }

    /**
     * Called by the "Generate" button via android:onClick="createViews" in activity_2.xml
     * Adds exactly as many lines as the user typed (so the test expecting +3 will pass).
     */
    public void createViews(View view) {
        containerLL.removeAllViews();

        int count = 0;
        if (txtNoOfViews.getText() != null) {
            String raw = txtNoOfViews.getText().toString().trim();
            try {
                count = Integer.parseInt(raw);
            } catch (NumberFormatException ignored) {
            }
        }

        for (int i = 1; i <= count; i++) {
            TextView tv = new TextView(this);
            tv.setText(getString(R.string.content, i)); // "This is content %1$d"
            tv.setTextSize(16f);
            int pad = (int) (12 * getResources().getDisplayMetrics().density);
            tv.setPadding(pad, pad / 2, pad, pad / 2);
            containerLL.addView(tv);
        }
    }
}
