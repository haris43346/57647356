package com.mirea.dudaevharisislamovich.toastapp;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText editTextText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextText = findViewById(R.id.editTextText);
    }

    public void onClickShowToast(View view) {
        String text = editTextText.getText().toString();
        int count = text.length();

        Toast toast = Toast.makeText(
                getApplicationContext(),
                "СТУДЕНТ № 10 ГРУППА БСБО-53-24 Количество символов - " + count,
                Toast.LENGTH_SHORT
        );
        toast.show();
    }
}