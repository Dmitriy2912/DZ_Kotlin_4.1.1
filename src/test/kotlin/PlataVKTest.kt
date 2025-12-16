import org.junit.Assert.*
import org.junit.Test
import kotlin.test.assertEquals

class PlataVKTest {
    @Test
    fun plataVK() {
        val card = "Maestro"
        val amountOfTransfers = 80_000
        val amount = 0



        val a = ru.netology.plataVK(card, amountOfTransfers, amount)

        assertEquals("Maestro commission 500.0 rub.", a)
    }
    @Test
    fun plataVK2() {
        val card = "Visa"
        val amountOfTransfers = 60_000
        val amount = 0


        val a = ru.netology.plataVK(card, amountOfTransfers, amount,)

        assertEquals("Visa commission 450.0", a)
    }
    @Test
    fun plataVK3() {
        val card = "VK Pay"
        val amountOfTransfers = 60_000
        val amount = 0



        val a = ru.netology.plataVK(card, amountOfTransfers, amount)

        assertEquals("VK Pay commission-free", a)
    }
    @Test
    fun plataVK4() {
        val card = "Visa"
        val amountOfTransfers = 80_000
        val amount = 0



        val a = ru.netology.plataVK(card, amountOfTransfers, amount,)

        assertEquals("Visa commission 600.0", a)
    }
    @Test
    fun plataVK5() {
        val card = "MasterCard"
        val amountOfTransfers = 652_000
        val amount = 0



        val a = ru.netology.plataVK(card, amountOfTransfers, amount)

        assertEquals("Monthly limit exceeded", a)
    }



}