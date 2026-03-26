package com.example.bankcards.controller;

import com.example.bankcards.dto.bankCard.BankCardCreateDto;
import com.example.bankcards.dto.bankCard.BankCardDto;
import com.example.bankcards.dto.bankCard.BankCardUpdateDto;
import com.example.bankcards.entity.BankCard;
import com.example.bankcards.service.BankCardService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1")
@Tag(name = "Bank Card management", description = "Bank Card Management APIs")
@SecurityRequirement(name = "Authorization")
public class BankCardController {
    private final BankCardService bankCardService;

    @Operation(description = "Create a new bank card")
    @ApiResponse(responseCode = "201", description = "Bank Card is created")
    @PostMapping("/bankcards/create")
    @ResponseStatus(HttpStatus.CREATED)
    public ResponseEntity<BankCardDto> create(@RequestBody BankCardCreateDto bankCardCreateDto) {
        return new ResponseEntity<>(bankCardService.create(bankCardCreateDto), HttpStatus.CREATED);
    }

    @Operation(description = "Find a bank card by id")
    @ApiResponse(responseCode = "302", description = "Bank Card is found", content = { @Content(schema = @Schema(implementation = BankCard.class), mediaType = "application/json")})
    @ApiResponse(responseCode = "404", description = "Bank Card is not found")
    @GetMapping("/bankcards/{bankCardId}")
    public ResponseEntity<BankCardDto> getById(@PathVariable Long bankCardId) {
        return new ResponseEntity<>(bankCardService.get(bankCardId), HttpStatus.FOUND);
    }

    @Operation(description = "Find a bank card by id and update it")
    @ApiResponse(responseCode = "200", description = "Bank Card is updated", content = { @Content(schema = @Schema(implementation = BankCard.class), mediaType = "application/json")})
    @ApiResponse(responseCode = "404", description = "Bank Card is not found")
    @PostMapping("/bankcards/{bankCardId}/update")
    public ResponseEntity<BankCardDto> update(@PathVariable Long bankCardId,
                                          @RequestBody BankCardUpdateDto bankCardUpdateDto) {
        return new ResponseEntity<>(bankCardService.update(bankCardId, bankCardUpdateDto), HttpStatus.OK);
    }

    @Operation(description = "Delete bank card by id")
    @ApiResponse(responseCode = "204", description = "Bank Card is deleted", content = { @Content(schema = @Schema(implementation = BankCard.class), mediaType = "application/json")})
    @ApiResponse(responseCode = "404", description = "Bank Card is not found")
    @DeleteMapping("/bankcards/{bankCardId}/delete")
    @ResponseStatus(value = HttpStatus.NO_CONTENT)
    public ResponseEntity<Void> delete(@PathVariable Long bankCardId) {
        bankCardService.delete(bankCardId);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
