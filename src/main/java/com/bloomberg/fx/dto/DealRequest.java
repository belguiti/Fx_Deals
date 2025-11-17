package com.bloomberg.fx.dto;

import jakarta.validation.constraints.*;
import lombok.*;
import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DealRequest {
    @NotBlank
    private String dealId;

    @NotBlank
    @Size(min=3, max=3)
    private String fromCurrency;

    @NotBlank
    @Size(min=3, max=3)
    private String toCurrency;

    @NotBlank
    private String dealTimestamp; // ISO-8601

    @NotNull
    private BigDecimal amount;
}
