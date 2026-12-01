package moe.ouom.neriplayer.ui.screen.tab.library

import moe.ouom.neriplayer.data.model.settings.navigation.DEFAULT_LIBRARY_TAB
import moe.ouom.neriplayer.data.model.settings.navigation.LIBRARY_TAB_CHOICES
import org.junit.Assert.assertEquals
import org.junit.Test

class LibraryDefaultTabTest {
    @Test
    fun `selectable tabs match the registered storage values`() {
        listOf(false, true).forEach { international ->
            assertEquals(
                LIBRARY_TAB_CHOICES,
                libraryTabDisplayOrder(international).map { it.storageValue }.toSet()
            )
        }
        assertEquals(DEFAULT_LIBRARY_TAB, LibraryTab.LOCAL.storageValue)
    }

    @Test
    fun `stored value resolves to its tab`() {
        assertEquals(LibraryTab.NETEASE, resolveDefaultLibraryTab("netease"))
        assertEquals(LibraryTab.MY_MUSIC, resolveDefaultLibraryTab("my_music"))
        assertEquals(LibraryTab.BILI, resolveDefaultLibraryTab("bili"))
    }

    @Test
    fun `missing unknown and hidden tabs fall back to local`() {
        assertEquals(LibraryTab.LOCAL, resolveDefaultLibraryTab(null))
        assertEquals(LibraryTab.LOCAL, resolveDefaultLibraryTab(""))
        assertEquals(LibraryTab.LOCAL, resolveDefaultLibraryTab("neteasealbum"))
        assertEquals(
            LibraryTab.LOCAL,
            resolveDefaultLibraryTab(
                "ytmusic",
                libraryTabDisplayOrder(isInternational = false, youtubeEnabled = false)
            )
        )
    }
}
