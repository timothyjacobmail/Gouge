package com.example.installlock

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class PlayStoreSessionTest {
    @Test fun eachDepartureStartsOneMinuteAndStayingInsideHasNoTimeLimit() {
        val session = PlayStoreSession()
        session.begin(0)
        assertTrue(session.observe(true, 100))
        assertTrue(session.observe(true, 300_000))
        assertTrue(session.observe(false, 301_000))
        assertTrue(session.observe(true, 360_999))
        assertTrue(session.observe(false, 400_000))
        assertTrue(session.observe(false, 459_999))
        assertFalse(session.observe(true, 460_000))
    }
}
