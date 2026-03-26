package com.example.bankcards.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
public class BankCard implements Serializable {
    @Serial
    private static final long serialVersionUID = -5864965229676565484L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "card_id")
    private Long cardId;

    public enum Type {
        DEPOSIT, CREDIT
    }
    @Column(name = "card_holder_name")
    private String cardHolderName;

    @Column(name = "card_number", length = 16)
    private String cardNumber;

    @Column(name = "card_balance", precision = 19, scale = 2)
    private BigDecimal cardBalance = BigDecimal.ZERO;

    @Column(name = "expiry_date")
    private LocalDateTime expiryDate = LocalDateTime.now().plusYears(3);

    @Column(length = 3)
    private String cvv;

    @Enumerated(value = EnumType.STRING)
    private Type type;

    @JsonIgnore
    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;


}
