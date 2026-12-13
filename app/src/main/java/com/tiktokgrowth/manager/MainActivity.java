
package com.tiktokgrowth.manager;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Button;
import android.widget.ScrollView;

public class MainActivity extends Activity {

    LinearLayout layout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        ScrollView scroll = new ScrollView(this);
        layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(30, 50, 30, 30);
        layout.setBackgroundColor(Color.rgb(245,245,250));

        scroll.addView(layout);
        setContentView(scroll);

        addText("TikTok Growth Manager", 28);
        addText("Your account dashboard", 18);

        addButton("Account Management");
        addButton("Video Analytics");
        addButton("Followers Statistics");
        addButton("Likes Statistics");
        addButton("Content Planner");
    }

    void addText(String value, int size) {
        TextView text = new TextView(this);
        text.setText(value);
        text.setTextSize(size);
        text.setTextColor(Color.BLACK);
        text.setPadding(0,20,0,20);
        layout.addView(text);
    }

    void addButton(String value) {
        Button button = new Button(this);
        button.setText(value);
        layout.addView(button);
    }
}
