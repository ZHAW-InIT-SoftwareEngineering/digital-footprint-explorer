package ch.zhaw.digitalfootprintexplorer.study

import kotlinx.datetime.LocalDate
import kotlin.test.Test
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class StudyUploadTest {

    private val uploadDay = LocalDate(2026, 12, 29)

    @Test
    fun notDueBeforeTheUploadDay() =
        assertFalse(StudyUpload.isDue(LocalDate(2026, 12, 28), uploadDay, doneFor = null, dayBeforeStored = true))

    @Test
    fun notDueOnTheUploadDayWhileTheDayBeforeIsMissing() =
        assertFalse(StudyUpload.isDue(uploadDay, uploadDay, doneFor = null, dayBeforeStored = false))

    @Test
    fun dueOnTheUploadDayOnceTheDayBeforeIsStored() =
        assertTrue(StudyUpload.isDue(uploadDay, uploadDay, doneFor = null, dayBeforeStored = true))

    @Test
    fun fallbackFromTheDayAfterWithoutTheDayBefore() =
        assertTrue(StudyUpload.isDue(LocalDate(2026, 12, 30), uploadDay, doneFor = null, dayBeforeStored = false))

    @Test
    fun stillDueLaterIfItHasNotWorkedYet() =
        assertTrue(StudyUpload.isDue(LocalDate(2027, 1, 5), uploadDay, doneFor = null, dayBeforeStored = true))

    @Test
    fun notDueAgainAfterASuccessfulUpload() =
        assertFalse(StudyUpload.isDue(LocalDate(2026, 12, 30), uploadDay, doneFor = uploadDay, dayBeforeStored = true))

    @Test
    fun aNewUploadDayInTheConfigStartsANewUpload() =
        assertTrue(StudyUpload.isDue(LocalDate(2027, 1, 10), LocalDate(2027, 1, 10), doneFor = uploadDay, dayBeforeStored = true))
}
