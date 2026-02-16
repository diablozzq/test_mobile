package edu.gatech.seclass.jobcompare6300;

import org.junit.After;
import org.junit.Before;
import org.junit.Rule;
import org.junit.Test;
import org.junit.rules.ExpectedException;

import static org.junit.Assert.*;

/**
 * Example local unit test, which will execute on the development machine (host).
 *
 * @see <a href="http://d.android.com/tools/testing">Testing documentation</a>
 */
public class UnitTests {
    private JobComparisonManager compareManager;
    private ComparisonAlgorithm jobComparisonAlgo;
    private Job job1;
    private Job job2;

    @Before
    public void setUp() {
        jobComparisonAlgo = new ComparisonAlgorithm();

        job1 = new Job("TestTitle", "TestCompany", "TestCity,TestState",
                1000, 1000, 1000,
                10, 10000, 1000);

        job2 = new Job("TestTitle", "TestCompany", "TestCity,TestState",
                1000, 1000, 1000,
                10, 10000, 1000);
    }

    @After
    public void tearDown() {
        jobComparisonAlgo = null;
        job1 = null;
        job2 = null;
    }

    @Test
    public void testSetJobCompany() {
        Job testJob = new Job();
        testJob.setCompany("Test");
    }

    @Test(expected = IllegalArgumentException.class)
    public void testSetJobCompanyBlank() {
        Job testJob = new Job();
        testJob.setCompany("");
    }

    @Test
    public void testJobScore() {
        assertEquals(2242, job1.calculateJobScore(jobComparisonAlgo), 0.001);
        assertEquals(2242, job2.calculateJobScore(jobComparisonAlgo), 0.001);
    }

    @Test
    public void testJobScore2() {

        Job job3 = new Job("TestTitle3", "TestCompany", "TestCity,TestState",
                1000, 3000, 1000,
                10, 10000, 1000);

        ComparisonAlgorithm jobComparisonAlgo2 = new ComparisonAlgorithm();
        jobComparisonAlgo2.setAnnualSalaryWeight(74);
        jobComparisonAlgo2.setTrainingWeight(83);

        assertEquals(720.8125, job3.calculateJobScore(jobComparisonAlgo2), 0.001);
    }

    @Test
    public void testAdjustedSalary() {
        assertEquals(100, job1.getAnnualSalaryAdjusted(), 0.001);
        assertEquals(100, job2.getAnnualSalaryAdjusted(), 0.001);
    }

    @Test
    public void testAdjustedBonus() {
        assertEquals(100, job1.getAnnualBonusAdjusted(), 0.001);
        assertEquals(100, job2.getAnnualBonusAdjusted(), 0.001);
    }


    @Test(expected = IllegalArgumentException.class)
    public void testJobArgumentAnnualSalaryEmptyString() {
        job1.setAnnualSalary("");
    }

    @Rule
    public ExpectedException exceptionRule = ExpectedException.none();

    @Test
    public void testJobArgumentAnnualSalaryNegative() {
        // Should prevent
        exceptionRule.expect(IllegalArgumentException.class);
        exceptionRule.expectMessage("Annual salary cannot be negative");
        job1.setAnnualSalary(-1);
    }
}