
package com.example.eventease;

import android.Manifest;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.view.MenuItem;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.PopupMenu;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;

import com.google.android.material.bottomnavigation.BottomNavigationView;

public class MainActivity extends AppCompatActivity {

    BottomNavigationView bottomNavigation;
    TextView menuButton;

    ActivityResultLauncher<String> notificationPermissionLauncher =
            registerForActivityResult(
                    new ActivityResultContracts.RequestPermission(),
                    isGranted -> {
                        if (isGranted) {
                            Toast.makeText(this,
                                    "Notifications enabled",
                                    Toast.LENGTH_SHORT).show();
                        }
                    });

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        bottomNavigation = findViewById(R.id.bottom_navigation);
        menuButton = findViewById(R.id.menu_button);

        // Three-dot popup menu
        menuButton.setOnClickListener(v -> {

            PopupMenu popup = new PopupMenu(MainActivity.this, menuButton);

            popup.getMenuInflater().inflate(
                    R.menu.main_menu,
                    popup.getMenu()
            );

            popup.setOnMenuItemClickListener(item -> {

                int id = item.getItemId();

                if (id == R.id.menu_help) {
                    showHelp();
                    return true;
                }

                if (id == R.id.menu_clear_form) {

                    Fragment current = getSupportFragmentManager()
                            .findFragmentById(R.id.fragment_container);

                    if (current instanceof RegisterFragment) {
                        ((RegisterFragment) current).clearFormFromMenu();
                    } else {
                        Toast.makeText(this,
                                "Open Register tab first",
                                Toast.LENGTH_SHORT).show();
                    }

                    return true;
                }

                if (id == R.id.menu_about) {
                    showAbout();
                    return true;
                }

                return false;
            });

            popup.show();
        });

        // Bottom navigation
        bottomNavigation.setOnItemSelectedListener(item -> {

            int id = item.getItemId();

            if (id == R.id.nav_events) {
                loadFragment(new EventsFragment());
                return true;
            }

            if (id == R.id.nav_register) {
                loadFragment(new RegisterFragment());
                return true;
            }

            if (id == R.id.nav_about) {
                loadFragment(new AboutFragment());
                return true;
            }

            return false;
        });

        if (savedInstanceState == null) {

            if (getIntent().getBooleanExtra("openRegister", false)) {
                bottomNavigation.setSelectedItemId(R.id.nav_register);
            } else {
                bottomNavigation.setSelectedItemId(R.id.nav_events);
            }
        }

        // Notification permission
        if (Build.VERSION.SDK_INT >= 33) {

            if (ContextCompat.checkSelfPermission(
                    this,
                    Manifest.permission.POST_NOTIFICATIONS)
                    != PackageManager.PERMISSION_GRANTED) {

                notificationPermissionLauncher.launch(
                        Manifest.permission.POST_NOTIFICATIONS);
            }
        }
    }

    private void loadFragment(Fragment fragment) {

        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.fragment_container, fragment)
                .commit();
    }

    private void showHelp() {

        new AlertDialog.Builder(this)
                .setTitle("How to Register")
                .setMessage(
                        "1. Open the Register tab.\n\n" +
                                "2. Enter your personal details.\n\n" +
                                "3. Select your department and event.\n\n" +
                                "4. Choose participation type.\n\n" +
                                "5. Accept the agreement.\n\n" +
                                "6. Press Submit to complete registration."
                )
                .setPositiveButton("OK", null)
                .show();
    }

    private void showAbout() {

        new AlertDialog.Builder(this)
                .setTitle("About EventEase")
                .setMessage(
                        "EventEase is a college event registration app.\n\n" +
                                "It helps students explore events and register easily."
                )
                .setPositiveButton("OK", null)
                .show();
    }
}
