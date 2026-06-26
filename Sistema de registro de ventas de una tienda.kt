fun main() {

    print("¿Cuántos vendedores serán registrados? ")
    val numVendedores = readLine()!!.trim().toInt()

    var sumaTotalVentas = 0.0
    var cantExcelente = 0
    var cantBuena = 0
    var cantRegular = 0
    var cantBaja = 0
    var nombreVendedorTop = ""
    var ventaMaxVendedor = -1.0
    var ventaIndividualMasAlta = -1.0

    for (i in 1..numVendedores) {

        println("\n--- Vendedor $i ---")
        print("Nombre: ")
        val nombre = readLine()!!.trim()

        print("Cantidad de productos vendidos: ")
        val cantidadProductos = readLine()!!.trim().toInt()

        var cantidadValida = 0
        if (cantidadProductos > 0) {
            cantidadValida = cantidadProductos
        } else {
            println("Valor inválido: la cantidad de productos debe ser mayor que 0.")
        }

        var totalVendedor = 0.0

        for (j in 1..cantidadValida) {
            print("Precio del producto $j: ")
            val precio = readLine()!!.trim().toDouble()

            if (precio < 0) {
                println("Valor inválido: el precio no puede ser negativo.")
            } else {
                totalVendedor += precio
                if (precio > ventaIndividualMasAlta) {
                    ventaIndividualMasAlta = precio
                }
            }
        }

        val categoria: String
        if (totalVendedor >= 10000) {
            categoria = "Excelente"
        } else if (totalVendedor >= 5000) {
            categoria = "Buena"
        } else if (totalVendedor >= 1000) {
            categoria = "Regular"
        } else {
            categoria = "Baja"
        }

        when (categoria) {
            "Excelente" -> cantExcelente++
            "Buena" -> cantBuena++
            "Regular" -> cantRegular++
            "Baja" -> cantBaja++
        }

        val mensaje: String
        when (categoria) {
            "Excelente" -> mensaje = "Bono máximo"
            "Buena" -> mensaje = "Bono parcial"
            "Regular" -> mensaje = "Sin bono"
            else -> mensaje = "Requiere capacitación"
        }

        println("Nombre: $nombre")
        println("Total vendido: $totalVendedor")
        println("Categoría: $categoria")
        println("Mensaje: $mensaje")

        sumaTotalVentas += totalVendedor

        if (totalVendedor > ventaMaxVendedor) {
            ventaMaxVendedor = totalVendedor
            nombreVendedorTop = nombre
        }
    }

    val promedioVentas = sumaTotalVentas / numVendedores

    println("\n=== Resumen Final ===")
    println("Total de vendedores registrados: $numVendedores")
    println("Suma total de ventas: $sumaTotalVentas")
    println("Promedio de ventas por vendedor: $promedioVentas")
    println("Vendedores Excelente: $cantExcelente")
    println("Vendedores Buena: $cantBuena")
    println("Vendedores Regular: $cantRegular")
    println("Vendedores Baja: $cantBaja")
    println("Vendedor que más vendió: $nombreVendedorTop")
    println("Monto de la venta más alta (producto individual): $ventaIndividualMasAlta")
}
