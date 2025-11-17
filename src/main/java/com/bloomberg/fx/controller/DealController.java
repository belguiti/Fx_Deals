package com.bloomberg.fx.controller;

import com.bloomberg.fx.dto.DealRequest;
import com.bloomberg.fx.service.DealValidationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/deals")
@RequiredArgsConstructor
public class DealController {
    private final DealValidationService validationService;

    @PostMapping
    public ResponseEntity<?> submitDeal(@Valid @RequestBody DealRequest req) {
        validationService.processDeal(req);
        return ResponseEntity.ok().body("Processed");
    }
}
