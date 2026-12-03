package com.example.Api_Proyecto_FinalEcommerce.excepciones;

public class ProductoNoEncontradoException  extends RuntimeException{
    public ProductoNoEncontradoException(int id) {
        super("No existe el producto con id " + id);
    }
}
