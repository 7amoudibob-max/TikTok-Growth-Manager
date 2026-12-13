
package com.tiktokgrowth.manager;

import android.app.Activity;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.graphics.Color;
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

        preferences = getSharedPreferences("TikTokManager", MODE_PRIVATE);

        Set<String> savedAccounts =
                preferences.getStringSet("accounts", new HashSet<>());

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

    void showDashboard() {
        setup("TikTok Growth Manager");

        addButton("Account Management", () -> showAccounts());
        addButton("Video Analytics",
                () -> showAnalytics("Video Analytics"));
        addButton("Followers Statistics",
                () -> showAnalytics("Followers Statistics"));
        addButton("Likes Statistics",
                () -> showAnalytics("Likes Statistics"));
        addButton("Content Planner", () -> showPlanner());
    }

    void showAccounts() {
        setup("Account Management");

        EditText username = new EditText(this);
        username.setHint("Enter TikTok username");
        layout.addView(username);

        addButton("Add Account", () -> {
            String name = username.getText().toString().trim();

            if (name.isEmpty()) {
                Toast.makeText(this, "Enter a username",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            if (accounts.contains(name)) {
                Toast.makeText(this, "Account already exists",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            accounts.add(name);

            preferences.edit()
                    .putStringSet("accounts", new HashSet<>(accounts))
                    .apply();

            showAccounts();
        });

        addText("My Account List", 22);

        if (accounts.isEmpty()) {
            addText("No accounts added yet", 16);
        } else {
            for (String account : accounts) {
                addText("@" + account, 18);
            }
        }

        addButton("Back to Dashboard", () -> showDashboard());
    }

    void showAnalytics(String title) {
        setup(title);

        addText(
                "Connect your authorized TikTok account to display real statistics.",
                18);

        addButton("Back", () -> showDashboard());
    }

    void showPlanner() {
        setup("Content Planner");

        EditText idea = new EditText(this);
        idea.setHint("Enter video idea");
        layout.addView(idea);

        addButton("Save Idea", () -> {
            String text = idea.getText().toString().trim();

            if (!text.isEmpty()) {
                addText(text, 18);
                idea.setText("");
            }
        });

        addButton("Back", () -> showDashboard());
    }
}
