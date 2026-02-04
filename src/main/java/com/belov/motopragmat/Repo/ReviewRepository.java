package com.belov.motopragmat.Repo;

import com.belov.motopragmat.Model.Review;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ReviewRepository extends JpaRepository<Review, Long> {
}
