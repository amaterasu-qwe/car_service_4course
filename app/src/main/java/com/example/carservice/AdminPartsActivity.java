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

public class AdminPartsActivity extends AppCompatActivity {

    private AdminDatabaseManager dbManager;
    private RecyclerView recyclerView;
    private AdminRecyclerAdapter adapter;
    private ArrayList<HashMap<String, String>> allData;
    private ArrayList<HashMap<String, String>> filteredData;
    private EditText nameField, priceField, countField, optPriceField, searchField;
    private Button addBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_parts);

        Button backBtn = findViewById(R.id.backBtn);
        backBtn.setOnClickListener(v -> finish());

        dbManager = new AdminDatabaseManager(this);
        recyclerView = findViewById(R.id.recyclerViewParts);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        // ПОИСК
        searchField = findViewById(R.id.searchField);

        nameField = findViewById(R.id.nameField);
        priceField = findViewById(R.id.priceField);
        countField = findViewById(R.id.countField);
        optPriceField = findViewById(R.id.optPriceField);
        addBtn = findViewById(R.id.addBtn);

        addBtn.setOnClickListener(v -> addPart());

        loadAllData();
        setupSearch();
    }

    private void loadAllData() {
        allData = dbManager.getTableData("zapchasti");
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
        adapter = new AdminRecyclerAdapter(filteredData, "zapchast_id", id -> {
            dbManager.delete("zapchasti", "zapchast_id", id);
            loadAllData();
        });
        recyclerView.setAdapter(adapter);
    }

    private void addPart() {
        ContentValues cv = new ContentValues();
        cv.put("name", nameField.getText().toString());
        cv.put("price", priceField.getText().toString());
        cv.put("count", countField.getText().toString());
        cv.put("optPrice", optPriceField.getText().toString());
        dbManager.insert("zapchasti", cv);

        // Очищаем поля
        nameField.setText("");
        priceField.setText("");
        countField.setText("");
        optPriceField.setText("");

        loadAllData();
    }
}