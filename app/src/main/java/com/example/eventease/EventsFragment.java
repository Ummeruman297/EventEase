package com.example.eventease;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.LinearLayout;
import android.graphics.Color;
import android.view.Gravity;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class EventsFragment extends Fragment {

    public EventsFragment() {
        // Empty constructor
    }

    @Nullable
    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater,
            @Nullable ViewGroup container,
            @Nullable Bundle savedInstanceState) {

        LinearLayout layout = new LinearLayout(requireContext());
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(24, 24, 24, 24);
        layout.setBackgroundColor(Color.WHITE);

        TextView heading = new TextView(requireContext());
        heading.setText("Upcoming Events");
        heading.setTextSize(26);
        heading.setTextColor(Color.BLACK);
        heading.setGravity(Gravity.CENTER);
        heading.setPadding(10, 20, 10, 20);

        layout.addView(heading);

        String[] events = {
                "Tech Fest 2026",
                "Coding Competition",
                "Sports Gala",
                "Annual Function"
        };

        for (String event : events) {
            TextView item = new TextView(requireContext());
            item.setText(event);
            item.setTextSize(20);
            item.setTextColor(Color.BLACK);
            item.setPadding(20, 25, 20, 25);
            item.setBackgroundColor(Color.rgb(235, 242, 250));
            item.setOnClickListener(v -> {
                android.content.Intent intent =
                        new android.content.Intent(requireContext(),
                                EventDetailActivity.class);

                intent.putExtra("eventName", event);
                startActivity(intent);
            });

            LinearLayout.LayoutParams params =
                    new LinearLayout.LayoutParams(
                            ViewGroup.LayoutParams.MATCH_PARENT,
                            ViewGroup.LayoutParams.WRAP_CONTENT);

            params.setMargins(0, 10, 0, 10);
            layout.addView(item, params);
        }

        return layout;
    }
}