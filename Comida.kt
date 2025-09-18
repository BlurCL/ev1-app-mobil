class Comida(nombre: String, override val precio: Int, val premium: Boolean = false ) : Producto(nombre, precio) {

    override fun descripcion(): String {
        val etiqueta = if (premium) " (Premium)" else ""
        return "$nombre$etiqueta - $$precio"
    }
}
