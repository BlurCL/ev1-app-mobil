object GestorPedido {
    private var estado: EstadoPedido = EstadoPedido.Creado

    fun calcularSubtotal(items: List<Producto>): Int {
        return items.sumOf { it.precio }
    }

    fun procesarPedido(items: List<Producto>) {
        println("---------Procesando pedido...-------")
        estado = EstadoPedido.Preparando
        println("Estado: ${estado::class.simpleName}")
        println("Preparando ${items.size} producto(s)...")
        estado = EstadoPedido.ListoEntrega
        println("Estado: ${estado::class.simpleName}")
    }

    fun estadoActual(): String {
    val nombre = estado::class.simpleName
    return nombre ?: "Desconocido"
}

}
