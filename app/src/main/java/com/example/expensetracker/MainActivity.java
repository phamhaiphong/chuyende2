package com.example.expensetracker;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class MainActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private ExpenseAdapter expenseAdapter;
    private DatabaseHelper db;
    private List<Expense> expenseList;

    private TextView txtExpense, txtIncome, txtBalance;
    private Button btnAddExpense, btnAddIncome;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Ánh xạ
        recyclerView = findViewById(R.id.recyclerView);
        txtExpense = findViewById(R.id.txtExpense);
        txtIncome = findViewById(R.id.txtIncome);
        txtBalance = findViewById(R.id.txtBalance);
        btnAddExpense = findViewById(R.id.btnAddExpense);
        btnAddIncome = findViewById(R.id.btnAddIncome);

        // Database
        db = new DatabaseHelper(this);

        // Lấy danh sách chi tiêu
        expenseList = db.getAllExpenses();

        // Set RecyclerView
        expenseAdapter = new ExpenseAdapter(MainActivity.this, expenseList); // ✅ FIX: truyền context + list
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(expenseAdapter);

        // Hiển thị tổng
        updateSummary();

        // Sự kiện thêm chi tiêu
        btnAddExpense.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, AddExpenseActivity.class);
            startActivity(intent);
        });

        // Sự kiện thêm thu nhập
        btnAddIncome.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, AddIncomeActivity.class);
            startActivity(intent);
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        // Load lại dữ liệu khi quay lại
        expenseList.clear();
        expenseList.addAll(db.getAllExpenses());
        expenseAdapter.notifyDataSetChanged();

        updateSummary();
    }

    // Cập nhật tổng chi tiêu / thu nhập / số dư
    private void updateSummary() {
        double totalExpense = db.getTotalExpense();
        double totalIncome = db.getTotalIncome();
        double balance = totalIncome - totalExpense;

        txtExpense.setText("Tổng chi tiêu: " + totalExpense + " VND");
        txtIncome.setText("Tổng thu nhập: " + totalIncome + " VND");
        txtBalance.setText("Số dư: " + balance + " VND");
    }
}
