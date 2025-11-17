package com.bloomberg.fx.repository;

import com.bloomberg.fx.entity.ValidTransaction;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ValidTransactionRepository extends JpaRepository<ValidTransaction, Long> {
    boolean existsByDealId(String dealId);

}
