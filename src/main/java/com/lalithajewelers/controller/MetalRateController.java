package com.lalithajewelers.controller;

import com.lalithajewelers.dto.MetalRateDTO;
import com.lalithajewelers.entity.MetalRate;
import com.lalithajewelers.service.MetalRateService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * ================================================================
 * CONTROLLER LAYER — MetalRateController
 * ----------------------------------------------------------------
 * Public GET  -> powers the "Today's Rate" page everyone can see.
 * Protected PUT (/api/admin/...) -> only Prabhas can update rates.
 * ================================================================
 */
@RestController
@RequiredArgsConstructor
public class MetalRateController {

    private final MetalRateService metalRateService;

    // GET /api/metal-rates -> [{GOLD_22K,...}, {GOLD_24K,...}, {SILVER,...}]
    @GetMapping("/api/metal-rates")
    public List<MetalRateDTO> getTodayRates() {
        return metalRateService.getTodayRates();
    }

    // PUT /api/admin/metal-rates/GOLD_22K   { "ratePerGram": 6540.00, "market": "..." }
    @PutMapping("/api/admin/metal-rates/{metalType}")
    public MetalRateDTO updateRate(@PathVariable MetalRate.MetalType metalType, @Valid @RequestBody MetalRateDTO dto) {
        return metalRateService.updateRate(metalType, dto);
    }
}
