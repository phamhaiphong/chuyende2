package com.example.expensetracker;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class EditExpenseActivity extends AppCompatActivity {

    private EditText edtTitle, edtAmount, edtDate;
    private Button btnUpdate, btnCancel;
    private DatabaseHelper db;

    private int expenseId; // lưu ID chi tiêu cần sửa

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_expense);

        // Ánh xạ
        edtTitle = findViewById(R.id.edtTitle);
        edtAmount = findViewById(R.id.edtAmount);
        edtDate = findViewById(R.id.edtDate);
        btnUpdate = findViewById(R.id.btnUpdate);
        btnCancel = findViewById(R.id.btnCancel);

        db = new DatabaseHelper(this);

        // Lấy dữ liệu từ Intent
        expenseId = getIntent().getIntExtra("id", -1);
        String title = getIntent().getStringExtra("title");
        double amount = getIntent().getDoubleExtra("amount", 0);
        String date = getIntent().getStringExtra("date");

        // Hiển thị dữ liệu cũ
        edtTitle.setText(title);
        edtAmount.setText(String.valueOf(amount));
        edtDate.setText(date);

        // Nút cập nhật
        btnUpdate.setOnClickListener(v -> {
            String newTitle = edtTitle.getText().toString().trim();
            String newAmountStr = edtAmount.getText().toString().trim();
            String newDate = edtDate.getText().toString().trim();

            if (newTitle.isEmpty() || newAmountStr.isEmpty() || newDate.isEmpty()) {
                Toast.makeText(EditExpenseActivity.this, "Vui lòng nhập đủ thông tin", Toast.LENGTH_SHORT).show();
                return;
            }

            double newAmount = Double.parseDouble(newAmountStr);

            // Cập nhật database
            db.updateExpense(expenseId, newTitle, newAmount, newDate);
            Toast.makeText(EditExpenseActivity.this, "Đã cập nhật!", Toast.LENGTH_SHORT).show();
            finish(); // quay về MainActivity
        });

        // Nút huỷ
        btnCancel.setOnClickListener(v -> finish());
    }
}
