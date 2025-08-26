package com.example.expensetracker;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class AddIncomeActivity extends AppCompatActivity {

    private EditText edtIncomeTitle, edtIncomeAmount;
    private Button btnSaveIncome, btnCancelIncome;
    private DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_income);

        db = new DatabaseHelper(this);

        edtIncomeTitle = findViewById(R.id.edtIncomeTitle);
        edtIncomeAmount = findViewById(R.id.edtIncomeAmount);
        btnSaveIncome = findViewById(R.id.btnSaveIncome);
        btnCancelIncome = findViewById(R.id.btnCancelIncome);

        btnSaveIncome.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String title = edtIncomeTitle.getText().toString().trim();
                String amountStr = edtIncomeAmount.getText().toString().trim();

                if (title.isEmpty() || amountStr.isEmpty()) {
                    Toast.makeText(AddIncomeActivity.this, "Vui lòng nhập đầy đủ thông tin", Toast.LENGTH_SHORT).show();
                    return;
                }

                double amount = Double.parseDouble(amountStr);
                db.addIncome(title, amount);

                Toast.makeText(AddIncomeActivity.this, "Đã thêm thu nhập", Toast.LENGTH_SHORT).show();
                finish();
            }
        });

        btnCancelIncome.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }
}
