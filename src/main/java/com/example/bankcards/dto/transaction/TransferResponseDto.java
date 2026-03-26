package com.example.bankcards.dto.transaction;

import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class TransferResponseDto {
    private String transactionReference;
    private String sourceCardNumber;
    private String destinationCardNumber;
    private BigDecimal amount;
    private LocalDateTime transactionDate;
    private String status;
    private String message;
}
