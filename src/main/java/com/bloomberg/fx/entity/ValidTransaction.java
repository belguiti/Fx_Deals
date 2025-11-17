package com.bloomberg.fx.entity;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

@Entity
@Table(name = "valid_transactions", indexes = {@Index(columnList = "deal_id", name = "idx_valid_dealid")})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ValidTransaction {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "deal_id", nullable = false)
    private String dealId;

    @Column(name = "from_currency", nullable = false, length=3)
    private String fromCurrency;

    @Column(name = "to_currency", nullable = false, length=3)
    private String toCurrency;

    @Column(name = "deal_ts", nullable = false)
    private OffsetDateTime dealTimestamp;

    @Column(name = "amount", nullable = false, precision=19, scale=4)
    private BigDecimal amount;
}
