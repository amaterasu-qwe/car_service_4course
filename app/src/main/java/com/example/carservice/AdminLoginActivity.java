package com.example.carservice;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class AdminLoginActivity extends AppCompatActivity {

    private EditText loginField, passwordField;
    private Button submitBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_login);

        loginField = findViewById(R.id.loginField);
        passwordField = findViewById(R.id.passwordField);
        submitBtn = findViewById(R.id.submitBtn);

        submitBtn.setOnClickListener(v -> handleLogin());
    }

    private void handleLogin() {
        String login = loginField.getText().toString();
        String password = passwordField.getText().toString();

        if (login.equals("admin") && password.equals("admin")) {
            Toast.makeText(this, "Вход выполнен", Toast.LENGTH_SHORT).show();
            startActivity(new Intent(this, AdminActivity.class));
            finish();
        } else {
            Toast.makeText(this, "Неверные данные", Toast.LENGTH_SHORT).show();
        }
    }
}
