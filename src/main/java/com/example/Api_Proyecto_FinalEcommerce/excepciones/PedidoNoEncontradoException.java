package com.example.Api_Proyecto_FinalEcommerce.excepciones;

public class PedidoNoEncontradoException extends RuntimeException {

    public PedidoNoEncontradoException(int id) {
        super("No existe el pedido con id " + id);
    }
}
