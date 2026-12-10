package org.example.controller;

import jakarta.validation.Valid;
import org.example.dto.AccountRequest;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/accounts")
public class AccountController {

    @PostMapping
    public String createAccount(
            @Valid @RequestBody AccountRequest request) {

        return "Account Created Successfully";
    }

    @GetMapping
    public String getAccounts() {
        return "Accounts Retrieved";
    }
}