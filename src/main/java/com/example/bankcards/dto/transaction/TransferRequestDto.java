package com.example.bankcards.dto.transaction;

import jakarta.validation.constraints.*;
import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class TransferRequestDto {
    @NotBlank(message = "Source card number is required")
    @Pattern(regexp = "\\d{16}", message = "Card number must be 16 digits")
    private String sourceCardNumber;

    @NotBlank(message = "Destination card number is required")
    @Pattern(regexp = "\\d{16}", message = "Card number must be 16 digits")
    private String destinationCardNumber;

    @NotNull(message = "Amount is required")
    @DecimalMin(value = "0.01", message = "Amount must be greater than 0")
    @DecimalMax(value = "1000000.00", message = "Amount exceeds maximum limit")
    private BigDecimal amount;

    private String description;
}
