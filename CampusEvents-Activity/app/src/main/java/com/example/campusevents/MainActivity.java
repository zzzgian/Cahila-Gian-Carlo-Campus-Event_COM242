package com.example.campusevents;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    public static final String VENUE_NAME = "National University Manila";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        EditText eventInput = findViewById(R.id.eventInput);
        EditText seatInput = findViewById(R.id.seatInput);
        Button openDetails = findViewById(R.id.openDetails);

        openDetails.setOnClickListener(v -> {
            String title = eventInput.getText().toString().trim();
            if (title.isEmpty()) {
                eventInput.setError("Enter an event title");
                return;
            } else {
                eventInput.setError(null);
            }

            String rawSeats = seatInput.getText().toString().trim();
            if (rawSeats.isEmpty()) {
                seatInput.setError("Enter a whole number of 0 or more");
                return;
            }

            int seats;
            try {
                seats = Integer.parseInt(rawSeats);
                if (seats < 0) {
                    seatInput.setError("Enter a whole number of 0 or more");
                    return;
                }
            } catch (NumberFormatException e) {
                seatInput.setError("Enter a whole number of 0 or more");
                return;
            }
            seatInput.setError(null);

            Intent intent = new Intent(MainActivity.this, EventDetailsActivity.class);
            intent.putExtra(IntentKeys.TITLE, title);
            intent.putExtra(IntentKeys.SEATS, seats);
            intent.putExtra(IntentKeys.VENUE, VENUE_NAME);

            startActivity(intent);
        });
    }
}
