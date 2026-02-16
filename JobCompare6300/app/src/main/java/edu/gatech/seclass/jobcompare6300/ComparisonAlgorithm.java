package edu.gatech.seclass.jobcompare6300;

public class ComparisonAlgorithm {
    // Moved to private instance
    // This allows easier testing
    // Using getters / setters pushes validation logic into this class instead of everywhere else
    // Since the settings are saved to the database anyways - the database is always the source of truth
    // Should refresh database settings when resuming
    private int annualSalaryWeight = 1;
    private int annualBonusWeight = 1;
    private int retirementWeight = 1;
    private int relocationWeight = 1;
    private int trainingWeight = 1;

    public ComparisonAlgorithm() {
    }

    public int getAnnualSalaryWeight() {
        return annualSalaryWeight;
    }

    public void setAnnualSalaryWeight(int annualSalaryWeight) {
        this.annualSalaryWeight = annualSalaryWeight;
    }

    public void setAnnualSalaryWeight(String annualSalaryWeight) {
        try {
            setAnnualSalaryWeight(Integer.parseInt(annualSalaryWeight));
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Annual salary weight must be a number");
        }
    }

    public int getAnnualBonusWeight() {
        return annualBonusWeight;
    }

    public void setAnnualBonusWeight(int annualBonusWeight) {
        this.annualBonusWeight = annualBonusWeight;
    }

    public void setAnnualBonusWeight(String annualBonusWeight) {
        try {
            setAnnualBonusWeight(Integer.parseInt(annualBonusWeight));
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Annual bonus weight must be a number");
        }
    }

    public int getRetirementWeight() {
        return retirementWeight;
    }

    public void setRetirementWeight(int retirementWeight) {
        this.retirementWeight = retirementWeight;
    }

    public void setRetirementWeight(String retirementWeight) {
        try {
            setRetirementWeight(Integer.parseInt(retirementWeight));
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Retirement weight must be a number");
        }
    }

    public int getRelocationWeight() {
        return relocationWeight;
    }

    public void setRelocationWeight(int relocationWeight) {
        this.relocationWeight = relocationWeight;
    }

    public void setRelocationWeight(String relocationWeight) {
        try {
            setRelocationWeight(Integer.parseInt(relocationWeight));
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Relocation weight must be a number");
        }
    }

    public int getTrainingWeight() {
        return trainingWeight;
    }

    public void setTrainingWeight(int trainingWeight) {
        this.trainingWeight = trainingWeight;
    }

    public void setTrainingWeight(String trainingWeight) {
        try {
            setTrainingWeight(Integer.parseInt(trainingWeight));
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Training weight must be a number");
        }
    }

}
