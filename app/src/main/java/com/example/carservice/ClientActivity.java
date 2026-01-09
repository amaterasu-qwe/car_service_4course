package com.example.carservice;

import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.List;

public class ClientActivity extends AppCompatActivity {

    ListView listView;
    DBHelper dbHelper;
    SQLiteDatabase db;

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_client);

        listView = findViewById(R.id.listView);
        dbHelper = new DBHelper(this);
        db = dbHelper.getReadableDatabase();

        findViewById(R.id.uslugiBtn).setOnClickListener(v -> loadServices());
        findViewById(R.id.zapchastiBtn).setOnClickListener(v -> loadParts());
        findViewById(R.id.zapisBtn).setOnClickListener(v ->
                startActivity(new Intent(this, AppointmentActivity.class)));

        Button exitBtn = findViewById(R.id.exitBtn);
        exitBtn.setOnClickListener(v -> finish());
    }

    private void loadServices() {
        List<String> items = new ArrayList<>();
        Cursor c = db.rawQuery("SELECT name, price FROM uslugi", null);

        while (c.moveToNext()) {
            String name = c.getString(0);
            int price = c.getInt(1);
            items.add(name + " - " + price + " руб.");
        }
        c.close();

        listView.setAdapter(
                new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, items)
        );
    }

    private void loadParts() {
        List<String> items = new ArrayList<>();
        Cursor c = db.rawQuery("SELECT name, price, count FROM zapchasti", null);

        while (c.moveToNext()) {
            String name = c.getString(0);
            int price = c.getInt(1);
            int count = c.getInt(2);
            items.add(name + " - " + price + " руб. (остаток: " + count + " шт.)");
        }
        c.close();

        listView.setAdapter(
                new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, items)
        );
    }
}