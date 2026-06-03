package com.fastmarket.review_service.controller;

import com.fastmarket.review_service.entity.Review;
import com.fastmarket.review_service.service.ReviewService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/reviews")
public class ReviewController {

    private final ReviewService service;

    public ReviewController(ReviewService service) {
        this.service = service;
    }

    @PostMapping
    public Review guardar(@RequestBody Review review) {
        return service.guardar(review);
    }

    @GetMapping
    public List<Review> listar() {
        return service.listar();
    }
}