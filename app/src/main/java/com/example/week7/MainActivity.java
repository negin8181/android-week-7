
package com.example.week7;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        ArrayList<String> items = new ArrayList<>();

        items.add("CustomListView");
        items.add("RecyclerView");
        items.add("ExpandableListView");
        items.add("Spinner");
        items.add("CustomSpinner");
        items.add("GridView");
        items.add("CustomGrid");
        items.add("Gallery");
        items.add("ListActivity");

        ListView listView = findViewById(R.id.listView);

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                items
        );

        listView.setAdapter(adapter);

        listView.setOnItemClickListener(
                (parent, view, position, id) -> {

                    Intent intent = null;

                    if (position == 0) {
                        intent = new Intent(
                                MainActivity.this,
                                CustomListViewActivity.class
                        );
                    }

                    else if (position == 1) {
                        intent = new Intent(
                                MainActivity.this,
                                RecyclerViewActivity.class
                        );
                    }

                    if (intent != null) {
                        startActivity(intent);
                    }
                }
        );
    }
}
