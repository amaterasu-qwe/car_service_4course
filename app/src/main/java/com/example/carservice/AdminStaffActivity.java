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

public class AdminStaffActivity extends AppCompatActivity {

    private AdminDatabaseManager dbManager;
    private RecyclerView recyclerView;
    private AdminRecyclerAdapter adapter;
    private ArrayList<HashMap<String, String>> allData;
    private ArrayList<HashMap<String, String>> filteredData;
    private EditText nameField, phoneField, birthdayField, workField, postField, searchField;
    private Button addBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_staff);

        Button backBtn = findViewById(R.id.backBtn);
        backBtn.setOnClickListener(v -> finish());

        dbManager = new AdminDatabaseManager(this);
        recyclerView = findViewById(R.id.recyclerViewStaff);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        // ПОИСК
        searchField = findViewById(R.id.searchField);

        nameField = findViewById(R.id.nameField);
        phoneField = findViewById(R.id.phoneField);
        birthdayField = findViewById(R.id.birthdayField);
        workField = findViewById(R.id.workField);
        postField = findViewById(R.id.postField);
        addBtn = findViewById(R.id.addBtn);

        addBtn.setOnClickListener(v -> addStaff());

        loadAllData();
        setupSearch();
    }

    private void loadAllData() {
        allData = dbManager.getTableData("sotrudniki");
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
        adapter = new AdminRecyclerAdapter(filteredData, "sotrudnik_id", id -> {
            dbManager.delete("sotrudniki", "sotrudnik_id", id);
            loadAllData();
        });
        recyclerView.setAdapter(adapter);
    }

    private void addStaff() {
        ContentValues cv = new ContentValues();
        cv.put("name", nameField.getText().toString());
        cv.put("phone", phoneField.getText().toString());
        cv.put("date_birthday", birthdayField.getText().toString());
        cv.put("date_work", workField.getText().toString());
        cv.put("post", postField.getText().toString());
        dbManager.insert("sotrudniki", cv);

        // Очищаем поля
        nameField.setText("");
        phoneField.setText("");
        birthdayField.setText("");
        workField.setText("");
        postField.setText("");

        loadAllData();
    }
}