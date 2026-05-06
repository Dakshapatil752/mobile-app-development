package com.example.registration_details;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.TableLayout;
import android.widget.TableRow;
import android.widget.TextView;

import java.io.BufferedReader;
import java.io.InputStreamReader;

public class DisplayActivity extends AppCompatActivity {

    TableLayout tableLayout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_display);

        tableLayout = findViewById(R.id.tableLayout);

        loadData();
    }

    private void loadData() {
        try {
            BufferedReader br = new BufferedReader(
                    new InputStreamReader(openFileInput("user.txt"))
            );

            String line;

            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");

                TableRow row = new TableRow(this);

                for (String item : data) {
                    TextView tv = new TextView(this);
                    tv.setText(item);
                    tv.setPadding(10,10,10,10);
                    row.addView(tv);
                }

                tableLayout.addView(row);
            }

            br.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}