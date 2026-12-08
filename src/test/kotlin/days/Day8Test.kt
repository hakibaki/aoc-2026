package days

import org.hamcrest.MatcherAssert.assertThat
import org.hamcrest.core.Is.`is`
import org.junit.jupiter.api.Test

class Day8Test {

    private val day = Day8()

    @Test
    fun testPartOne() {
        assertThat(day.partOne(), `is`("dceacbed"))
    }

    @Test
    fun testPartTwo() {
        assertThat(day.partTwo(), `is`("edebcaac"))
    }
}
