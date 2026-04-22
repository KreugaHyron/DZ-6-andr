package com.example.dz_6_andr;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.EditText;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.app.NotificationCompat;

public class MainActivity extends AppCompatActivity {

    private EditText editTextMain;
    private final String CHANNEL_ID = "my_channel";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        editTextMain = findViewById(R.id.editTextMain);

        createNotificationChannel();
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {

        if (item.getItemId() == R.id.action_edit) {
            showEditDialog();
            return true;
        }

        if (item.getItemId() == R.id.action_notify) {
            showNotification();
            return true;
        }

        return super.onOptionsItemSelected(item);
    }

    private void showEditDialog() {
        LayoutInflater inflater = LayoutInflater.from(this);
        View view = inflater.inflate(R.layout.dialog_edit_text, null);

        EditText dialogEditText = view.findViewById(R.id.dialogEditText);

        new AlertDialog.Builder(this)
                .setTitle("Редагувати текст")
                .setView(view)
                .setPositiveButton("ОК", (dialog, which) -> {
                    String text = dialogEditText.getText().toString();
                    editTextMain.setText(text);
                })
                .setNegativeButton("СКАСУВАТИ", null)
                .show();
    }

    private void showNotification() {
        String text = editTextMain.getText().toString();

        if (!text.isEmpty()) {
            NotificationCompat.Builder builder =
                    new NotificationCompat.Builder(this, CHANNEL_ID)
                            .setSmallIcon(android.R.drawable.ic_dialog_info)
                            .setContentTitle("Ваш текст")
                            .setContentText(text)
                            .setPriority(NotificationCompat.PRIORITY_DEFAULT);

            NotificationManager manager =
                    (NotificationManager) getSystemService(Context.NOTIFICATION_SERVICE);

            manager.notify(1, builder.build());
        }
    }

    private void createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            NotificationChannel channel = new NotificationChannel(
                    CHANNEL_ID,
                    "My Channel",
                    NotificationManager.IMPORTANCE_DEFAULT
            );

            NotificationManager manager = getSystemService(NotificationManager.class);
            manager.createNotificationChannel(channel);
        }
    }
}