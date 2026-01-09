package com.example.carservice;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DBHelper extends SQLiteOpenHelper {

    private static final String DB_NAME = "carservice.db";
    private static final int DB_VERSION = 2;

    public DBHelper(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {

        db.execSQL(
                "CREATE TABLE clients (" +
                        "client_id INTEGER PRIMARY KEY AUTOINCREMENT," +
                        "name TEXT NOT NULL," +
                        "phone TEXT," +
                        "vin TEXT," +
                        "auto_mark TEXT," +
                        "auto_model TEXT," +
                        "gos_number TEXT" +
                        ")"
        );

        db.execSQL(
                "CREATE TABLE uslugi (" +
                        "usluga_id INTEGER PRIMARY KEY AUTOINCREMENT," +
                        "name TEXT NOT NULL," +
                        "price INTEGER NOT NULL" +
                        ")"
        );

        db.execSQL(
                "CREATE TABLE zapchasti (" +
                        "zapchast_id INTEGER PRIMARY KEY AUTOINCREMENT," +
                        "name TEXT NOT NULL," +
                        "price INTEGER NOT NULL," +
                        "count INTEGER NOT NULL," +
                        "optPrice INTEGER" +
                        ")"
        );

        db.execSQL(
                "CREATE TABLE sotrudniki (" +
                        "sotrudnik_id INTEGER PRIMARY KEY AUTOINCREMENT," +
                        "name TEXT NOT NULL," +
                        "phone TEXT," +
                        "date_birthday TEXT," +
                        "date_work TEXT," +
                        "post TEXT" +
                        ")"
        );

        db.execSQL(
                "CREATE TABLE zapisi (" +
                        "zapis_id INTEGER PRIMARY KEY AUTOINCREMENT," +
                        "name TEXT NOT NULL," +
                        "phone TEXT," +
                        "vin TEXT," +
                        "auto_mark TEXT," +
                        "auto_model TEXT," +
                        "gos_number TEXT," +
                        "date_zapisi TEXT," +
                        "time_zapisi TEXT," +
                        "usluga TEXT," +
                        "zapchast TEXT," +
                        "price REAL" +
                        ")"
        );

        insertInitialData(db);
    }

    private void insertInitialData(SQLiteDatabase db) {

        db.execSQL(
                "INSERT INTO uslugi (name, price) VALUES " +
                        "('Замена масла',2500)," +
                        "('Замена тормозных колодок',3500)," +
                        "('Диагностика двигателя',1500)," +
                        "('Замена свечей зажигания',1800)," +
                        "('Регулировка развал-схождения',2000)," +
                        "('Замена воздушного фильтра',800)," +
                        "('Замена топливного фильтра',1200)," +
                        "('Проверка подвески',1000)," +
                        "('Замена ремня ГРМ',8000)," +
                        "('Полировка кузова',5000)"
        );

        // Запчасти
        db.execSQL(
                "INSERT INTO zapchasti (name, price, count, optPrice) VALUES " +
                        "('Масло моторное 5W-40',1500,25,1200)," +
                        "('Тормозные колодки передние',2500,15,2000)," +
                        "('Свечи зажигания NGK',400,40,300)," +
                        "('Воздушный фильтр',500,30,350)," +
                        "('Топливный фильтр',800,20,600)," +
                        "('Ремень ГРМ',3000,10,2500)," +
                        "('Масляный фильтр',350,35,250)," +
                        "('Тормозная жидкость DOT-4',600,18,450)," +
                        "('Охлаждающая жидкость',700,22,550)," +
                        "('Аккумулятор 60Ah',4500,8,3800)"
        );

        // Клиенты
        db.execSQL(
                "INSERT INTO clients (name, phone, vin, auto_mark, auto_model, gos_number) VALUES " +
                        "('Иванов Иван Иванович','+79001234567','X123YZ456789','Toyota','Camry','A123BC77')," +
                        "('Петров Петр Петрович','+79007654321','Y987XZ123456','Lada','Vesta','B456DE99')," +
                        "('Сидоров Сидор Сидорович','+79005553322','Z456XY987654','BMW','X5','C789FG77')"
        );


        // Сотрудники
        db.execSQL(
                "INSERT INTO sotrudniki (name, phone, date_birthday, date_work, post) VALUES " +
                        "('Кузнецов Алексей','+79001112233','1985-03-12','2010-05-01','Механик')," +
                        "('Морозова Анна','+79002223344','1990-07-25','2015-06-15','Администратор')," +
                        "('Смирнов Олег','+79003334455','1988-11-05','2012-09-20','Мастер')"
        );

        // Записи
        db.execSQL(
                "INSERT INTO zapisi (name, phone, vin, auto_mark, auto_model, gos_number, date_zapisi, time_zapisi, usluga, zapchast, price) VALUES " +
                        "('Иванов Иван Иванович','+79001234567','X123YZ456789','Toyota','Camry','A123BC77','2026-01-15','10:00','Замена масла','Масло моторное 5W-40',4000)," +
                        "('Петров Петр Петрович','+79007654321','Y987XZ123456','Lada','Vesta','B456DE99','2026-01-16','12:00','Диагностика двигателя','Свечи зажигания NGK',1900)," +
                        "('Сидоров Сидор Сидорович','+79005553322','Z456XY987654','BMW','X5','C789FG77','2026-01-17','14:00','Регулировка развал-схождения','Тормозные колодки передние',4500)"
        );
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        // Если нужно обновление БД в будущем
    }
}
