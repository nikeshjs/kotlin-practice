import kotlin.math.roundToInt

fun main(){
    var loyaltyPoints = 120
    val vatRate = 0.13
    val discountRate = 0.1
    val headphoneQuantity = 2
    val cableQuantity = 3
    val totalHeadphonePrice = 1500*headphoneQuantity
    val hundredRsHeadphone = totalHeadphonePrice/100
    val totalCablePrice = 250*cableQuantity
    val hundredRsCable = (totalCablePrice/100.0).roundToInt()

    println("---------Summary of your cart----------")
    println("Item \t\t Quantity \t\t Amount")
    println("Headphone \t\t $headphoneQuantity \t\t\t $totalHeadphonePrice")
    println("Cable \t\t\t $cableQuantity \t\t\t $totalCablePrice")
    val totalPrice = (totalHeadphonePrice) + (totalCablePrice)
    println("Total amount: $totalPrice")
    println("Discount: ${discountRate*100}%")
    println("VAT: ${vatRate*100}%")
    val finalAmount = (totalPrice - (discountRate*totalPrice)) + ((totalPrice - (discountRate*totalPrice))*vatRate)
    println("Final amount: $finalAmount")
    println("Loyalty points: ${loyaltyPoints + hundredRsCable + hundredRsHeadphone}")
}
/*
This code had following new concepts:
1. roundToInt() method
2. Claude gave this code 6/10. The correct code is in your chat history.
 */