package com.example.bankcards.dto.user;

import lombok.*;

import java.io.Serial;
import java.io.Serializable;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class RegisterForm implements Serializable {
    @Serial
    private static final long serialVersionUID = -1684542162680210537L;
    private String firstName;
    private String lastName;
    private String email;
    private String password;
}
