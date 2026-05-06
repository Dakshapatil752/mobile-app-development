package com.example.registration_details;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.*;
import java.io.FileOutputStream;

public class MainActivity extends AppCompatActivity {

    EditText name, email, phone;
    Button save, view;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        name = findViewById(R.id.name);
        email = findViewById(R.id.email);
        phone = findViewById(R.id.phone);
        save = findViewById(R.id.saveBtn);
        view = findViewById(R.id.viewBtn);

        save.setOnClickListener(v -> saveData());

        view.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, DisplayActivity.class);
            startActivity(intent);
        });
    }

    private void saveData() {
        try {
            String data = name.getText().toString() + "," +
                    email.getText().toString() + "," +
                    phone.getText().toString() + "\n";

            FileOutputStream fos = openFileOutput("user.txt", MODE_APPEND);
            fos.write(data.getBytes());
            fos.close();

            Toast.makeText(this, "Data Saved", Toast.LENGTH_SHORT).show();

            name.setText("");
            email.setText("");
            phone.setText("");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}