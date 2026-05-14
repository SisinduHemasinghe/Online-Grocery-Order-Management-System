package com.grocery.grocerymanagement.review.repository;

import com.grocery.grocerymanagement.review.model.Review;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ReviewRepository extends JpaRepository<Review, Long> {
    List<Review> findByProductId(Long productId);
    List<Review> findByUserId(Long userId);
    List<Review> findByStatus(Review.ReviewStatus status);
    List<Review> findByProductIdAndStatus(Long productId, Review.ReviewStatus status);
}
