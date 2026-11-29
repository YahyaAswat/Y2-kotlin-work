import com.github.ajalt.mordant.terminal.Terminal
import com.github.ajalt.mordant.rendering.TextColors.*
import kotlin.system.exitProcess
import kotlin.io.path.Path
import kotlin.io.path.readLines
import kotlin.io.path.appendText
import kotlin.io.path.writer

fun main(args: Array<String>)
{
    val t = Terminal()
    if (args.size != 1)
    {
        println(brightRed("Incorrect Parameters"))
        exitProcess(1)
    }

    val arg = args[0]

    if (arg != "Yahya")
    {
        println(brightRed("Invalid User: Hell naw"))
        exitProcess(2)
    } 
    println(brightGreen("Hello, $arg"))

    var option = NULL
    while (option != "q")
    {
        val numOptions = printOptions()
        print("Select an Option: ")
        option = readln()

        if (option !in listOf("1", 1..numOptions))
        {
            println(brightRed("Invalid Option"))
        }
    }
}

fun printOptions(): Int
{
    val numOptions = 1
    println("\t(1) Append to File")
    // println("(2) Over")
    println("\t(q) Quit\n")

    return numOptions
}