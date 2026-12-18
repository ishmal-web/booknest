
package com.example.booknest;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;

import androidx.fragment.app.Fragment;

public class CategoriesFragment extends Fragment {

    @Override
    public View onCreateView(LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {

        View view = inflater.inflate(
                R.layout.fragment_categories, container, false);

        int[] ids = {
                R.id.catComputer,
                R.id.catLiterature,
                R.id.catIslamic,
                R.id.catGeneral
        };

        String[] names = {
                "Computer Science",
                "Literature",
                "Islamic Studies",
                "General Knowledge"
        };

        for (int i = 0; i < ids.length; i++) {
            final String category = names[i];

            Button button = view.findViewById(ids[i]);

            button.setOnClickListener(v -> {
                Intent intent = new Intent(
                        getActivity(),
                        CategoryBooksActivity.class);

                intent.putExtra("category", category);
                startActivity(intent);
            });
        }

        return view;
    }
}

