package com.example.student_registration_form;


import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    EditText etName, etRoll, etEmail, etMobile, etCourse;
    Button btnSubmit;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etName = findViewById(R.id.etName);
        etRoll = findViewById(R.id.etRoll);
        etEmail = findViewById(R.id.etEmail);
        etMobile = findViewById(R.id.etMobile);
        etCourse = findViewById(R.id.etCourse);
        btnSubmit = findViewById(R.id.btnSubmit);

        btnSubmit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String name = etName.getText().toString();
                String roll = etRoll.getText().toString();
                String email = etEmail.getText().toString();
                String mobile = etMobile.getText().toString();
                String course = etCourse.getText().toString();

                if(name.isEmpty() || roll.isEmpty() || email.isEmpty() ||
                        mobile.isEmpty() || course.isEmpty()) {

                    Toast.makeText(MainActivity.this,
                            "Please fill all fields",
                            Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(MainActivity.this,
                            "Registered Successfully\n" +
                                    "Name: " + name,
                            Toast.LENGTH_LONG).show();
                }
            }
        });
    }
}
