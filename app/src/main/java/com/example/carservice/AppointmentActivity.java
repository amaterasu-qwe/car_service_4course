package com.example.carservice;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.AdapterView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class AppointmentActivity extends AppCompatActivity {

    DBHelper dbHelper;
    SQLiteDatabase db;
    ListView uslugiList, zapchastiList;
    TextView totalPriceView;

    // Храним цены услуг и запчастей
    HashMap<String, Integer> uslugiPrices = new HashMap<>();
    HashMap<String, Integer> zapchastiPrices = new HashMap<>();

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_appointment);

        Button cancelBtn = findViewById(R.id.cancelBtn);
        cancelBtn.setOnClickListener(v -> finish());

        dbHelper = new DBHelper(this);
        db = dbHelper.getWritableDatabase();

        uslugiList = findViewById(R.id.uslugiList);
        zapchastiList = findViewById(R.id.zapchastiList);
        totalPriceView = findViewById(R.id.totalPrice); // Добавь TextView в XML

        // Загружаем услуги и запчасти с ценами
        loadListWithPrices(uslugiList, "uslugi", uslugiPrices);
        loadListWithPrices(zapchastiList, "zapchasti", zapchastiPrices);

        // Обработчики выбора
        uslugiList.setOnItemClickListener((parent, view, position, id) -> updateTotalPrice());
        zapchastiList.setOnItemClickListener((parent, view, position, id) -> updateTotalPrice());

        findViewById(R.id.saveBtn).setOnClickListener(v -> save());
    }

    private void loadListWithPrices(ListView lv, String table, HashMap<String, Integer> priceMap) {
        List<String> items = new ArrayList<>();
        Cursor c;

        if (table.equals("uslugi")) {
            c = db.rawQuery("SELECT name, price FROM " + table, null);
        } else {
            c = db.rawQuery("SELECT name, price FROM " + table, null);
        }

        while (c.moveToNext()) {
            String name = c.getString(0);
            int price = c.getInt(1);
            items.add(name + " - " + price + " руб.");
            priceMap.put(name, price);
        }
        c.close();

        lv.setAdapter(new ArrayAdapter<>(
                this, android.R.layout.simple_list_item_multiple_choice, items));
    }

    private void updateTotalPrice() {
        int total = 0;

        // Суммируем выбранные услуги
        for (int i = 0; i < uslugiList.getCount(); i++) {
            if (uslugiList.isItemChecked(i)) {
                String itemText = (String) uslugiList.getItemAtPosition(i);
                String serviceName = extractName(itemText);
                total += uslugiPrices.getOrDefault(serviceName, 0);
            }
        }

        // Суммируем выбранные запчасти
        for (int i = 0; i < zapchastiList.getCount(); i++) {
            if (zapchastiList.isItemChecked(i)) {
                String itemText = (String) zapchastiList.getItemAtPosition(i);
                String partName = extractName(itemText);
                total += zapchastiPrices.getOrDefault(partName, 0);
            }
        }

        totalPriceView.setText("Итоговая стоимость: " + total + " руб.");
    }

    // Извлекаем название из строки "Название - 2500 руб."
    private String extractName(String itemText) {
        if (itemText.contains(" - ")) {
            return itemText.split(" - ")[0];
        }
        return itemText;
    }

    private void save() {
        // Получаем выбранные услуги
        StringBuilder selectedServices = new StringBuilder();
        for (int i = 0; i < uslugiList.getCount(); i++) {
            if (uslugiList.isItemChecked(i)) {
                String itemText = (String) uslugiList.getItemAtPosition(i);
                selectedServices.append(extractName(itemText)).append(", ");
            }
        }

        // Получаем выбранные запчасти
        StringBuilder selectedParts = new StringBuilder();
        for (int i = 0; i < zapchastiList.getCount(); i++) {
            if (zapchastiList.isItemChecked(i)) {
                String itemText = (String) zapchastiList.getItemAtPosition(i);
                selectedParts.append(extractName(itemText)).append(", ");
            }
        }

        // Убираем последнюю запятую и пробел
        String servicesStr = "";
        if (selectedServices.length() > 0) {
            servicesStr = selectedServices.substring(0, selectedServices.length() - 2);
        }

        String partsStr = "";
        if (selectedParts.length() > 0) {
            partsStr = selectedParts.substring(0, selectedParts.length() - 2);
        }

        // Рассчитываем итоговую цену
        int totalPrice = 0;
        for (int i = 0; i < uslugiList.getCount(); i++) {
            if (uslugiList.isItemChecked(i)) {
                String itemText = (String) uslugiList.getItemAtPosition(i);
                String serviceName = extractName(itemText);
                totalPrice += uslugiPrices.getOrDefault(serviceName, 0);
            }
        }

        for (int i = 0; i < zapchastiList.getCount(); i++) {
            if (zapchastiList.isItemChecked(i)) {
                String itemText = (String) zapchastiList.getItemAtPosition(i);
                String partName = extractName(itemText);
                totalPrice += zapchastiPrices.getOrDefault(partName, 0);
            }
        }

        // Сохраняем в БД
        ContentValues cv = new ContentValues();
        cv.put("name", ((EditText)findViewById(R.id.name)).getText().toString());
        cv.put("phone", ((EditText)findViewById(R.id.phone)).getText().toString());
        cv.put("vin", ((EditText)findViewById(R.id.vin)).getText().toString());
        cv.put("auto_mark", ((EditText)findViewById(R.id.mark)).getText().toString());
        cv.put("auto_model", ((EditText)findViewById(R.id.model)).getText().toString());
        cv.put("gos_number", ((EditText)findViewById(R.id.gos)).getText().toString());
        cv.put("date_zapisi", "2024-01-01"); // TODO: добавить выбор даты
        cv.put("time_zapisi", "12:00"); // TODO: добавить выбор времени
        cv.put("usluga", servicesStr);
        cv.put("zapchast", partsStr);
        cv.put("price", totalPrice);

        db.insert("zapisi", null, cv);

        Toast.makeText(this, "Запись добавлена. Стоимость: " + totalPrice + " руб.", Toast.LENGTH_LONG).show();
        finish();
    }
}