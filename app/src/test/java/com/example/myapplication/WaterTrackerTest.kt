package com.example.myapplication

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import com.example.myapplication.ui.theme.MyApplicationTheme
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk =[34])
class WaterTrackerTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun waterTracker_buttonsAndStreakTest() {
        composeTestRule.setContent {
            MyApplicationTheme {
                WaterTracker()
            }
        }

        val addButton = composeTestRule.onNodeWithText("+250 мл")
        val finishDayButton = composeTestRule.onNodeWithText("Завершить день")

        // 1. Проверяем наличие кнопок и начальный текст
        addButton.assertIsDisplayed()
        finishDayButton.assertIsDisplayed()
        composeTestRule.onNodeWithText("0 мл").assertIsDisplayed()
        composeTestRule.onNodeWithText("Дней подряд (>= 1500 мл): 0").assertIsDisplayed()

        // 2. Набираем 1500 мл (6 нажатий по +250 мл)
        repeat(6) {
            addButton.performClick()
        }
        composeTestRule.onNodeWithText("1500 мл").assertIsDisplayed()

        // 3. Завершаем день — счётчик дней увеличивается до 1, вода сбрасывается
        finishDayButton.performClick()
        composeTestRule.onNodeWithText("0 мл").assertIsDisplayed()
        composeTestRule.onNodeWithText("Дней подряд (>= 1500 мл): 1").assertIsDisplayed()

        // 4. Набираем меньше 1500 мл и завершаем день — счётчик дней обнуляется
        addButton.performClick()
        finishDayButton.performClick()
        composeTestRule.onNodeWithText("Дней подряд (>= 1500 мл): 0").assertIsDisplayed()
    }
}
