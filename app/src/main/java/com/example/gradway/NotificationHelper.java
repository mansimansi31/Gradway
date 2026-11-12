package com.example.gradway;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.os.Build;

import androidx.core.app.NotificationCompat;

/*
 * Helper class for creating GradWay reminder notifications.
 * It keeps notification setup in one place so different screens can reuse it.
 */
public class NotificationHelper {

    private static final String CHANNEL_ID = "gradway_reminders";
    private static final String CHANNEL_NAME = "GradWay Reminders";

    /*
     * Creates the notification channel required for Android 8.0 and above.
     */
    private static void createNotificationChannel(Context context) {
        NotificationManager nm =
                (NotificationManager) context.getSystemService(Context.NOTIFICATION_SERVICE);

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            NotificationChannel channel = new NotificationChannel(
                    CHANNEL_ID,
                    CHANNEL_NAME,
                    NotificationManager.IMPORTANCE_HIGH
            );

            nm.createNotificationChannel(channel);
        }
    }

    /*
     * Shows a custom notification using the title and message passed from the app.
     * This allows reminders to use real job titles and deadlines.
     */
    public static void showCustomNotification(Context context, String title, String message) {
        createNotificationChannel(context);

        NotificationManager nm =
                (NotificationManager) context.getSystemService(Context.NOTIFICATION_SERVICE);

        NotificationCompat.Builder builder =
                new NotificationCompat.Builder(context, CHANNEL_ID)
                        .setSmallIcon(android.R.drawable.ic_dialog_info)
                        .setContentTitle(title)
                        .setContentText(message)
                        .setPriority(NotificationCompat.PRIORITY_HIGH)
                        .setAutoCancel(true);

        nm.notify((int) System.currentTimeMillis(), builder.build());
    }

    /*
     * Basic test notification used during development and demonstration.
     */
    public static void showTestNotification(Context context) {
        showCustomNotification(
                context,
                "GradWay Reminder",
                "You have an upcoming application deadline."
        );
    }
}