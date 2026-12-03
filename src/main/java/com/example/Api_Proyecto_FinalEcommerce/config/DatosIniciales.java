package com.example.Api_Proyecto_FinalEcommerce.config;

import java.util.List;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.example.Api_Proyecto_FinalEcommerce.productos.Producto;
import com.example.Api_Proyecto_FinalEcommerce.productos.ProductoRepository;

/** Carga productos de ejemplo la primera vez (si la tabla está vacía). */
@Configuration
public class DatosIniciales {

    @Bean
    CommandLineRunner cargarProductos(ProductoRepository repository) {
        return args -> {
            if (repository.count() > 0) {
                                return;
            }
            repository.saveAll(List.of(
                    new Producto("Café Etiopía Yirgacheffe 250g",
                            "Granos 100% Arábica de tueste ligero con perfil floral, notas cítricas a bergamota y miel silvestre. Ideal para métodos filtrados.",
                            17200.00, "http://localhost:8080/images/cafe-etiopia.jpg", 12),
                    new Producto("Prensa Francesa Borosilicato 600ml",
                            "Cafetera de vidrio resistente al calor con filtro doble de acero inoxidable para lograr una extracción con cuerpo y aceites naturales.",
                            32500.00, "http://localhost:8080/images/prensa-francesa.jpg", 8),
                    new Producto("Molinillo Manual Muelas Cónicas",
                            "Molinillo portátil de aluminio con muelas de acero inoxidable y molienda regulable para espresso, V60 o prensa francesa.",
                            48900.00, "http://localhost:8080/images/molinillo-manual.jpg", 6),
                    new Producto("Cafetera V60 Cerámica + Filtros",
                            "Método de filtrado por goteo en cerámica térmica que resalta la acidez limpia y los aromas florales de cada origen. Incluye filtros.",
                            27800.00, "http://localhost:8080/images/cafetera-v60.jpg", 10),
                    new Producto("Taza Cerámica Artesanal 280ml",
                            "Taza de gres esmaltada a mano en tonos cálidos, diseñada para conservar la temperatura ideal de tu flat white o café filtrado.",
                            11500.00, "http://localhost:8080/images/taza-ceramica.jpg", 20)));
        };
    }
}