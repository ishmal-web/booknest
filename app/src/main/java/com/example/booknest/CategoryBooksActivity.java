package com.example.booknest;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class CategoryBooksActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_category_books);

        String category = getIntent().getStringExtra("category");

        TextView title = findViewById(R.id.categoryTitle);
        TextView books = findViewById(R.id.categoryBooks);

        title.setText(category);

        String result = "";

        if (category.equals("Computer Science")) {
            result = "Java Programming\nPython Basics\nComputer Networks\nDatabase Systems\nOperating Systems";
        } else if (category.equals("Literature")) {
            result = "English Grammar";
        } else if (category.equals("Islamic Studies")) {
            result = "Islamic Studies";
        } else {
            result = "General Knowledge";
        }

        books.setText(result);
    }
}

