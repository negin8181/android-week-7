
package com.example.week7;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class RecyclerViewActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_recycler_view);

        setTitle("RecyclerView 예제");

        ArrayList<CustomItem> items = new ArrayList<>();

        items.add(new CustomItem(R.drawable.apple, "Apple"));
        items.add(new CustomItem(R.drawable.pear, "Pear"));
        items.add(new CustomItem(R.drawable.banana, "Banana"));
        items.add(new CustomItem(R.drawable.strawberry, "Strawberry"));
        items.add(new CustomItem(R.drawable.pineapple, "PineApple"));
        items.add(new CustomItem(R.drawable.mango, "Mango"));
        items.add(new CustomItem(R.drawable.cherry, "Cherry"));
        items.add(new CustomItem(R.drawable.persimmon, "Persimmon"));
        items.add(new CustomItem(R.drawable.melon, "Melon"));

        RecyclerView recyclerView =
                findViewById(R.id.recyclerView);

        recyclerView.setLayoutManager(
                new LinearLayoutManager(this)
        );

        RecyclerAdapter adapter =
                new RecyclerAdapter(this, items);

        recyclerView.setAdapter(adapter);

        EditText editText = findViewById(R.id.editText);
        Button btnAdd = findViewById(R.id.btnAdd);


        btnAdd.setOnClickListener(v -> {

            String fruit = editText.getText().toString().trim();

            Toast.makeText(
                    RecyclerViewActivity.this,
                    "Fruit: [" + fruit + "]",
                    Toast.LENGTH_LONG
            ).show();

            if (fruit.isEmpty()) {
                Toast.makeText(
                        RecyclerViewActivity.this,
                        "입력해주세요",
                        Toast.LENGTH_SHORT
                ).show();
            } else {
                items.add(new CustomItem(R.drawable.apple, fruit));
                adapter.notifyItemInserted(items.size() - 1);
                recyclerView.scrollToPosition(items.size() - 1);
                editText.setText("");
            }
        });

        // Back button
        Button btnBack = findViewById(R.id.btnBack);

        btnBack.setOnClickListener(v -> {
            finish();
        });
    }
}
