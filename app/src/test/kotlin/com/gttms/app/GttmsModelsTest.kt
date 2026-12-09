package com.gttms.app

import com.gttms.app.model.SampleGttmsData
import org.junit.Assert.assertEquals
import org.junit.Test

class GttmsModelsTest {
    @Test
    fun sampleData_hasSevenDaysAndFiveStops() {
        assertEquals(7, SampleGttmsData.weekSchedule.size)
        assertEquals(5, SampleGttmsData.routeAStops.size)
        assertEquals("C", SampleGttmsData.routeAStops[2].code)
    }
}
