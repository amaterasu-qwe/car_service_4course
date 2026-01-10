package com.example.carservice;

import android.content.Intent;
import android.os.Bundle;
import android.widget.LinearLayout;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.button.MaterialButton;

public class AdminActivity extends AppCompatActivity {

    private LinearLayout clientsBtn, servicesBtn, partsBtn, staffBtn, recordsBtn, reportsBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin); // убедись, что XML называется правильно

        clientsBtn = findViewById(R.id.clientsBtn);
        servicesBtn = findViewById(R.id.servicesBtn);
        partsBtn = findViewById(R.id.partsBtn);
        staffBtn = findViewById(R.id.staffBtn);
        recordsBtn = findViewById(R.id.recordsBtn);
        reportsBtn = findViewById(R.id.reportsBtn);

        clientsBtn.setOnClickListener(v -> startActivity(new Intent(this, AdminClientsActivity.class)));
        servicesBtn.setOnClickListener(v -> startActivity(new Intent(this, AdminServicesActivity.class)));
        partsBtn.setOnClickListener(v -> startActivity(new Intent(this, AdminPartsActivity.class)));
        staffBtn.setOnClickListener(v -> startActivity(new Intent(this, AdminStaffActivity.class)));
        recordsBtn.setOnClickListener(v -> startActivity(new Intent(this, AdminRecordsActivity.class)));
        reportsBtn.setOnClickListener(v -> showReportsDialog());

        MaterialButton exitBtn = findViewById(R.id.exitBtn);
        exitBtn.setOnClickListener(v -> finish());
    }

    private void showReportsDialog() {
        String[] reports = {
                "Доходы и расходы",
                "Сотрудники",
                "Клиенты",
                "Запчасти",
                "Низкий запас запчастей"
        };

        new AlertDialog.Builder(this)
                .setTitle("Выберите отчет")
                .setItems(reports, (dialog, which) -> {
                    Intent intent = new Intent(this, AdminReportActivity.class);
                    intent.putExtra("reportType", reports[which]);
                    startActivity(intent);
                }).show();
    }
}
