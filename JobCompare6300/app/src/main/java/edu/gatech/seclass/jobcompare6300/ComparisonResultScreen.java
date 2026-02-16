package edu.gatech.seclass.jobcompare6300;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class ComparisonResultScreen extends AppCompatActivity {
    private TextView title;
    private TextView company;
    private TextView location;
    private TextView score;
    private TextView annualSalaryAdj;
    private TextView annualBonusAdj;
    private TextView retirementPercent;
    private TextView relocationStipend;
    private TextView trainingFund;
    private TextView title2;
    private TextView company2;
    private TextView location2;
    private TextView score2;
    private TextView annualSalaryAdj2;
    private TextView annualBonusAdj2;
    private TextView retirementPercent2;
    private TextView relocationStipend2;
    private TextView trainingFund2;
    private Job job1;
    private Job job2;
    private int job1ID;
    private int job2ID;

    DatabaseAdapter dbHelper;
    ComparisonAlgorithm compare;

    public void onResume(int job1ID, int job2ID){
        super.onResume();

        title = (TextView) findViewById(R.id.title1ID);
        company = (TextView) findViewById(R.id.company1ID);
        location = (TextView) findViewById(R.id.location1ID);
        score = (TextView) findViewById(R.id.score1ID);
        annualSalaryAdj = (TextView) findViewById(R.id.salary1ID);
        annualBonusAdj = (TextView) findViewById(R.id.bonus1ID);
        retirementPercent = (TextView) findViewById(R.id.retire1ID);
        relocationStipend = (TextView) findViewById(R.id.reloc1ID);
        trainingFund = (TextView) findViewById(R.id.train1ID);
        title2 = (TextView) findViewById(R.id.title2ID);
        company2 = (TextView) findViewById(R.id.company2ID);
        location2 = (TextView) findViewById(R.id.location2ID);
        score2 = (TextView) findViewById(R.id.score2ID);
        annualSalaryAdj2 = (TextView) findViewById(R.id.salary2ID);
        annualBonusAdj2 = (TextView) findViewById(R.id.bonus2ID);
        retirementPercent2 = (TextView) findViewById(R.id.retire2ID);
        relocationStipend2 = (TextView) findViewById(R.id.reloc2ID);
        trainingFund2 = (TextView) findViewById(R.id.train2ID);

        // Load selected jobs
        job1 = dbHelper.getSelectedJob(job1ID);
        job2 = dbHelper.getSelectedJob(job2ID);

        title.setText(job1.getTitle());
        company.setText(job1.getCompany());
        location.setText(job1.getLocation());
        score.setText(String.format("%.2f", job1.calculateJobScore(compare)));
        annualSalaryAdj.setText(String.valueOf(job1.getAnnualSalaryAdjusted()));
        annualBonusAdj.setText(String.valueOf(job1.getAnnualBonusAdjusted()));
        retirementPercent.setText(String.valueOf(job1.getRetirementPercent()));
        relocationStipend.setText(String.valueOf(job1.getRelocationStipend()));
        trainingFund.setText(String.valueOf(job1.getTrainingFund()));
        title2.setText(job2.getTitle());
        company2.setText(job2.getCompany());
        location2.setText(job2.getLocation());
        score2.setText(String.format("%.2f", job2.calculateJobScore(compare)));
        annualSalaryAdj2.setText(String.valueOf(job2.getAnnualSalaryAdjusted()));
        annualBonusAdj2.setText(String.valueOf(job2.getAnnualBonusAdjusted()));
        retirementPercent2.setText(String.valueOf(job2.getRetirementPercent()));
        relocationStipend2.setText(String.valueOf(job2.getRelocationStipend()));
        trainingFund2.setText(String.valueOf(job2.getTrainingFund()));
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_comparisonresult);

        dbHelper = new DatabaseAdapter(this);
        compare = new ComparisonAlgorithm();

        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            job1ID = extras.getInt("job1ID");
            job2ID = extras.getInt("job2ID");
        }

        this.onResume(job1ID, job2ID);

        final Button button1 = (Button) findViewById(R.id.backButtonResultID);
        button1.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                Intent i = new Intent(getApplicationContext(), JobComparisonManager.class);
                startActivity(i);
            }
        });

        final Button button2 = (Button) findViewById(R.id.newCompareButtonID);
        button2.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                Intent i = new Intent(getApplicationContext(), JobRankingScreen.class);
                startActivity(i);
            }
        });
    }
}
