package com.example.carservice;


import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import java.util.ArrayList;
import java.util.HashMap;

public class AdminDatabaseManager {

    private DBHelper dbHelper;
    private SQLiteDatabase db;

    public AdminDatabaseManager(Context context) {
        dbHelper = new DBHelper(context);
        db = dbHelper.getWritableDatabase();
    }

    public ArrayList<HashMap<String, String>> getTableData(String table) {
        ArrayList<HashMap<String, String>> list = new ArrayList<>();
        Cursor c = db.rawQuery("SELECT * FROM " + table, null);
        if (c.moveToFirst()) {
            do {
                HashMap<String, String> row = new HashMap<>();
                for (int i = 0; i < c.getColumnCount(); i++) {
                    row.put(c.getColumnName(i), c.getString(i));
                }
                list.add(row);
            } while (c.moveToNext());
        }
        c.close();
        return list;
    }

    public long insert(String table, ContentValues cv) {
        return db.insert(table, null, cv);
    }

    public int delete(String table, String idColumn, String idValue) {
        return db.delete(table, idColumn + "=?", new String[]{idValue});
    }
}
