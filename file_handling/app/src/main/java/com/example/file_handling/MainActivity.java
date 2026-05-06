package com.example.file_handling;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.*;

import java.io.FileInputStream;
import java.io.FileOutputStream;

public class MainActivity extends AppCompatActivity {

    Button b1, b2;
    EditText ed1;
    TextView tv;

    String file = "mydata.txt";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        b1 = findViewById(R.id.button);
        b2 = findViewById(R.id.button2);
        ed1 = findViewById(R.id.editText);
        tv = findViewById(R.id.textview2);

        // SAVE BUTTON
        b1.setOnClickListener(v -> {
            String data = ed1.getText().toString();

            try {
                FileOutputStream fOut = openFileOutput(file, MODE_APPEND);
                fOut.write(data.getBytes());
                fOut.close();

                Toast.makeText(MainActivity.this, "File Saved", Toast.LENGTH_SHORT).show();

            } catch (Exception e) {
                e.printStackTrace();
            }
        });

        // LOAD BUTTON
        b2.setOnClickListener(v -> {
            try {
                FileInputStream fin = openFileInput(file);

                int c;
                String temp = "";

                while ((c = fin.read()) != -1) {
                    temp = temp + Character.toString((char) c);
                }

                tv.setText(temp);

                Toast.makeText(MainActivity.this, "File Loaded", Toast.LENGTH_SHORT).show();

            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }
}