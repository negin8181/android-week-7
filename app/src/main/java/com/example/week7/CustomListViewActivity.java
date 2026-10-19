
package com.example.week7;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class CustomListViewActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_custom_list_view);

        ArrayList<CustomItem> items = new ArrayList<>();

        items.add(new CustomItem(R.drawable.apple, "Apple"));
        items.add(new CustomItem(R.drawable.banana, "Banana"));
        items.add(new CustomItem(R.drawable.cherry, "Cherry"));
        items.add(new CustomItem(R.drawable.mango, "Mango"));
        items.add(new CustomItem(R.drawable.melon, "Melon"));
        items.add(new CustomItem(R.drawable.pear, "Pear"));
        items.add(new CustomItem(R.drawable.persimmon, "Persimmon"));
        items.add(new CustomItem(R.drawable.pineapple, "PineApple"));
        items.add(new CustomItem(R.drawable.strawberry, "Strawberry"));

        ListView listView = findViewById(R.id.listView);

        CustomAdapter adapter = new CustomAdapter(this, items);
        listView.setAdapter(adapter);

        EditText editText = findViewById(R.id.editText);
        Button btnAdd = findViewById(R.id.btnAdd);

        btnAdd.setOnClickListener(v -> {
            String fruit = editText.getText().toString().trim();

            if (fruit.isEmpty()) {
                Toast.makeText(this, "입력해주세요",
                        Toast.LENGTH_SHORT).show();
            } else {
                items.add(new CustomItem(
                        R.drawable.apple, fruit
                ));
                adapter.notifyDataSetChanged();
                editText.setText("");
            }
        });
    }
}
