package com.tiktokgrowth.manager;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.LinearLayout;
import android.widget.TextView;

public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setGravity(Gravity.CENTER);
        layout.setPadding(30, 30, 30, 30);
        layout.setBackgroundColor(Color.WHITE);

        TextView title = new TextView(this);
        title.setText("TikTok Growth Manager");
        title.setTextSize(26);
        title.setTextColor(Color.BLACK);

        layout.addView(title);

        TextView subtitle = new TextView(this);
        subtitle.setText("Account & Analytics Dashboard");
        subtitle.setTextSize(18);
        subtitle.setPadding(0, 30, 0, 30);

        layout.addView(subtitle);

        setContentView(layout);
    }
}
