package moe.ouom.neriplayer.ui.component.playback

import org.junit.Assert.assertEquals
import org.junit.Test

class SleepTimerMinutesAdjustTest {
    @Test
    fun `fine tuning moves the countdown by a single minute`() {
        assertEquals(31f, adjustSleepTimerMinutes(30f, 1), 0f)
        assertEquals(29f, adjustSleepTimerMinutes(30f, -1), 0f)
    }

    @Test
    fun `fine tuning stays within the supported range`() {
        assertEquals(1f, adjustSleepTimerMinutes(1f, -1), 0f)
        assertEquals(4f, adjustSleepTimerMinutes(5f, -1), 0f)
        assertEquals(120f, adjustSleepTimerMinutes(120f, 1), 0f)
    }

    @Test
    fun `dragging the slider snaps to the nearest five minutes`() {
        assertEquals(30f, snapSleepTimerMinutes(32.4f), 0f)
        assertEquals(35f, snapSleepTimerMinutes(32.6f), 0f)
        assertEquals(5f, snapSleepTimerMinutes(5f), 0f)
        assertEquals(120f, snapSleepTimerMinutes(120f), 0f)
    }
}
