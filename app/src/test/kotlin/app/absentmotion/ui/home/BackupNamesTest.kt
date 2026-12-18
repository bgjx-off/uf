package app.absentmotion.ui.home

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class BackupNamesTest {
    @Test fun onlyTheAppsOwnWeeklyBackupsMayBeReplaced() {
        assertTrue(isWeeklyBackupName("Ultraflow-Backup-weekly-2026-10-22-1030.ufbackup"))
        assertTrue(isWeeklyBackupName("Ultraflow-Backup-weekly-2026-10-22-1030 (1).ufbackup"))
        assertFalse(isWeeklyBackupName("Ultraflow-Backup-2026-10-22-1030.ufbackup"))
        assertFalse(isWeeklyBackupName("AbsentMotion 20261022_101010.mp4"))
        assertFalse(isWeeklyBackupName("holiday.mp4"))
        assertFalse(isWeeklyBackupName(""))
        assertFalse(isWeeklyBackupName(null))
    }
}
