package com.dnh.companion;

import android.app.Activity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(30, 50, 30, 30);

        TextView title = new TextView(this);
        title.setText("DNH COMPANION");
        title.setTextSize(24);

        TextView info = new TextView(this);
        info.setText("Device Companion is ready.");

        Button status = new Button(this);
        status.setText("CHECK STATUS");

        status.setOnClickListener(v ->
            info.setText("App is running successfully.")
        );

        layout.addView(title);
        layout.addView(info);
        layout.addView(status);

        setContentView(layout);
    }
}
