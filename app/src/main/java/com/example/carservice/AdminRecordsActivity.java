package com.example.carservice;

import android.content.ContentValues;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.Button;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashMap;

public class AdminRecordsActivity extends AppCompatActivity {

    private AdminDatabaseManager dbManager;
    private RecyclerView recyclerView;
    private AdminRecyclerAdapter adapter;
    private ArrayList<HashMap<String, String>> allData;
    private ArrayList<HashMap<String, String>> filteredData;
    private EditText clientField, phoneField, vinField, markField, modelField, gosField,
            dateField, timeField, serviceField, partsField, priceField, searchField;
    private Button addBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_records);

        Button backBtn = findViewById(R.id.backBtn);
        backBtn.setOnClickListener(v -> finish());

        dbManager = new AdminDatabaseManager(this);
        recyclerView = findViewById(R.id.recyclerViewRecords);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        // ПОИСК
        searchField = findViewById(R.id.searchField);

        clientField = findViewById(R.id.clientField);
        phoneField = findViewById(R.id.phoneField);
        vinField = findViewById(R.id.vinField);
        markField = findViewById(R.id.markField);
        modelField = findViewById(R.id.modelField);
        gosField = findViewById(R.id.gosField);
        dateField = findViewById(R.id.dateField);
        timeField = findViewById(R.id.timeField);
        serviceField = findViewById(R.id.serviceField);
        partsField = findViewById(R.id.partsField);
        priceField = findViewById(R.id.priceField);
        addBtn = findViewById(R.id.addBtn);

        addBtn.setOnClickListener(v -> addRecord());

        loadAllData();
        setupSearch();
    }

    private void loadAllData() {
        allData = dbManager.getTableData("zapisi");
        filteredData = new ArrayList<>(allData);
        updateAdapter();
    }

    private void setupSearch() {
        searchField.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                filterData(s.toString().toLowerCase());
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });
    }

    private void filterData(String query) {
        filteredData.clear();

        if (query.isEmpty()) {
            filteredData.addAll(allData);
        } else {
            for (HashMap<String, String> item : allData) {
                String name = item.getOrDefault("name", "").toLowerCase();
                if (name.startsWith(query)) {
                    filteredData.add(item);
                }
            }
        }

        updateAdapter();
    }

    private void updateAdapter() {
        adapter = new AdminRecyclerAdapter(filteredData, "zapis_id", id -> {
            dbManager.delete("zapisi", "zapis_id", id);
            loadAllData();
        });
        recyclerView.setAdapter(adapter);
    }

    private void addRecord() {
        ContentValues cv = new ContentValues();
        cv.put("name", clientField.getText().toString());
        cv.put("phone", phoneField.getText().toString());
        cv.put("vin", vinField.getText().toString());
        cv.put("auto_mark", markField.getText().toString());
        cv.put("auto_model", modelField.getText().toString());
        cv.put("gos_number", gosField.getText().toString());
        cv.put("date_zapisi", dateField.getText().toString());
        cv.put("time_zapisi", timeField.getText().toString());
        cv.put("usluga", serviceField.getText().toString());
        cv.put("zapchast", partsField.getText().toString());
        cv.put("price", priceField.getText().toString());
        dbManager.insert("zapisi", cv);

        // Очищаем все поля
        clientField.setText("");
        phoneField.setText("");
        vinField.setText("");
        markField.setText("");
        modelField.setText("");
        gosField.setText("");
        dateField.setText("");
        timeField.setText("");
        serviceField.setText("");
        partsField.setText("");
        priceField.setText("");

        loadAllData();
    }
}