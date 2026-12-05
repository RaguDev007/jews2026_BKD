package com.lalithajewelers.service;

import com.lalithajewelers.dto.MetalRateDTO;
import com.lalithajewelers.entity.MetalRate;
import java.util.List;

/**
 * ================================================================
 * SERVICE LAYER (interface) — MetalRateService
 * ================================================================
 */
public interface MetalRateService {
    List<MetalRateDTO> getTodayRates();
    MetalRateDTO updateRate(MetalRate.MetalType metalType, MetalRateDTO dto);
}
