package com.astock.module.sample.api.vo;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import com.astock.module.sample.application.query.HistoricalCycleSamplePageQuery;

public class HistoricalCycleSamplePageVO {
    private HistoricalCycleSamplePageQuery query;
    private Boolean dataComplete;
    private String dataStatusText;
    private CycleSampleOverviewVO overview;
    private List<CycleSampleStageDistributionVO> stageDistributions;
    private List<CycleSampleTypeDistributionVO> typeDistributions;
    private List<CycleSampleConfirmDistributionVO> confirmDistributions;
    private List<CycleSampleListItemVO> samplePage;
    private List<CycleSampleListItemVO> highQualitySamples;
    private List<CycleSampleListItemVO> pendingConfirmSamples;
    private String conclusion;
    private List<String> riskTips;
    private LocalDate tradeDate;

    public HistoricalCycleSamplePageQuery getQuery() { return query; }
    public void setQuery(HistoricalCycleSamplePageQuery query) { this.query = query; }


    public Boolean getDataComplete() { return dataComplete; }
    public void setDataComplete(Boolean dataComplete) { this.dataComplete = dataComplete; }


    public String getDataStatusText() { return dataStatusText; }
    public void setDataStatusText(String dataStatusText) { this.dataStatusText = dataStatusText; }


    public CycleSampleOverviewVO getOverview() { return overview; }
    public void setOverview(CycleSampleOverviewVO overview) { this.overview = overview; }


    public List<CycleSampleStageDistributionVO> getStageDistributions() { return stageDistributions; }
    public void setStageDistributions(List<CycleSampleStageDistributionVO> stageDistributions) { this.stageDistributions = stageDistributions; }


    public List<CycleSampleTypeDistributionVO> getTypeDistributions() { return typeDistributions; }
    public void setTypeDistributions(List<CycleSampleTypeDistributionVO> typeDistributions) { this.typeDistributions = typeDistributions; }


    public List<CycleSampleConfirmDistributionVO> getConfirmDistributions() { return confirmDistributions; }
    public void setConfirmDistributions(List<CycleSampleConfirmDistributionVO> confirmDistributions) { this.confirmDistributions = confirmDistributions; }


    public List<CycleSampleListItemVO> getSamplePage() { return samplePage; }
    public void setSamplePage(List<CycleSampleListItemVO> samplePage) { this.samplePage = samplePage; }


    public List<CycleSampleListItemVO> getHighQualitySamples() { return highQualitySamples; }
    public void setHighQualitySamples(List<CycleSampleListItemVO> highQualitySamples) { this.highQualitySamples = highQualitySamples; }


    public List<CycleSampleListItemVO> getPendingConfirmSamples() { return pendingConfirmSamples; }
    public void setPendingConfirmSamples(List<CycleSampleListItemVO> pendingConfirmSamples) { this.pendingConfirmSamples = pendingConfirmSamples; }


    public String getConclusion() { return conclusion; }
    public void setConclusion(String conclusion) { this.conclusion = conclusion; }


    public List<String> getRiskTips() { return riskTips; }
    public void setRiskTips(List<String> riskTips) { this.riskTips = riskTips; }


    public LocalDate getTradeDate() { return tradeDate; }
    public void setTradeDate(LocalDate tradeDate) { this.tradeDate = tradeDate; }



    public static class CycleSampleOverviewVO {
        private Integer totalSampleCount;
        private Integer confirmedSampleCount;
        private Integer pendingConfirmCount;
        private Integer highQualitySampleCount;
        private String overviewText;

        public Integer getTotalSampleCount() { return totalSampleCount; }
        public void setTotalSampleCount(Integer totalSampleCount) { this.totalSampleCount = totalSampleCount; }


        public Integer getConfirmedSampleCount() { return confirmedSampleCount; }
        public void setConfirmedSampleCount(Integer confirmedSampleCount) { this.confirmedSampleCount = confirmedSampleCount; }


        public Integer getPendingConfirmCount() { return pendingConfirmCount; }
        public void setPendingConfirmCount(Integer pendingConfirmCount) { this.pendingConfirmCount = pendingConfirmCount; }


        public Integer getHighQualitySampleCount() { return highQualitySampleCount; }
        public void setHighQualitySampleCount(Integer highQualitySampleCount) { this.highQualitySampleCount = highQualitySampleCount; }


        public String getOverviewText() { return overviewText; }
        public void setOverviewText(String overviewText) { this.overviewText = overviewText; }

    }


    public static class CycleSampleStageDistributionVO {
        private String stageCode;
        private String stageName;
        private Integer sampleCount;
        private BigDecimal ratio;

        public String getStageCode() { return stageCode; }
        public void setStageCode(String stageCode) { this.stageCode = stageCode; }


        public String getStageName() { return stageName; }
        public void setStageName(String stageName) { this.stageName = stageName; }


        public Integer getSampleCount() { return sampleCount; }
        public void setSampleCount(Integer sampleCount) { this.sampleCount = sampleCount; }


        public BigDecimal getRatio() { return ratio; }
        public void setRatio(BigDecimal ratio) { this.ratio = ratio; }

    }


    public static class CycleSampleTypeDistributionVO {
        private String sampleType;
        private Integer sampleCount;
        private BigDecimal ratio;

        public String getSampleType() { return sampleType; }
        public void setSampleType(String sampleType) { this.sampleType = sampleType; }


        public Integer getSampleCount() { return sampleCount; }
        public void setSampleCount(Integer sampleCount) { this.sampleCount = sampleCount; }


        public BigDecimal getRatio() { return ratio; }
        public void setRatio(BigDecimal ratio) { this.ratio = ratio; }

    }


    public static class CycleSampleConfirmDistributionVO {
        private String confirmStatus;
        private Integer sampleCount;
        private BigDecimal ratio;

        public String getConfirmStatus() { return confirmStatus; }
        public void setConfirmStatus(String confirmStatus) { this.confirmStatus = confirmStatus; }


        public Integer getSampleCount() { return sampleCount; }
        public void setSampleCount(Integer sampleCount) { this.sampleCount = sampleCount; }


        public BigDecimal getRatio() { return ratio; }
        public void setRatio(BigDecimal ratio) { this.ratio = ratio; }

    }


    public static class CycleSampleListItemVO {
        private Long sampleId;
        private LocalDate tradeDate;
        private String sampleType;
        private String stageType;
        private String sampleStatus;
        private BigDecimal sampleConfidence;
        private String strongestMainline;
        private String leaderStockName;
        private BigDecimal future3dReturn;
        private BigDecimal maxDrawdown;
        private Boolean manuallyConfirmed;
        private String sampleText;

        public Long getSampleId() { return sampleId; }
        public void setSampleId(Long sampleId) { this.sampleId = sampleId; }


        public LocalDate getTradeDate() { return tradeDate; }
        public void setTradeDate(LocalDate tradeDate) { this.tradeDate = tradeDate; }


        public String getSampleType() { return sampleType; }
        public void setSampleType(String sampleType) { this.sampleType = sampleType; }


        public String getStageType() { return stageType; }
        public void setStageType(String stageType) { this.stageType = stageType; }


        public String getSampleStatus() { return sampleStatus; }
        public void setSampleStatus(String sampleStatus) { this.sampleStatus = sampleStatus; }


        public BigDecimal getSampleConfidence() { return sampleConfidence; }
        public void setSampleConfidence(BigDecimal sampleConfidence) { this.sampleConfidence = sampleConfidence; }


        public String getStrongestMainline() { return strongestMainline; }
        public void setStrongestMainline(String strongestMainline) { this.strongestMainline = strongestMainline; }


        public String getLeaderStockName() { return leaderStockName; }
        public void setLeaderStockName(String leaderStockName) { this.leaderStockName = leaderStockName; }


        public BigDecimal getFuture3dReturn() { return future3dReturn; }
        public void setFuture3dReturn(BigDecimal future3dReturn) { this.future3dReturn = future3dReturn; }


        public BigDecimal getMaxDrawdown() { return maxDrawdown; }
        public void setMaxDrawdown(BigDecimal maxDrawdown) { this.maxDrawdown = maxDrawdown; }


        public Boolean getManuallyConfirmed() { return manuallyConfirmed; }
        public void setManuallyConfirmed(Boolean manuallyConfirmed) { this.manuallyConfirmed = manuallyConfirmed; }


        public String getSampleText() { return sampleText; }
        public void setSampleText(String sampleText) { this.sampleText = sampleText; }

    }

}
