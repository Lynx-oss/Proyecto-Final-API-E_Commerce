package com.example.Api_Proyecto_FinalEcommerce.productos;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.example.Api_Proyecto_FinalEcommerce.excepciones.StockInsuficienteException;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

@Entity
public class Producto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @JsonProperty("title")
    @NotBlank(message = "El nombre es obligatorio")
    private String nombre;

    @JsonProperty("description")
    @Column(length = 1000)
    private String descripcion;

    @JsonProperty("price")
    @Positive(message = "El precio debe ser mayor a 0")
    private double precio;

    @JsonProperty("thumbnail")
    @Column(length = 500)
    private String imagen;

    @Min(value = 0, message = "El stock no puede ser negativo")
    private int stock;

    public Producto() {
    }

    public Producto(String nombre, String descripcion, double precio, String imagen, int stock) {
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.precio = precio;
        this.imagen = imagen;
        this.stock = stock;
    }

    /** Verifica que la cantidad sea válida y haya stock suficiente. */
    public boolean tieneStockDisponible(int cantidad) {
        return cantidad > 0 && stock >= cantidad;
    }

    public void descontarStock(int cantidad) {
        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad a descontar debe ser mayor a 0");
        }
        if (!tieneStockDisponible(cantidad)) {
            throw new StockInsuficienteException(nombre, stock, cantidad);
        }
        stock -= cantidad;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public double getPrecio() { return precio; }
    public void setPrecio(double precio) { this.precio = precio; }

    public String getImagen() { return imagen; }
    public void setImagen(String imagen) { this.imagen = imagen; }

    public int getStock() { return stock; }
    public void setStock(int stock) { this.stock = stock; }
}