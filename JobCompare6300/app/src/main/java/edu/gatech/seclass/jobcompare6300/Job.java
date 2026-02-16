package edu.gatech.seclass.jobcompare6300;

public class Job {
    // -1 = not yet persisted to database, doesn't have a job ID from SQLite
    private int jobID = -1;
    private boolean isCurrentJob = false;
    private String title = "";
    private String company = "";
    private String location = ",";
    private int costOfLiving = 0;
    private float annualSalary = 0;
    private float annualBonus = 0;
    private int retirementPercent = 0;
    private float relocationStipend = 0;
    private float trainingFund = 0;
    private float annualSalaryAdjusted = 0;
    private float annualBonusAdjusted = 0;
    private boolean isSelected = false;

    public Job() {
    }

    public Job(String title, String company, String location,
               int costOfLiving, float annualSalary, float annualBonus,
               int retirementPercent, float relocationStipend, float trainingFund) {
        this.setTitle(title);
        this.setCompany(company);
        this.setLocation(location);
        this.setCostOfLiving(costOfLiving);
        this.setAnnualSalary(annualSalary);
        this.setAnnualBonus(annualBonus);
        this.setRetirementPercent(retirementPercent);
        this.setRelocationStipend(relocationStipend);
        this.setTrainingFund(trainingFund);
        this.setAnnualSalaryAdjusted(calculateAdjustedSalary());
        this.setAnnualBonusAdjusted(calculateAdjustedBonus());
    }

    public float calculateAdjustedSalary() {
        return annualSalary / costOfLiving * 100;
    }

    public float calculateAdjustedBonus() {
        return annualBonus / costOfLiving * 100;
    }

    public float calculateJobScore(ComparisonAlgorithm compare) {
        int annualSalaryWeight = compare.getAnnualSalaryWeight();
        int annualBonusWeight = compare.getAnnualBonusWeight();
        int retirementWeight = compare.getRetirementWeight();
        int relocationWeight = compare.getRelocationWeight();
        int trainingWeight = compare.getTrainingWeight();
        float totalWeight = (float) (annualSalaryWeight + annualBonusWeight + retirementWeight + relocationWeight + trainingWeight);
        float calJobScore = annualSalaryWeight/totalWeight * annualSalaryAdjusted + annualBonusWeight/totalWeight * annualBonusAdjusted + (retirementWeight/totalWeight * retirementPercent * annualSalaryAdjusted / 100) + relocationWeight/totalWeight * relocationStipend + trainingWeight/totalWeight * trainingFund;
        return calJobScore;
    }

    public int getJobID() {
        return jobID;
    }

    public void setJobID(int jobID) {
        this.jobID = jobID;
    }

    public boolean isCurrentJob() {
        return isCurrentJob;
    }

    public void setCurrentJob(boolean currentJob) {
        isCurrentJob = currentJob;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        if(title.isEmpty()) {
            throw new IllegalArgumentException("Title must be set");
        }
        this.title = title;
    }

    public String getCompany() {
        return company;
    }

    public void setCompany(String company) {
        if(company.isEmpty()) {
            throw new IllegalArgumentException("Company must be set");
        }
        this.company = company;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        if(location.isEmpty() || location.equals(",")) {
            throw new IllegalArgumentException("Location must be set");
        }
        this.location = location;
    }

    public int getCostOfLiving() {
        return costOfLiving;
    }

    public void setCostOfLiving(int costOfLiving) {

        if(costOfLiving == 0) {
            throw new IllegalArgumentException("Cost of living must be set");
        }
        this.costOfLiving = costOfLiving;
    }

    public void setCostOfLiving(String costOfLiving) {
        if(costOfLiving.isEmpty()) {
            throw new IllegalArgumentException("Cost of living must be set");
        }
        try {
            setCostOfLiving(Integer.parseInt(costOfLiving));
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Cost of living must be a number");
        }
    }
    public float getAnnualSalary() {
        return annualSalary;
    }

    public void setAnnualSalary(float annualSalary) {
        if(annualSalary == 0) {
            throw new IllegalArgumentException("Annual salary must be set");
        }
        if(annualSalary < 0) {
            throw new IllegalArgumentException("Annual salary cannot be negative");
        }
        this.annualSalary = annualSalary;
        this.annualSalaryAdjusted = annualSalary / costOfLiving * 100;
    }

    public void setAnnualSalary(String annualSalary) {
        if(annualSalary.isEmpty()) {
            throw new IllegalArgumentException("Annual salary must be set");
        }
        try {
            setAnnualSalary(Float.parseFloat(annualSalary));
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Annual salary must be a number");
        }
    }

    public float getAnnualBonus() {
        return annualBonus;
    }

    public void setAnnualBonus(float annualBonus) {
        if(annualBonus == 0) {
            throw new IllegalArgumentException("Annual bonus must be set");
        }
        if(annualBonus < 0) {
            throw new IllegalArgumentException("Annual bonus cannot be negative");
        }
        this.annualBonus = annualBonus;
        this.annualBonusAdjusted = annualBonus / costOfLiving * 100;
    }

    public void setAnnualBonus(String annualBonus) {
        if(annualBonus.isEmpty()) {
            throw new IllegalArgumentException("Annual bonus must be set");
        }
        try {
            setAnnualBonus(Float.parseFloat(annualBonus));
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Annual bonus must be a number");
        }
    }

    public int getRetirementPercent() {
        return retirementPercent;
    }

    public void setRetirementPercent(int retirementPercent) {
        if(retirementPercent > 100 || retirementPercent < 0) {
            throw new IllegalArgumentException("Retirement percent must be between 0 and 100");
        }
        this.retirementPercent = retirementPercent;
    }

    public void setRetirementPercent(String retirementPercent) {
        if(retirementPercent.isEmpty()) {
            throw new IllegalArgumentException("Retirement Percent must be set");
        } else {
            try {
                setRetirementPercent(Integer.parseInt(retirementPercent));
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("Retirement Percent must be a number");
            }
        }
    }

    public float getRelocationStipend() {
        return relocationStipend;
    }

    public void setRelocationStipend(float relocationStipend) {
        this.relocationStipend = relocationStipend;
    }

    public void setRelocationStipend(String relocationStipend) {
        if(relocationStipend.isEmpty()) {
            throw new IllegalArgumentException("Relocation stipend must be set");
        } else {
            try {
                setRelocationStipend(Float.parseFloat(relocationStipend));
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("Relocation stipend must be a number");
            }
        }
    }

    public float getTrainingFund() {
        return trainingFund;
    }

    public void setTrainingFund(float trainingFund) {
        if (trainingFund > 18000 || trainingFund < 0) {
            throw new IllegalArgumentException("Training fund must be between 0 and 18000");
        }
        this.trainingFund = trainingFund;
    }

    public void setTrainingFund(String trainingFund) {
        if(trainingFund.isEmpty()) {
            throw new IllegalArgumentException("Training fund must be set");
        } else {
            try {
                setTrainingFund(Float.parseFloat(trainingFund));
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("Training fund must be a number");
            }
        }
    }

    public boolean isSelected() {
        return isSelected;
    }

    public void setIsSelected(boolean selected) {
        isSelected = selected;
    }

    public float getAnnualSalaryAdjusted() {
        return annualSalaryAdjusted;
    }

    public void setAnnualSalaryAdjusted(float annualSalaryAdjusted) {
        this.annualSalaryAdjusted = annualSalaryAdjusted;
    }

    public float getAnnualBonusAdjusted() {
        return annualBonusAdjusted;
    }

    public void setAnnualBonusAdjusted(float annualBonusAdjusted) {
        this.annualBonusAdjusted = annualBonusAdjusted;
    }
}