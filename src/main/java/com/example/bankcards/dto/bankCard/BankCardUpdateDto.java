package com.example.bankcards.dto.bankCard;

import com.example.bankcards.entity.BankCard;
import com.example.bankcards.entity.User;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class BankCardUpdateDto {
    private Long cardId;

    private String cardNumber;

    private String cardHolderName;

    private BigDecimal cardBalance;

    private LocalDateTime expiryDate;

    private String cvv;

    private BankCard.Type type;

    private User user;
}
