open class Producto(val nombre: String, open val precio: Int) {
    open fun descripcion(): String = "$nombre - $$precio"
}
