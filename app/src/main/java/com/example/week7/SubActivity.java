
package com.example.week7;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class SubActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sub);

        Intent intent = getIntent();

        setTitle(intent.getStringExtra("title"));

        int position = intent.getIntExtra("position", 0);
        String select = intent.getStringExtra("select");

        TextView textView = findViewById(R.id.textview);

        textView.setText(position + " 번째 "
                + select + "을(를) 좋아합니다");

        Button button = findViewById(R.id.button);

        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }
}
