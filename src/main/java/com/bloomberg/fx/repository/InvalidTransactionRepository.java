package com.bloomberg.fx.repository;

import com.bloomberg.fx.entity.InvalidTransaction;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InvalidTransactionRepository extends JpaRepository<InvalidTransaction, Long> {
    boolean existsByDealId(String dealId);

}
