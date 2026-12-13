
package com.tiktokgrowth.manager;

import android.content.SharedPreferences;
import java.util.HashSet;
import java.util.Set;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.view.View;
import android.widget.*;
import java.util.ArrayList;

public class MainActivity extends Activity {

    LinearLayout layout;
    ArrayList<String> accounts = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        showDashboard();
    }

    void setup(String title) {
        ScrollView scroll = new ScrollView(this);
        layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(30,40,30,30);
        layout.setBackgroundColor(Color.WHITE);
        scroll.addView(layout);
        setContentView(scroll);
        addText(title,26);
    }

    void addText(String value, int size) {
        TextView t = new TextView(this);
        t.setText(value);
        t.setTextSize(size);
        t.setTextColor(Color.BLACK);
        t.setPadding(5,20,5,20);
        layout.addView(t);
    }

  void addButton(String value, Runnable action) {
    Button b = new Button(this);
    b.setText(value);
    layout.addView(b);

    b.setOnClickListener(v -> {
        Toast.makeText(this, "Button clicked",
                Toast.LENGTH_SHORT).show();
        action.run();
    });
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
        String name = username.getText().toString().trim();

        if (!name.isEmpty()) {
            accounts.add(name);
            showAccounts();
        } else {
            Toast.makeText(this,
                "Enter a username",
                Toast.LENGTH_SHORT).show();
        }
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
        addText("Connect your authorized TikTok account to display real statistics.",18);
        addButton("Back", () -> showDashboard());
    }

    void showPlanner() {
        setup("Content Planner");

        EditText idea = new EditText(this);
        idea.setHint("Enter video idea");
        layout.addView(idea);

        addButton("Save Idea", () -> {
            if (!idea.getText().toString().trim().isEmpty()) {
                addText(idea.getText().toString(),18);
                idea.setText("");
            }
        });

        addButton("Back", () -> showDashboard());
    }

    @Override
    public void onBackPressed() {
        showDashboard();
    }
}
