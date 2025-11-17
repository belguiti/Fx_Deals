package com.bloomberg.fx.entity;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

@Entity
@Table(name = "invalid_transactions")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class InvalidTransaction {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "deal_id")
    private String dealId;

    @Column(name = "from_currency", length=3)
    private String fromCurrency;

    @Column(name = "to_currency", length=3)
    private String toCurrency;

    @Column(name = "deal_ts")
    private OffsetDateTime dealTimestamp;

    @Column(name = "amount", precision=19, scale=4)
    private BigDecimal amount;

    @Column(name = "error_message", length=1000)
    private String errorMessage;
}
