package com.example.input_controls;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.*;

public class MainActivity extends AppCompatActivity {

    EditText etName, etEmail, etPassword;
    RadioGroup radioGroup;
    Spinner spCourse;
    CheckBox cbReading, cbSports;
    DatePicker datePicker;
    Button btnSubmit;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etName = findViewById(R.id.etName);
        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        radioGroup = findViewById(R.id.radioGroup);
        spCourse = findViewById(R.id.spCourse);
        cbReading = findViewById(R.id.cbReading);
        cbSports = findViewById(R.id.cbSports);
        datePicker = findViewById(R.id.datePicker);
        btnSubmit = findViewById(R.id.btnSubmit);

        // Spinner Adapter
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(
                this,
                R.array.courses,
                android.R.layout.simple_spinner_item);

        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spCourse.setAdapter(adapter);

        btnSubmit.setOnClickListener(v -> {

            String name = etName.getText().toString();
            String email = etEmail.getText().toString();
            String password = etPassword.getText().toString();

            int selectedId = radioGroup.getCheckedRadioButtonId();
            RadioButton selectedRadio = findViewById(selectedId);
            String gender = selectedRadio != null ? selectedRadio.getText().toString() : "Not Selected";

            String course = spCourse.getSelectedItem().toString();

            String hobbies = "";
            if (cbReading.isChecked()) hobbies += "Reading ";
            if (cbSports.isChecked()) hobbies += "Sports ";

            int day = datePicker.getDayOfMonth();
            int month = datePicker.getMonth() + 1;
            int year = datePicker.getYear();

            String message = "Name: " + name +
                    "\nEmail: " + email +
                    "\nGender: " + gender +
                    "\nCourse: " + course +
                    "\nHobbies: " + hobbies +
                    "\nDOB: " + day + "/" + month + "/" + year;

            Toast.makeText(this, message, Toast.LENGTH_LONG).show();
        });
    }
}