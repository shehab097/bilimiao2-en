package com.a10miaomiao.bilimiao.comm.db

import com.a10miaomiao.bilimiao.comm.entity.filter.FilterBackupInfo
import com.a10miaomiao.bilimiao.comm.entity.filter.FilterBackupSelection
import com.a10miaomiao.bilimiao.comm.entity.filter.FilterBackupUpper
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class FilterImportPreviewTest {

    @Test
    fun summaryShowsAllNonZeroParts() {
        val preview = FilterImportPreview(
            total = 20,
            importable = 15,
            duplicated = 3,
            existCount = 2,
        )
        assertEquals("20 total, 15 importable, 3 duplicate, 2 already exist", preview.summary())
    }

    @Test
    fun summaryHidesZeroParts() {
        val preview = FilterImportPreview(
            total = 10,
            importable = 10,
            duplicated = 0,
            existCount = 0,
        )
        val text = preview.summary()
        assertEquals("10 total, 10 importable", text)
        assertTrue("Zero items should not appear", "duplicate" !in text)
        assertTrue("Zero items should not appear", "already exist" !in text)
    }

    @Test
    fun summaryWhenNothingSelectable() {
        assertEquals("Nothing to import", FilterImportPreview().summary())
    }

    @Test
    fun summaryMentionsUppersWithoutUid() {
        val preview = FilterImportPreview(
            total = 5,
            importable = 5,
            skippedUppers = 2,
        )
        assertEquals("5 total, 5 importable, 2 missing UID (skipped)", preview.summary())
    }

    @Test
    fun selectedKeepsOnlyCheckedCategories() {
        val backup = FilterBackupInfo(
            exportedAt = "2026-01-01T00:00:00Z",
            filterWords = listOf("广告"),
            filterUppers = listOf(FilterBackupUpper(42L, "某UP主")),
            filterTags = listOf("兰兰"),
        )

        val onlyWords = backup.selected(
            FilterBackupSelection(includeWords = true, includeUppers = false, includeTags = false)
        )
        assertEquals(listOf("广告"), onlyWords.filterWords)
        assertTrue(onlyWords.filterUppers.isEmpty())
        assertTrue(onlyWords.filterTags.isEmpty())
        assertEquals("导出时间要保留", "2026-01-01T00:00:00Z", onlyWords.exportedAt)

        val onlyUppersAndTags = backup.selected(
            FilterBackupSelection(includeWords = false, includeUppers = true, includeTags = true)
        )
        assertTrue(onlyUppersAndTags.filterWords.isEmpty())
        assertEquals(1, onlyUppersAndTags.filterUppers.size)
        assertEquals(1, onlyUppersAndTags.filterTags.size)
    }

    @Test
    fun emptySelectionIsDetected() {
        assertTrue(
            FilterBackupSelection(
                includeWords = false,
                includeUppers = false,
                includeTags = false,
            ).isEmpty
        )
        assertTrue(!FilterBackupSelection.All.isEmpty)
    }
}
