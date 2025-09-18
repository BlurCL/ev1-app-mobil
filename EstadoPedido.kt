sealed class EstadoPedido {
    object Creado : EstadoPedido()
    object Preparando : EstadoPedido()
    object ListoEntrega : EstadoPedido()
}
