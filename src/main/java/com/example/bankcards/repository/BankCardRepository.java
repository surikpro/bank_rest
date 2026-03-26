package com.example.bankcards.repository;

import com.example.bankcards.entity.BankCard;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface BankCardRepository extends JpaRepository<BankCard, Long> {
    List<BankCard> findAllByUserUserId(Long userId);
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("SELECT c FROM BankCard c WHERE c.cardNumber = :cardNumber")
    Optional<BankCard> findByCardNumberWithLock(@Param("cardNumber") String cardNumber);

}
