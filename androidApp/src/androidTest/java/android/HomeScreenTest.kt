package android


import androidx.compose.ui.graphics.Color
import androidx.compose.ui.test.ExperimentalTestApi
import androidx.compose.ui.test.assertCountEquals
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.hasScrollAction
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onAllNodesWithText
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.onRoot
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollTo
import androidx.compose.ui.test.performTouchInput
import androidx.compose.ui.test.printToLog
import androidx.compose.ui.test.swipeUp
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.elizabeth.contenidoeducativo.android.HomeScreen
import com.elizabeth.contenidoeducativo.android.R
import com.elizabeth.contenidoeducativo.android.SubjectCard
import com.elizabeth.contenidoeducativo.android.data.Subject
import com.elizabeth.contenidoeducativo.android.data.SubjectRepository
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith


@RunWith(AndroidJUnit4::class)
class HomeScreenTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun homeScreen_displaysTitle() {
        composeTestRule.setContent {
            HomeScreen()
        }

        composeTestRule.onNodeWithText("CONTENIDO EDUCATIVO").assertIsDisplayed()

    }


    @Test
    fun subjectCard_clicksOnEnterButton() {
        composeTestRule.setContent {
            SubjectCard(
                subject = Subject(
                    id = "math",
                    name = "Matemáticas",
                    description = "Toca para aprender",
                    iconRes = R.drawable.ic_math,
                    color = Color(0xFF007BFF)
                ),

                )
        }
        composeTestRule.onNodeWithText("Entrar").performClick()
    }

    //Semanticstree
    @Test
    fun debug_printSemanticsTree() {
        composeTestRule.setContent {
            HomeScreen()
        }

        composeTestRule.onRoot().printToLog("HomeScreenTree")

    }

    @Test
    fun subjectList_isDisplayed_afterDataIsLoaded() {

        composeTestRule.setContent {
            HomeScreen()
        }
        composeTestRule.waitUntil(timeoutMillis = 5_000) {
            SubjectRepository.getAvailableSubjects().all { subject ->
                composeTestRule.onAllNodesWithText(subject.name).fetchSemanticsNodes().isNotEmpty()
            }
        }
    }

    @OptIn(ExperimentalTestApi::class)
    @Test
    fun subjectList_loadsWithDelay() {
        composeTestRule.setContent {
            HomeScreen()
        }
        // Obtener materias
        val expectedSubjectCount = SubjectRepository.getAvailableSubjects().size

        //  Le da tiempo a la UI
        composeTestRule.waitUntilNodeCount(
            hasText("Entrar"),
            count = expectedSubjectCount,
            timeoutMillis = 3_000
        )

        // Verifica realmente y compara
        composeTestRule.onAllNodesWithText("Entrar")
            .assertCountEquals(expectedSubjectCount)
    }

    @Test
    fun lazyColumn_displaysSubjectsAndCanScroll() {
        composeTestRule.setContent {
            HomeScreen()
        }
        val subjects = SubjectRepository.getAvailableSubjects()
        assert(subjects.isNotEmpty())
        composeTestRule.onNodeWithText(subjects.first().name).assertIsDisplayed()

        composeTestRule.onNode(hasScrollAction())
            .performTouchInput {
                swipeUp()
            }
        // scroll  último subject
        composeTestRule.onNodeWithText(subjects.last().name).performScrollTo().assertIsDisplayed()
    }

}



