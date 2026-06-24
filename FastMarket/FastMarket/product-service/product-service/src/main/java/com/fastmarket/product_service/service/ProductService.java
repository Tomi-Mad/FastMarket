package com.fastmarket.product_service.service;

import com.fastmarket.product_service.entity.Product;
import com.fastmarket.product_service.repository.ProductRepository;
import org.springframework.stereotype.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

@Service
public class ProductService {

    private static final Logger logger =
            LoggerFactory.getLogger(
                    ProductService.class
            );

    private final ProductRepository repository;

    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }

    public Product guardar(Product product) {

        logger.info(
                "Guardando producto: {}",
                product.getNombre()
        );

        return repository.save(product);
    }

    public List<Product> listar() {

        logger.info(
                "Listando todos los productos"
        );

        return repository.findAll();
    }

    public Product buscarPorId(Long id) {

        logger.info(
                "Buscando producto con ID: {}",
                id
        );

        return repository.findById(id)
                .orElseThrow(
                        () -> new RuntimeException(
                                "Producto no encontrado"
                        )
                );
    }

    public Product actualizar(Long id, Product productActualizado) {

        Product product = repository.findById(id)
                .orElse(null);

        if (product != null) {

            product.setNombre(
                    productActualizado.getNombre()
            );

            product.setPrecio(
                    productActualizado.getPrecio()
            );

            product.setStock(
                    productActualizado.getStock()
            );

            return repository.save(product);
        }

        return null;
    }

    public void eliminar(Long id) {

        logger.info(
                "Eliminando producto con ID: {}",
                id
        );

        repository.deleteById(id);
    }

    public List<Product> buscarPorNombre(
            String nombre) {

        return repository
                .findByNombreContainingIgnoreCase(
                        nombre
                );
    }
}