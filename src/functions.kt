fun addition(a:Int, b: Int): Int = a + b
//If the function body has one line, it can be used as an expression.

fun percentage(obtainedMarks:Double, totalMarks:Double): Double{
    val calculation = (obtainedMarks/totalMarks)*100
    return calculation
}

fun main(){
    println(addition(2,5))
    val obtainedPercentage = percentage(641.5,750.0)
    println("Obtained percentage is $obtainedPercentage")

}

//Variables can also store functions directly.