package com.rehnuma.backend.pennywise.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.rehnuma.backend.pennywise.enums.AccountType;
import com.rehnuma.backend.pennywise.enums.TransactionType;
import com.rehnuma.backend.pennywise.model.Category;
import com.rehnuma.backend.pennywise.model.Transaction;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.time.LocalDateTime;

public record TransactionDTO(
        String id, // Null on create request, populated on response

        @NotBlank(message = "Title is required")
        String title,

        @NotNull(message = "Create date is required")
        @JsonFormat(
                shape = JsonFormat.Shape.STRING,
                pattern = "dd/MM/yyyy hh:mm a",
                locale = "en")
        LocalDateTime createDate,

        @NotNull(message = "Transaction type is required")
        TransactionType transactionType,

        @NotNull(message = "Amount is required")
        @Positive(message = "Amount must be greater than zero")
        Double amount,

        String currency,

        @NotNull(message = "Account type is required")
        AccountType accountType,

        @NotBlank(message = "Category name is required")
        String categoryName,

        String payee,
        String description
) {
    // Entity -> DTO (Response)
    public static TransactionDTO fromEntity(Transaction tx) {
        return new TransactionDTO(
                tx.getId(),
                tx.getTitle(),
                tx.getCreateDate(),
                tx.getTransactionType(),
                tx.getAmount(),
                tx.getCurrency(),
                tx.getAccountType(),
                tx.getCategory() != null ? tx.getCategory().getTitle() : null,
                tx.getPayee(),
                tx.getDescription()
        );
    }

    // DTO -> Entity (Request)
    public Transaction toEntity(Category category) {
        Transaction tx = new Transaction();
        tx.setTitle(this.title);
        tx.setCreateDate(this.createDate);
        tx.setTransactionType(this.transactionType);
        tx.setAmount(this.amount);
        tx.setCurrency(this.currency);
        tx.setAccountType(this.accountType);
        tx.setCategory(category);
        tx.setPayee(this.payee);
        tx.setDescription(this.description);
        return tx;
    }
}