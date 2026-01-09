package com.example.carservice;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.List;

public class AppointmentActivity extends AppCompatActivity {

    DBHelper dbHelper;
    SQLiteDatabase db;

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_appointment);
        Button cancelBtn = findViewById(R.id.cancelBtn);
        cancelBtn.setOnClickListener(v -> {
            // Закрываем текущую активность и возвращаемся на предыдущую
            finish();
        });
        dbHelper = new DBHelper(this);
        db = dbHelper.getWritableDatabase();

        ListView uslugiList = findViewById(R.id.uslugiList);
        ListView zapchastiList = findViewById(R.id.zapchastiList);

        loadList(uslugiList, "uslugi");
        loadList(zapchastiList, "zapchasti");

        findViewById(R.id.saveBtn).setOnClickListener(v -> save());
    }

    private void loadList(ListView lv, String table) {
        List<String> items = new ArrayList<>();
        Cursor c = db.rawQuery("SELECT name FROM " + table, null);
        while (c.moveToNext()) items.add(c.getString(0));
        c.close();

        lv.setAdapter(new ArrayAdapter<>(
                this, android.R.layout.simple_list_item_multiple_choice, items));
    }

    private void save() {
        ContentValues cv = new ContentValues();
        cv.put("name", ((EditText)findViewById(R.id.name)).getText().toString());
        cv.put("phone", ((EditText)findViewById(R.id.phone)).getText().toString());
        cv.put("vin", ((EditText)findViewById(R.id.vin)).getText().toString());
        cv.put("auto_mark", ((EditText)findViewById(R.id.mark)).getText().toString());
        cv.put("auto_model", ((EditText)findViewById(R.id.model)).getText().toString());
        cv.put("gos_number", ((EditText)findViewById(R.id.gos)).getText().toString());
        cv.put("price", 0);

        db.insert("zapisi", null, cv);

        Toast.makeText(this, "Запись добавлена", Toast.LENGTH_LONG).show();
        finish();
    }
}
