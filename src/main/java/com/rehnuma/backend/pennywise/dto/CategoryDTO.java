package com.rehnuma.backend.pennywise.dto;

import com.rehnuma.backend.pennywise.model.Category;

public record CategoryDTO(
        String id,
        String title
) {
    public static CategoryDTO fromEntity(Category category) {
        return new CategoryDTO(
                category.getId(),
                category.getTitle()
        );
    }

    public Category toEntity() {
        return new Category(
                this.id(),
                this.title()
        );
    }
}
