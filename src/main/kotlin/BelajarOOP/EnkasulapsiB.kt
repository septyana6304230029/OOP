package BelajarOOP

class EmployeeA(_id: Int, _name: String, _age: Int) {
    val id: Int = _id
        get() = field

    var name: String = _name
        get() {
            return field.uppercase()
        }
        set(value) {
            field = value
        }

    var age: Int = _age
        get() = field
        set(value) {
            field = if (value > 0) value else {
                println("Age must be greater than zero!")
                field // tidak mengubah nilai age jika input tidak valid
            }
        }
}

fun main() {
    val emp = EmployeeA(1101, "Jono", 25)
    println("Id : ${emp.id}, Nama : ${emp.name}, Umur : ${emp.age}")

    emp.age = -1 // tidak error, hanya tampilkan pesan
    println("Umur setelah diubah: ${emp.age}")
}
