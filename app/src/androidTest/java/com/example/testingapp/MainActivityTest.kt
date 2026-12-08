package com.example.testingapp

import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.click
import androidx.test.espresso.action.ViewActions.closeSoftKeyboard
import androidx.test.espresso.action.ViewActions.typeText
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers.isDisplayed
import androidx.test.espresso.matcher.ViewMatchers.withId
import androidx.test.espresso.matcher.ViewMatchers.withText
import androidx.test.ext.junit.rules.ActivityScenarioRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class MainActivityTest {

    // WAJIB: Meluncurkan MainActivity otomatis sebelum setiap metode @Test
    @get:Rule
    val activityRule = ActivityScenarioRule(MainActivity::class.java)

    @Test
    fun testButtonClickDisplaysMessage() {
        // 1. Temukan tombol berdasarkan ID dan klik
        onView(withId(R.id.submit_button)).perform(click())

        // 2. Periksa apakah TextView 'message' tampil dan berisi "Success!"
        onView(withId(R.id.message))
            .check(matches(isDisplayed()))
            .check(matches(withText("Success!")))
    }

    @Test
    fun testInputNameAndSubmitDisplaysGreeting() {
        onView(withId(R.id.input_name)).perform(
            typeText("Budi"),
            closeSoftKeyboard(),
        )
        onView(withId(R.id.submit_button)).perform(click())
        onView(withId(R.id.message)).check(matches(withText("Success! Halo, Budi")))
    }
}