package com.rehnuma.backend.pennywise.controllers;

import com.rehnuma.backend.pennywise.dto.TransactionDTO;
import com.rehnuma.backend.pennywise.services.TransactionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/transaction")
@RequiredArgsConstructor
public class TransactionController {
    private final TransactionService transactionService;

    @GetMapping("/transactions")
    public ResponseEntity<List<TransactionDTO>> getAllTransactions() {
        List<TransactionDTO> transactionDTOS = transactionService.findAllTransactions();
        return ResponseEntity.ok(transactionDTOS);
    }

    @PostMapping("/create")
    public ResponseEntity<TransactionDTO> save(@RequestBody @Valid TransactionDTO tx) {
        TransactionDTO saved = transactionService.save(tx);
        return ResponseEntity.ok().body(saved);
    }
}
