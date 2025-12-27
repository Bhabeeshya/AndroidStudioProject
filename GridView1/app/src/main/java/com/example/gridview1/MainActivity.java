package com.example.gridview1;
import android.os.Bundle;
import android.widget.GridView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;


public class MainActivity extends AppCompatActivity {

    GridView gridView;

    // ✅ Your image resources (must be in res/drawable)
    int[] images = {
            R.drawable.img,
            R.drawable.img_1,
            R.drawable.img_2,
            R.drawable.img_3,
            R.drawable.img_4,
            R.drawable.img_5
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // ✅ Correct ID: This must be the GridView ID, NOT ImageView ID
        gridView = findViewById(R.id.gridView);

        ImageAdapter adapter = new ImageAdapter(this, images);
        gridView.setAdapter(adapter);

        // ✅ Image click event
        gridView.setOnItemClickListener((parent, view, position, id) -> {
            Toast.makeText(MainActivity.this,
                    "Image Clicked: " + position,
                    Toast.LENGTH_SHORT).show();
        });
    }
}