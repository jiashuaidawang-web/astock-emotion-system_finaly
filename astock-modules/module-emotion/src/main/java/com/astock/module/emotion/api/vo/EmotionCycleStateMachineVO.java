package com.astock.module.emotion.api.vo;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public class EmotionCycleStateMachineVO {
    private LocalDate tradeDate;
    private Boolean dataComplete;
    private String dataStatusText;
    private CurrentEmotionStageVO currentStage;
    private List<EmotionStageScoreVO> stageScores;
    private List<EmotionStagePathPointVO> recentStagePath;
    private List<EmotionStageTransitionVO> possibleTransitions;
    private EmotionStageEvidenceVO evidence;
    private List<HistoricalStageSampleVO> similarSamples;
    private StageFollowingStatVO followingStat;
    private List<StageContradictionVO> contradictions;
    private ManualStageAdjustmentVO manualAdjustment;
    private String conclusion;
    private List<String> riskTips;

    public LocalDate getTradeDate() { return tradeDate; }
    public void setTradeDate(LocalDate tradeDate) { this.tradeDate = tradeDate; }


    public Boolean getDataComplete() { return dataComplete; }
    public void setDataComplete(Boolean dataComplete) { this.dataComplete = dataComplete; }


    public String getDataStatusText() { return dataStatusText; }
    public void setDataStatusText(String dataStatusText) { this.dataStatusText = dataStatusText; }


    public CurrentEmotionStageVO getCurrentStage() { return currentStage; }
    public void setCurrentStage(CurrentEmotionStageVO currentStage) { this.currentStage = currentStage; }


    public List<EmotionStageScoreVO> getStageScores() { return stageScores; }
    public void setStageScores(List<EmotionStageScoreVO> stageScores) { this.stageScores = stageScores; }


    public List<EmotionStagePathPointVO> getRecentStagePath() { return recentStagePath; }
    public void setRecentStagePath(List<EmotionStagePathPointVO> recentStagePath) { this.recentStagePath = recentStagePath; }


    public List<EmotionStageTransitionVO> getPossibleTransitions() { return possibleTransitions; }
    public void setPossibleTransitions(List<EmotionStageTransitionVO> possibleTransitions) { this.possibleTransitions = possibleTransitions; }


    public EmotionStageEvidenceVO getEvidence() { return evidence; }
    public void setEvidence(EmotionStageEvidenceVO evidence) { this.evidence = evidence; }


    public List<HistoricalStageSampleVO> getSimilarSamples() { return similarSamples; }
    public void setSimilarSamples(List<HistoricalStageSampleVO> similarSamples) { this.similarSamples = similarSamples; }


    public StageFollowingStatVO getFollowingStat() { return followingStat; }
    public void setFollowingStat(StageFollowingStatVO followingStat) { this.followingStat = followingStat; }


    public List<StageContradictionVO> getContradictions() { return contradictions; }
    public void setContradictions(List<StageContradictionVO> contradictions) { this.contradictions = contradictions; }


    public ManualStageAdjustmentVO getManualAdjustment() { return manualAdjustment; }
    public void setManualAdjustment(ManualStageAdjustmentVO manualAdjustment) { this.manualAdjustment = manualAdjustment; }


    public String getConclusion() { return conclusion; }
    public void setConclusion(String conclusion) { this.conclusion = conclusion; }


    public List<String> getRiskTips() { return riskTips; }
    public void setRiskTips(List<String> riskTips) { this.riskTips = riskTips; }



    public static class CurrentEmotionStageVO {
        private String stageCode;
        private String stageName;
        private BigDecimal stageScore;
        private BigDecimal confidence;
        private String stageText;

        public String getStageCode() { return stageCode; }
        public void setStageCode(String stageCode) { this.stageCode = stageCode; }


        public String getStageName() { return stageName; }
        public void setStageName(String stageName) { this.stageName = stageName; }


        public BigDecimal getStageScore() { return stageScore; }
        public void setStageScore(BigDecimal stageScore) { this.stageScore = stageScore; }


        public BigDecimal getConfidence() { return confidence; }
        public void setConfidence(BigDecimal confidence) { this.confidence = confidence; }


        public String getStageText() { return stageText; }
        public void setStageText(String stageText) { this.stageText = stageText; }

    }


    public static class EmotionStageScoreVO {
        private String stageCode;
        private String stageName;
        private BigDecimal stageScore;
        private Integer rankNo;
        private BigDecimal factorPercentileMatchScore;
        private BigDecimal historicalSampleSimilarityScore;
        private BigDecimal stagePathMatchScore;
        private BigDecimal followingValidationScore;
        private BigDecimal manualSampleCorrectionScore;
        private Boolean primary;
        private Boolean candidate;
        private String scoreExplanation;

        public String getStageCode() { return stageCode; }
        public void setStageCode(String stageCode) { this.stageCode = stageCode; }


        public String getStageName() { return stageName; }
        public void setStageName(String stageName) { this.stageName = stageName; }


        public BigDecimal getStageScore() { return stageScore; }
        public void setStageScore(BigDecimal stageScore) { this.stageScore = stageScore; }


        public Integer getRankNo() { return rankNo; }
        public void setRankNo(Integer rankNo) { this.rankNo = rankNo; }


        public BigDecimal getFactorPercentileMatchScore() { return factorPercentileMatchScore; }
        public void setFactorPercentileMatchScore(BigDecimal factorPercentileMatchScore) { this.factorPercentileMatchScore = factorPercentileMatchScore; }


        public BigDecimal getHistoricalSampleSimilarityScore() { return historicalSampleSimilarityScore; }
        public void setHistoricalSampleSimilarityScore(BigDecimal historicalSampleSimilarityScore) { this.historicalSampleSimilarityScore = historicalSampleSimilarityScore; }


        public BigDecimal getStagePathMatchScore() { return stagePathMatchScore; }
        public void setStagePathMatchScore(BigDecimal stagePathMatchScore) { this.stagePathMatchScore = stagePathMatchScore; }


        public BigDecimal getFollowingValidationScore() { return followingValidationScore; }
        public void setFollowingValidationScore(BigDecimal followingValidationScore) { this.followingValidationScore = followingValidationScore; }


        public BigDecimal getManualSampleCorrectionScore() { return manualSampleCorrectionScore; }
        public void setManualSampleCorrectionScore(BigDecimal manualSampleCorrectionScore) { this.manualSampleCorrectionScore = manualSampleCorrectionScore; }


        public Boolean getPrimary() { return primary; }
        public void setPrimary(Boolean primary) { this.primary = primary; }


        public Boolean getCandidate() { return candidate; }
        public void setCandidate(Boolean candidate) { this.candidate = candidate; }


        public String getScoreExplanation() { return scoreExplanation; }
        public void setScoreExplanation(String scoreExplanation) { this.scoreExplanation = scoreExplanation; }

    }


    public static class EmotionStagePathPointVO {
        private LocalDate tradeDate;
        private String stageCode;
        private String stageName;
        private BigDecimal confidence;

        public LocalDate getTradeDate() { return tradeDate; }
        public void setTradeDate(LocalDate tradeDate) { this.tradeDate = tradeDate; }


        public String getStageCode() { return stageCode; }
        public void setStageCode(String stageCode) { this.stageCode = stageCode; }


        public String getStageName() { return stageName; }
        public void setStageName(String stageName) { this.stageName = stageName; }


        public BigDecimal getConfidence() { return confidence; }
        public void setConfidence(BigDecimal confidence) { this.confidence = confidence; }

    }


    public static class EmotionStageTransitionVO {
        private String fromStage;
        private String toStage;
        private BigDecimal transitionProbability;
        private BigDecimal transitionScore;
        private String transitionText;

        public String getFromStage() { return fromStage; }
        public void setFromStage(String fromStage) { this.fromStage = fromStage; }


        public String getToStage() { return toStage; }
        public void setToStage(String toStage) { this.toStage = toStage; }


        public BigDecimal getTransitionProbability() { return transitionProbability; }
        public void setTransitionProbability(BigDecimal transitionProbability) { this.transitionProbability = transitionProbability; }


        public BigDecimal getTransitionScore() { return transitionScore; }
        public void setTransitionScore(BigDecimal transitionScore) { this.transitionScore = transitionScore; }


        public String getTransitionText() { return transitionText; }
        public void setTransitionText(String transitionText) { this.transitionText = transitionText; }

    }


    public static class EmotionStageEvidenceVO {
        private List<String> factorEvidences;
        private List<String> sampleEvidences;
        private List<String> pathEvidences;
        private String evidenceSummary;

        public List<String> getFactorEvidences() { return factorEvidences; }
        public void setFactorEvidences(List<String> factorEvidences) { this.factorEvidences = factorEvidences; }


        public List<String> getSampleEvidences() { return sampleEvidences; }
        public void setSampleEvidences(List<String> sampleEvidences) { this.sampleEvidences = sampleEvidences; }


        public List<String> getPathEvidences() { return pathEvidences; }
        public void setPathEvidences(List<String> pathEvidences) { this.pathEvidences = pathEvidences; }


        public String getEvidenceSummary() { return evidenceSummary; }
        public void setEvidenceSummary(String evidenceSummary) { this.evidenceSummary = evidenceSummary; }

    }


    public static class HistoricalStageSampleVO {
        private Long sampleId;
        private LocalDate tradeDate;
        private String stageCode;
        private BigDecimal similarityScore;
        private Boolean manuallyConfirmed;
        private String sampleText;

        public Long getSampleId() { return sampleId; }
        public void setSampleId(Long sampleId) { this.sampleId = sampleId; }


        public LocalDate getTradeDate() { return tradeDate; }
        public void setTradeDate(LocalDate tradeDate) { this.tradeDate = tradeDate; }


        public String getStageCode() { return stageCode; }
        public void setStageCode(String stageCode) { this.stageCode = stageCode; }


        public BigDecimal getSimilarityScore() { return similarityScore; }
        public void setSimilarityScore(BigDecimal similarityScore) { this.similarityScore = similarityScore; }


        public Boolean getManuallyConfirmed() { return manuallyConfirmed; }
        public void setManuallyConfirmed(Boolean manuallyConfirmed) { this.manuallyConfirmed = manuallyConfirmed; }


        public String getSampleText() { return sampleText; }
        public void setSampleText(String sampleText) { this.sampleText = sampleText; }

    }


    public static class StageFollowingStatVO {
        private Integer sampleCount;
        private BigDecimal future3dAvgReturn;
        private BigDecimal future5dAvgReturn;
        private BigDecimal maxDrawdown;
        private String statText;

        public Integer getSampleCount() { return sampleCount; }
        public void setSampleCount(Integer sampleCount) { this.sampleCount = sampleCount; }


        public BigDecimal getFuture3dAvgReturn() { return future3dAvgReturn; }
        public void setFuture3dAvgReturn(BigDecimal future3dAvgReturn) { this.future3dAvgReturn = future3dAvgReturn; }


        public BigDecimal getFuture5dAvgReturn() { return future5dAvgReturn; }
        public void setFuture5dAvgReturn(BigDecimal future5dAvgReturn) { this.future5dAvgReturn = future5dAvgReturn; }


        public BigDecimal getMaxDrawdown() { return maxDrawdown; }
        public void setMaxDrawdown(BigDecimal maxDrawdown) { this.maxDrawdown = maxDrawdown; }


        public String getStatText() { return statText; }
        public void setStatText(String statText) { this.statText = statText; }

    }


    public static class StageContradictionVO {
        private String contradictionCode;
        private String contradictionName;
        private String description;
        private String impact;

        public String getContradictionCode() { return contradictionCode; }
        public void setContradictionCode(String contradictionCode) { this.contradictionCode = contradictionCode; }


        public String getContradictionName() { return contradictionName; }
        public void setContradictionName(String contradictionName) { this.contradictionName = contradictionName; }


        public String getDescription() { return description; }
        public void setDescription(String description) { this.description = description; }


        public String getImpact() { return impact; }
        public void setImpact(String impact) { this.impact = impact; }

    }


    public static class ManualStageAdjustmentVO {
        private Boolean adjusted;
        private String systemStage;
        private String manualStage;
        private String adjustReason;
        private String adjustedBy;

        public Boolean getAdjusted() { return adjusted; }
        public void setAdjusted(Boolean adjusted) { this.adjusted = adjusted; }


        public String getSystemStage() { return systemStage; }
        public void setSystemStage(String systemStage) { this.systemStage = systemStage; }


        public String getManualStage() { return manualStage; }
        public void setManualStage(String manualStage) { this.manualStage = manualStage; }


        public String getAdjustReason() { return adjustReason; }
        public void setAdjustReason(String adjustReason) { this.adjustReason = adjustReason; }


        public String getAdjustedBy() { return adjustedBy; }
        public void setAdjustedBy(String adjustedBy) { this.adjustedBy = adjustedBy; }

    }

}
