package com.rehnuma.backend.pennywise;

import com.rehnuma.backend.pennywise.model.Category;
import com.rehnuma.backend.pennywise.repository.CategoryRepository;
import com.rehnuma.backend.pennywise.services.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class CategoryDataSeeder implements ApplicationRunner {
    private final CategoryRepository categoryRepository;

    @Override
    public void run(ApplicationArguments args) throws Exception {
        setCategories();
    }

    public void setCategories() {
        List<String> categories = List.of(
                "Housing",
                "Rent",
                "Food",
                "Utility Bills",
                "Health Care",
                "Transportation",
                "Mobile Bills",
                "Travel & Socializing",
                "Debt Repayment",
                "Grocery",
                "Others",
                "Education"
        );

        for(String c: categories) {
            if(categoryRepository.findCategoriesByTitleIgnoreCase(c).isEmpty()) {
                Category category = new Category();
                category.setTitle(c);
                categoryRepository.save(category);
            }

        }
    }

}
