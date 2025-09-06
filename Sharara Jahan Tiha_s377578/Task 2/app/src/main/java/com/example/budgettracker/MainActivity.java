

/**
 * MainActivity is the main screen for the Budget Tracker app.
 * <p>
 * It allows users to add income and expense entries, view a summary of their finances,
 * and persist data using SharedPreferences. Entries are displayed in a list, and users
 * can remove entries with a long press.
 * </p>
 *
 * Features:
 * <ul>
 *   <li>Add income or expense with description and amount</li>
 *   <li>Display total income, expense, and balance</li>
 *   <li>Persist entries locally using SharedPreferences</li>
 *   <li>Remove entries via long press with confirmation dialog</li>
 * </ul>
 *
 * UI Components:
 * <ul>
 *   <li>TextViews for summary (income, expense, balance)</li>
 *   <li>RadioGroup for selecting entry type (income/expense)</li>
 *   <li>EditTexts for amount and description</li>
 *   <li>Button to add new entry</li>
 *   <li>ListView to display all entries</li>
 * </ul>
 */
package com.example.budgettracker;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    private static final String PREFS = "smart_expense_prefs";
    private static final String KEY_DATA = "entries";

    private TextView txtIncome, txtExpense, txtBalance;
    private RadioGroup typeGroup;
    private RadioButton rbIncome, rbExpense;
    private EditText txtAmount, txtDesc;
    private Button btnAdd;
    private ListView listEntries;

    private final ArrayList<Entry> entries = new ArrayList<>();
    private EntryAdapter adapter;
    private SharedPreferences prefs;
    private final NumberFormat currency = NumberFormat.getCurrencyInstance(Locale.getDefault());

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        txtIncome  = findViewById(R.id.txtIncome);
        txtExpense = findViewById(R.id.txtExpense);
        txtBalance = findViewById(R.id.txtBalance);

        typeGroup  = findViewById(R.id.typeGroup);
        rbIncome   = findViewById(R.id.rbIncome);
        rbExpense  = findViewById(R.id.rbExpense);
        txtAmount  = findViewById(R.id.txtAmount);
        txtDesc    = findViewById(R.id.txtDesc);
        btnAdd     = findViewById(R.id.btnAdd);


        listEntries = findViewById(R.id.listEntries);

        prefs = getSharedPreferences(PREFS, MODE_PRIVATE);
        loadFromPrefs();

        adapter = new EntryAdapter(this, entries);
        listEntries.setAdapter(adapter);

        updateSummary();

        btnAdd.setOnClickListener(v -> addEntry());

        
        listEntries.setOnItemLongClickListener((parent, view, position, id) -> {
            Entry target = entries.get(position);
            new AlertDialog.Builder(this)
                    .setTitle("Delete entry?")
                    .setMessage("Remove \"" + target.description + "\"?")
                    .setPositiveButton("Delete", (d, w) -> {
                        entries.remove(position);
                        adapter.notifyDataSetChanged();
                        saveToPrefs();
                        updateSummary();
                    })
                    .setNegativeButton("Cancel", null)
                    .show();
            return true;
        });
    }

    private void addEntry() {
        String amtStr = txtAmount.getText().toString().trim();
        String desc   = txtDesc.getText().toString().trim();

        if (amtStr.isEmpty()) {
            txtAmount.setError("Enter amount");
            return;
        }
        double amount;
        try {
            amount = Double.parseDouble(amtStr);
        } catch (NumberFormatException e) {
            txtAmount.setError("Invalid number");
            return;
        }
        if (amount <= 0) {
            txtAmount.setError("Must be greater than 0");
            return;
        }
        if (desc.isEmpty()) {
            txtDesc.setError("Enter description");
            return;
        }

        boolean isIncome = rbIncome.isChecked();
        entries.add(new Entry(desc, amount, isIncome));
        adapter.notifyDataSetChanged();

        saveToPrefs();
        updateSummary();

        txtAmount.setText("");
        txtDesc.setText("");
        Toast.makeText(this, "Added", Toast.LENGTH_SHORT).show();
    }

    private void updateSummary() {
        double totalIncome = 0.0;
        double totalExpense = 0.0;
        for (Entry e : entries) {
            if (e.isIncome) totalIncome += e.amount;
            else totalExpense += e.amount;
        }
        double balance = totalIncome - totalExpense;

        txtIncome.setText("Income: "  + currency.format(totalIncome));
        txtExpense.setText("Expense: " + currency.format(totalExpense));
        txtBalance.setText("Balance: " + currency.format(balance));
    }

    private void saveToPrefs() {
        JSONArray arr = new JSONArray();
        for (Entry e : entries) {
            JSONObject o = new JSONObject();
            try {
                o.put("desc", e.description);
                o.put("amount", e.amount);
                o.put("isIncome", e.isIncome);
            } catch (JSONException ignored) {}
            arr.put(o);
        }
        prefs.edit().putString(KEY_DATA, arr.toString()).apply();
    }

    private void loadFromPrefs() {
        entries.clear();
        String json = prefs.getString(KEY_DATA, "[]");
        try {
            JSONArray arr = new JSONArray(json);
            for (int i = 0; i < arr.length(); i++) {
                JSONObject o = arr.getJSONObject(i);
                String d = o.optString("desc", "");
                double a = o.optDouble("amount", 0.0);
                boolean inc = o.optBoolean("isIncome", false);
                if (!d.isEmpty() && a > 0) {
                    entries.add(new Entry(d, a, inc));
                }
            }
        } catch (JSONException ignored) {}
    }
}
