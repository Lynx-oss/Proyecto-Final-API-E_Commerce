package com.example.Api_Proyecto_FinalEcommerce.pedidos;

import jakarta.validation.constraints.Positive;

public record ItemPedidoRequest(
        @Positive(message = "productoId inválido") int productoId,
        @Positive(message = "La cantidad debe ser mayor a 0") int cantidad) {
}