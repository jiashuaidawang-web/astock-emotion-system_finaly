package com.astock.module.sector.api.vo;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public class SectorStrengthPageVO {
    private LocalDate tradeDate;
    private Boolean dataComplete;
    private String dataStatusText;
    private SectorStrengthOverviewVO overview;
    private List<SectorStrengthRankVO> industryRanks;
    private List<SectorStrengthRankVO> conceptRanks;
    private List<SectorStrengthRankVO> manualThemeRanks;
    private List<SectorLimitUpDensityRankVO> limitUpDensityRanks;
    private List<SectorTurnoverRankVO> turnoverRanks;
    private List<SectorContinuityRankVO> continuityRanks;
    private List<SectorLadderVO> sectorLadders;
    private List<SectorDivergenceRiskVO> divergenceRisks;
    private List<SectorMainlineRelationVO> mainlineRelations;
    private String conclusion;
    private List<String> riskTips;

    public LocalDate getTradeDate() { return tradeDate; }
    public void setTradeDate(LocalDate tradeDate) { this.tradeDate = tradeDate; }


    public Boolean getDataComplete() { return dataComplete; }
    public void setDataComplete(Boolean dataComplete) { this.dataComplete = dataComplete; }


    public String getDataStatusText() { return dataStatusText; }
    public void setDataStatusText(String dataStatusText) { this.dataStatusText = dataStatusText; }


    public SectorStrengthOverviewVO getOverview() { return overview; }
    public void setOverview(SectorStrengthOverviewVO overview) { this.overview = overview; }


    public List<SectorStrengthRankVO> getIndustryRanks() { return industryRanks; }
    public void setIndustryRanks(List<SectorStrengthRankVO> industryRanks) { this.industryRanks = industryRanks; }


    public List<SectorStrengthRankVO> getConceptRanks() { return conceptRanks; }
    public void setConceptRanks(List<SectorStrengthRankVO> conceptRanks) { this.conceptRanks = conceptRanks; }


    public List<SectorStrengthRankVO> getManualThemeRanks() { return manualThemeRanks; }
    public void setManualThemeRanks(List<SectorStrengthRankVO> manualThemeRanks) { this.manualThemeRanks = manualThemeRanks; }


    public List<SectorLimitUpDensityRankVO> getLimitUpDensityRanks() { return limitUpDensityRanks; }
    public void setLimitUpDensityRanks(List<SectorLimitUpDensityRankVO> limitUpDensityRanks) { this.limitUpDensityRanks = limitUpDensityRanks; }


    public List<SectorTurnoverRankVO> getTurnoverRanks() { return turnoverRanks; }
    public void setTurnoverRanks(List<SectorTurnoverRankVO> turnoverRanks) { this.turnoverRanks = turnoverRanks; }


    public List<SectorContinuityRankVO> getContinuityRanks() { return continuityRanks; }
    public void setContinuityRanks(List<SectorContinuityRankVO> continuityRanks) { this.continuityRanks = continuityRanks; }


    public List<SectorLadderVO> getSectorLadders() { return sectorLadders; }
    public void setSectorLadders(List<SectorLadderVO> sectorLadders) { this.sectorLadders = sectorLadders; }


    public List<SectorDivergenceRiskVO> getDivergenceRisks() { return divergenceRisks; }
    public void setDivergenceRisks(List<SectorDivergenceRiskVO> divergenceRisks) { this.divergenceRisks = divergenceRisks; }


    public List<SectorMainlineRelationVO> getMainlineRelations() { return mainlineRelations; }
    public void setMainlineRelations(List<SectorMainlineRelationVO> mainlineRelations) { this.mainlineRelations = mainlineRelations; }


    public String getConclusion() { return conclusion; }
    public void setConclusion(String conclusion) { this.conclusion = conclusion; }


    public List<String> getRiskTips() { return riskTips; }
    public void setRiskTips(List<String> riskTips) { this.riskTips = riskTips; }



    public static class SectorStrengthOverviewVO {
        private Integer sectorCount;
        private String strongestSectorName;
        private BigDecimal strongestScore;
        private Integer mainlineRelatedCount;
        private String overviewText;

        public Integer getSectorCount() { return sectorCount; }
        public void setSectorCount(Integer sectorCount) { this.sectorCount = sectorCount; }


        public String getStrongestSectorName() { return strongestSectorName; }
        public void setStrongestSectorName(String strongestSectorName) { this.strongestSectorName = strongestSectorName; }


        public BigDecimal getStrongestScore() { return strongestScore; }
        public void setStrongestScore(BigDecimal strongestScore) { this.strongestScore = strongestScore; }


        public Integer getMainlineRelatedCount() { return mainlineRelatedCount; }
        public void setMainlineRelatedCount(Integer mainlineRelatedCount) { this.mainlineRelatedCount = mainlineRelatedCount; }


        public String getOverviewText() { return overviewText; }
        public void setOverviewText(String overviewText) { this.overviewText = overviewText; }

    }


    public static class SectorStrengthRankVO {
        private String sectorCode;
        private String sectorName;
        private String sectorType;
        private Integer rankNo;
        private BigDecimal sectorStrengthScore;
        private BigDecimal pctChange;
        private Integer limitUpCount;
        private BigDecimal turnoverAmount;
        private Boolean mainlineRelated;
        private String rankText;

        public String getSectorCode() { return sectorCode; }
        public void setSectorCode(String sectorCode) { this.sectorCode = sectorCode; }


        public String getSectorName() { return sectorName; }
        public void setSectorName(String sectorName) { this.sectorName = sectorName; }


        public String getSectorType() { return sectorType; }
        public void setSectorType(String sectorType) { this.sectorType = sectorType; }


        public Integer getRankNo() { return rankNo; }
        public void setRankNo(Integer rankNo) { this.rankNo = rankNo; }


        public BigDecimal getSectorStrengthScore() { return sectorStrengthScore; }
        public void setSectorStrengthScore(BigDecimal sectorStrengthScore) { this.sectorStrengthScore = sectorStrengthScore; }


        public BigDecimal getPctChange() { return pctChange; }
        public void setPctChange(BigDecimal pctChange) { this.pctChange = pctChange; }


        public Integer getLimitUpCount() { return limitUpCount; }
        public void setLimitUpCount(Integer limitUpCount) { this.limitUpCount = limitUpCount; }


        public BigDecimal getTurnoverAmount() { return turnoverAmount; }
        public void setTurnoverAmount(BigDecimal turnoverAmount) { this.turnoverAmount = turnoverAmount; }


        public Boolean getMainlineRelated() { return mainlineRelated; }
        public void setMainlineRelated(Boolean mainlineRelated) { this.mainlineRelated = mainlineRelated; }


        public String getRankText() { return rankText; }
        public void setRankText(String rankText) { this.rankText = rankText; }

    }


    public static class SectorLimitUpDensityRankVO {
        private String sectorCode;
        private String sectorName;
        private BigDecimal limitUpDensityScore;
        private Integer limitUpCount;
        private Integer stockCount;

        public String getSectorCode() { return sectorCode; }
        public void setSectorCode(String sectorCode) { this.sectorCode = sectorCode; }


        public String getSectorName() { return sectorName; }
        public void setSectorName(String sectorName) { this.sectorName = sectorName; }


        public BigDecimal getLimitUpDensityScore() { return limitUpDensityScore; }
        public void setLimitUpDensityScore(BigDecimal limitUpDensityScore) { this.limitUpDensityScore = limitUpDensityScore; }


        public Integer getLimitUpCount() { return limitUpCount; }
        public void setLimitUpCount(Integer limitUpCount) { this.limitUpCount = limitUpCount; }


        public Integer getStockCount() { return stockCount; }
        public void setStockCount(Integer stockCount) { this.stockCount = stockCount; }

    }


    public static class SectorTurnoverRankVO {
        private String sectorCode;
        private String sectorName;
        private BigDecimal turnoverAmount;
        private BigDecimal turnoverScore;

        public String getSectorCode() { return sectorCode; }
        public void setSectorCode(String sectorCode) { this.sectorCode = sectorCode; }


        public String getSectorName() { return sectorName; }
        public void setSectorName(String sectorName) { this.sectorName = sectorName; }


        public BigDecimal getTurnoverAmount() { return turnoverAmount; }
        public void setTurnoverAmount(BigDecimal turnoverAmount) { this.turnoverAmount = turnoverAmount; }


        public BigDecimal getTurnoverScore() { return turnoverScore; }
        public void setTurnoverScore(BigDecimal turnoverScore) { this.turnoverScore = turnoverScore; }

    }


    public static class SectorContinuityRankVO {
        private String sectorCode;
        private String sectorName;
        private BigDecimal continuityScore;
        private String continuityText;

        public String getSectorCode() { return sectorCode; }
        public void setSectorCode(String sectorCode) { this.sectorCode = sectorCode; }


        public String getSectorName() { return sectorName; }
        public void setSectorName(String sectorName) { this.sectorName = sectorName; }


        public BigDecimal getContinuityScore() { return continuityScore; }
        public void setContinuityScore(BigDecimal continuityScore) { this.continuityScore = continuityScore; }


        public String getContinuityText() { return continuityText; }
        public void setContinuityText(String continuityText) { this.continuityText = continuityText; }

    }


    public static class SectorLadderVO {
        private String sectorCode;
        private String sectorName;
        private Integer maxBoardHeight;
        private Integer limitUpCount;
        private String ladderText;

        public String getSectorCode() { return sectorCode; }
        public void setSectorCode(String sectorCode) { this.sectorCode = sectorCode; }


        public String getSectorName() { return sectorName; }
        public void setSectorName(String sectorName) { this.sectorName = sectorName; }


        public Integer getMaxBoardHeight() { return maxBoardHeight; }
        public void setMaxBoardHeight(Integer maxBoardHeight) { this.maxBoardHeight = maxBoardHeight; }


        public Integer getLimitUpCount() { return limitUpCount; }
        public void setLimitUpCount(Integer limitUpCount) { this.limitUpCount = limitUpCount; }


        public String getLadderText() { return ladderText; }
        public void setLadderText(String ladderText) { this.ladderText = ladderText; }

    }


    public static class SectorDivergenceRiskVO {
        private String sectorCode;
        private String sectorName;
        private BigDecimal divergenceRiskScore;
        private String riskLevel;
        private String riskText;

        public String getSectorCode() { return sectorCode; }
        public void setSectorCode(String sectorCode) { this.sectorCode = sectorCode; }


        public String getSectorName() { return sectorName; }
        public void setSectorName(String sectorName) { this.sectorName = sectorName; }


        public BigDecimal getDivergenceRiskScore() { return divergenceRiskScore; }
        public void setDivergenceRiskScore(BigDecimal divergenceRiskScore) { this.divergenceRiskScore = divergenceRiskScore; }


        public String getRiskLevel() { return riskLevel; }
        public void setRiskLevel(String riskLevel) { this.riskLevel = riskLevel; }


        public String getRiskText() { return riskText; }
        public void setRiskText(String riskText) { this.riskText = riskText; }

    }


    public static class SectorMainlineRelationVO {
        private String sectorCode;
        private String sectorName;
        private Long mainlineId;
        private String mainlineName;
        private String relationText;

        public String getSectorCode() { return sectorCode; }
        public void setSectorCode(String sectorCode) { this.sectorCode = sectorCode; }


        public String getSectorName() { return sectorName; }
        public void setSectorName(String sectorName) { this.sectorName = sectorName; }


        public Long getMainlineId() { return mainlineId; }
        public void setMainlineId(Long mainlineId) { this.mainlineId = mainlineId; }


        public String getMainlineName() { return mainlineName; }
        public void setMainlineName(String mainlineName) { this.mainlineName = mainlineName; }


        public String getRelationText() { return relationText; }
        public void setRelationText(String relationText) { this.relationText = relationText; }

    }

}
