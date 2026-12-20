
package com.example.eventease;

import android.os.Bundle;
import android.content.Intent;
import android.net.Uri;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class EventDetailActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_event_detail);

        TextView title = findViewById(R.id.eventTitle);
        TextView description = findViewById(R.id.eventDescription);

        Button register = findViewById(R.id.btnRegister);
        Button call = findViewById(R.id.btnCall);
        Button website = findViewById(R.id.btnWebsite);
        Button share = findViewById(R.id.btnShare);

        final String eventName;

        String receivedName = getIntent().getStringExtra("eventName");

        if (receivedName == null) {
            eventName = "College Event";
        } else {
            eventName = receivedName;
        }

        title.setText(eventName);

        description.setText(
                "Welcome to " + eventName +
                        "\n\nOrganiser: EventEase Team" +
                        "\nAvailable Seats: 100" +
                        "\n\nRules: Students must register before attending."
        );

        // Register Now
        register.setOnClickListener(v -> {
            Intent intent = new Intent(this, MainActivity.class);
            intent.putExtra("openRegister", true);
            startActivity(intent);
        });

        // Call Organiser
        call.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_DIAL);
            intent.setData(Uri.parse("tel:03001234567"));
            startActivity(intent);
        });

        // Open Event Website
        website.setOnClickListener(v -> {
            Intent intent = new Intent(
                    Intent.ACTION_VIEW,
                    Uri.parse("https://www.google.com")
            );
            startActivity(intent);
        });

        // Share Event
        share.setOnClickListener(v -> {
            String shareText =
                    "Event Name: " + eventName +
                            "\nOrganiser: EventEase Team" +
                            "\nAvailable Seats: 100" +
                            "\nRegister now using EventEase!";

            Intent intent = new Intent(Intent.ACTION_SEND);
            intent.setType("text/plain");
            intent.putExtra(Intent.EXTRA_SUBJECT, eventName);
            intent.putExtra(Intent.EXTRA_TEXT, shareText);

            startActivity(Intent.createChooser(
                    intent, "Share Event Using"
            ));
        });
    }
}
