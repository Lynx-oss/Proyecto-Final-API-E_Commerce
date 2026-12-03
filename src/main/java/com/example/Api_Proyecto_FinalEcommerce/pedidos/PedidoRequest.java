package com.example.Api_Proyecto_FinalEcommerce.pedidos;

import java.util.List;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;

public record PedidoRequest(
        @NotEmpty(message = "El pedido no tiene productos") List<@Valid ItemPedidoRequest> items) {
}
