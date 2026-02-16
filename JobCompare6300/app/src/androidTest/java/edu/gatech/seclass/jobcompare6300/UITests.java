package edu.gatech.seclass.jobcompare6300;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.clearText;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.action.ViewActions.replaceText;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.hasErrorText;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.matcher.ViewMatchers.withText;

import android.content.Context;

import androidx.test.core.app.ActivityScenario;
import androidx.test.espresso.Espresso;
import androidx.test.ext.junit.rules.ActivityScenarioRule;
import androidx.test.platform.app.InstrumentationRegistry;
import androidx.test.ext.junit.runners.AndroidJUnit4;

import org.junit.Rule;
import org.junit.Test;
import org.junit.runner.RunWith;

import static org.junit.Assert.*;

/**
 * Instrumented test, which will execute on an Android device.
 *
 * @see <a href="http://d.android.com/tools/testing">Testing documentation</a>
 */
@RunWith(AndroidJUnit4.class)
public class UITests {
    @Test
    public void useAppContext() {
        // Context of the app under test.
        Context appContext = InstrumentationRegistry.getInstrumentation().getTargetContext();
        assertEquals("edu.gatech.seclass.jobcompare6300", appContext.getPackageName());
    }

    @Rule
    public ActivityScenarioRule<JobCurrentScreen> tActivityRule = new ActivityScenarioRule<>(JobCurrentScreen.class);

    @Test
    public void InputInvalidJobCurrentScreen() {
        onView(withId(R.id.curTitleID)).perform(clearText(), replaceText(""));
        onView(withId(R.id.curCompanyID)).perform(clearText(), replaceText(""));
        onView(withId(R.id.curCityID)).perform(clearText(), replaceText(""));
        onView(withId(R.id.curStateID)).perform(clearText(), replaceText(""));
        onView(withId(R.id.curCostID)).perform(clearText(), replaceText(""));
        onView(withId(R.id.curSalaryID)).perform(clearText(), replaceText(""));
        onView(withId(R.id.curBonusID)).perform(clearText(), replaceText(""));
        onView(withId(R.id.curRetireID)).perform(clearText(), replaceText("1000"));
        onView(withId(R.id.curRelocID)).perform(clearText(), replaceText(""));
        onView(withId(R.id.curTrainID)).perform(clearText(), replaceText("20000"));
        Espresso.closeSoftKeyboard();
        onView(withId(R.id.saveCurButtonID)).perform(click());
        onView(withId(R.id.curTitleID)).check(matches(hasErrorText("Title must be set")));
        onView(withId(R.id.curTitleID)).check(matches(withText("")));
        onView(withId(R.id.curRetireID)).check(matches(hasErrorText("Retirement percent must be between 0 and 100")));
        onView(withId(R.id.curRetireID)).check(matches(withText("1000")));
        onView(withId(R.id.curTrainID)).check(matches(hasErrorText("Training fund must be between 0 and 18000")));
        onView(withId(R.id.curTrainID)).check(matches(withText("20000")));
    }
}