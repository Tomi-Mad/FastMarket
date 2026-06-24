package com.fastmarket.review_service.service;

import com.fastmarket.review_service.entity.Review;
import com.fastmarket.review_service.repository.ReviewRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class ReviewServiceTest {

    @Mock
    private ReviewRepository repository;

    @InjectMocks
    private ReviewService service;

    @Test
    void guardarReview() {

        Review review = new Review();
        review.setUserId(1L);
        review.setProductId(2L);
        review.setPuntuacion(5);
        review.setComentario("Excelente producto");

        when(repository.save(review))
                .thenReturn(review);

        Review resultado =
                service.guardar(review);

        assertEquals(1L, resultado.getUserId());
        assertEquals(2L, resultado.getProductId());
        assertEquals(5, resultado.getPuntuacion());
        assertEquals("Excelente producto", resultado.getComentario());
    }

    @Test
    void obtenerReviewPorId() {

        Review review = new Review();
        review.setUserId(1L);
        review.setProductId(2L);
        review.setPuntuacion(5);
        review.setComentario("Excelente producto");

        when(repository.findById(1L))
                .thenReturn(Optional.of(review));

        Review resultado =
                service.obtenerPorId(1L);

        assertEquals(1L, resultado.getUserId());
        assertEquals(2L, resultado.getProductId());
        assertEquals(5, resultado.getPuntuacion());
        assertEquals("Excelente producto", resultado.getComentario());
    }

    @Test
    void actualizarReview() {

        Review existente = new Review();
        existente.setUserId(1L);
        existente.setProductId(2L);
        existente.setPuntuacion(3);
        existente.setComentario("Regular");

        Review actualizado = new Review();
        actualizado.setUserId(5L);
        actualizado.setProductId(8L);
        actualizado.setPuntuacion(5);
        actualizado.setComentario("Excelente");

        when(repository.findById(1L))
                .thenReturn(Optional.of(existente));

        when(repository.save(existente))
                .thenReturn(existente);

        Review resultado =
                service.actualizar(1L, actualizado);

        assertEquals(5L, resultado.getUserId());
        assertEquals(8L, resultado.getProductId());
        assertEquals(5, resultado.getPuntuacion());
        assertEquals("Excelente", resultado.getComentario());
    }
}