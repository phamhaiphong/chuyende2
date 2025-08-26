package com.example.expensetracker;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "ExpenseTracker.db";
    private static final int DATABASE_VERSION = 1;

    // Bảng chi tiêu
    public static final String TABLE_EXPENSE = "expenses";
    public static final String COLUMN_EXPENSE_ID = "id";
    public static final String COLUMN_EXPENSE_TITLE = "title";
    public static final String COLUMN_EXPENSE_AMOUNT = "amount";
    public static final String COLUMN_EXPENSE_DATE = "date";

    // Bảng thu nhập
    public static final String TABLE_INCOME = "income";
    public static final String COLUMN_INCOME_ID = "id";
    public static final String COLUMN_INCOME_TITLE = "title";
    public static final String COLUMN_INCOME_AMOUNT = "amount";
    public static final String COLUMN_INCOME_DATE = "date";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String CREATE_EXPENSE_TABLE = "CREATE TABLE " + TABLE_EXPENSE + "("
                + COLUMN_EXPENSE_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
                + COLUMN_EXPENSE_TITLE + " TEXT,"
                + COLUMN_EXPENSE_AMOUNT + " REAL,"
                + COLUMN_EXPENSE_DATE + " TEXT" + ")";
        db.execSQL(CREATE_EXPENSE_TABLE);

        String CREATE_INCOME_TABLE = "CREATE TABLE " + TABLE_INCOME + "("
                + COLUMN_INCOME_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
                + COLUMN_INCOME_TITLE + " TEXT,"
                + COLUMN_INCOME_AMOUNT + " REAL,"
                + COLUMN_INCOME_DATE + " TEXT" + ")";
        db.execSQL(CREATE_INCOME_TABLE);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_EXPENSE);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_INCOME);
        onCreate(db);
    }

    // ================= THÊM dữ liệu =================
    public void addExpense(String title, double amount, String date) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_EXPENSE_TITLE, title);
        values.put(COLUMN_EXPENSE_AMOUNT, amount);
        values.put(COLUMN_EXPENSE_DATE, date);
        db.insert(TABLE_EXPENSE, null, values);
        db.close();
    }

    public void addIncome(String title, double amount) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_INCOME_TITLE, title);
        values.put(COLUMN_INCOME_AMOUNT, amount);
        values.put(COLUMN_INCOME_DATE, String.valueOf(System.currentTimeMillis()));
        db.insert(TABLE_INCOME, null, values);
        db.close();
    }

    // ================= LẤY danh sách =================
    public ArrayList<Expense> getAllExpenses() {
        ArrayList<Expense> expenseList = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_EXPENSE + " ORDER BY " + COLUMN_EXPENSE_ID + " DESC", null);

        if (cursor.moveToFirst()) {
            do {
                Expense expense = new Expense(
                        cursor.getInt(0), // id
                        cursor.getString(1), // title
                        cursor.getDouble(2), // amount
                        cursor.getString(3)  // date
                );
                expenseList.add(expense);
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return expenseList;
    }

    // ================= UPDATE / DELETE =================
    public int updateExpense(int id, String title, double amount, String date) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_EXPENSE_TITLE, title);
        values.put(COLUMN_EXPENSE_AMOUNT, amount);
        values.put(COLUMN_EXPENSE_DATE, date);

        return db.update(TABLE_EXPENSE, values, COLUMN_EXPENSE_ID + "=?",
                new String[]{String.valueOf(id)});
    }

    public int deleteExpense(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        return db.delete(TABLE_EXPENSE, COLUMN_EXPENSE_ID + "=?",
                new String[]{String.valueOf(id)});
    }

    // ================= TÍNH TỔNG =================
    public double getTotalExpense() {
        double total = 0;
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT SUM(" + COLUMN_EXPENSE_AMOUNT + ") FROM " + TABLE_EXPENSE, null);
        if (cursor.moveToFirst()) {
            total = cursor.getDouble(0);
        }
        cursor.close();
        db.close();
        return total;
    }

    public double getTotalIncome() {
        double total = 0;
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT SUM(" + COLUMN_INCOME_AMOUNT + ") FROM " + TABLE_INCOME, null);
        if (cursor.moveToFirst()) {
            total = cursor.getDouble(0);
        }
        cursor.close();
        db.close();
        return total;
    }
}
