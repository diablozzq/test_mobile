package edu.gatech.seclass.jobcompare6300;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class JobOfferScreen extends AppCompatActivity {

    private EditText title;
    private EditText company;
    private EditText city;
    private EditText state;
    private EditText costOfLiving;
    private EditText annualSalary;
    private EditText annualBonus;
    private EditText retirementPercent;
    private EditText relocationStipend;
    private EditText trainingFund;
    private Job jobOffer;

    DatabaseAdapter dbHelper;
    ComparisonAlgorithm compare;

    @Override
    public void onResume(){
        super.onResume();
        this.compare = dbHelper.getCompareSettings();

        title = (EditText) findViewById(R.id.offerTitleID);
        company = (EditText) findViewById(R.id.offerCompanyID);
        city = (EditText) findViewById(R.id.offerCityID);
        state = (EditText) findViewById(R.id.offerStateID);
        costOfLiving = (EditText) findViewById(R.id.offerCostID);
        annualSalary = (EditText) findViewById(R.id.offerSalaryID);
        annualBonus = (EditText) findViewById(R.id.offerBonusID);
        retirementPercent = (EditText) findViewById(R.id.offerRetireID);
        relocationStipend = (EditText) findViewById(R.id.offerRelocID);
        trainingFund = (EditText) findViewById(R.id.offerTrainID);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_joboffer);

        dbHelper = new DatabaseAdapter(this);
        this.onResume();

        final Button button1 = (Button) findViewById(R.id.saveOfferButtonID);
        button1.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                int saveResult = handleSave();
                if (saveResult != -1) {
                    Toast.makeText(JobOfferScreen.this, "Successfully saved.", Toast.LENGTH_LONG).show();
                    Intent i = new Intent(getApplicationContext(), AfterSaveScreen.class);
                    i.putExtra("offerJobID", jobOffer.getJobID());
                    startActivity(i);
                }
                else {
                    Toast.makeText(JobOfferScreen.this, "Saving failure.", Toast.LENGTH_LONG).show();
                }
            }
        });

        final Button button2 = (Button) findViewById(R.id.cancelOfferButtonID);
        button2.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                Intent i = new Intent(getApplicationContext(), JobComparisonManager.class);
                startActivity(i);
            }
        });
    }

    //Insert offer information into database
    public int handleSave() {
        int result = -1;
        boolean error = false;

        // Try to set each field with the job class, setting exception messages for each wrong value
        Job tempJob = new Job();
        try {
            tempJob.setTitle(title.getText().toString());
        } catch (Exception e) {
            title.setError(e.getMessage());
            error = true;
        }
        try {
            tempJob.setCompany(company.getText().toString());
        } catch (Exception e) {
            company.setError(e.getMessage());
            error = true;
        }
        try {
            tempJob.setLocation(city.getText().toString() + "," + state.getText().toString());
        } catch (Exception e) {
            city.setError(e.getMessage());
            state.setError(e.getMessage());
            error = true;
        }
        try {
            tempJob.setCostOfLiving(costOfLiving.getText().toString());
        } catch (Exception e) {
            costOfLiving.setError(e.getMessage());
            error = true;
        }
        try {
            tempJob.setAnnualSalary(annualSalary.getText().toString());
        } catch (Exception e) {
            annualSalary.setError(e.getMessage());
            error = true;
        }

        try {
            tempJob.setAnnualBonus(annualBonus.getText().toString());
        } catch (Exception e) {
            annualBonus.setError(e.getMessage());
            error = true;
        }
        try {
            tempJob.setRetirementPercent(retirementPercent.getText().toString());
        } catch (Exception e) {
            retirementPercent.setError(e.getMessage());
            error = true;
        }
        try {
            tempJob.setRelocationStipend(relocationStipend.getText().toString());
        } catch (Exception e) {
            relocationStipend.setError(e.getMessage());
            error = true;
        }
        try {
            tempJob.setTrainingFund(trainingFund.getText().toString());
        } catch (Exception e) {
            trainingFund.setError(e.getMessage());
            error = true;
        }

        if (error) {
            return -1;
        }
        else {
            tempJob.setAnnualSalaryAdjusted(tempJob.calculateAdjustedSalary());
            tempJob.setAnnualBonusAdjusted(tempJob.calculateAdjustedBonus());
            tempJob.setCurrentJob(false);
        }

        result = (int) dbHelper.insertData(tempJob);
        tempJob.setJobID(result);
        jobOffer = tempJob;
        return result;
    }
}
