package com.thalifix.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.thalifix.backend.entity.FoodItem;

// Repository: we only write this interface. Spring Data JPA generates
// findAll(), save(), findById() and friends at runtime - no SQL by hand.
public interface FoodItemRepository extends JpaRepository<FoodItem, Long> {
}
