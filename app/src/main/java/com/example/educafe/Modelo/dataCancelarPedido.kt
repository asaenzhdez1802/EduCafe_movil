package com.example.educafe.Modelo

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class dataCancelarPedido(
    @SerialName("id_pedido")
    val idPedido: Int
)

@Serializable
data class dataPedidoCancelado(
    @SerialName("id_pedido")
    val idPedido: Int = 0,
    @SerialName("estado")
    val estado: String = ""
)
