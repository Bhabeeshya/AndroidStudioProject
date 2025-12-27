package com.example.databasedemo1;
import androidx.appcompat.app.AppCompatActivity;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.*;


public class MainActivity extends AppCompatActivity {

    EditText etName, etAge;
    Button btnSave;
    TableLayout tableLayout;
    DBHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize views
        etName = findViewById(R.id.etName);
        etAge = findViewById(R.id.etAge);
        btnSave = findViewById(R.id.btnSave);
        tableLayout = findViewById(R.id.tableLayout);

        // Database helper
        dbHelper = new DBHelper(this);

        // Load existing data
        loadData();

        // Save button click
        btnSave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                String name = etName.getText().toString().trim();
                String ageStr = etAge.getText().toString().trim();

                if (name.isEmpty() || ageStr.isEmpty()) {
                    Toast.makeText(MainActivity.this, "Fill all fields", Toast.LENGTH_SHORT).show();
                    return;
                }

                int age = Integer.parseInt(ageStr);
                insertData(name, age);
            }
        });
    }

    // ================= INSERT DATA =================
    private void insertData(String name, int age) {

        SQLiteDatabase db = dbHelper.getWritableDatabase();

        ContentValues values = new ContentValues();
        values.put(DBHelper.COLUMN_NAME, name);
        values.put(DBHelper.COLUMN_AGE, age);

        long result = db.insert(DBHelper.TABLE_NAME, null, values);

        if (result == -1) {
            Toast.makeText(this, "Data not inserted", Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(this, "Data inserted successfully", Toast.LENGTH_SHORT).show();
            etName.setText("");
            etAge.setText("");
            loadData(); // refresh table
        }
    }

    // ================= READ DATA =================
    private void loadData() {

        // Clear old rows (except header row)
        int rowCount = tableLayout.getChildCount();
        if (rowCount > 1) {
            tableLayout.removeViews(1, rowCount - 1);
        }

        Cursor cursor = dbHelper.getAllData();

        if (cursor.getCount() == 0) {
            Toast.makeText(this, "No data found", Toast.LENGTH_SHORT).show();
            return;
        }

        while (cursor.moveToNext()) {

            int id = cursor.getInt(cursor.getColumnIndexOrThrow(DBHelper.COLUMN_ID));
            String name = cursor.getString(cursor.getColumnIndexOrThrow(DBHelper.COLUMN_NAME));
            int age = cursor.getInt(cursor.getColumnIndexOrThrow(DBHelper.COLUMN_AGE));

            TableRow row = new TableRow(this);

            TextView tvId = new TextView(this);
            TextView tvName = new TextView(this);
            TextView tvAge = new TextView(this);

            tvId.setText(String.valueOf(id));
            tvName.setText(name);
            tvAge.setText(String.valueOf(age));

            tvId.setPadding(10, 10, 10, 10);
            tvName.setPadding(10, 10, 10, 10);
            tvAge.setPadding(10, 10, 10, 10);

            row.addView(tvId);
            row.addView(tvName);
            row.addView(tvAge);

            tableLayout.addView(row);
        }

        cursor.close();
    }
}