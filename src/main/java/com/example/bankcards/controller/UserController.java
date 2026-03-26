package com.example.bankcards.controller;

import com.example.bankcards.auth.AuthenticationRequest;
import com.example.bankcards.auth.AuthenticationResponse;
import com.example.bankcards.auth.AuthenticationService;
import com.example.bankcards.dto.bankCard.BankCardDto;
import com.example.bankcards.dto.user.RegisterForm;
import com.example.bankcards.dto.user.UserDto;
import com.example.bankcards.dto.user.UserUpdateDto;
import com.example.bankcards.entity.BankCard;
import com.example.bankcards.service.RegisterService;
import com.example.bankcards.service.UsersService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1")
@Tag(name = "User Controller management", description = "User Management APIs")
@SecurityRequirement(name = "Authorization")
public class UserController {

    private final RegisterService registerService;
    private final AuthenticationService service;
    private final UsersService usersService;

    @PostMapping(value = "/users/create")
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(description = "Create a new user and register it")
    @ApiResponse(responseCode = "201", description = "A new user is registered")
    public AuthenticationResponse create(@RequestBody RegisterForm registerForm) {
        registerService.register(registerForm);
        return service.authenticate(AuthenticationRequest.builder()
                .email(registerForm.getEmail())
                .password(registerForm.getPassword())
                .build());
    }

    @GetMapping(value = "/users/{userId}")
    @ResponseStatus(HttpStatus.OK)
    @Operation(description = "Gets info about the user")
    @ApiResponse(responseCode = "200", description = "User details are received by its id")
    UserDto getUserById(@PathVariable Long userId) {
        return usersService.findUserByUserId(userId);
    }

    @PostMapping("/users/{userId}/update")
    @ResponseStatus(HttpStatus.OK)
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(description = "User is updated if the user has an admin role")
    @ApiResponse(responseCode = "200", description = "User is updated")
    public ResponseEntity<UserDto> update(@PathVariable Long userId,
                                          @RequestBody UserUpdateDto userUpdateDto) {
        return new ResponseEntity<>(usersService.update(userId, userUpdateDto), HttpStatus.OK);
    }

    @DeleteMapping("/users/{userId}/delete")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(description = "Delete an user if the user has an admin role")
    @ApiResponse(responseCode = "204", description = "The user is deleted by its id")
    public ResponseEntity<Void> delete(@PathVariable Long userId) {
        usersService.delete(userId);
        return ResponseEntity.noContent().build();
    }

    @Operation(description = "Get all bank cards of the user by its id")
    @ApiResponse(responseCode = "302", description = "Bank cards of the user are found", content = { @Content(schema = @Schema(implementation = BankCard.class), mediaType = "application/json")})
    @GetMapping("/users/{userId}/bankcards")
    public ResponseEntity<List<BankCardDto>> getAllBankCardsOfUser(@PathVariable Long userId) {
        return new ResponseEntity<>(usersService.findAllBankCardsOfUser(userId), HttpStatus.FOUND);
    }

    // TODO not finished yet
    @Operation(description = "assigns the user a bank card")
    @ApiResponse(responseCode = "200", description = "The bank card is assigned to the user", content = { @Content(schema = @Schema(implementation = BankCard.class), mediaType = "application/json")})
    @PostMapping("/bankcards/{bankCardId}/assign/{userId}")
    public ResponseEntity<List<BankCardDto>> assignBankCardToUser(@PathVariable Long bankCardId,
                                                          @PathVariable Long userId) {
        return new ResponseEntity<>(usersService.assignBankCardToUser(bankCardId, userId), HttpStatus.OK);
    }
}
