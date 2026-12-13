
package com.tiktokgrowth.manager;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.*;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

public class MainActivity extends Activity {

    LinearLayout layout;
    ArrayList<String> accounts = new ArrayList<>();
    SharedPreferences preferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        preferences = getSharedPreferences(
                "TikTokManager", MODE_PRIVATE);

        Set<String> savedAccounts =
                preferences.getStringSet(
                        "accounts", new HashSet<>());

        accounts = new ArrayList<>(savedAccounts);

        showDashboard();
    }

    void setup(String title) {
        ScrollView scroll = new ScrollView(this);

        layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(30, 40, 30, 30);
        layout.setBackgroundColor(Color.WHITE);

        scroll.addView(layout);
        setContentView(scroll);

        addText(title, 26);
    }

    void addText(String value, int size) {
        TextView t = new TextView(this);
        t.setText(value);
        t.setTextSize(size);
        t.setTextColor(Color.BLACK);
        t.setPadding(5, 20, 5, 20);
        layout.addView(t);
    }

    void addButton(String value, Runnable action) {
        Button b = new Button(this);
        b.setText(value);
        layout.addView(b);
        b.setOnClickListener(v -> action.run());
    }

    void saveAccounts() {
        preferences.edit()
                .putStringSet(
                        "accounts",
                        new HashSet<>(accounts))
                .apply();
    }

    void showDashboard() {
        setup("TikTok Growth Manager");

        addButton("Account Management",
                () -> showAccounts());

        addButton("Video Analytics",
                () -> showAnalytics("Video Analytics"));

        addButton("Followers Statistics",
                () -> showAnalytics("Followers Statistics"));

        addButton("Likes Statistics",
                () -> showAnalytics("Likes Statistics"));

        addButton("Content Planner",
                () -> showPlanner());
    }

    void showAccounts() {
        setup("Account Management");

        EditText username = new EditText(this);
        username.setHint("Enter TikTok username");
        layout.addView(username);

        addButton("Add Account", () -> {

            String name = username.getText()
                    .toString().trim();

            if (name.startsWith("@")) {
                name = name.substring(1);
            }

            if (name.isEmpty()) {
                Toast.makeText(this,
                        "Enter a username",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            if (accounts.contains(name)) {
                Toast.makeText(this,
                        "Account already exists",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            accounts.add(name);
            saveAccounts();
            showAccounts();

            Toast.makeText(this,
                    "Account added successfully",
                    Toast.LENGTH_SHORT).show();
        });

        addText("My Account List (" +
                accounts.size() + ")", 22);

        if (accounts.isEmpty()) {

            addText("No accounts added yet", 16);

        } else {

            for (String account :
                    new ArrayList<>(accounts)) {

                LinearLayout row =
                        new LinearLayout(this);

                row.setOrientation(
                        LinearLayout.HORIZONTAL);

                row.setGravity(Gravity.CENTER_VERTICAL);

                TextView name = new TextView(this);
                name.setText("@" + account);
                name.setTextSize(18);
                name.setTextColor(Color.BLACK);

                row.addView(name,
                        new LinearLayout.LayoutParams(
                                0,
                                LinearLayout.LayoutParams.WRAP_CONTENT,
                                1));

                Button delete = new Button(this);
                delete.setText("Delete");
                delete.setTextColor(Color.RED);

                delete.setOnClickListener(v -> {

                    new AlertDialog.Builder(this)
                            .setTitle("Delete Account")
                            .setMessage(
                                    "Delete @" + account + "?")
                            .setPositiveButton("Yes",
                                    (dialog, which) -> {

                                accounts.remove(account);
                                saveAccounts();
                                showAccounts();

                                Toast.makeText(this,
                                        "Account deleted",
                                        Toast.LENGTH_SHORT).show();
                            })
                            .setNegativeButton(
                                    "Cancel", null)
                            .show();
                });

                row.addView(delete);
                layout.addView(row);
            }

            addButton("DELETE ALL ACCOUNTS", () -> {

                new AlertDialog.Builder(this)
                        .setTitle("Delete All Accounts")
                        .setMessage(
                                "Are you sure you want to delete ALL "
                                + accounts.size()
                                + " saved accounts?")
                        .setPositiveButton("Delete All",
                                (dialog, which) -> {

                            accounts.clear();
                            saveAccounts();
                            showAccounts();

                            Toast.makeText(this,
                                    "All accounts deleted",
                                    Toast.LENGTH_SHORT).show();
                        })
                        .setNegativeButton(
                                "Cancel", null)
                        .show();
            });
        }

        addButton("Back to Dashboard",
                () -> showDashboard());
    }

    void showAnalytics(String title) {
        setup(title);

        addText("Video Analytics Dashboard", 22);

        if (accounts.isEmpty()) {
            addText("No accounts added yet.", 18);
        } else {
            addText("Your Saved TikTok Accounts:", 20);

            for (String account : accounts) {
                addText("@" + account, 18);
            }

            addText(
                    "TikTok authorization is not active yet.",
                    16);
        }

        addButton("Refresh Statistics", () -> {
            Toast.makeText(this,
                    "Real statistics require TikTok authorization.",
                    Toast.LENGTH_LONG).show();
        });

        addButton("Back to Dashboard",
                () -> showDashboard());
    }

    void showPlanner() {
        setup("Content Planner");

        EditText idea = new EditText(this);
        idea.setHint("Enter video idea");
        layout.addView(idea);

        addButton("Save Idea", () -> {

            String text = idea.getText()
                    .toString().trim();

            if (!text.isEmpty()) {
                addText(text, 18);
                idea.setText("");
            }
        });

        addButton("Back",
                () -> showDashboard());
    }
}
