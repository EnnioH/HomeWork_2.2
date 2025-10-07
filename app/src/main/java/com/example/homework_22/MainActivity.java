package com.example.homework_22;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText loginEdit, passwordEdit;
    private Button loginButton;
    private LinearLayout mainLayout;
    private TextView titleText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        loginEdit = findViewById(R.id.loginEdit);
        passwordEdit = findViewById(R.id.passwordEdit);
        loginButton = findViewById(R.id.loginButton);
        mainLayout = findViewById(R.id.main);
        titleText = findViewById(R.id.titleText);

        TextWatcher watcher = new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                updateButtonColor();
            }
            @Override
            public void afterTextChanged(Editable s) {}
        };

        loginEdit.addTextChangedListener(watcher);
        passwordEdit.addTextChangedListener(watcher);

        loginButton.setOnClickListener(v -> {
            String login = loginEdit.getText().toString().trim();
            String password = passwordEdit.getText().toString().trim();

            if (login.equals("admin") && password.equals("admin")) {
                Toast.makeText(this, "Вы успешно зарегистрировались", Toast.LENGTH_SHORT).show();
                loginEdit.setVisibility(View.GONE);
                passwordEdit.setVisibility(View.GONE);
                loginButton.setVisibility(View.GONE);
                titleText.setText("Добро пожаловать!");
            } else {
                Toast.makeText(this, "Неправильный логин и пароль", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void updateButtonColor() {
        String login = loginEdit.getText().toString();
        String password = passwordEdit.getText().toString();

        if (!login.isEmpty() && !password.isEmpty()) {
            loginButton.setBackgroundTintList(getColorStateList(android.R.color.holo_orange_light));
        } else {
            loginButton.setBackgroundTintList(getColorStateList(android.R.color.darker_gray));
        }
    }
}