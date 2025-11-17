package com.bloomberg.fx.service;

import com.bloomberg.fx.dto.DealRequest;
import com.bloomberg.fx.entity.InvalidTransaction;
import com.bloomberg.fx.entity.ValidTransaction;
import com.bloomberg.fx.repository.InvalidTransactionRepository;
import com.bloomberg.fx.repository.ValidTransactionRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.mockito.Mockito;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class DealValidationServiceTest {
    private CurrencyService currencyService;
    private ValidTransactionRepository validRepo;
    private InvalidTransactionRepository invalidRepo;
    private DealValidationService service;

    @BeforeEach
    void setUp() {
        currencyService = Mockito.mock(CurrencyService.class);
        validRepo = Mockito.mock(ValidTransactionRepository.class);
        invalidRepo = Mockito.mock(InvalidTransactionRepository.class);
        service = new DealValidationService(currencyService, validRepo, invalidRepo);
    }

    @Test
    void validDeal_savedToValidRepo() {
        when(currencyService.exists("USD")).thenReturn(true);
        when(currencyService.exists("EUR")).thenReturn(true);

        DealRequest req = DealRequest.builder()
                .dealId("D-1")
                .fromCurrency("USD")
                .toCurrency("EUR")
                .dealTimestamp("2025-11-12T14:00:00Z")
                .amount(new BigDecimal("1000"))
                .build();

        service.processDeal(req);

        ArgumentCaptor<ValidTransaction> cap = ArgumentCaptor.forClass(ValidTransaction.class);
        verify(validRepo, times(1)).save(cap.capture());
        assertEquals("D-1", cap.getValue().getDealId());
        verify(invalidRepo, never()).save(any(InvalidTransaction.class));
    }

    @Test
    void invalidCurrency_savedToInvalidRepo() {
        when(currencyService.exists("USD")).thenReturn(false);

        DealRequest req = DealRequest.builder()
                .dealId("D-2")
                .fromCurrency("USD")
                .toCurrency("EUR")
                .dealTimestamp("2025-11-12T14:00:00Z")
                .amount(new BigDecimal("1000"))
                .build();

        service.processDeal(req);

        verify(invalidRepo, times(1)).save(any(InvalidTransaction.class));
        verify(validRepo, never()).save(any(ValidTransaction.class));
    }
}
