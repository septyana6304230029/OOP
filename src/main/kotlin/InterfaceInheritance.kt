// Interface turunan dari Vehicle
interface WheeledVehicle : Vehicle {
    var numberOfWheels: Int
}

// Class Truck mengimplementasikan WheeledVehicle
class Truck : WheeledVehicle {
    override var brand: String = "Hino"
    override var numberOfWheels: Int = 6

    override fun start() {
        println("$brand dengan $numberOfWheels roda dinyalakan")
    }

    override fun stop() {
        println("$brand dengan $numberOfWheels roda dimatikan")
    }
}
fun main(){
    val truck = Truck()

    truck.info()
    truck.start()
    truck.stop()
    println("Merek truk: ${truck.brand}, Jumlah roda: ${truck.numberOfWheels}")
}
