package com.example.project2;

import android.app.AlertDialog;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    EditText editText;
    RadioButton radio1;
    RadioButton radio2;
    RadioButton radio3;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        editText = findViewById(R.id.edittext1);
        radio1 = findViewById(R.id.radio1);
        radio2 = findViewById(R.id.radio2);
        radio3 = findViewById(R.id.radio3);
    }


    public void showText(View view) {
        String nophone = editText.getText().toString();
        String pilih = "";
        if (radio1.isChecked()) {
            pilih = "Mobile";
        } else if (radio2.isChecked()) {
            pilih = "Home";
        } else if (radio3.isChecked()) {
            pilih = "Office";
        }
        Toast.makeText(this, pilih + ":" + nophone, Toast.LENGTH_SHORT).show();
    }
}