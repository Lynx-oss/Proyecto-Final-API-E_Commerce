package com.example.Api_Proyecto_FinalEcommerce.pedidos;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.Api_Proyecto_FinalEcommerce.excepciones.PedidoNoEncontradoException;
import com.example.Api_Proyecto_FinalEcommerce.excepciones.ProductoNoEncontradoException;
import com.example.Api_Proyecto_FinalEcommerce.productos.Producto;
import com.example.Api_Proyecto_FinalEcommerce.productos.ProductoRepository;

@Service
public class PedidoService {

    private final PedidoRepository pedidoRepository;
    private final ProductoRepository productoRepository;

    public PedidoService(PedidoRepository pedidoRepository, ProductoRepository productoRepository) {
        this.pedidoRepository = pedidoRepository;
        this.productoRepository = productoRepository;
    }

    /**
     * Crea el pedido y descuenta stock. Si algún producto no alcanza, lanza
     * StockInsuficienteException (RuntimeException) y la transacción se revierte completa.
     */
    @Transactional
    public Pedido crear(PedidoRequest request) {
        Pedido pedido = new Pedido();

        Map<Integer, Integer> cantidadesPorProducto = new LinkedHashMap<>();
        for (ItemPedidoRequest item : request.items()) {
            cantidadesPorProducto.merge(item.productoId(), item.cantidad(), Integer::sum);
        }

        for (Map.Entry<Integer, Integer> entry : cantidadesPorProducto.entrySet()) {
            int productoId = entry.getKey();
            int cantidad = entry.getValue();

            Producto producto = productoRepository.findById(productoId)
                    .orElseThrow(() -> new ProductoNoEncontradoException(productoId));

            producto.descontarStock(cantidad);
            productoRepository.save(producto);
            pedido.agregarLinea(new LineaPedido(pedido, producto, cantidad));
        }

        return pedidoRepository.save(pedido);
    }

    public List<Pedido> listar() {
        return new ArrayList<>(pedidoRepository.findAll());
    }

    public Pedido buscar(int id) {
        return pedidoRepository.findById(id).orElseThrow(() -> new PedidoNoEncontradoException(id));
    }
}
