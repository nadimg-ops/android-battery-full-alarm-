package com.example.developertoolkit.battery;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;

/**
 * Observes battery updates. Call start() when observation begins and stop()
 * when the owning component is no longer active.
 */
public final class BatteryMonitor {
    public interface Listener {
        void onBatteryChanged(BatterySnapshot snapshot);
    }

    private final Context appContext;
    private final Listener listener;
    private boolean started;

    private final BroadcastReceiver receiver = new BroadcastReceiver() {
        @Override public void onReceive(Context context, Intent intent) {
            if (Intent.ACTION_BATTERY_CHANGED.equals(intent.getAction())) {
                listener.onBatteryChanged(BatteryInfo.fromIntent(intent));
            }
        }
    };

    public BatteryMonitor(Context context, Listener listener) {
        if (context == null) throw new IllegalArgumentException("context must not be null");
        if (listener == null) throw new IllegalArgumentException("listener must not be null");
        this.appContext = context.getApplicationContext();
        this.listener = listener;
    }

    /** Registers the receiver once. Android sends the current sticky battery state immediately. */
    public synchronized void start() {
        if (started) return;
        IntentFilter filter = new IntentFilter(Intent.ACTION_BATTERY_CHANGED);
        if (Build.VERSION.SDK_INT >= 33) {
            appContext.registerReceiver(receiver, filter, Context.RECEIVER_NOT_EXPORTED);
        } else {
            appContext.registerReceiver(receiver, filter);
        }
        started = true;
    }

    /** Unregisters the receiver. Safe to call more than once. */
    public synchronized void stop() {
        if (!started) return;
        appContext.unregisterReceiver(receiver);
        started = false;
    }

    public synchronized boolean isStarted() { return started; }
}
