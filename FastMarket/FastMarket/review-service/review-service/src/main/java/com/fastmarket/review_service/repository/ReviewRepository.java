package com.fastmarket.review_service.repository;

import com.fastmarket.review_service.entity.Review;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ReviewRepository extends JpaRepository<Review, Long> {
}