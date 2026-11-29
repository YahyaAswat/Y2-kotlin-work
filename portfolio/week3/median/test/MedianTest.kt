// COMP2850 Portfolio: Week 3
// Tests for median()

import io.kotest.core.spec.style.FreeSpec
import io.kotest.assertions.throwables.shouldThrow
import io.kotest.matchers.shouldBe
import io.kotest.matchers.floats.plusOrMinus

const val tolerance = 0.000001f

@Suppress("Unused")
class MedianTest : FreeSpec({
    "Exception when size=0" {
        shouldThrow<IllegalArgumentException> {
            median(listOf())
        }
    }

    // Write four more tests here
    "List of {1.0} is correct"{
        val list = listOf(1.0f)
        median(list) shouldBe (1.0f plusOrMinus tolerance)
    }
    // Testing With List of Size 1

    "List of {5.0, 2.0} is correct"{
        val list = listOf(5.0f, 2.0f)
        median(list) shouldBe (3.5f plusOrMinus tolerance)
    }
    // Testing With List of Size 2. Ordering is tested


    "List of {5.0, 2.0, 10.0} is correct"{
        val list = listOf(5.0f, 2.0f, 10.0f)
        median(list) shouldBe (5.0f plusOrMinus tolerance)
    }
    // Testing With List of Size 3. Ordering is tested

    
    "List of {10.0, 5.0, 2.0, 1.0} is correct"{
        val list = listOf(10.0f, 5.0f, 2.0f, 1.0f)
        median(list) shouldBe (3.5f plusOrMinus tolerance)
    }
    // Testing With List of Size 4. Ordering is tested
})
