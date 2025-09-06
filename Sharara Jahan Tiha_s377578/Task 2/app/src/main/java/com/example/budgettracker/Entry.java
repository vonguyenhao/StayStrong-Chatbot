package com.example.budgettracker;

public class Entry {
    public String description;
    public double amount;
    public boolean isIncome;

    public Entry(String description, double amount, boolean isIncome) {
        this.description = description;
        this.amount = amount;
        this.isIncome = isIncome;
    }
}
