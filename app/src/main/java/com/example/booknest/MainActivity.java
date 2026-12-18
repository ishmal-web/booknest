
package com.example.booknest;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.app.AlertDialog;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

import com.google.android.material.bottomnavigation.BottomNavigationView;

public class MainActivity extends AppCompatActivity {

    BottomNavigationView bottomNavigation;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        bottomNavigation = findViewById(R.id.bottomNavigation);

        if (savedInstanceState == null) {
            bottomNavigation.setSelectedItemId(R.id.nav_books);
            loadFragment(new BooksFragment());
        } else {
            int selected = savedInstanceState.getInt(
                    "selectedTab", R.id.nav_books);
            bottomNavigation.setSelectedItemId(selected);
        }

        bottomNavigation.setOnItemSelectedListener(item -> {

            Fragment fragment = null;

            int id = item.getItemId();

            if (id == R.id.nav_books) {
                fragment = new BooksFragment();
            } else if (id == R.id.nav_categories) {
                fragment = new CategoriesFragment();
            } else if (id == R.id.nav_info) {
                fragment = new LibraryInfoFragment();
            }

            if (fragment != null) {
                loadFragment(fragment);
                return true;
            }

            return false;
        });
    }

    private void loadFragment(Fragment fragment) {
        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.fragment_container, fragment)
                .commit();
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        outState.putInt("selectedTab",
                bottomNavigation.getSelectedItemId());
        super.onSaveInstanceState(outState);
    }

    // Create the action bar menu.
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main_menu, menu);
        return true;
    }

    // Handle menu clicks.
    @Override
    public boolean onOptionsItemSelected(MenuItem item) {

        int id = item.getItemId();

        if (id == R.id.menu_rules) {
            new AlertDialog.Builder(this)
                    .setTitle("Library Rules")
                    .setMessage("1. Maximum 2 books.\n"
                            + "2. Return within 14 days.\n"
                            + "3. Fine Rs. 20 per day.")
                    .setPositiveButton("OK", null)
                    .show();
            return true;

        } else if (id == R.id.menu_about) {
            new AlertDialog.Builder(this)
                    .setTitle("About BookNest")
                    .setMessage("BookNest is a college library app.\nVersion 1.0")
                    .setPositiveButton("OK", null)
                    .show();
            return true;

        } else if (id == R.id.menu_exit) {
            new AlertDialog.Builder(this)
                    .setTitle("Exit")
                    .setMessage("Do you want to close BookNest?")
                    .setPositiveButton("Yes",
                            (dialog, which) -> finish())
                    .setNegativeButton("No", null)
                    .show();
            return true;
        }

        return super.onOptionsItemSelected(item);
    }
}
