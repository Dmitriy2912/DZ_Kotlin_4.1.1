package ru.netology

fun main(){
    val a = plataVK("Visa", 70_000, 0)
    println(a)
    val a2 = plataVK("Maestro", 80_000, 0)
    println(a2)
}



fun plataVK(card: String, amountOfTransfers: Int, amount: Int) = when {
    amount > 150_000 -> {
        "Daily limit" /*Суточный лимит*/
    }

    amountOfTransfers + amount > 600_000.0 -> {
        "Monthly limit exceeded" /* Превышен месячный лимит */
    }

    card == "MasterCard" -> {
        if (amountOfTransfers + amount + 300 > 75_000) {
            val fee = amountOfTransfers * 0.006 + 20.0
            "$card commission $fee rub."
        } else {
            0
        }
    }

    card == "Maestro" -> {
        if (amountOfTransfers + amount + 300 > 75_000) {
            val fee1 = amountOfTransfers * 0.006 + 20.0
            "$card commission $fee1 rub."
        } else {
            0
        }
    }

    card == "Visa" -> {
        val free = amountOfTransfers * 0.0075
        val free2 = if (free < 35) 35.0 else free
        "$card commission $free2"
    }

    card == "Mir" -> {
        val free1 = amountOfTransfers * 0.0075
        val free21 = if (free1 < 35) 35.0 else free1
        "$card commission $free21"
    }

    card == "VK Pay" -> "$card commission-free"


    else -> "Unknown type: $card"
}


