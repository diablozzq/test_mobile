package edu.gatech.seclass.jobcompare6300;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class JobDetailsScreen extends AppCompatActivity {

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
    private Job job;
    private int jobID;

    DatabaseAdapter dbHelper;

    public void onResume(int jobID){
        super.onResume();

        title = (EditText) findViewById(R.id.titleDID);
        company = (EditText) findViewById(R.id.companyDID);
        city = (EditText) findViewById(R.id.cityDID);
        state = (EditText) findViewById(R.id.stateDID);
        costOfLiving = (EditText) findViewById(R.id.costDID);
        annualSalary = (EditText) findViewById(R.id.salaryDID);
        annualBonus = (EditText) findViewById(R.id.bonusDID);
        retirementPercent = (EditText) findViewById(R.id.retireDID);
        relocationStipend = (EditText) findViewById(R.id.relocDID);
        trainingFund = (EditText) findViewById(R.id.trainDID);

        // Load selected jobs
        job = dbHelper.getSelectedJob(jobID);

        title.setText(job.getTitle());
        company.setText(job.getCompany());
        String location = job.getLocation();
        city.setText(location.substring(0, location.indexOf(",")));
        state.setText(location.substring(location.indexOf(",") + 1));
        costOfLiving.setText(String.valueOf(job.getCostOfLiving()));
        annualSalary.setText(String.valueOf(job.getAnnualSalary()));
        annualBonus.setText(String.valueOf(job.getAnnualBonus()));
        retirementPercent.setText(String.valueOf(job.getRetirementPercent()));
        relocationStipend.setText(String.valueOf(job.getRelocationStipend()));
        trainingFund.setText(String.valueOf(job.getTrainingFund()));
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_jobdetails);

        dbHelper = new DatabaseAdapter(this);

        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            jobID = extras.getInt("jobID");
        }

        this.onResume(jobID);

        final Button button1 = (Button) findViewById(R.id.saveButtonDID);
        button1.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                int saveResult = handleSave();
                if (saveResult != -1) {
                    Toast.makeText(JobDetailsScreen.this, "Successfully saved.", Toast.LENGTH_LONG).show();
                    Intent i = new Intent(getApplicationContext(), JobRankingScreen.class);
                    startActivity(i);
                }
                else {
                    Toast.makeText(JobDetailsScreen.this, "Saving failure.", Toast.LENGTH_LONG).show();
                }
            }
        });

        final Button button2 = (Button) findViewById(R.id.cancelButtonDID);
        button2.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                Intent i = new Intent(getApplicationContext(), JobRankingScreen.class);
                startActivity(i);
            }
        });
    }

    //Update job/offer details in database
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
                tempJob.setCurrentJob(job.isCurrentJob());
        }

        tempJob.setJobID(job.getJobID());
        result = dbHelper.updateData(tempJob);
        job = tempJob;
        return result;
    }
}
