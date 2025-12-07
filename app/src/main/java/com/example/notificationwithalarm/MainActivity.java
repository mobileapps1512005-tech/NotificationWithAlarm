package com.example.notificationwithalarm;

import android.Manifest;
import android.app.Activity;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
public static final int Code=1010;
NotificationChannel channel;
NotificationCompat.Builder builder;
public static final String Channel="AarogyamHealthCare";


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

             if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                 channel = new NotificationChannel(Channel, Channel, NotificationManager.IMPORTANCE_HIGH);
                 NotificationManager notificationManager = (NotificationManager) getSystemService(NotificationManager.class);
                 notificationManager.createNotificationChannel(channel);
             }
        builder = new NotificationCompat.Builder(this,Channel);
        builder.setContentTitle("Medicine Reminder From Aarogyam");
        builder.setContentText("Time to take your medicine");
        builder.setSubText("Reminder from Aarogyam");
        builder.setSmallIcon(R.drawable.ic_launcher_background);
        builder.setAutoCancel(true);
        builder.build();

        NotificationManagerCompat manager = NotificationManagerCompat.from(this);
        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.POST_NOTIFICATIONS)==PackageManager.PERMISSION_GRANTED) {
            Toast.makeText(this, "Granted....", Toast.LENGTH_SHORT).show();
             manager.notify((int) System.currentTimeMillis(),builder.build());
        }else {
            ActivityCompat.requestPermissions((Activity) MainActivity.this,new String[]{Manifest.permission.POST_NOTIFICATIONS},Code);
        }



        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }


}