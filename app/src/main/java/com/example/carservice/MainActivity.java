package com.example.carservice;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_main);

        findViewById(R.id.clientBtn).setOnClickListener(v ->
                startActivity(new Intent(this, ClientActivity.class)));

        findViewById(R.id.adminBtn).setOnClickListener(v ->
                startActivity(new Intent(this, AdminLoginActivity.class)));


    }
}
