package com.example.expensetracker;

public class Income {
    private int id;
    private String title;
    private double amount;
    private String date;

    public Income(int id, String title, double amount, String date) {
        this.id = id;
        this.title = title;
        this.amount = amount;
        this.date = date;
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public double getAmount() { return amount; }
    public String getDate() { return date; }
}
