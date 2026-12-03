package com.example.Api_Proyecto_FinalEcommerce.excepciones;

public class StockInsuficienteException extends RuntimeException {

    public StockInsuficienteException(String nombreProducto, int stockDisponible, int cantidadPedida) {
        super("Stock insuficiente para '" + nombreProducto + "': disponible " + stockDisponible + ", pedido " + cantidadPedida);
    }
}
