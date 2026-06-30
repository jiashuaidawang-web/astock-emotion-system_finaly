package com.astock.module.similarity.domain.model;

import java.math.BigDecimal;

public class SimilarityDimensionScore {
    private SimilarityDimensionType dimensionType;
    private BigDecimal currentValue;
    private BigDecimal historicalValue;
    private BigDecimal similarityScore;

    public SimilarityDimensionType getDimensionType() { return dimensionType; }
    public void setDimensionType(SimilarityDimensionType dimensionType) { this.dimensionType = dimensionType; }
    public BigDecimal getCurrentValue() { return currentValue; }
    public void setCurrentValue(BigDecimal currentValue) { this.currentValue = currentValue; }
    public BigDecimal getHistoricalValue() { return historicalValue; }
    public void setHistoricalValue(BigDecimal historicalValue) { this.historicalValue = historicalValue; }
    public BigDecimal getSimilarityScore() { return similarityScore; }
    public void setSimilarityScore(BigDecimal similarityScore) { this.similarityScore = similarityScore; }
}
