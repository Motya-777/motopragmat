package com.belov.motopragmat.Repo;

import com.belov.motopragmat.Model.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Long> {
}
