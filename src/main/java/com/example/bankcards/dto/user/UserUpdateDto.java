package com.example.bankcards.dto.user;

import com.example.bankcards.dto.bankCard.BankCardDto;
import com.example.bankcards.entity.User;
import lombok.*;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UserUpdateDto {
    private String firstName;
    private String lastName;
    private String email;
    private User.Role role;
    private User.State state;
    private List<BankCardDto> bankCardDtos;
}
