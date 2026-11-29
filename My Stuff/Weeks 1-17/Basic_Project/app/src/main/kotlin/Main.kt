import com.github.ajalt.mordant.terminal.Terminal
import com.github.ajalt.mordant.rendering.TextColors.*
import kotlin.io.path.appendText
import kotlin.io.path.createFile
import kotlin.io.path.exists
import kotlin.io.path.Path
import kotlin.io.path.readLines
import kotlin.system.exitProcess
import java.text.SimpleDateFormat
import java.util.Date


fun main()
{
    val t = Terminal()
    var option = 0

    val filePath = Path("Receipt.txt")
    if (filePath.exists() == false)
    {
        filePath.createFile()
    }

    while (option != 4)
    {
        val strOption = chooseOption()
        option = validateOption(strOption)
        if (option == -1)
        {
            t.println(brightRed("Invalid Option"))
            println("")
            continue
        }
        println("")

        when (option)
        {
            1    -> optionOne(t, filePath)
            2    -> optionTwo(filePath)
            3    -> optionThree(filePath)
            4    -> exitProcess(0)
            else -> continue
        }

    println()
    }
}

fun chooseOption(): String
{
    println("=== Personal Expense Tracker ===")
    println("  1. Add Transaction")
    println("  2. View all Transactions")
    println("  3. View Summary")
    println("  4. Exit")
    print("Choose an option: ")
    val option = readln()

    return option
}

fun validateOption(strOption: String): Int
{
    var option = 0
    try {
        option = strOption.toInt()
    }
    catch(e: NumberFormatException) {
        return -1
    }
    
    if (option !in 1..4)
    {
        return -1
    }

    return option
}

fun optionOne(t: Terminal, filePath: java.nio.file.Path)
{
    println("=== Adding Transaction ===")

    print("Enter Description: ")
    val description = readln()

    var validAmount = false
    var amount = 0.0
    while (validAmount == false)
    {
        print("Enter Amount: $")
        try
        {
            amount = readln().toDouble()
            validAmount = true
        }
        catch(e: NumberFormatException)
        {
            t.println(brightRed("Invalid Amount"))
            println("Amount should just be a number, with no units")
        }
    }
    val sdf = SimpleDateFormat("dd/M/yyyy HH:mm")
    val date = sdf.format(Date())
    println("Date: $date")
    
    filePath.appendText("Description: $description,Amount: $$amount,Date: $date\n")
    println("Transaction Added: Success")

}

fun optionTwo(filePath: java.nio.file.Path)
{
    println("=== View Summary ===")

    val listReceipts = filePath.readLines()

    if (listReceipts.size < 1)
    {
        println("No Transactions Made")
    }
    
    for (receipt in listReceipts)
    {
        var breakdown = receipt.split(',')
        var description = breakdown[0]
        var amount = breakdown[1]
        var date = breakdown[2]
        println(description)
        println(amount)
        println(date)
        println()
    }

}


fun optionThree(filePath: java.nio.file.Path)
{
    println("=== View Summary ===")

    val listAmounts = mutableListOf<Double>()
    val listReceipts = filePath.readLines()
    var amount = 0.0
    
    if (listReceipts.size < 1)
    {
        println("No Transactions Made")
    }

    else
    {
    for (receipt in listReceipts)
    {
        var breakdown = receipt.split(',')
        amount = breakdown[1].split("$")[1].toDouble()
        listAmounts.add(amount)
    }

    println("Number of Transactions:        ${listAmounts.size}")
    println("Average Cost of Transactions:  \$%.2f".format(listAmounts.average()))
    println("Maximum Transaction Cost:      \$${listAmounts.max()}")
    println("Minimum Transaction Cost:      \$${listAmounts.min()}")
    println("Sum of All Transactions:       \$${listAmounts.sum()}")
    }
}
