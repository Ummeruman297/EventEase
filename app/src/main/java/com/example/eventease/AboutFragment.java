package com.example.eventease;

import android.os.Bundle;
import android.view.*;
import android.widget.*;
import androidx.annotation.*;
import androidx.fragment.app.Fragment;

public class AboutFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        LinearLayout layout = new LinearLayout(requireContext());
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(30, 40, 30, 30);

        TextView title = new TextView(requireContext());
        title.setText("About EventEase");
        title.setTextSize(28);
        title.setGravity(Gravity.CENTER);
        layout.addView(title);

        TextView description = new TextView(requireContext());
        description.setText(
                "EventEase is a college event registration application.\n\n" +
                        "Our goal is to make event registration simple and easy.\n\n" +
                        "Students can explore upcoming events and register as participants or volunteers.\n\n" +
                        "Thank you for using EventEase!"
        );

        description.setTextSize(18);
        description.setPadding(10, 30, 10, 10);
        layout.addView(description);

        return layout;
    }
}