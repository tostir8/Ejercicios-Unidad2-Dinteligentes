fun main() {

    var totalAsistentes = 0
    var totalMenores = 0
    var totalAdultos = 0
    var totalAdultosMayores = 0
    var totalGeneral = 0
    var totalVIP = 0
    var totalPatrocinador = 0
    var nombreMayorEdad = ""
    var edadMaxima = -1

    while (true) {

        println("\n===== EVENTO TECH 2026 =====")
        println("1. Registrar asistente")
        println("2. Ver estadísticas")
        println("3. Cerrar evento")
        print("\nSeleccione una opción: ")
        val opcion = readLine()!!.trim().toInt()

        when (opcion) {

            1 -> {
                while (true) {

                    print("Nombre del asistente: ")
                    val nombre = readLine()!!.trim()

                    if (nombre.isEmpty()) {
                        println("Nombre inválido.")
                        continue
                    }

                    var edad: Int
                    do {
                        print("Edad: ")
                        edad = readLine()!!.trim().toInt()
                        if (edad < 0) {
                            println("Edad inválida.")
                        }
                    } while (edad < 0)

                    var tipoBoleto: String
                    do {
                        print("Tipo de boleto (A = General, B = VIP, C = Patrocinador): ")
                        tipoBoleto = readLine()!!.trim().uppercase()
                        if (tipoBoleto != "A" && tipoBoleto != "B" && tipoBoleto != "C") {
                            println("Tipo de boleto inválido.")
                        }
                    } while (tipoBoleto != "A" && tipoBoleto != "B" && tipoBoleto != "C")

                    val categoria: String
                    if (edad < 18) {
                        categoria = "Menor"
                    } else if (edad <= 59) {
                        categoria = "Adulto"
                    } else {
                        categoria = "Adulto Mayor"
                    }

                    when (categoria) {
                        "Menor" -> totalMenores++
                        "Adulto" -> totalAdultos++
                        "Adulto Mayor" -> totalAdultosMayores++
                    }

                    when (tipoBoleto) {
                        "A" -> totalGeneral++
                        "B" -> totalVIP++
                        "C" -> totalPatrocinador++
                    }

                    val mensajeAcceso: String
                    when (tipoBoleto) {
                        "A" -> mensajeAcceso = "Acceso General"
                        "B" -> mensajeAcceso = "Acceso VIP"
                        else -> mensajeAcceso = "Acceso Total"
                    }

                    totalAsistentes++

                    if (edad > edadMaxima) {
                        edadMaxima = edad
                        nombreMayorEdad = nombre
                    }

                    println("\nAsistente registrado correctamente:")
                    println("Nombre: $nombre")
                    println("Edad: $edad")
                    println("Categoría: $categoria")
                    println("Mensaje: $mensajeAcceso")

                    print("\n¿Desea registrar otro asistente? (S/N): ")
                    val respuesta = readLine()!!.trim().uppercase()

                    if (respuesta == "N") {
                        break
                    }
                }
            }

            2 -> {
                println("\n===== ESTADÍSTICAS =====")
                println("Total asistentes: $totalAsistentes")
                println("Total menores: $totalMenores")
                println("Total adultos: $totalAdultos")
                println("Total adultos mayores: $totalAdultosMayores")
                println()
                println("Boletos General: $totalGeneral")
                println("Boletos VIP: $totalVIP")
                println("Boletos Patrocinador: $totalPatrocinador")
                println()
                println("Persona de mayor edad: $nombreMayorEdad")
                println("Edad: $edadMaxima")
            }

            3 -> {
                if (totalAsistentes == 0) {
                    println("No existen registros.")
                    return
                } else {
                    println("Evento finalizado correctamente.")
                    return
                }
            }

            else -> println("Opción inválida.")
        }
    }
}
