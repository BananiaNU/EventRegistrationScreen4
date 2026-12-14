package com.banania.EventRegistrationScreen;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private boolean isLinear = true;

    public static final String EXTRA_NAME = "com.examplecampusevent.EXTRA_NAME";
    public static final String EXTRA_EMAIL = "com.examplecampusevent.EXTRA_EMAIL";


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        showLinearLayout();

    }

    private void showLinearLayout() {
        setContentView(R.layout.activity_main);
        isLinear = true;
        setupViews();
    }

    private void showRelativeLayout() {
        setContentView(R.layout.activity_event_relative);
        isLinear = false;
        setupViews();
    }

    private void setupViews() {
        TextView nameInput = findViewById(R.id.nameInput);
        EditText emailInput = findViewById(R.id.emailInput);
        TextView statusText = findViewById(R.id.statusText);
        Button ButtonRegistration = findViewById(R.id.ButtonRegistration);
        Button btnSwitch = findViewById(R.id.btnSwitch);

        ButtonRegistration.setOnClickListener(v -> {
            String email = emailInput.getText().toString().trim();

            if (email.isEmpty()) {
                statusText.setText("Enter your student email first.");
            } else {
                statusText.setText("Registered: " + email);
            }
        });

        btnSwitch.setOnClickListener(v -> {
            if (isLinear) {
                showRelativeLayout();
            } else {
                showLinearLayout();
            }
        });

        ButtonRegistration.setOnClickListener(c ->{
            String name =  nameInput.getText().toString().trim();
            String email =  emailInput.getText().toString().trim();
            if (name.isEmpty()){
                statusText.setText("Enter your full name first.");
                return;
            }
            if (email.isEmpty()){
                statusText.setText("Enter your student Email first.");
                return;
            }
            Intent intent = new Intent(MainActivity.this, RegistrationDetailsActivity.class);
            intent.putExtra(EXTRA_NAME, name);
            intent.putExtra(EXTRA_EMAIL, email);
            startActivity(intent);

        });
    }
}