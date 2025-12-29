package com.example.assignment2;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Button android_button = findViewById(R.id.android_button);
        Button ios_button = findViewById(R.id.ios_button);
        Button fullstack_button = findViewById(R.id.fullstack_button);

        android_button.setOnClickListener(v -> courseContent(1));
        ios_button.setOnClickListener(v -> courseContent(2));
        fullstack_button.setOnClickListener(v -> courseContent(3));
    }

    private void courseContent(int courseId) {
        Intent intent = new Intent(this, CourseActivity.class);
        intent.putExtra("COURSE_ID", courseId);
        startActivity(intent);
    }
}