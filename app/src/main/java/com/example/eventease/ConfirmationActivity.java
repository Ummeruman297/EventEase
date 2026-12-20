package com.example.eventease;

import android.os.Bundle;
import android.widget.TextView;
import android.widget.Button;
import android.content.Intent;

import androidx.appcompat.app.AppCompatActivity;

public class ConfirmationActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_confirmation);

        TextView summary = findViewById(R.id.registrationSummary);
        Button home = findViewById(R.id.btnHome);

        Intent intent = getIntent();

        String name = intent.getStringExtra("name");
        String roll = intent.getStringExtra("roll");
        String email = intent.getStringExtra("email");
        String event = intent.getStringExtra("event");

        String registrationNumber = "EVT-" + System.currentTimeMillis();

        String details =
                "Registration Successful!\n\n" +
                        "Registration Number: " + registrationNumber +
                        "\nName: " + name +
                        "\nRoll Number: " + roll +
                        "\nEmail: " + email +
                        "\nEvent: " + event;

        summary.setText(details);

        home.setOnClickListener(v -> {
            Intent homeIntent = new Intent(this, MainActivity.class);
            homeIntent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
            startActivity(homeIntent);
            finish();
        });
    }
}
