package com.example.adaptersspinners;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Step 1: Find Spinner in layout
        Spinner spinner = findViewById(R.id.spinnerCountries);

        // Step 2: Create an array of items
        String[] countries = {"Pakistan", "India", "China", "Japan", "Germany", "USA"};

        // Step 3: Create an ArrayAdapter
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,  // layout for each item
                countries
        );

        // Step 4: Set the drop-down layout style
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);

        // Step 5: Attach adapter to spinner
        spinner.setAdapter(adapter);

        // Step 6: Handle item selection

    }
}
