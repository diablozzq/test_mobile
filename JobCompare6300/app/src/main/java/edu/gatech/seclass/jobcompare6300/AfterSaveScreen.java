package edu.gatech.seclass.jobcompare6300;

import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class AfterSaveScreen extends AppCompatActivity {
    int offerJobID;
    int curJobID;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_aftersave);

        DatabaseAdapter dbHelper = new DatabaseAdapter(this);

        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            offerJobID = extras.getInt("offerJobID");
        }

        final Button button1 = (Button) findViewById(R.id.anotherOfferButtonID);
        button1.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                Intent i = new Intent(getApplicationContext(), JobOfferScreen.class);
                startActivity(i);
            }
        });

        final Button button2 = (Button) findViewById(R.id.returnToMainButtonID);
        button2.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                Intent i = new Intent(getApplicationContext(), JobComparisonManager.class);
                startActivity(i);
            }
        });

        final Button button3 = (Button) findViewById(R.id.compWithCurButtonID);
        button3.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                Cursor cursor = dbHelper.getCurJob();
                if (cursor.getCount() != 0) {
                    while (cursor.moveToNext()) {
                        curJobID = cursor.getInt(0);
                    }
                    Intent i = new Intent(getApplicationContext(), ComparisonResultScreen.class);
                    i.putExtra("job1ID", offerJobID);
                    i.putExtra("job2ID", curJobID);
                    startActivity(i);
                }
                else {
                    Toast.makeText(AfterSaveScreen.this, "No current job exists.", Toast.LENGTH_LONG).show();
                }
            }
        });
    }
}
