package com.mirea.dudaevharisislamovich.multiactivity;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class SecondActivity extends AppCompatActivity {

    private TextView textViewSecond;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);

        textViewSecond = findViewById(R.id.textViewSecond);

        String text = (String) getIntent().getSerializableExtra("key");
        textViewSecond.setText(text);
    }
}