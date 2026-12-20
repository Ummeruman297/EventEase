
package com.example.eventease;

import android.os.Bundle;
import android.view.*;
import android.widget.*;
import android.text.TextUtils;
import android.util.Patterns;
import androidx.annotation.*;
import androidx.fragment.app.Fragment;
import android.content.Intent;

public class RegisterFragment extends Fragment {

    EditText name, roll, email, phone;
    Spinner department, event;
    RadioGroup gender, participation;
    CheckBox lunch, agree;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        ScrollView scroll = new ScrollView(requireContext());
        LinearLayout layout = new LinearLayout(requireContext());
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(24, 20, 24, 20);
        scroll.addView(layout);

        TextView heading = new TextView(requireContext());
        heading.setText("Event Registration");
        heading.setTextSize(26);
        layout.addView(heading);

        name = addInput(layout, "Full Name");
        roll = addInput(layout, "Roll Number");
        email = addInput(layout, "Email");
        phone = addInput(layout, "Phone Number");

        addLabel(layout, "Gender");
        gender = new RadioGroup(requireContext());
        addRadio(gender, "Male");
        addRadio(gender, "Female");
        layout.addView(gender);

        addLabel(layout, "Department");
        department = addSpinner(layout,
                new String[]{"Select Department", "Computer Science",
                        "Software Engineering", "Information Technology"});

        addLabel(layout, "Select Event");
        event = addSpinner(layout,
                new String[]{"Select Event", "Tech Fest 2026",
                        "Coding Competition", "Sports Gala", "Annual Function"});

        addLabel(layout, "Participation Type");
        participation = new RadioGroup(requireContext());
        addRadio(participation, "Participant");
        addRadio(participation, "Volunteer");
        layout.addView(participation);

        lunch = new CheckBox(requireContext());
        lunch.setText("Lunch Required");
        layout.addView(lunch);

        agree = new CheckBox(requireContext());
        agree.setText("I agree to the event rules");
        layout.addView(agree);

        Button submit = new Button(requireContext());
        submit.setText("Submit Registration");
        layout.addView(submit);

        Button reset = new Button(requireContext());
        reset.setText("Reset Form");
        layout.addView(reset);

        submit.setOnClickListener(v -> validateForm());
        reset.setOnClickListener(v -> resetForm());

        // Restore form values after screen rotation
        if (savedInstanceState != null) {
            restoreForm(savedInstanceState);
        }

        return scroll;
    }

    private EditText addInput(LinearLayout layout, String hint) {
        EditText input = new EditText(requireContext());
        input.setHint(hint);
        layout.addView(input);
        return input;
    }

    private void addLabel(LinearLayout layout, String text) {
        TextView label = new TextView(requireContext());
        label.setText(text);
        label.setTextSize(18);
        layout.addView(label);
    }

    private Spinner addSpinner(LinearLayout layout, String[] values) {
        Spinner spinner = new Spinner(requireContext());

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                requireContext(),
                android.R.layout.simple_spinner_item, values);

        adapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item);

        spinner.setAdapter(adapter);
        layout.addView(spinner);
        return spinner;
    }

    private void addRadio(RadioGroup group, String text) {
        RadioButton radio = new RadioButton(requireContext());
        radio.setId(View.generateViewId());
        radio.setText(text);
        group.addView(radio);
    }

    // Save all form values
    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);

        if (name != null) {
            outState.putString("name", name.getText().toString());
            outState.putString("roll", roll.getText().toString());
            outState.putString("email", email.getText().toString());
            outState.putString("phone", phone.getText().toString());

            outState.putInt("gender", gender.getCheckedRadioButtonId());
            outState.putInt("participation",
                    participation.getCheckedRadioButtonId());

            outState.putInt("department",
                    department.getSelectedItemPosition());

            outState.putInt("event",
                    event.getSelectedItemPosition());

            outState.putBoolean("lunch", lunch.isChecked());
            outState.putBoolean("agree", agree.isChecked());
        }
    }

    // Restore saved values
    private void restoreForm(Bundle state) {

        name.setText(state.getString("name", ""));
        roll.setText(state.getString("roll", ""));
        email.setText(state.getString("email", ""));
        phone.setText(state.getString("phone", ""));

        gender.check(state.getInt("gender", -1));
        participation.check(state.getInt("participation", -1));

        department.setSelection(state.getInt("department", 0));
        event.setSelection(state.getInt("event", 0));

        lunch.setChecked(state.getBoolean("lunch", false));
        agree.setChecked(state.getBoolean("agree", false));
    }

    private void validateForm() {

        if (name.getText().toString().trim().length() < 3) {
            name.setError("Enter valid name");
            return;
        }

        if (TextUtils.isEmpty(roll.getText().toString().trim())) {
            roll.setError("Enter roll number");
            return;
        }

        if (!Patterns.EMAIL_ADDRESS.matcher(
                email.getText().toString().trim()).matches()) {
            email.setError("Enter valid email");
            return;
        }

        String number = phone.getText().toString().trim();

        if (!number.matches("03[0-9]{9}")) {
            phone.setError("Enter valid 11 digit phone number");
            return;
        }

        if (gender.getCheckedRadioButtonId() == -1) {
            Toast.makeText(requireContext(),
                    "Select gender", Toast.LENGTH_SHORT).show();
            return;
        }

        if (department.getSelectedItemPosition() == 0 ||
                event.getSelectedItemPosition() == 0) {
            Toast.makeText(requireContext(),
                    "Select department and event",
                    Toast.LENGTH_SHORT).show();
            return;
        }

        if (participation.getCheckedRadioButtonId() == -1) {
            Toast.makeText(requireContext(),
                    "Select participation type",
                    Toast.LENGTH_SHORT).show();
            return;
        }

        if (!agree.isChecked()) {
            Toast.makeText(requireContext(),
                    "Please agree to event rules",
                    Toast.LENGTH_SHORT).show();
            return;
        }

        Intent intent = new Intent(
                requireContext(), ConfirmationActivity.class);

        intent.putExtra("name", name.getText().toString());
        intent.putExtra("roll", roll.getText().toString());
        intent.putExtra("email", email.getText().toString());
        intent.putExtra("event", event.getSelectedItem().toString());

        startActivity(intent);

        NotificationHelper.createChannel(requireContext());

        NotificationHelper.showNotification(
                requireContext(),
                event.getSelectedItem().toString()
        );
    }

    private void resetForm() {
        name.setText("");
        roll.setText("");
        email.setText("");
        phone.setText("");

        gender.clearCheck();
        participation.clearCheck();

        department.setSelection(0);
        event.setSelection(0);

        lunch.setChecked(false);
        agree.setChecked(false);
    }

    public void clearFormFromMenu() {

        new android.app.AlertDialog.Builder(requireContext())
                .setTitle("Clear Form")
                .setMessage("Are you sure you want to clear all fields?")
                .setPositiveButton("Yes", (dialog, which) -> {
                    resetForm();

                    Toast.makeText(requireContext(),
                            "Form cleared successfully",
                            Toast.LENGTH_SHORT).show();
                })
                .setNegativeButton("No", null)
                .show();
    }
}
