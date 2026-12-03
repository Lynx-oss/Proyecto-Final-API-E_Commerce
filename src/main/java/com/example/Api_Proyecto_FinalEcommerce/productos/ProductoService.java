package com.example.Api_Proyecto_FinalEcommerce.productos;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.Api_Proyecto_FinalEcommerce.excepciones.ProductoNoEncontradoException;

@Service
public class ProductoService {

    private final ProductoRepository repository;

    public ProductoService(ProductoRepository repository) {
        this.repository = repository;
    }

    public List<Producto> listar() {
        return new ArrayList<>(repository.findAll());
    }

    public Producto buscar(int id) {
        return repository.findById(id).orElseThrow(() -> new ProductoNoEncontradoException(id));
    }

    public List<Producto> buscarPorNombre(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            return listar();
        }
        return new ArrayList<>(repository.findByNombreContainingIgnoreCase(nombre.trim()));
    }

    public Producto crear(Producto producto) {
        producto.setId(0); // fuerza INSERT, el id lo genera la base
        return repository.save(producto);
    }

    public Producto actualizar(int id, Producto datos) {
        Producto existente = buscar(id);
        existente.setNombre(datos.getNombre());
        existente.setDescripcion(datos.getDescripcion());
        existente.setPrecio(datos.getPrecio());
        existente.setImagen(datos.getImagen());
        existente.setStock(datos.getStock());
        return repository.save(existente);
    }

    public void eliminar(int id) {
        repository.delete(buscar(id));
    }
}