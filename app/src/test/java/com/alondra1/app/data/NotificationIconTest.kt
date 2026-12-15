package com.alondra1.app.data

import android.Manifest
import android.app.NotificationManager
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.alondra1.app.R
import com.alondra1.app.TestApp
import com.alondra1.app.data.notifications.Notifications
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.Shadows.shadowOf
import org.robolectric.annotation.Config
import android.graphics.BitmapFactory
import org.robolectric.annotation.GraphicsMode

/**
 * Reminder notifications carry the Todelora leaves at status-bar size (AL1-SPEC-0028 V04): a dedicated white icon
 * whose leaves fill 20 of 24 dp, not the padded launcher monochrome layer.
 */
@RunWith(AndroidJUnit4::class)
@Config(application = TestApp::class)
@GraphicsMode(GraphicsMode.Mode.NATIVE)
class NotificationIconTest {
    @Test fun remindersUseTheTodeloraStatusIcon() {
        val app = ApplicationProvider.getApplicationContext<TestApp>()
        shadowOf(app).grantPermissions(Manifest.permission.POST_NOTIFICATIONS)
        Notifications.createChannels(app)
        Notifications.show(app, Notifications.CHANNEL_TASKS, 7, "Water the plants", null, "todelora://task/1", private = true)
        val posted = shadowOf(app.getSystemService(NotificationManager::class.java)).getNotification(7)
        assertEquals(R.drawable.ic_stat_todelora, posted.smallIcon.resId)
        assertEquals(R.drawable.ic_stat_todelora, posted.publicVersion.smallIcon.resId)
        assertEquals("Todelora reminder", posted.publicVersion.extras.getString("android.title"))
    }

    @Test fun statusIconIsWhiteLeavesFillingTheLiveArea() {
        for ((density, scale) in listOf("mdpi" to 1.0, "hdpi" to 1.5, "xhdpi" to 2.0, "xxhdpi" to 3.0, "xxxhdpi" to 4.0)) {
            val image = BitmapFactory.decodeFile("src/main/res/drawable-$density/ic_stat_todelora.png")
            val size = Math.round(24 * scale).toInt()
            assertEquals(density, size, image.width)
            assertEquals(density, size, image.height)
            var minX = size; var maxX = -1; var minY = size; var maxY = -1
            for (y in 0 until size) for (x in 0 until size) {
                val argb = image.getPixel(x, y)
                if (argb ushr 24 == 0) continue
                assertEquals("$density ($x,$y) is white", 0xFFFFFF, argb and 0xFFFFFF)
                minX = minOf(minX, x); maxX = maxOf(maxX, x); minY = minOf(minY, y); maxY = maxOf(maxY, y)
            }
            val live = maxOf(maxX - minX + 1, maxY - minY + 1) / scale
            assertTrue("$density: leaves span $live dp", live in 19.0..20.5)
        }
    }
}
