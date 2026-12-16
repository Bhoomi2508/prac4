package com.example.prac4;

import android.os.Bundle;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    ListView lw;

    String[] subjects = {"java", "python", "c", "mysql"};

    String[] descriptions = {
            "Programming Language",
            "Programming Language",
            "Programming Language",
            "Database"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        lw = findViewById(R.id.listview);

        CustomAdapter adapter = new CustomAdapter(this, subjects, descriptions);

        lw.setAdapter(adapter);
    }
}
