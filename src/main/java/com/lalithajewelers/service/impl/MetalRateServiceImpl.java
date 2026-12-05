package com.lalithajewelers.service.impl;

import com.lalithajewelers.dto.MetalRateDTO;
import com.lalithajewelers.entity.MetalRate;
import com.lalithajewelers.repository.MetalRateRepository;
import com.lalithajewelers.service.MetalRateService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * ================================================================
 * SERVICE LAYER (impl) — MetalRateServiceImpl
 * ----------------------------------------------------------------
 * Powers the "Today's Gold & Silver Rate" page.
 * STEP 1: getTodayRates() reads the LATEST row for each metal type.
 * STEP 2: updateRate() is called from the admin panel and simply
 *         INSERTS a new row (keeps a full price-history table for
 *         free — handy later for a "rate trend" chart).
 * ================================================================
 */
@Service
@RequiredArgsConstructor
public class MetalRateServiceImpl implements MetalRateService {

    private final MetalRateRepository metalRateRepository;

    @Override
    public List<MetalRateDTO> getTodayRates() {
        return List.of(
                latestOrDefault(MetalRate.MetalType.GOLD_22K),
                latestOrDefault(MetalRate.MetalType.GOLD_24K),
                latestOrDefault(MetalRate.MetalType.SILVER)
        );
    }

    @Override
    public MetalRateDTO updateRate(MetalRate.MetalType metalType, MetalRateDTO dto) {
        MetalRate rate = MetalRate.builder()
                .metalType(metalType)
                .ratePerGram(dto.getRatePerGram())
                .market(dto.getMarket() != null ? dto.getMarket() : "Telangana / Hyderabad Bullion Market")
                .build();

        MetalRate saved = metalRateRepository.save(rate);
        return toDTO(saved);
    }

    private MetalRateDTO latestOrDefault(MetalRate.MetalType type) {
        return metalRateRepository.findTopByMetalTypeOrderByUpdatedAtDesc(type)
                .map(this::toDTO)
                .orElse(MetalRateDTO.builder()
                        .metalType(type.name())
                        .ratePerGram(java.math.BigDecimal.ZERO)
                        .market("Not yet updated by admin")
                        .build());
    }

    private MetalRateDTO toDTO(MetalRate r) {
        return MetalRateDTO.builder()
                .metalType(r.getMetalType().name())
                .ratePerGram(r.getRatePerGram())
                .market(r.getMarket())
                .updatedAt(r.getUpdatedAt())
                .build();
    }
}
