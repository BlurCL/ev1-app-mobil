class Bebida(nombre: String, override val precio: Int, val tamano: String) : Producto(nombre, precio) {

    override fun descripcion(): String = "$nombre ($tamano) - $$precio"
}
