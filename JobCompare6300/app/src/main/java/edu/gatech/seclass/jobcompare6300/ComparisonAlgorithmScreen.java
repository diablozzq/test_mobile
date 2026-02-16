package edu.gatech.seclass.jobcompare6300;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class ComparisonAlgorithmScreen extends AppCompatActivity {

    DatabaseAdapter dbHelper = new DatabaseAdapter(this);

    private EditText salaryW;
    private EditText bonusW;
    private EditText retireW;
    private EditText relocateW;
    private EditText trainW;

    ComparisonAlgorithm compare;

    @Override
    public void onResume() {
        super.onResume();
        this.compare = dbHelper.getCompareSettings();

        salaryW = (EditText) findViewById(R.id.salaryWID);
        bonusW = (EditText) findViewById(R.id.bonusWID);
        retireW = (EditText) findViewById(R.id.retireWID);
        relocateW = (EditText) findViewById(R.id.relocWID);
        trainW = (EditText) findViewById(R.id.trainWID);

        //Load the current settings to GUI
        salaryW.setText(String.valueOf(compare.getAnnualSalaryWeight()));
        bonusW.setText(String.valueOf(compare.getAnnualBonusWeight()));
        retireW.setText(String.valueOf(compare.getRetirementWeight()));
        relocateW.setText(String.valueOf(compare.getRelocationWeight()));
        trainW.setText(String.valueOf(compare.getTrainingWeight()));
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_comparisonalgorithm);
        this.onResume();

        final Button button1 = (Button) findViewById(R.id.saveButtonSID);
        button1.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                if(adjustComparisonSettings()) {
                    Toast.makeText(ComparisonAlgorithmScreen.this, "Successfully saved.", Toast.LENGTH_LONG).show();
                    Intent i = new Intent(getApplicationContext(), JobComparisonManager.class);
                    startActivity(i);
                }
                else {
                    Toast.makeText(ComparisonAlgorithmScreen.this, "Saving failure.", Toast.LENGTH_LONG).show();
                }
            }
        });

        final Button button2 = (Button) findViewById(R.id.cancelButtonSID);
        button2.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                Intent i = new Intent(getApplicationContext(), JobComparisonManager.class);
                startActivity(i);
            }
        });

    }

    //Update the settings in database and attributes
    public boolean adjustComparisonSettings() {
        String salaryWI = salaryW.getText().toString();
        String bonusWI = bonusW.getText().toString();
        String retireWI = retireW.getText().toString();
        String relocateWI = relocateW.getText().toString();
        String trainWI = trainW.getText().toString();
        boolean error = false;
        ComparisonAlgorithm tempCompare = new ComparisonAlgorithm();

        // Validate input
        try {
            tempCompare.setAnnualSalaryWeight(salaryWI);
        } catch (Exception e) {
            salaryW.setError(e.getMessage());
            error = true;
        }

        try {
            tempCompare.setAnnualBonusWeight(bonusWI);
        } catch (Exception e) {
            bonusW.setError(e.getMessage());
            error = true;
        }

        try {
            tempCompare.setRetirementWeight(retireWI);
        } catch (Exception e) {
            retireW.setError(e.getMessage());
            error = true;
        }

        try {
            tempCompare.setRelocationWeight(relocateWI);
        } catch (Exception e) {
            relocateW.setError(e.getMessage());
            error = true;
        }

        try {
            tempCompare.setTrainingWeight(trainWI);
        } catch (Exception e) {
            trainW.setError(e.getMessage());
            error = true;
        }

        if (error) {
            return false;
        }

        // No errors, update database / variable
        compare = tempCompare;
        dbHelper.setCompareSettings(compare);
        return true;
    }
}
