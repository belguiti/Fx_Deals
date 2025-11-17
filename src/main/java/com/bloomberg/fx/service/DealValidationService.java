package com.bloomberg.fx.service;

import com.bloomberg.fx.dto.DealRequest;
import com.bloomberg.fx.entity.InvalidTransaction;
import com.bloomberg.fx.entity.ValidTransaction;
import com.bloomberg.fx.repository.InvalidTransactionRepository;
import com.bloomberg.fx.repository.ValidTransactionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.time.format.DateTimeParseException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


@Service
@RequiredArgsConstructor
public class DealValidationService {
    private final CurrencyService currencyService;
    private final ValidTransactionRepository validRepo;
    private final InvalidTransactionRepository invalidRepo;
    private static final Logger logger = LoggerFactory.getLogger(DealValidationService.class);
    private static final Logger log = LoggerFactory.getLogger(DealValidationService.class);


    @Transactional
    public void processDeal(DealRequest req) {

        log.info("Processing new deal: {}", req.getDealId());

        // ✅ NEW: Check duplicate dealId
        if (validRepo.existsByDealId(req.getDealId()) ||
                invalidRepo.existsByDealId(req.getDealId())) {

            log.warn("Duplicate dealId detected: {}", req.getDealId());
            saveInvalid(req, "duplicate dealId: " + req.getDealId());
            return;
        }

        // Validate currencies
        if (!currencyService.exists(req.getFromCurrency())) {
            log.error("Invalid fromCurrency '{}' for dealId {}",
                    req.getFromCurrency(), req.getDealId());
            saveInvalid(req, "fromCurrency not recognised: " + req.getFromCurrency());
            return;
        }

        if (!currencyService.exists(req.getToCurrency())) {
            log.error("Invalid toCurrency '{}' for dealId {}",
                    req.getToCurrency(), req.getDealId());
            saveInvalid(req, "toCurrency not recognised: " + req.getToCurrency());
            return;
        }

        // Validate amount > 1
        BigDecimal amt = req.getAmount();
        if (amt == null || amt.compareTo(BigDecimal.ONE) <= 0) {
            log.error("Invalid amount '{}' for dealId {}", amt, req.getDealId());
            saveInvalid(req, "amount must be greater than 1");
            return;
        }

        // Parse timestamp
        OffsetDateTime ts;
        try {
            ts = OffsetDateTime.parse(req.getDealTimestamp());
        } catch (DateTimeParseException ex) {
            log.error("Invalid timestamp '{}' for dealId {}",
                    req.getDealTimestamp(), req.getDealId());
            saveInvalid(req, "invalid timestamp format: " + req.getDealTimestamp());
            return;
        }

        // Passed all validations -> save valid
        ValidTransaction v = ValidTransaction.builder()
                .dealId(req.getDealId())
                .fromCurrency(req.getFromCurrency().toUpperCase())
                .toCurrency(req.getToCurrency().toUpperCase())
                .amount(req.getAmount())
                .dealTimestamp(ts)
                .build();

        validRepo.save(v);

        log.info("Deal {} saved successfully as VALID", req.getDealId());
    }

    private void saveInvalid(DealRequest req, String error) {
        log.warn("Saving INVALID transaction {} - Cause: {}", req.getDealId(), error);

        OffsetDateTime ts = null;
        try {
            ts = OffsetDateTime.parse(req.getDealTimestamp());
        } catch (Exception e) {
            log.debug("Timestamp parsing failed inside saveInvalid for deal {}", req.getDealId());
        }

        InvalidTransaction it = InvalidTransaction.builder()
                .dealId(req.getDealId())
                .fromCurrency(req.getFromCurrency())
                .toCurrency(req.getToCurrency())
                .amount(req.getAmount())
                .dealTimestamp(ts)
                .errorMessage(error)
                .build();

        invalidRepo.save(it);

        log.info("Deal {} saved as INVALID", req.getDealId());
    }

}
