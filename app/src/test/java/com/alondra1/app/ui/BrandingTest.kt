package com.alondra1.app.ui

import androidx.activity.ComponentActivity
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.SemanticsProperties
import androidx.compose.ui.semantics.getOrNull
import androidx.compose.ui.test.ExperimentalTestApi
import androidx.compose.ui.test.hasTestTag
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import androidx.compose.ui.unit.dp
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.alondra1.app.TestApp
import com.alondra1.app.TestSupport
import com.alondra1.app.data.settings.ThemeMode
import com.alondra1.app.design.Brand
import com.alondra1.app.navigation.HeyGendaRoot
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.annotation.Config

/**
 * Branding in the app (D-046, AL1-SPEC-0028 V04): compact headers show the lowercase two-tone text wordmark and no
 * symbol, in Manrope SemiBold inside the 48 dp header row; "tode" uses the primary text token and "lora" the
 * wordmark-accent token of each theme, spoken as "Todelora". The approved leaves stay on the welcome screen.
 */
@OptIn(ExperimentalTestApi::class)
@RunWith(AndroidJUnit4::class)
@Config(application = TestApp::class, qualifiers = "w360dp-h640dp")
class BrandingTest {
    @get:Rule val rule = createAndroidComposeRule<ComponentActivity>()

    private fun count(tag: String) = rule.onAllNodes(hasTestTag(tag)).fetchSemanticsNodes().size

    @Test fun welcomeShowsTheLeavesWithTheirName() {
        rule.setContent { HeyGendaRoot(TestSupport.container()) }
        rule.waitUntilAtLeastOneExists(hasTestTag("startEmpty"), 5_000)
        val symbol = rule.onNodeWithTag("brandSymbol").fetchSemanticsNode()
        assertEquals(listOf("Todelora logo: two blue leaves"), symbol.config.getOrNull(SemanticsProperties.ContentDescription))
    }

    @Test fun compactHeadersShowTheLowercaseTwoToneWordmarkAndNoSymbol() {
        val c = TestSupport.container()
        runBlocking { c.settings.setOnboardingComplete() }
        rule.setContent { HeyGendaRoot(c) }
        for (tab in listOf("My Day", "Planned", "Lists")) {
            rule.waitUntilAtLeastOneExists(hasTestTag("tab:$tab"), 5_000)
            rule.onNodeWithTag("tab:$tab").performClick()
            rule.waitUntilAtLeastOneExists(hasTestTag("wordmark"), 5_000)
            rule.waitForIdle()
            for ((mode, hey, genda) in listOf(
                Triple(ThemeMode.LIGHT, Brand.Text, Brand.WordmarkAccentLight),
                Triple(ThemeMode.DARK, Brand.TextDark, Brand.WordmarkAccent),
            )) {
                runBlocking { c.settings.setTheme(mode) }
                rule.waitForIdle()
                assertEquals("$tab: one wordmark", 1, count("wordmark"))
                assertEquals("$tab: no symbol in the header", 0, count("brandSymbol"))
                val node = rule.onNodeWithTag("wordmark").fetchSemanticsNode()
                val text = node.config.getOrNull(SemanticsProperties.Text)!!.single()
                assertEquals("todelora", text.text)
                assertEquals(listOf("Todelora"), node.config.getOrNull(SemanticsProperties.ContentDescription))
                fun colorOf(word: String): Color {
                    val start = text.text.indexOf(word)
                    return text.spanStyles.single { it.start <= start && it.end >= start + word.length }.item.color
                }
                assertEquals("$tab $mode: tode", hey, colorOf("tode"))
                assertEquals("$tab $mode: lora", genda, colorOf("lora"))
                // The header row keeps its 48 dp height: the wordmark fits inside it.
                val height = node.boundsInRoot.height / rule.density.density
                assertTrue("$tab: wordmark is $height dp tall", height <= 48f)
            }
        }
    }

    @Test
    @Config(fontScale = 2.0f)
    fun theWordmarkFitsTheHeaderRowAtTheLargestFont() {
        val c = TestSupport.container()
        runBlocking { c.settings.setOnboardingComplete() }
        rule.setContent { HeyGendaRoot(c) }
        rule.waitUntilAtLeastOneExists(hasTestTag("wordmark"), 5_000)
        val height = rule.onNodeWithTag("wordmark").fetchSemanticsNode().boundsInRoot.height
        assertTrue("wordmark ${height / rule.density.density} dp", height <= with(rule.density) { 48.dp.toPx() })
    }
}
