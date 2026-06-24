package com.fastmarket.review_service.service;

import com.fastmarket.review_service.entity.Review;
import com.fastmarket.review_service.repository.ReviewRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Service
public class ReviewService {

    private static final Logger logger =
            LoggerFactory.getLogger(
                    ReviewService.class
            );

    private final ReviewRepository repository;

    public ReviewService(ReviewRepository repository) {
        this.repository = repository;
    }

    public Review guardar(Review review) {

        logger.info(
                "Guardando reseña del producto {}",
                review.getProductId()
        );

        return repository.save(review);
    }

    public List<Review> listar() {

        logger.info(
                "Listando reseñas"
        );

        return repository.findAll();
    }

    public Review obtenerPorId(Long id) {

        logger.info(
                "Buscando reseña {}",
                id
        );

        return repository.findById(id)
                .orElseThrow(
                        () -> new RuntimeException(
                                "Reseña no encontrada"
                        )
                );
    }

    public Review actualizar(
            Long id,
            Review reviewActualizada) {

        Review review = repository.findById(id)
                .orElse(null);

        if (review != null) {

            review.setUserId(
                    reviewActualizada.getUserId()
            );

            review.setProductId(
                    reviewActualizada.getProductId()
            );

            review.setPuntuacion(
                    reviewActualizada.getPuntuacion()
            );

            review.setComentario(
                    reviewActualizada.getComentario()
            );

            return repository.save(review);
        }

        return null;
    }

    public void eliminar(Long id) {

        logger.info(
                "Eliminando reseña {}",
                id
        );

        repository.deleteById(id);
    }

    public List<Review> buscarPorProducto(
            Long productId) {

        return repository.findByProductId(
                productId
        );
    }
}