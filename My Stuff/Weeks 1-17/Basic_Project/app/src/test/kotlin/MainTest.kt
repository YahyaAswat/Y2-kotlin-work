import io.kotest.core.spec.style.FreeSpec
import io.kotest.matchers.shouldBe

class optionTest : FreeSpec({
    "Valid Options"{
        validateOption("1") shouldBe 1
        validateOption("2") shouldBe 2
        validateOption("3") shouldBe 3
        validateOption("4") shouldBe 4
    }
    "Invalid Integer Options"{
        validateOption("0") shouldBe -1
        validateOption("5") shouldBe -1
        validateOption("20") shouldBe -1
    }
    "Invalid Data Type for Options"{
        validateOption("q") shouldBe -1
        validateOption("a") shouldBe -1
        validateOption("abbc") shouldBe -1
    }
})