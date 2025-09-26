package com.itc.wallet.adapter.persistiance;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.UUID;

@Repository
public interface JpaWalletRepository extends JpaRepository<WalletEntity, UUID> {

    @Modifying
    @Query("""
    UPDATE WalletEntity w
       SET w.balance = w.balance + :amount
     WHERE w.id = :walletId
  """)
    int deposit(@Param("walletId") UUID walletId, @Param("amount") BigDecimal amount);

    @Modifying
    @Query("""
    UPDATE WalletEntity w
       SET w.balance = w.balance - :amount
     WHERE w.id = :walletId
       AND w.balance >= :amount
  """)
    int withdraw(@Param("walletId") UUID walletId, @Param("amount") BigDecimal amount);
}

