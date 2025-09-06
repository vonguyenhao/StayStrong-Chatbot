/**
 * Instrumented test class for verifying the line count functionality in the MainActivity.
 * 
 * <p>This test simulates the following user actions:
 * <ul>
 *   <li>Selects "IT Support" from a dropdown menu.</li>
 *   <li>Logs in by clicking the logon button.</li>
 *   <li>Enters the number "3" into the input field for number of views.</li>
 *   <li>Clicks the generate button to create views.</li>
 *   <li>Asserts that the LinearLayout with id 'll' contains exactly 3 child views.</li>
 * </ul>
 * 
 * <p>Uses Espresso for UI interactions and assertions.
 */
package com.example.week_5;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.matcher.RootMatchers.isPlatformPopup;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.matcher.ViewMatchers.withText;
import static org.hamcrest.Matchers.is;
import static org.junit.Assert.assertThat;
import static androidx.test.espresso.action.ViewActions.replaceText;
import static androidx.test.espresso.action.ViewActions.closeSoftKeyboard;
import static org.hamcrest.Matchers.is;


import android.widget.LinearLayout;

import androidx.test.ext.junit.rules.ActivityScenarioRule;
import androidx.test.ext.junit.runners.AndroidJUnit4;

import org.junit.Rule;
import org.junit.Test;
import org.junit.runner.RunWith;

@RunWith(AndroidJUnit4.class)
public class LineCountTest {

    @Rule
    public ActivityScenarioRule<MainActivity> rule =
            new ActivityScenarioRule<>(MainActivity.class);

    @Test
    public void generatedLines_match_expectedCount() {
        // Select IT Support
        onView(withId(R.id.cmbUser)).perform(click());
        onView(withText("IT Support")).inRoot(isPlatformPopup()).perform(click());

        // Log in
        onView(withId(R.id.btnLogon)).perform(click());

        // Type "3" into the input (txtNoofViews)
        onView(withId(R.id.txtNoofViews)).perform(replaceText("3"), closeSoftKeyboard());

        // Generate views
        onView(withId(R.id.btnGenerate)).perform(click());

        // Check number of children
        rule.getScenario().onActivity(activity -> {
            LinearLayout ll = activity.findViewById(R.id.ll);
            assertThat(ll.getChildCount(), is(3));
        });
    }
}

