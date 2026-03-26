package com.example.bankcards.dto.bankCard;

import com.example.bankcards.entity.BankCard;
import com.example.bankcards.entity.User;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class BankCardCreateDto {
    public enum Type {
        DEPOSIT, CREDIT
    }

    private Long cardNumber;

    private String cardHolderName;

    private String cvv;

    private BankCard.Type type;

    private User user;
}
