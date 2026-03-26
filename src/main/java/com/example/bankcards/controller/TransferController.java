package com.example.bankcards.controller;

import com.example.bankcards.dto.transaction.TransferRequestDto;
import com.example.bankcards.dto.transaction.TransferResponseDto;
import com.example.bankcards.service.TransferService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/transactions")
@RequiredArgsConstructor
@SecurityRequirement(name = "Authorization")
@Tag(name = "Transfer Controller for transferring money", description = "Money transfer API")
public class TransferController {
    private final TransferService transferService;

    @PostMapping(value = "/transfer")
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(description = "Create a new transaction")
    @ApiResponse(responseCode = "201", description = "Transaction is created if it is successful")
    public ResponseEntity<TransferResponseDto> transferMoney(
            @Valid @RequestBody TransferRequestDto transferRequestDto) {
        TransferResponseDto transferResponseDto = transferService.transferMoney(transferRequestDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(transferResponseDto);
    }
}
