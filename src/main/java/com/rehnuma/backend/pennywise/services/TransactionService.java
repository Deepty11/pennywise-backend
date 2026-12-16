package com.rehnuma.backend.pennywise.services;

import com.rehnuma.backend.pennywise.dto.TransactionDTO;
import com.rehnuma.backend.pennywise.model.Category;
import com.rehnuma.backend.pennywise.model.Transaction;
import com.rehnuma.backend.pennywise.repository.TransactionRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TransactionService {
    private final TransactionRepository transactionRepository;
    private final CategoryService categoryService;

    public List<TransactionDTO> findAllTransactions() {
        return transactionRepository.findAll()
                .stream()
                .map(TransactionDTO::fromEntity)
                .toList();
    }

    @Transactional
    public TransactionDTO save(TransactionDTO transactionDto) {
        Category category = categoryService.findByTitle(transactionDto.categoryName())
                .orElseThrow(() -> new EntityNotFoundException(
                        "Category not found: " + transactionDto.categoryName()
                ));
        Transaction newTransaction = transactionDto.toEntity(category);
        Transaction saved = transactionRepository.save(newTransaction);
        return TransactionDTO.fromEntity(saved);
    }
}
