package com.astock.module.similarity.domain.model;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.EnumMap;
import java.util.Map;

public class SimilarityFeatureVector {
    private LocalDate tradeDate;
    private String stageCode;
    private Long sampleId;
    private final EnumMap<SimilarityDimensionType, BigDecimal> dimensions = new EnumMap<>(SimilarityDimensionType.class);

    public LocalDate getTradeDate() { return tradeDate; }
    public void setTradeDate(LocalDate tradeDate) { this.tradeDate = tradeDate; }
    public String getStageCode() { return stageCode; }
    public void setStageCode(String stageCode) { this.stageCode = stageCode; }
    public Long getSampleId() { return sampleId; }
    public void setSampleId(Long sampleId) { this.sampleId = sampleId; }

    public void put(SimilarityDimensionType dimension, BigDecimal value) {
        dimensions.put(dimension, value);
    }

    public BigDecimal get(SimilarityDimensionType dimension) {
        return dimensions.getOrDefault(dimension, BigDecimal.ZERO);
    }

    public Map<SimilarityDimensionType, BigDecimal> getDimensions() {
        return dimensions;
    }
}
