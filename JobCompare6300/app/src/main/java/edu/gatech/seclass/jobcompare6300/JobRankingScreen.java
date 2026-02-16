package edu.gatech.seclass.jobcompare6300;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class JobRankingScreen extends AppCompatActivity {

    DatabaseAdapter dbHelper = new DatabaseAdapter(this);
    ArrayList<Job> jobRankingList = new ArrayList<>();
    ListView listView;
    ComparisonAlgorithm compare;

    @Override
    public void onResume(){
        super.onResume();
        this.compare = dbHelper.getCompareSettings();
        jobRankingList = dbHelper.getJobs();

        if (jobRankingList.isEmpty()) {
            Toast.makeText(JobRankingScreen.this, "Nothing in the database.", Toast.LENGTH_LONG).show();
        }
        else {
            // Sorts the list
            Collections.sort(jobRankingList, new Comparator<Job>() {
                @Override
                public int compare(Job left, Job right) {
                    return Float.compare(right.calculateJobScore(compare), left.calculateJobScore(compare));
                }
            });
            ListAdapter listadapter = new ListAdapter(this, R.layout.list_adapter, jobRankingList);
            listView = (ListView) findViewById(R.id.jobRankingID);
            listView.setAdapter(listadapter);
        }
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_jobranking);
        this.onResume();

        final Button button1 = (Button) findViewById(R.id.backButtonRID);
        button1.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                Intent i = new Intent(getApplicationContext(), JobComparisonManager.class);
                startActivity(i);
            }
        });

        final Button button2 = (Button) findViewById(R.id.compareButtonRID);
        button2.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                ArrayList<Job> selectedJobs = getSelection(jobRankingList);
                if (selectedJobs.size() == 2) {
                    selectedJobs.get(0).setIsSelected(false);
                    selectedJobs.get(1).setIsSelected(false);
                    Intent i = new Intent(getApplicationContext(), ComparisonResultScreen.class);
                    i.putExtra("job1ID", selectedJobs.get(0).getJobID());
                    i.putExtra("job2ID", selectedJobs.get(1).getJobID());
                    startActivity(i);
                }
                else {
                    Toast.makeText(JobRankingScreen.this, "Two jobs and only two must be selected.", Toast.LENGTH_LONG).show();
                }
            }
        });

        final Button button3 = (Button) findViewById(R.id.detailButtonRID);
        button3.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                ArrayList<Job> selectedJobs = getSelection(jobRankingList);
                if (selectedJobs.size() == 1) {
                    Intent i = new Intent(getApplicationContext(), JobDetailsScreen.class);
                    i.putExtra("jobID", selectedJobs.get(0).getJobID());
                    startActivity(i);
                }
                else {
                    Toast.makeText(JobRankingScreen.this, "To see details, only one job can be selected.", Toast.LENGTH_LONG).show();
                }
            }
        });

        final Button button4 = (Button) findViewById(R.id.deleteButtonRID);
        button4.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                ArrayList<Job> selectedJobs = getSelection(jobRankingList);
                if (selectedJobs.size() != 0) {
                    int rst = 0;
                    for (Job job: selectedJobs) {
                        rst = dbHelper.deleteJob(job.getJobID());
                        if (rst == 0) {
                            Toast.makeText(JobRankingScreen.this, "Job " +
                                            job.getTitle() + ", " + job.getCompany() + " failed to be deleted.", Toast.LENGTH_LONG).show();
                            break;
                        }
                    }
                    if (rst != 0) {
                        Toast.makeText(JobRankingScreen.this, "Successful deletion.", Toast.LENGTH_LONG).show();
                        Intent i = new Intent(getApplicationContext(), JobRankingScreen.class);
                        startActivity(i);
                    }
                }
                else {
                    Toast.makeText(JobRankingScreen.this, "No job is selected.", Toast.LENGTH_LONG).show();
                }
            }
        });
    }

    public ArrayList getSelection(ArrayList<Job> jobs) {
        ArrayList<Job> selectedJobs = new ArrayList<>();
        for (Job job: jobs) {
            if (job.isSelected()) {
                selectedJobs.add(job);
            }
        }
        return selectedJobs;
    }
}
