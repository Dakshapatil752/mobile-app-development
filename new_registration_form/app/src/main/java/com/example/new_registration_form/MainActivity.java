package com.example.new_registration_form;

import androidx.appcompat.app.AppCompatActivity;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.widget.*;

import java.io.*;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

public class MainActivity extends AppCompatActivity {

    EditText name, email;
    Button birthBtn, submitBtn;
    TextView birthText, systemDate, systemTime, resultText;

    String birthDate = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        name = findViewById(R.id.name);
        email = findViewById(R.id.email);
        birthBtn = findViewById(R.id.birthBtn);
        submitBtn = findViewById(R.id.submitBtn);
        birthText = findViewById(R.id.birthText);
        systemDate = findViewById(R.id.systemDate);
        systemTime = findViewById(R.id.systemTime);
        resultText = findViewById(R.id.resultText);

        // 📅 Show System Date & Time automatically
        Date currentDate = new Date();

        SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
        SimpleDateFormat timeFormat = new SimpleDateFormat("HH:mm:ss");

        String currentDateStr = dateFormat.format(currentDate);
        String currentTimeStr = timeFormat.format(currentDate);

        systemDate.setText("Current Date: " + currentDateStr);
        systemTime.setText("Current Time: " + currentTimeStr);

        // 🎂 Birthdate Picker
        birthBtn.setOnClickListener(v -> {
            Calendar c = Calendar.getInstance();

            DatePickerDialog dp = new DatePickerDialog(this,
                    (view, y, m, d) -> {
                        birthDate = d + "/" + (m + 1) + "/" + y;
                        birthText.setText("Birthdate: " + birthDate);
                    },
                    c.get(Calendar.YEAR),
                    c.get(Calendar.MONTH),
                    c.get(Calendar.DAY_OF_MONTH));

            dp.show();
        });

        // ✅ Submit
        submitBtn.setOnClickListener(v -> {

            String userName = name.getText().toString();
            String userEmail = email.getText().toString();

            if (userName.isEmpty() || userEmail.isEmpty() || birthDate.isEmpty()) {
                Toast.makeText(this, "Fill all fields", Toast.LENGTH_SHORT).show();
                return;
            }

            try {
                String data = "Name: " + userName +
                        "\nEmail: " + userEmail +
                        "\nBirthdate: " + birthDate +
                        "\nCurrent Date: " + currentDateStr +
                        "\nCurrent Time: " + currentTimeStr + "\n\n";

                // Save
                FileOutputStream fos = openFileOutput("user_data.txt", MODE_APPEND);
                fos.write(data.getBytes());
                fos.close();

                // Read & Display
                FileInputStream fis = openFileInput("user_data.txt");
                BufferedReader br = new BufferedReader(new InputStreamReader(fis));

                String line;
                StringBuilder buffer = new StringBuilder();

                while ((line = br.readLine()) != null) {
                    buffer.append(line).append("\n");
                }

                resultText.setText(buffer.toString());

                Toast.makeText(this, "Saved Successfully", Toast.LENGTH_SHORT).show();

            } catch (Exception e) {
                Toast.makeText(this, "Error: " + e.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }
}