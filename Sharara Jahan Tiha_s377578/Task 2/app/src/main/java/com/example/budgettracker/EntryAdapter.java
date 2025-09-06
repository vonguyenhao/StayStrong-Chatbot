/**
 * EntryAdapter is a custom ArrayAdapter for displaying Entry objects in a ListView.
 * It inflates a custom layout for each entry and formats the amount as currency,
 * displaying a "+" sign for income and a "-" sign for expenses. The amount text color
 * is also set based on whether the entry is income (green) or expense (red).
 *
 * @author Sharara Jahan Tiha
 */
package com.example.budgettracker;



import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;

public class EntryAdapter extends ArrayAdapter<Entry> {
    private final LayoutInflater inflater;
    private final NumberFormat currency = NumberFormat.getCurrencyInstance(Locale.getDefault());

    public EntryAdapter(Context ctx, List<Entry> items) {
        super(ctx, 0, items);
        inflater = LayoutInflater.from(ctx);
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        View row = convertView;
        if (row == null) row = inflater.inflate(R.layout.item_entry, parent, false);

        Entry e = getItem(position);
        TextView txtDesc  = row.findViewById(R.id.txtItemDesc);
        TextView txtAmount = row.findViewById(R.id.txtItemAmount);

        if (e != null) {
            txtDesc.setText(e.description);

            String signed = (e.isIncome ? "+" : "-") + currency.format(e.amount);
            txtAmount.setText(signed);
            txtAmount.setTextColor(e.isIncome ? Color.parseColor("#116B2F")
                    : Color.parseColor("#A0141A"));
        }
        return row;
    }
}

