fun main() {
    val burger = Comida("Hamburguesa Clásica", 8990, premium = false)
    val salmon = Comida("Salmón Grillado", 15990, premium = true)
    val cocaCola = Bebida("CocaCola", 1990, tamano = "Mediano")
    val jugo = Bebida ("Natural", 2990, )

    val catalogo: List<Producto> = listOf(burger, salmon, coca)

    println("Catálogo disponible:")
    for (p in catalogo) {
        println("- ${p.descripcion()}")
    }

    val productosSeleccionados = listOf(burger, coca)
    println("-----------------------------")
    println("Seleccionados para el pedido:")
    for (p in productosSeleccionados) {
        println("- ${p.descripcion()}")
    }

    val subtotal = GestorPedido.calcularSubtotal(productosSeleccionados)

    GestorPedido.procesarPedido(productosSeleccionados)

    println("-----------RESUMEN DEL PEDIDO-----------")
    println("-----------Subtotal: $$subtotal---------")
    println("Estado final: ${GestorPedido.estadoActual()}")
}
