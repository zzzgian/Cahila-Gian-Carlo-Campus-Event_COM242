package com.example.campusevents;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class EventDetailsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_event_details);

        TextView eventTitle = findViewById(R.id.eventTitle);
        TextView seatCount = findViewById(R.id.seatCount);
        TextView venueText = findViewById(R.id.venueText);
        Button openMap = findViewById(R.id.openMap);

        // TODO 8: Read extras from incoming Intent
        Intent intent = getIntent();
        String title = null;
        int seats = -1;
        String venue = null;

        if (intent != null) {
            title = intent.getStringExtra(IntentKeys.TITLE);
            if (intent.hasExtra(IntentKeys.SEATS)) {
                seats = intent.getIntExtra(IntentKeys.SEATS, -1);
            }
            venue = intent.getStringExtra(IntentKeys.VENUE);
        }

        // TODO 9: Display values with required fallbacks
        String displayTitle = (title != null && !title.trim().isEmpty())
                ? title.trim()
                : "Untitled event";
        String displaySeats = (seats >= 0)
                ? ("Seats: " + seats)
                : "Seats unavailable";
        boolean hasValidVenue = (venue != null && !venue.trim().isEmpty());
        String displayVenue = hasValidVenue
                ? venue.trim()
                : "Venue unavailable";

        eventTitle.setText(displayTitle);
        seatCount.setText(displaySeats);
        venueText.setText(displayVenue);

        // TODO 10: Enable openMap only when venue is present and non-blank
        openMap.setEnabled(hasValidVenue);

        // TODO 11: Launch implicit ACTION_VIEW geo Intent safely
        openMap.setOnClickListener(v -> {
            if (!hasValidVenue) {
                return;
            }
            Uri geoUri = Uri.parse("geo:0,0?q=" + Uri.encode(displayVenue));
            Intent mapIntent = new Intent(Intent.ACTION_VIEW, geoUri);
            try {
                startActivity(mapIntent);
            } catch (ActivityNotFoundException e) {
                Toast.makeText(
                        EventDetailsActivity.this,
                        "No map app available.",
                        Toast.LENGTH_SHORT
                ).show();
            }
        });
    }
}
