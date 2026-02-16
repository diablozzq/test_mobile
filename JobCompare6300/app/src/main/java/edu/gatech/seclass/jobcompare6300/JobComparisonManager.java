package edu.gatech.seclass.jobcompare6300;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

public class JobComparisonManager extends AppCompatActivity {

    DatabaseAdapter dbHelper = new DatabaseAdapter(this);

    public JobComparisonManager() {}

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Cursor cursor = dbHelper.getSettings();
        if (cursor.getCount() == 0) {
            dbHelper.insertSettings("Annual Salary Weight", 1);
            dbHelper.insertSettings("Annual Bonus Weight", 1);
            dbHelper.insertSettings("Retirement Weight", 1);
            dbHelper.insertSettings("Relocation Weight", 1);
            dbHelper.insertSettings("Training Weight", 1);
        }

        final Button button1 = (Button) findViewById(R.id.currentJobButtonID);
        button1.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                Intent i = new Intent(getApplicationContext(), JobCurrentScreen.class);
                startActivity(i);
            }
        });

        final Button button2 = (Button) findViewById(R.id.jobOfferButtonID);
        button2.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                Intent i = new Intent(getApplicationContext(), JobOfferScreen.class);
                startActivity(i);
            }
        });

        final Button button3 = (Button) findViewById(R.id.compSettingsButtonID);
        button3.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                Intent i = new Intent(getApplicationContext(), ComparisonAlgorithmScreen.class);
                startActivity(i);
            }
        });

        final Button button4 = (Button) findViewById(R.id.compareButtonID);
        button4.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                Intent i = new Intent(getApplicationContext(), JobRankingScreen.class);
                startActivity(i);
            }
        });
    }
}