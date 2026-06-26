val vendedores = mutableListOf<String>()
val ventaVendedorNombre = mutableListOf<String>()
val ventaMonto = mutableListOf<Double>()

val categoriasDisponibles = arrayOf("Excelente", "Buena", "Regular", "Baja")
val mensajesBono = listOf("Bono del 20%", "Bono del 10%", "Sin bono", "Requiere capacitación")

fun mostrarMenu() {
    println("\n===== SISTEMA DE VENTAS =====")
    println("1. Registrar vendedor")
    println("2. Registrar venta")
    println("3. Consultar vendedor")
    println("4. Mostrar estadísticas generales")
    println("5. Buscar vendedores destacados")
    println("6. Salir")
    print("\nSeleccione una opción: ")
}

fun existeVendedor(nombre: String): Boolean {
    for (v in vendedores) {
        if (v == nombre) {
            return true
        }
    }
    return false
}

fun obtenerCategoria(total: Double): String {
    if (total >= 15000) {
        return categoriasDisponibles[0]
    } else if (total >= 8000) {
        return categoriasDisponibles[1]
    } else if (total >= 3000) {
        return categoriasDisponibles[2]
    } else {
        return categoriasDisponibles[3]
    }
}

fun mostrarCategoria(total: Double) {
    val categoria = obtenerCategoria(total)
    var mensaje = ""

    when (categoria) {
        "Excelente" -> mensaje = mensajesBono[0]
        "Buena" -> mensaje = mensajesBono[1]
        "Regular" -> mensaje = mensajesBono[2]
        "Baja" -> mensaje = mensajesBono[3]
    }

    println("Categoría: $categoria")
    println("Mensaje: $mensaje")
}

fun calcularPromedio(total: Double, cantidad: Int): Double {
    if (cantidad == 0) {
        return 0.0
    }
    return total / cantidad
}

fun registrarVendedor() {
    var nombre: String

    do {
        print("Nombre del vendedor: ")
        nombre = readLine()!!.trim()
        if (nombre.isEmpty()) {
            println("Nombre inválido.")
        }
    } while (nombre.isEmpty())

    if (existeVendedor(nombre)) {
        println("El vendedor ya está registrado.")
        return
    }

    vendedores.add(nombre)
    println("Vendedor registrado correctamente.")
}

fun registrarVenta() {
    if (vendedores.isEmpty()) {
        println("No hay vendedores registrados.")
        return
    }

    println("\nVendedores registrados:")
    for (v in vendedores) {
        println("- $v")
    }

    print("Nombre del vendedor: ")
    val nombre = readLine()!!.trim()

    if (!existeVendedor(nombre)) {
        println("El vendedor no existe.")
        return
    }

    while (true) {
        print("Monto de la venta: ")
        val monto = readLine()!!.trim().toDouble()

        if (monto <= 0) {
            println("Venta inválida.")
            continue
        }

        ventaVendedorNombre.add(nombre)
        ventaMonto.add(monto)
        println("Venta registrada correctamente.")
        break
    }
}

fun consultarVendedor() {
    print("Nombre del vendedor: ")
    val nombre = readLine()!!.trim()

    if (!existeVendedor(nombre)) {
        println("El vendedor no existe.")
        return
    }

    var cantidadVentas = 0
    var totalVendido = 0.0

    for (i in ventaVendedorNombre.indices) {
        if (ventaVendedorNombre[i] == nombre) {
            cantidadVentas++
            totalVendido += ventaMonto[i]
        }
    }

    val promedio = calcularPromedio(totalVendido, cantidadVentas)

    println("\nNombre: $nombre")
    println("Cantidad de ventas: $cantidadVentas")
    println("Total vendido: $totalVendido")
    println("Promedio por venta: $promedio")
    mostrarCategoria(totalVendido)
}

fun mostrarEstadisticasGenerales() {
    if (vendedores.isEmpty()) {
        println("No hay vendedores registrados.")
        return
    }

    var totalVentas = 0.0
    for (monto in ventaMonto) {
        totalVentas += monto
    }

    val cantidadVentas = ventaMonto.size
    val promedioGeneral = calcularPromedio(totalVentas, cantidadVentas)

    println("\n===== REPORTE GENERAL =====")
    println("Total vendedores: ${vendedores.size}")
    println("Total ventas registradas: $cantidadVentas")
    println("Monto total vendido: $totalVentas")
    println("Promedio general de ventas: $promedioGeneral")

    var nombreMax = ""
    var totalMax = -1.0
    var nombreMin = ""
    var totalMin = Double.MAX_VALUE

    var cantExcelente = 0
    var cantBuena = 0
    var cantRegular = 0
    var cantBaja = 0

    for (v in vendedores) {
        var totalVendedor = 0.0
        for (i in ventaVendedorNombre.indices) {
            if (ventaVendedorNombre[i] == v) {
                totalVendedor += ventaMonto[i]
            }
        }

        if (totalVendedor > totalMax) {
            totalMax = totalVendedor
            nombreMax = v
        }

        if (totalVendedor < totalMin) {
            totalMin = totalVendedor
            nombreMin = v
        }

        val categoria = obtenerCategoria(totalVendedor)
        when (categoria) {
            "Excelente" -> cantExcelente++
            "Buena" -> cantBuena++
            "Regular" -> cantRegular++
            "Baja" -> cantBaja++
        }
    }

    println("\nVendedor con mayores ventas")
    println("Nombre: $nombreMax")
    println("Total vendido: $totalMax")

    println("\nVendedor con menores ventas")
    println("Nombre: $nombreMin")
    println("Total vendido: $totalMin")

    println("\nConteo por categorías")
    println("Excelente: $cantExcelente")
    println("Buena: $cantBuena")
    println("Regular: $cantRegular")
    println("Baja: $cantBaja")
}

fun buscarVendedoresDestacados() {
    if (vendedores.isEmpty()) {
        println("No hay vendedores registrados.")
        return
    }

    var totalVentas = 0.0
    for (monto in ventaMonto) {
        totalVentas += monto
    }

    val promedioGeneral = calcularPromedio(totalVentas, ventaMonto.size)

    println("\nPromedio general de la empresa: $promedioGeneral")
    println("Vendedores destacados (ventas superiores al promedio):")

    var encontrados = 0

    for (v in vendedores) {
        var totalVendedor = 0.0
        for (i in ventaVendedorNombre.indices) {
            if (ventaVendedorNombre[i] == v) {
                totalVendedor += ventaMonto[i]
            }
        }

        if (totalVendedor > promedioGeneral) {
            println("- $v (Total vendido: $totalVendedor)")
            encontrados++
        }
    }

    if (encontrados == 0) {
        println("Ningún vendedor superó el promedio general.")
    }
}

fun main() {
    while (true) {
        mostrarMenu()
        val opcion = readLine()!!.trim().toInt()

        when (opcion) {
            1 -> registrarVendedor()
            2 -> registrarVenta()
            3 -> consultarVendedor()
            4 -> mostrarEstadisticasGenerales()
            5 -> buscarVendedoresDestacados()
            6 -> {
                print("¿Está seguro de salir? (S/N): ")
                val confirmacion = readLine()!!.trim().uppercase()

                if (confirmacion == "S") {
                    println("Saliendo del sistema...")
                    return
                } else if (confirmacion == "N") {
                    continue
                } else {
                    println("Opción inválida, regresando al menú.")
                }
            }
            else -> println("Opción inválida.")
        }
    }
}
