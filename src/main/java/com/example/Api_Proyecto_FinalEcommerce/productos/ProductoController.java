package com.example.Api_Proyecto_FinalEcommerce.productos;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/products")
public class ProductoController {

    private final ProductoService service;

    public ProductoController(ProductoService service) {
        this.service = service;
    }

    // Misma forma que dummyjson: { "products": [...], "total": n }
    @GetMapping
    public Map<String, Object> listar() {
        return respuestaLista(service.listar());
    }

    @GetMapping("/search")
    public Map<String, Object> buscarPorNombre(@RequestParam(required = false) String nombre) {
        return respuestaLista(service.buscarPorNombre(nombre));
    }

    private Map<String, Object> respuestaLista(List<Producto> productos) {
        Map<String, Object> respuesta = new LinkedHashMap<>();
        respuesta.put("products", productos);
        respuesta.put("total", productos.size());
        return respuesta;
    }

    @GetMapping("/{id}")
    public Producto buscar(@PathVariable int id) {
        return service.buscar(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Producto crear(@Valid @RequestBody Producto producto) {
        return service.crear(producto);
    }

    @PutMapping("/{id}")
    public Producto actualizar(@PathVariable int id, @Valid @RequestBody Producto producto) {
        return service.actualizar(id, producto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminar(@PathVariable int id) {
        service.eliminar(id);
    }
}