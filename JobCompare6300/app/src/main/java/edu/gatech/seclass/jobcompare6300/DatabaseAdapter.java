package edu.gatech.seclass.jobcompare6300;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;
import java.util.HashMap;

public class DatabaseAdapter {
    myDbHelper myHelper;

    public DatabaseAdapter(Context context) {
        myHelper = new myDbHelper(context);
    }

    //Insert into mySettings table
    public long insertSettings(String weighttype, int weight) {
        SQLiteDatabase db = myHelper.getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put(myDbHelper.WEIGHTTYPE, weighttype);
        contentValues.put(myDbHelper.WEIGHT, weight);

        long id = db.insert(myDbHelper.TABLE_SETTINGS, null, contentValues);
        return id;
    }

    //Update all comparison settings
    public void setCompareSettings(ComparisonAlgorithm compare) {
        this.updateSettings("Annual Salary Weight", compare.getAnnualSalaryWeight());
        this.updateSettings("Annual Bonus Weight", compare.getAnnualBonusWeight());
        this.updateSettings("Retirement Weight", compare.getRetirementWeight());
        this.updateSettings("Relocation Weight", compare.getRelocationWeight());
        this.updateSettings("Training Weight", compare.getTrainingWeight());
    }

    //Update a specific setting in mySettings table
    public int updateSettings(String weighttype, int weight) {
        SQLiteDatabase db = myHelper.getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put(myDbHelper.WEIGHT, weight);
        String[] whereArgs = {weighttype};
        int count = db.update(myDbHelper.TABLE_SETTINGS, contentValues, myDbHelper.WEIGHTTYPE.toString() + " = ?", whereArgs);
        return count;
    }

    //Get comparison settings from mySettings table
    public ComparisonAlgorithm getCompareSettings() {
        SQLiteDatabase db = myHelper.getWritableDatabase();
        String[] columns = {myDbHelper.WEIGHTTYPE, myDbHelper.WEIGHT};

        Cursor cursor = db.query(myDbHelper.TABLE_SETTINGS, columns, null,
                null, null, null, null);
        ComparisonAlgorithm compare = new ComparisonAlgorithm();

        // Map settings to values
        HashMap<String, Integer> settingsMap = new HashMap<>();
        while (cursor.moveToNext()) {
            settingsMap.put(cursor.getString(0), Integer.parseInt(cursor.getString(1)));
        }

        // This validates all data retrieved from the database
        // Prevents app crashes when we add validation logic to weights

        // If its an invalid value, will revert back to the Comparison default
        // If it doesn't exist, will revert back to Comparison default and add it to the database
        // Could be shorter by making an array of settings, but this works

        try {
            Integer salaryWeight = settingsMap.get("Annual Salary Weight");
            if (salaryWeight == null) {
                this.insertSettings("Annual Salary Weight", compare.getAnnualSalaryWeight());
            } else {
                compare.setAnnualSalaryWeight(salaryWeight);
            }
        } catch (IllegalArgumentException e) {}
        try {
            Integer bonusWeight = settingsMap.get("Annual Bonus Weight");
            if (bonusWeight == null) {
                this.insertSettings("Annual Bonus Weight", compare.getAnnualBonusWeight());
            } else {
                compare.setAnnualBonusWeight(bonusWeight);
            }
        } catch (IllegalArgumentException e) {}
        try {
            Integer retirementWeight = settingsMap.get("Retirement Weight");
            if (retirementWeight == null) {
                this.insertSettings("Retirement Weight", compare.getRetirementWeight());
            } else {
                compare.setRetirementWeight(retirementWeight);
            }
        } catch (IllegalArgumentException e) {}
        try {
            Integer relocationWeight = settingsMap.get("Relocation Weight");
            if (relocationWeight == null) {
                this.insertSettings("Relocation Weight", compare.getRelocationWeight());
            } else {
                compare.setRelocationWeight(relocationWeight);
            }
        } catch (IllegalArgumentException e) {}
        try {
            Integer trainingWeight = settingsMap.get("Training Weight");
            if (trainingWeight == null) {
                this.insertSettings("Training Weight", compare.getTrainingWeight());
            } else {
                compare.setTrainingWeight(trainingWeight);
            }
        } catch (IllegalArgumentException e) {}

        return compare;
    }

    //Get any setting from mySettings table
    public Cursor getSettings() {
        SQLiteDatabase db = myHelper.getWritableDatabase();
        String[] columns = {myDbHelper.WEIGHTTYPE, myDbHelper.WEIGHT};
        Cursor cursor = db.query(myDbHelper.TABLE_SETTINGS, columns, null, null, null, null, null);
        return cursor;
    }

    //Insert into myJobs table
    public long insertData(Job job) {
        SQLiteDatabase db = myHelper.getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put(myDbHelper.TITLE, job.getTitle());
        contentValues.put(myDbHelper.COMPANY, job.getCompany());
        contentValues.put(myDbHelper.LOCATION, job.getLocation());
        contentValues.put(myDbHelper.COSTOFLIVING, job.getCostOfLiving());
        contentValues.put(myDbHelper.ANNUALSALARY, job.getAnnualSalary());
        contentValues.put(myDbHelper.ANNUALSALARYADJ, job.getAnnualSalaryAdjusted());
        contentValues.put(myDbHelper.ANNUALBONUS, job.getAnnualBonus());
        contentValues.put(myDbHelper.ANNUALBONUSADJ, job.getAnnualBonusAdjusted());
        contentValues.put(myDbHelper.RETIREMENTPCT, job.getRetirementPercent());
        contentValues.put(myDbHelper.RELOCSTIPEND, job.getRelocationStipend());
        contentValues.put(myDbHelper.TRAINFUND, job.getTrainingFund());
        contentValues.put(myDbHelper.ISCURJOB, job.isCurrentJob());

        long id = db.insert(myDbHelper.TABLE_JOBS, null, contentValues);
        return id;
    }

    //Update a specific job
    public int updateData(Job job) {
        SQLiteDatabase db = myHelper.getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put(myDbHelper.TITLE, job.getTitle());
        contentValues.put(myDbHelper.COMPANY, job.getCompany());
        contentValues.put(myDbHelper.LOCATION, job.getLocation());
        contentValues.put(myDbHelper.COSTOFLIVING, job.getCostOfLiving());
        contentValues.put(myDbHelper.ANNUALSALARY, job.getAnnualSalary());
        contentValues.put(myDbHelper.ANNUALSALARYADJ, job.getAnnualSalaryAdjusted());
        contentValues.put(myDbHelper.ANNUALBONUS, job.getAnnualBonus());
        contentValues.put(myDbHelper.ANNUALBONUSADJ, job.getAnnualBonusAdjusted());
        contentValues.put(myDbHelper.RETIREMENTPCT, job.getRetirementPercent());
        contentValues.put(myDbHelper.RELOCSTIPEND, job.getRelocationStipend());
        contentValues.put(myDbHelper.TRAINFUND, job.getTrainingFund());
        contentValues.put(myDbHelper.ISCURJOB, job.isCurrentJob());
        String[] whereArgs = {Integer.toString(job.getJobID())};
        int count = db.update(myDbHelper.TABLE_JOBS, contentValues, myDbHelper.JOBID.toString() + " = ?", whereArgs);
        return count;
    }

    //Get jobs from myJobs table
    @SuppressLint("Range")
    public ArrayList<Job> getJobs() {
        SQLiteDatabase db = myHelper.getWritableDatabase();
        String[] columns = {myDbHelper.JOBID, myDbHelper.TITLE, myDbHelper.COMPANY, myDbHelper.LOCATION,
                myDbHelper.COSTOFLIVING, myDbHelper.ANNUALSALARY, myDbHelper.ANNUALSALARYADJ,
                myDbHelper.ANNUALBONUS, myDbHelper.ANNUALBONUSADJ, myDbHelper.RETIREMENTPCT,
                myDbHelper.RELOCSTIPEND, myDbHelper.TRAINFUND, myDbHelper.ISCURJOB};
        Cursor cursor = db.query(myDbHelper.TABLE_JOBS, columns, null,
                null, null, null, null);
        ArrayList<Job> jobs = new ArrayList<Job>();
        while (cursor.moveToNext()) {
            Job job = new Job();
            // Validate each field grabbed from the database
            // If we don't try catch - exceptions will occur if invalid data made it to the database and crash the app
            // Should really notify the user if the database set a field back to default due to invalid data
            // Looks ugly, would be nice to have a better way
            // But this does keep the app running - and only removes just the specific field that was invalid
            try {
                job.setJobID(cursor.getInt(cursor.getColumnIndex(myDbHelper.JOBID)));
            } catch (IllegalArgumentException e) {
            }
            try {
                job.setTitle(cursor.getString(cursor.getColumnIndex(myDbHelper.TITLE)));
            } catch (IllegalArgumentException e) {
            }
            try {
                job.setCompany(cursor.getString(cursor.getColumnIndex(myDbHelper.COMPANY)));
            } catch (IllegalArgumentException e) {
            }
            try {
                job.setLocation(cursor.getString(cursor.getColumnIndex(myDbHelper.LOCATION)));
            } catch (IllegalArgumentException e) {
            }
            try {
                job.setCostOfLiving(cursor.getString(cursor.getColumnIndex(myDbHelper.COSTOFLIVING)));
            } catch (IllegalArgumentException e) {
            }
            try {
                job.setAnnualSalary(cursor.getString(cursor.getColumnIndex(myDbHelper.ANNUALSALARY)));
            } catch (IllegalArgumentException e) {
            }
            try {
                job.setAnnualSalaryAdjusted(cursor.getFloat(cursor.getColumnIndex(myDbHelper.ANNUALSALARYADJ)));
            } catch (IllegalArgumentException e) {
            }
            try {
                job.setAnnualBonus(cursor.getString(cursor.getColumnIndex(myDbHelper.ANNUALBONUS)));
            } catch (IllegalArgumentException e) {
            }
            try {
                job.setAnnualBonusAdjusted(cursor.getFloat(cursor.getColumnIndex(myDbHelper.ANNUALBONUSADJ)));
            } catch (IllegalArgumentException e) {
            }
            try {
                job.setRetirementPercent(cursor.getString(cursor.getColumnIndex(myDbHelper.RETIREMENTPCT)));
            } catch (IllegalArgumentException e) {
            }
            try {
                job.setRelocationStipend(cursor.getString(cursor.getColumnIndex(myDbHelper.RELOCSTIPEND)));
            } catch (IllegalArgumentException e) {
            }
            try {
                job.setTrainingFund(cursor.getString(cursor.getColumnIndex(myDbHelper.TRAINFUND)));
            } catch (IllegalArgumentException e) {
            }
            try {
                job.setCurrentJob(cursor.getInt(cursor.getColumnIndex(myDbHelper.ISCURJOB)) == 1);
            } catch (IllegalArgumentException e) {
            }
            jobs.add(job);
        }
        return jobs;
    }

    //Get a specific job from myJobs table
    @SuppressLint("Range")
    public Job getSelectedJob(int jobID) {
        SQLiteDatabase db = myHelper.getWritableDatabase();
        String[] columns = {myDbHelper.JOBID, myDbHelper.TITLE, myDbHelper.COMPANY, myDbHelper.LOCATION,
                myDbHelper.COSTOFLIVING, myDbHelper.ANNUALSALARY, myDbHelper.ANNUALSALARYADJ,
                myDbHelper.ANNUALBONUS, myDbHelper.ANNUALBONUSADJ, myDbHelper.RETIREMENTPCT,
                myDbHelper.RELOCSTIPEND, myDbHelper.TRAINFUND, myDbHelper.ISCURJOB};
        String[] whereArgs ={String.valueOf(jobID)};
        Cursor cursor = db.query(myDbHelper.TABLE_JOBS, columns, myDbHelper.JOBID.toString() +"=?",whereArgs, null, null, null);
        Job job = new Job();
        while (cursor.moveToNext()) {
            // Validate each field grabbed from the database
            // If we don't try catch - exceptions will occur if invalid data made it to the database and crash the app
            // Should really notify the user if the database set a field back to default due to invalid data
            // Looks ugly, would be nice to have a better way
            // But this does keep the app running - and only removes just the specific field that was invalid
            try {
                job.setJobID(cursor.getInt(cursor.getColumnIndex(myDbHelper.JOBID)));
            } catch (IllegalArgumentException e) {
            }
            try {
                job.setTitle(cursor.getString(cursor.getColumnIndex(myDbHelper.TITLE)));
            } catch (IllegalArgumentException e) {
            }
            try {
                job.setCompany(cursor.getString(cursor.getColumnIndex(myDbHelper.COMPANY)));
            } catch (IllegalArgumentException e) {
            }
            try {
                job.setLocation(cursor.getString(cursor.getColumnIndex(myDbHelper.LOCATION)));
            } catch (IllegalArgumentException e) {
            }
            try {
                job.setCostOfLiving(cursor.getString(cursor.getColumnIndex(myDbHelper.COSTOFLIVING)));
            } catch (IllegalArgumentException e) {
            }
            try {
                job.setAnnualSalary(cursor.getString(cursor.getColumnIndex(myDbHelper.ANNUALSALARY)));
            } catch (IllegalArgumentException e) {
            }
            try {
                job.setAnnualSalaryAdjusted(cursor.getFloat(cursor.getColumnIndex(myDbHelper.ANNUALSALARYADJ)));
            } catch (IllegalArgumentException e) {
            }
            try {
                job.setAnnualBonus(cursor.getString(cursor.getColumnIndex(myDbHelper.ANNUALBONUS)));
            } catch (IllegalArgumentException e) {
            }
            try {
                job.setAnnualBonusAdjusted(cursor.getFloat(cursor.getColumnIndex(myDbHelper.ANNUALBONUSADJ)));
            } catch (IllegalArgumentException e) {
            }
            try {
                job.setRetirementPercent(cursor.getString(cursor.getColumnIndex(myDbHelper.RETIREMENTPCT)));
            } catch (IllegalArgumentException e) {
            }
            try {
                job.setRelocationStipend(cursor.getString(cursor.getColumnIndex(myDbHelper.RELOCSTIPEND)));
            } catch (IllegalArgumentException e) {
            }
            try {
                job.setTrainingFund(cursor.getString(cursor.getColumnIndex(myDbHelper.TRAINFUND)));
            } catch (IllegalArgumentException e) {
            }
            try {
                job.setCurrentJob(cursor.getInt(cursor.getColumnIndex(myDbHelper.ISCURJOB)) == 1);
            } catch (IllegalArgumentException e) {
            }
        }
        return job;
    }

    //Get current job from myJobs table
    public Cursor getCurJob() {
        SQLiteDatabase db = myHelper.getWritableDatabase();
        String[] columns = {myDbHelper.JOBID, myDbHelper.TITLE, myDbHelper.COMPANY, myDbHelper.LOCATION,
                myDbHelper.COSTOFLIVING, myDbHelper.ANNUALSALARY, myDbHelper.ANNUALSALARYADJ,
                myDbHelper.ANNUALBONUS, myDbHelper.ANNUALBONUSADJ, myDbHelper.RETIREMENTPCT,
                myDbHelper.RELOCSTIPEND, myDbHelper.TRAINFUND, myDbHelper.ISCURJOB};
        String[] whereArgs ={"1"};
        Cursor cursor = db.query(myDbHelper.TABLE_JOBS, columns, myDbHelper.ISCURJOB.toString() +"=?",whereArgs, null, null, null);
        return cursor;
    }

    public int deleteJob(int jobID) {
        SQLiteDatabase db = myHelper.getWritableDatabase();
        String[] whereArgs = {Integer.toString(jobID)};

        int count = db.delete(myDbHelper.TABLE_JOBS, myDbHelper.JOBID + "=?", whereArgs);
        return count;
    }

    //clear the myJobs table
    public int clearJobs() {
        SQLiteDatabase db = myHelper.getWritableDatabase();
        int count = db.delete(myDbHelper.TABLE_JOBS, "1", null);
        return count;
    }

    //clear the mySettings table
    public int clearSettings() {
        SQLiteDatabase db = myHelper.getWritableDatabase();
        int count = db.delete(myDbHelper.TABLE_SETTINGS, "1", null);
        return count;
    }

    //Set up the database
    static class myDbHelper extends SQLiteOpenHelper {
        private static final String DATABASE_NAME = "jobDatabase";    // Database Name
        public static final String TABLE_JOBS = "myJobs";   // Table Name for jobs
        public static final String TABLE_SETTINGS = "mySettings";   // Table Name for settings
        private static final int DATABASE_VERSION = 9;    // Database Version
        public static final String JOBID = "_id";     // Column I (Primary Key)
        public static final String TITLE = "Title";
        public static final String COMPANY = "Company";
        public static final String LOCATION = "Location";
        public static final String COSTOFLIVING = "CostofLiving";
        public static final String ANNUALSALARY = "AnnualSalary";
        public static final String ANNUALSALARYADJ = "AnnualSalaryAdj";
        public static final String ANNUALBONUS = "AnnualBonus";
        public static final String ANNUALBONUSADJ = "AnnualBonusAdj";
        public static final String RETIREMENTPCT = "RetirementPercent";
        public static final String RELOCSTIPEND = "RelocationStipend";
        public static final String TRAINFUND = "TrainingFund";
        public static final String ISCURJOB = "IsCurJob";
        public static final String WEIGHTTYPE = "WeightType";
        public static final String WEIGHT = "Weight";

        private static final String CREATE_JOBS = "CREATE TABLE " + TABLE_JOBS +
                " (" + JOBID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                + TITLE + " TEXT ," + COMPANY + " TEXT ," + LOCATION + " TEXT ,"
                + COSTOFLIVING + " INTEGER ," + ANNUALSALARY + " REAL ," + ANNUALSALARYADJ + " REAL ,"
                + ANNUALBONUS + " REAL ," + ANNUALBONUSADJ + " REAL ," + RETIREMENTPCT + " INTEGER ,"
                + RELOCSTIPEND + " REAL ," + TRAINFUND + " REAL ," + ISCURJOB + " BOOLEAN);";
        private static final String DROP_JOBS = "DROP TABLE IF EXISTS " + TABLE_JOBS;
        private static final String CREATE_SETTINGS = "CREATE TABLE " + TABLE_SETTINGS +
                " (" + WEIGHTTYPE + " TEXT, " + WEIGHT + " INTEGER);";
        private static final String DROP_SETTINGS = "DROP TABLE IF EXISTS " + TABLE_SETTINGS;

        private Context context;

        public myDbHelper(Context context) {
            super(context, DATABASE_NAME, null, DATABASE_VERSION);
            this.context = context;
        }

        public void onCreate(SQLiteDatabase db) {
            db.execSQL(CREATE_JOBS);
            db.execSQL(CREATE_SETTINGS);
        }

        public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
            db.execSQL(DROP_JOBS);
            db.execSQL(DROP_SETTINGS);
            onCreate(db);
        }
    }
}
