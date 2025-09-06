/**
 * MainActivity handles user login.
 * Users enter their name, password, and select a user type.
 * If the password is correct, it opens Activity2 with user info.
 */
/**
 * MainActivity is the entry point of the application.
 * <p>
 * This activity provides a login interface where users can enter their name, password,
 * and select a user type from a spinner. Upon successful authentication, it navigates
 * to Activity2, passing the user's name and type as extras.
 * </p>
 *
 * Fields:
 * <ul>
 *   <li>spin - Spinner for selecting user type.</li>
 *   <li>txtN - EditText for entering the user's name.</li>
 *   <li>txtP - EditText for entering the user's password.</li>
 * </ul>
 *
 * Methods:
 * <ul>
 *   <li>{@link #onCreate(Bundle)} - Initializes the UI components.</li>
 *   <li>{@link #btnLogon(View)} - Handles the login button click, validates the password,
 *       and starts Activity2 if authentication is successful.</li>
 * </ul>
 */
package com.example.week_5;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    private Spinner spin;
    private EditText txtN;
    private EditText txtP;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initializing here ONCE.. available throughout the program
        this.spin = (Spinner) findViewById(R.id.cmbUser);
        this.txtN = (EditText) findViewById(R.id.txtName);
        this.txtP = (EditText) findViewById(R.id.txtPass);
    }

    public void btnLogon(View view) {
        if (txtP.getText().toString().equals("hit238")) {
            Intent i = new Intent(this,Activity2.class);
            i.putExtra("user_name", txtN.getText().toString());
            i.putExtra("user_type", spin.getSelectedItem().toString());
            startActivity(i);
            } else {
                Toast.makeText(getApplicationContext(), "Wrong Password", Toast.LENGTH_LONG).show();
                }
            }

    }