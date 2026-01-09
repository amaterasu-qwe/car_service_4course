package com.example.carservice;

import android.content.ContentValues;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashMap;

public class AdminClientsActivity extends AppCompatActivity {

    private AdminDatabaseManager dbManager;
    private RecyclerView recyclerView;
    private AdminRecyclerAdapter adapter;
    private ArrayList<HashMap<String, String>> allData;
    private ArrayList<HashMap<String, String>> filteredData;
    private EditText nameField, phoneField, vinField, markField, modelField, gosField, searchField;
    private Button addBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_clients);

        Button backBtn = findViewById(R.id.backBtn);
        backBtn.setOnClickListener(v -> finish());

        dbManager = new AdminDatabaseManager(this);
        recyclerView = findViewById(R.id.recyclerViewClients);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        // ПОИСК - находим поле поиска
        searchField = findViewById(R.id.searchField);

        nameField = findViewById(R.id.nameField);
        phoneField = findViewById(R.id.phoneField);
        vinField = findViewById(R.id.vinField);
        markField = findViewById(R.id.markField);
        modelField = findViewById(R.id.modelField);
        gosField = findViewById(R.id.gosField);
        addBtn = findViewById(R.id.addBtn);

        addBtn.setOnClickListener(v -> addClient());

        // Загружаем все данные
        loadAllData();

        // Настраиваем поиск
        setupSearch();
    }

    private void loadAllData() {
        allData = dbManager.getTableData("clients");
        filteredData = new ArrayList<>(allData);
        updateAdapter();

        Log.d("AdminClients", "Загружено записей: " + allData.size());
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
            // Если поиск пустой - показываем все
            filteredData.addAll(allData);
        } else {
            // Фильтруем по началу имени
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
        adapter = new AdminRecyclerAdapter(filteredData, "client_id", id -> {
            dbManager.delete("clients", "client_id", id);
            loadAllData(); // Перезагружаем все данные после удаления
        });
        recyclerView.setAdapter(adapter);
    }

    private void addClient() {
        ContentValues cv = new ContentValues();
        cv.put("name", nameField.getText().toString());
        cv.put("phone", phoneField.getText().toString());
        cv.put("vin", vinField.getText().toString());
        cv.put("auto_mark", markField.getText().toString());
        cv.put("auto_model", modelField.getText().toString());
        cv.put("gos_number", gosField.getText().toString());
        dbManager.insert("clients", cv);

        // Очищаем поля
        nameField.setText("");
        phoneField.setText("");
        vinField.setText("");
        markField.setText("");
        modelField.setText("");
        gosField.setText("");

        // Перезагружаем данные
        loadAllData();
    }
}