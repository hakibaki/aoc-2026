package days

import org.hamcrest.MatcherAssert.assertThat
import org.hamcrest.core.Is.`is`
import org.junit.jupiter.api.Test

class Day3Test {

    private val day = Day3()

    @Test
    fun testPartOne() {
        assertThat(day.partOne(), `is`(91))
    }

    @Test
    fun testPartOneVariantOne() {
        assertThat(Day3(inputVariant = "1").partOne(), `is`(1))
    }

    @Test
    fun testPartOneVariantTwo() {
        assertThat(Day3(inputVariant = "2").partOne(), `is`(5))
    }

    @Test
    fun testPartTwo() {
        val partTwo = day.partTwo()
        assertThat(partTwo, `is`(196))
    }

    @Test
    fun testPartTwoRotation(){
        assertThat(Day3("rotation1").partTwo(), `is`(5))
    }

    @Test
    fun testPartTwoRotation2(){
        assertThat(Day3("rotation2").partTwo(), `is`(6))
    }
}
