package com.fastmarket.review_service.service;

import com.fastmarket.review_service.entity.Review;
import com.fastmarket.review_service.repository.ReviewRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ReviewService {

    private final ReviewRepository repository;

    public ReviewService(ReviewRepository repository) {
        this.repository = repository;
    }

    public Review guardar(Review review) {
        return repository.save(review);
    }

    public List<Review> listar() {
        return repository.findAll();
    }
}