package com.weather.app

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.test.ext.junit4.runners.AndroidJUnit4
import com.weather.app.presentation.MainActivity
import dagger.hilt.android.testing.HiltAndroidRule
import dagger.hilt.android.testing.HiltAndroidTest
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

/**
 * Espresso/Compose UI tests for the main weather screen.
 * Uses HiltAndroidTest to inject real or fake dependencies.
 *
 * NOTE: These tests require a connected device or emulator to run.
 */
@HiltAndroidTest
@RunWith(AndroidJUnit4::class)
class WeatherScreenTest {

    @get:Rule(order = 0)
    val hiltRule = HiltAndroidRule(this)

    @get:Rule(order = 1)
    val composeTestRule = createAndroidComposeRule<MainActivity>()

    @Before
    fun setUp() {
        hiltRule.inject()
    }

    @Test
    fun searchBar_isDisplayedOnLaunch() {
        composeTestRule
            .onNodeWithText("Enter city name...")
            .assertIsDisplayed()
    }

    @Test
    fun appTitle_isDisplayed() {
        composeTestRule
            .onNodeWithText("Weather")
            .assertIsDisplayed()
    }

    @Test
    fun typingInSearchBar_updatesText() {
        composeTestRule
            .onNodeWithText("Enter city name...")
            .performTextInput("Columbus")

        composeTestRule
            .onNodeWithText("Columbus")
            .assertIsDisplayed()
    }

    @Test
    fun clearButton_appearsAfterTyping() {
        composeTestRule
            .onNodeWithText("Enter city name...")
            .performTextInput("Columbus")

        // Clear button should appear once text is entered
        composeTestRule
            .onNodeWithContentDescription("Clear search")
            .assertIsDisplayed()
    }

    @Test
    fun locationButton_isDisplayed() {
        composeTestRule
            .onNodeWithContentDescription("Use current location")
            .assertIsDisplayed()
    }

    @Test
    fun emptyState_isShownOnFirstLaunch() {
        // If no prior city was saved, the empty state prompt should show
        composeTestRule
            .onNodeWithText("Search for a city to see the weather")
            .assertExists() // May or may not be visible depending on auto-location
    }
}
