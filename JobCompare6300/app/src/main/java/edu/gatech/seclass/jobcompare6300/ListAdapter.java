package edu.gatech.seclass.jobcompare6300;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.TextView;

import java.util.ArrayList;

public class ListAdapter extends ArrayAdapter<Job> {
    private LayoutInflater mInflater;
    private ArrayList<Job> jobRankingList;
    private int mViewResourceID;
    private Context context;

    public ListAdapter(Context context, int textViewResourceID, ArrayList<Job> jobRankingList) {
        super(context, textViewResourceID, jobRankingList);
        this.context = context;
        this.jobRankingList = jobRankingList;
        mInflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
        mViewResourceID = textViewResourceID;
    }

    public View getView(int position, View convertView, ViewGroup parents) {
        convertView = mInflater.inflate(mViewResourceID, parents, false);

        Job job = jobRankingList.get(position);

        DatabaseAdapter dbHelper = new DatabaseAdapter(this.context);
        ComparisonAlgorithm compare = dbHelper.getCompareSettings();

        if (job != null) {
            TextView jobScore = (TextView) convertView.findViewById(R.id.jobScoreRID);
            TextView title = (TextView) convertView.findViewById(R.id.titleRID);
            TextView company = (TextView) convertView.findViewById(R.id.companyRID);
            CheckBox checkBox = (CheckBox) convertView.findViewById(R.id.checkBox);
            TextView isCurJob = (TextView) convertView.findViewById(R.id.isCurJobRID);

            //Round the displayed Job Score to 2 decimals
            jobScore.setText(String.format("%.2f",job.calculateJobScore(compare)));
            title.setText(job.getTitle());
            company.setText(job.getCompany());
            if (job.isCurrentJob()) {
                isCurJob.setText("Current");
            }

            checkBox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
                @Override
                public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                    if(isChecked){
                        //set to selected
                        jobRankingList.get(position).setIsSelected(true);
                    }else{
                        //remove from selected
                        jobRankingList.get(position).setIsSelected(false);
                    }
                }
            });
        }
        return convertView;
    }
}
