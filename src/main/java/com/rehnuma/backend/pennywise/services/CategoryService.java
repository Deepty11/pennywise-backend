package com.rehnuma.backend.pennywise.services;

import com.rehnuma.backend.pennywise.Exception.ResourceAlreadyExistException;
import com.rehnuma.backend.pennywise.dto.CategoryDTO;
import com.rehnuma.backend.pennywise.model.Category;
import com.rehnuma.backend.pennywise.repository.CategoryRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CategoryService {
    private final CategoryRepository categoryRepository;

    public Optional<Category> findByTitle(String title) {
        return categoryRepository.findCategoriesByTitleIgnoreCase(title);
    }

    public List<CategoryDTO> findAll() {
        return categoryRepository.findAll()
                .stream()
                .map(CategoryDTO::fromEntity)
                .toList();
    }

    @Transactional
    public CategoryDTO save(Category category) {
        if(findByTitle(category.getTitle()).isPresent()) {
            throw new ResourceAlreadyExistException(
                    "Category already exist by this name: " + category.getTitle());
        }

        Category saved = categoryRepository.save(category);
        return CategoryDTO.fromEntity(saved);
    }
}
