package com.alondra1.app.design

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.alondra1.app.data.settings.ThemeMode

/**
 * Brand tokens: the Todelora design system 1.0.0 (heygenda-strategy design-system/tokens/colors.json; decision D-015,
 * the Windows light and dark palette). Text pairs meet WCAG AA in both themes.
 */
object Brand {
    // Light
    val Page = Color(0xFFF5F8FB) // page
    val Surface = Color(0xFFFFFFFF) // surface
    val Subtle = Color(0xFFEDF3F7) // surface-subtle
    val Hover = Color(0xFFE7EFF5) // hover
    val SelectedLight = Color(0xFFDCE9F3) // selected
    val Text = Color(0xFF23374B) // text
    val Muted = Color(0xFF52687B) // text-muted
    val LineLight = Color(0xFFCCD9E4) // border
    val Link = Color(0xFF2468B5) // link
    val Primary = Color(0xFF2468B5) // brand (white text 5.6:1)
    val WordmarkAccentLight = Color(0xFF2468B5) // wordmark-accent: "lora" of the wordmark
    val DangerLight = Color(0xFFC42B1C) // danger
    val StarLight = Color(0xFFB26A00) // warning: the important star (icon, 3:1)
    val OnBrand = Color(0xFFFFFFFF) // on-brand
    val EventLight = Color(0xFF3657D6) // exception: calendar event marker (light)
    val TaskLight = Color(0xFF16803C) // exception: calendar task marker (light)
    val ProgressLight = Color(0xFF3F55D6) // exception: progress accent (light)

    // Dark
    val Chrome = Color(0xFF141D28) // page
    val Panel = Color(0xFF1B2938) // surface: task cards, panels
    val Row = Color(0xFF223346) // surface-subtle: composer, raised blocks
    val HoverDark = Color(0xFF293E52) // hover
    val Line = Color(0xFF40576B) // border
    val TextDark = Color(0xFFE8EFF5) // text
    val MutedDark = Color(0xFFAEC0D0) // text-muted
    val Accent = Color(0xFFA4C7E4) // link: accent text and selection
    val WordmarkAccent = Color(0xFF69A9EE) // wordmark-accent: "lora" of the wordmark
    val Selected = Color(0xFF304B63) // selected
    val Warm = Color(0xFFF4CDB9) // warm
    val Star = Color(0xFFF2C14E) // warning: the important star
    val Overdue = Color(0xFFFF7A7A) // danger
    val OverdueLight = Color(0xFFC42B1C) // danger (light)
    val AccentStrong = Color(0xFF7589FF) // exception: progress accent (dark)
    val EventColor = Color(0xFF6E8BFF) // exception: calendar event marker (dark)
    val TaskColor = Color(0xFF5FD08A) // exception: calendar task marker (dark)
}

private val DarkColors = darkColorScheme(
    primary = Brand.Accent,
    onPrimary = Brand.Text,
    primaryContainer = Brand.Selected,
    onPrimaryContainer = Brand.TextDark,
    secondary = Brand.Accent,
    onSecondary = Brand.Text,
    secondaryContainer = Brand.Selected,
    onSecondaryContainer = Brand.TextDark,
    tertiary = Brand.Warm,
    background = Brand.Chrome,
    onBackground = Brand.TextDark,
    surface = Brand.Chrome,
    onSurface = Brand.TextDark,
    surfaceVariant = Brand.Row,
    onSurfaceVariant = Brand.MutedDark,
    surfaceContainerLowest = Brand.Chrome,
    surfaceContainerLow = Brand.Panel,
    surfaceContainer = Brand.Panel,
    surfaceContainerHigh = Brand.Row,
    surfaceContainerHighest = Brand.HoverDark,
    outline = Brand.Line,
    outlineVariant = Brand.Line,
    error = Brand.Overdue,
)

private val LightColors = lightColorScheme(
    // Material draws primary both as fills and as text (text buttons, links). The brand color is 4.32:1 as text on the
    // page, so primary is the link color (6.0:1), as DarkColors does; brand fills stay where they are drawn explicitly.
    primary = Brand.Link,
    onPrimary = Brand.OnBrand,
    primaryContainer = Brand.SelectedLight,
    onPrimaryContainer = Brand.Text,
    secondary = Brand.Link,
    secondaryContainer = Brand.Hover,
    onSecondaryContainer = Brand.Text,
    tertiary = Brand.Link,
    background = Brand.Page,
    onBackground = Brand.Text,
    surface = Brand.Page,
    onSurface = Brand.Text,
    surfaceVariant = Brand.Hover,
    onSurfaceVariant = Brand.Muted,
    surfaceContainerLowest = Brand.Surface,
    surfaceContainerLow = Brand.Surface,
    surfaceContainer = Brand.Subtle,
    surfaceContainerHigh = Brand.Hover,
    surfaceContainerHighest = Brand.SelectedLight,
    outline = Brand.LineLight,
    outlineVariant = Brand.LineLight,
    error = Brand.DangerLight,
)

@Immutable
data class Extra(val star: Color, val overdue: Color, val event: Color, val task: Color, val isDark: Boolean, val progress: Color = Brand.AccentStrong)

val LocalExtra = staticCompositionLocalOf { Extra(Brand.Star, Brand.Overdue, Brand.EventColor, Brand.TaskColor, true) }

/** Spacing and shape tokens (4 dp grid, Android UI spec §3.2). Use these instead of ad-hoc values on new screens. */
object Space {
    val xs = 4.dp
    val s = 8.dp
    val m = 12.dp
    val l = 16.dp
    val screen = 20.dp // horizontal screen padding
    val card = 16.dp // inner card padding
    val cardGap = 10.dp // between task cards
    val touch = 48.dp // smallest interactive target
}

object Radius {
    val card = RoundedCornerShape(20.dp)
    val composer = RoundedCornerShape(20.dp)
    val control = RoundedCornerShape(14.dp)
}

/**
 * Manrope (D-046), bundled as static 400/500/600/700 instances (res/font, from heygenda-strategy
 * 04-design/brand/fonts/generated/static; SIL OFL 1.1 in assets/licenses/Manrope-OFL.txt). Android falls back to the
 * system font for any glyph Manrope lacks; sizes stay in sp so the user's font scale applies.
 */
val Manrope = androidx.compose.ui.text.font.FontFamily(
    androidx.compose.ui.text.font.Font(com.alondra1.app.R.font.manrope_regular, FontWeight.Normal),
    androidx.compose.ui.text.font.Font(com.alondra1.app.R.font.manrope_medium, FontWeight.Medium),
    androidx.compose.ui.text.font.Font(com.alondra1.app.R.font.manrope_semibold, FontWeight.SemiBold),
    androidx.compose.ui.text.font.Font(com.alondra1.app.R.font.manrope_bold, FontWeight.Bold),
)

/** Type scale in sp so it follows the user's font size (title 28 semibold, task title 16 medium, metadata 13), in Manrope. */
val AppTypography = androidx.compose.material3.Typography().let { t ->
    fun androidx.compose.ui.text.TextStyle.m() = copy(fontFamily = Manrope)
    t.copy(
        displayLarge = t.displayLarge.m(), displayMedium = t.displayMedium.m(), displaySmall = t.displaySmall.m(),
        headlineLarge = t.headlineLarge.m(), headlineSmall = t.headlineSmall.m(),
        titleLarge = t.titleLarge.m(), titleSmall = t.titleSmall.m(),
        labelLarge = t.labelLarge.m(), labelSmall = t.labelSmall.m(),
        headlineMedium = t.headlineMedium.copy(fontFamily = Manrope, fontSize = 28.sp, lineHeight = 34.sp, fontWeight = FontWeight.SemiBold),
        titleMedium = t.titleMedium.copy(fontFamily = Manrope, fontSize = 16.sp, lineHeight = 22.sp, fontWeight = FontWeight.Medium),
        bodyLarge = t.bodyLarge.copy(fontFamily = Manrope, fontSize = 16.sp, lineHeight = 22.sp),
        bodyMedium = t.bodyMedium.copy(fontFamily = Manrope, fontSize = 14.sp, lineHeight = 20.sp),
        bodySmall = t.bodySmall.copy(fontFamily = Manrope, fontSize = 13.sp, lineHeight = 18.sp),
        labelMedium = t.labelMedium.copy(fontFamily = Manrope, fontSize = 12.sp, lineHeight = 16.sp, fontWeight = FontWeight.Medium),
    )
}

@Composable
fun HeyGendaTheme(mode: ThemeMode = ThemeMode.DARK, content: @Composable () -> Unit) {
    val dark = when (mode) {
        ThemeMode.SYSTEM -> isSystemInDarkTheme()
        ThemeMode.LIGHT -> false
        ThemeMode.DARK -> true
    }
    val extra = if (dark) Extra(Brand.Star, Brand.Overdue, Brand.EventColor, Brand.TaskColor, true)
    else Extra(Brand.StarLight, Brand.OverdueLight, Brand.EventLight, Brand.TaskLight, false, progress = Brand.ProgressLight)
    // Status and navigation bar icons follow the app theme, not the system one (spec §3.3: readable over the app).
    val view = androidx.compose.ui.platform.LocalView.current
    if (!view.isInEditMode) {
        androidx.compose.runtime.SideEffect {
            (view.context as? android.app.Activity)?.window?.let { window ->
                androidx.core.view.WindowCompat.getInsetsController(window, view).apply {
                    isAppearanceLightStatusBars = !dark
                    isAppearanceLightNavigationBars = !dark
                }
            }
        }
    }
    androidx.compose.runtime.CompositionLocalProvider(LocalExtra provides extra) {
        MaterialTheme(
            colorScheme = if (dark) DarkColors else LightColors,
            typography = AppTypography,
            shapes = Shapes(
                small = RoundedCornerShape(12.dp),
                medium = RoundedCornerShape(16.dp),
                large = RoundedCornerShape(22.dp),
            ),
            content = content,
        )
    }
}
