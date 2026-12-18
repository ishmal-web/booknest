
package com.example.booknest;

import android.app.AlertDialog;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;

public class BookDetailActivity extends AppCompatActivity {

    String title, author, status;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_book_detail);

        title = getIntent().getStringExtra("title");
        author = getIntent().getStringExtra("author");
        status = getIntent().getStringExtra("status");

        if (title == null) title = "Unknown Book";
        if (author == null) author = "Unknown Author";
        if (status == null) status = "Available";

        TextView txtTitle = findViewById(R.id.txtTitle);
        TextView txtAuthor = findViewById(R.id.txtAuthor);
        TextView txtEdition = findViewById(R.id.txtEdition);
        TextView txtStatus = findViewById(R.id.txtStatus);
        TextView txtDescription = findViewById(R.id.txtDescription);

        txtTitle.setText(title);
        txtAuthor.setText("Author: " + author);
        txtEdition.setText("Edition: 2024");
        txtStatus.setText("Status: " + status);
        txtDescription.setText("This book is available in the college library for students.");

        Button reserve = findViewById(R.id.btnReserve);
        Button search = findViewById(R.id.btnSearch);
        Button share = findViewById(R.id.btnShare);

        reserve.setOnClickListener(v -> {

            if (status.equalsIgnoreCase("Issued")) {
                Toast.makeText(this,
                        "This book cannot be reserved",
                        Toast.LENGTH_SHORT).show();
            } else {
                new AlertDialog.Builder(this)
                        .setTitle("Reserve Book")
                        .setMessage("Do you want to reserve " + title + "?")
                        .setPositiveButton("Yes", (dialog, which) -> {
                            createNotification();
                        })
                        .setNegativeButton("No", null)
                        .show();
            }
        });

        search.setOnClickListener(v -> {
            String url = "https://books.google.com/books?q="
                    + Uri.encode(title);

            Intent intent = new Intent(Intent.ACTION_VIEW,
                    Uri.parse(url));

            startActivity(intent);
        });

        share.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_SEND);
            intent.setType("text/plain");
            intent.putExtra(Intent.EXTRA_TEXT,
                    title + " by " + author
                            + " - available at the college library");

            startActivity(Intent.createChooser(intent, "Share Book"));
        });
    }

    private void createNotification() {

        String channelId = "booknest_channel";

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            NotificationChannel channel =
                    new NotificationChannel(
                            channelId,
                            "Book Reservation",
                            NotificationManager.IMPORTANCE_DEFAULT);

            NotificationManager manager =
                    getSystemService(NotificationManager.class);

            manager.createNotificationChannel(channel);
        }

        android.app.Notification notification =
                new NotificationCompat.Builder(this, channelId)
                        .setSmallIcon(android.R.drawable.ic_menu_info_details)
                        .setContentTitle("BookNest Reservation")
                        .setContentText(title +
                                " reserved. Collect it within 2 days.")
                        .setPriority(NotificationCompat.PRIORITY_DEFAULT)
                        .setAutoCancel(true)
                        .build();

        if (Build.VERSION.SDK_INT < 33 ||
                checkSelfPermission(android.Manifest.permission.POST_NOTIFICATIONS)
                        == android.content.pm.PackageManager.PERMISSION_GRANTED) {

            NotificationManagerCompat.from(this)
                    .notify(1, notification);

        } else {
            requestPermissions(
                    new String[]{android.Manifest.permission.POST_NOTIFICATIONS},
                    100);
        }
    }
}

