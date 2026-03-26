package com.example.bankcards.dto.bankCard;

import com.example.bankcards.entity.BankCard;
import com.example.bankcards.entity.User;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class BankCardDto {
    private Long cardId;

    private String cardNumber;

    private String cardHolderName;

    private BigDecimal cardBalance;

    private LocalDateTime expiryDate;

    private String cvv;

    private BankCard.Type type;

    private User user;
}
