package com.rehnuma.backend.pennywise.repository;

import com.rehnuma.backend.pennywise.model.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CategoryRepository extends JpaRepository<Category, String> {
    public Optional<Category> findCategoriesByTitleIgnoreCase(String title);
}
