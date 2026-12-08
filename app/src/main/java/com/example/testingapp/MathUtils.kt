package com.example.testingapp

class MathUtils {
// Penjumlahan dua bilangan bulat
    fun add(a: Int, b: Int): Int {return a + b}
// Pengurangan, perkalian, dan pembagian aman
    fun subtract(a: Int, b: Int): Int = a - b

    fun multiply(a: Int, b: Int): Int = a * b

    fun divide(a: Int, b: Int): Double {if (b == 0)
    {throw IllegalArgumentException("Pembagi tidak boleh bernilai nol (0)")}
        return a.toDouble() / b.toDouble()
    }

    // Validasi dan konversi input teks dari form kalkulator
    fun parseAndAdd(inputA: String, inputB: String): Int {

        val numA = inputA.trim().toIntOrNull()
        ?:throw NumberFormatException("Input pertama bukan angka valid")

        val numB = inputB.trim().toIntOrNull()
        ?:throw NumberFormatException("Input kedua bukan angka valid")

        return add(numA, numB)
    }
}
