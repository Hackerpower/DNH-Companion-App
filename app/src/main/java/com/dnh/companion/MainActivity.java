package com.dnh.companion;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.TextView;

public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        TextView screen = new TextView(this);
        screen.setText("DNH COMPANION\n\nApp is running successfully!");
        screen.setTextSize(22);
        screen.setTextColor(Color.BLACK);
        screen.setGravity(Gravity.CENTER);

        setContentView(screen);
    }
}
