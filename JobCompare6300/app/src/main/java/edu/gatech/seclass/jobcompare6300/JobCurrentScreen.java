package edu.gatech.seclass.jobcompare6300;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import java.util.ArrayList;
import java.util.Optional;

public class JobCurrentScreen extends AppCompatActivity {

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
    private Job currentJob;

    DatabaseAdapter dbHelper;
    ComparisonAlgorithm compare;

    @Override
    public void onResume(){
        super.onResume();
        this.compare = dbHelper.getCompareSettings();

        title = (EditText) findViewById(R.id.curTitleID);
        company = (EditText) findViewById(R.id.curCompanyID);
        city = (EditText) findViewById(R.id.curCityID);
        state = (EditText) findViewById(R.id.curStateID);
        costOfLiving = (EditText) findViewById(R.id.curCostID);
        annualSalary = (EditText) findViewById(R.id.curSalaryID);
        annualBonus = (EditText) findViewById(R.id.curBonusID);
        retirementPercent = (EditText) findViewById(R.id.curRetireID);
        relocationStipend = (EditText) findViewById(R.id.curRelocID);
        trainingFund = (EditText) findViewById(R.id.curTrainID);

        // Try to load current job data from database
        ArrayList<Job> jobs = dbHelper.getJobs();
        Optional<Job> foundJob = jobs.stream().filter(Job::isCurrentJob).findFirst();
        this.currentJob = foundJob.orElseGet(Job::new);

        // Set the data to GUI if exists
        if (foundJob.isPresent()) {
            title.setText(currentJob.getTitle());
            company.setText(currentJob.getCompany());
            String location = currentJob.getLocation();
            city.setText(location.substring(0, location.indexOf(",")));
            state.setText(location.substring(location.indexOf(",") + 1));
            costOfLiving.setText(String.valueOf(currentJob.getCostOfLiving()));
            annualSalary.setText(String.valueOf(currentJob.getAnnualSalary()));
            annualBonus.setText(String.valueOf(currentJob.getAnnualBonus()));
            retirementPercent.setText(String.valueOf(currentJob.getRetirementPercent()));
            relocationStipend.setText(String.valueOf(currentJob.getRelocationStipend()));
            trainingFund.setText(String.valueOf(currentJob.getTrainingFund()));
        }
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_jobcurrent);

        dbHelper = new DatabaseAdapter(this);
        this.onResume();

        final Button button1 = (Button) findViewById(R.id.saveCurButtonID);
        button1.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                int saveResult = handleSave();
                if (saveResult != -1) {
                    Toast.makeText(JobCurrentScreen.this, "Successfully saved.", Toast.LENGTH_LONG).show();
                    Intent i = new Intent(getApplicationContext(), JobComparisonManager.class);
                    startActivity(i);
                }
                else {
                    Toast.makeText(JobCurrentScreen.this, "Saving failure.", Toast.LENGTH_LONG).show();
                }
            }
        });

        final Button button2 = (Button) findViewById(R.id.cancelCurButtonID);
        button2.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                Intent i = new Intent(getApplicationContext(), JobComparisonManager.class);
                startActivity(i);
            }
        });
    }

    //Insert current job into database or update current job
    // in database if exists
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
                tempJob.setCurrentJob(true);
        }

        if (currentJob.getJobID() == -1) {
            // create
            result = (int) dbHelper.insertData(tempJob);
            tempJob.setJobID(result);
        } else {
            // update
            tempJob.setJobID(currentJob.getJobID());
            result = dbHelper.updateData(tempJob);
        }
        currentJob = tempJob;
        return result;
    }
}
