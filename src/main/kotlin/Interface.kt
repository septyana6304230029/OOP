// Membuat interface Vehicle
interface Vehicle {
    var brand: String          // property abstrak
    fun start()                // fungsi abstrak
    fun stop()                 // fungsi abstrak

    // Fungsi dengan implementasi
    fun info() {
        println("Ini adalah sebuah kendaraan")
    }
}

// Class Car mengimplementasikan interface Vehicle
class Car : Vehicle {
    override var brand: String = "Toyota"  // override property brand

    override fun start() {
        println("$brand dinyalakan")
    }

    override fun stop() {
        println("$brand dimatikan")
    }
}

// Class Bike juga mengimplementasikan interface Vehicle
class Bike : Vehicle {
    override var brand: String = "Yamaha"

    override fun start() {
        println("$brand dijalankan")
    }

    override fun stop() {
        println("$brand berhenti")
    }
}

fun main() {
    val car = Car()
    val bike = Bike()

    car.info()
    car.start()
    car.stop()
    println("Merek mobil: ${car.brand}")

    bike.info()
    bike.start()
    bike.stop()
    println("Merek motor: ${bike.brand}")
}