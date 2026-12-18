
package com.example.booknest;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.fragment.app.Fragment;

public class BooksFragment extends Fragment {

    String[] titles = {
            "Java Programming",
            "Python Basics",
            "Computer Networks",
            "Database Systems",
            "English Grammar",
            "Islamic Studies",
            "General Knowledge",
            "Operating Systems"
    };

    String[] authors = {
            "Herbert Schildt",
            "Eric Matthes",
            "Andrew Tanenbaum",
            "Abraham Silberschatz",
            "Wren and Martin",
            "Various Authors",
            "Various Authors",
            "William Stallings"
    };

    String[] statuses = {
            "Available", "Available", "Issued", "Available",
            "Available", "Issued", "Available", "Available"
    };

    @Override
    public View onCreateView(LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {

        View view = inflater.inflate(
                R.layout.fragment_books, container, false);

        LinearLayout booksContainer =
                view.findViewById(R.id.booksContainer);

        for (int i = 0; i < titles.length; i++) {

            final int position = i;

            TextView book = new TextView(getContext());

            book.setText("📖 " + titles[i] +
                    "\nAuthor: " + authors[i] +
                    "\nStatus: " + statuses[i]);

            book.setTextSize(17);
            book.setPadding(15, 20, 15, 20);

            booksContainer.addView(book);

            book.setOnClickListener(v -> {

                Intent intent = new Intent(
                        getActivity(),
                        BookDetailActivity.class);

                intent.putExtra("title", titles[position]);
                intent.putExtra("author", authors[position]);
                intent.putExtra("status", statuses[position]);

                startActivity(intent);
            });
        }

        return view;
    }
}
