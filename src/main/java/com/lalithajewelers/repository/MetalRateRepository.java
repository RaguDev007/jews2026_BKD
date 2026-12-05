package com.lalithajewelers.repository;

import com.lalithajewelers.entity.MetalRate;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

/**
 * ================================================================
 * REPOSITORY LAYER — MetalRateRepository
 * ----------------------------------------------------------------
 * `findTopByMetalTypeOrderByUpdatedAtDesc` returns the latest rate
 * row for a given metal — this is how we keep a full rate HISTORY
 * while only ever displaying the newest value on the site.
 * ================================================================
 */
public interface MetalRateRepository extends JpaRepository<MetalRate, Long> {
    Optional<MetalRate> findTopByMetalTypeOrderByUpdatedAtDesc(MetalRate.MetalType metalType);
}
