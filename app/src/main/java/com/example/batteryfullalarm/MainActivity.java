package com.example.batteryfullalarm;

import android.Manifest;
import android.app.Activity;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

public class MainActivity extends Activity {
    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        setContentView(R.layout.activity_main);
        TextView status = findViewById(R.id.status);
        Button start = findViewById(R.id.start);
        Button stop = findViewById(R.id.stop);
        if (Build.VERSION.SDK_INT >= 33 && checkSelfPermission(Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED) {
            requestPermissions(new String[]{Manifest.permission.POST_NOTIFICATIONS}, 10);
        }
        start.setOnClickListener(v -> {
            Intent i = new Intent(this, BatteryMonitorService.class).setAction(BatteryMonitorService.ACTION_START);
            if (Build.VERSION.SDK_INT >= 26) startForegroundService(i); else startService(i);
            status.setText("Monitoring is on · alarm at 95%");
        });
        stop.setOnClickListener(v -> {
            stopService(new Intent(this, BatteryMonitorService.class));
            status.setText("Monitoring is off");
        });
    }
}
