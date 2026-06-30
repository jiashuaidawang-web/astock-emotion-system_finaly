package com.astock.module.review.api.vo;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public class DailyReviewWorkbenchVO {
    private LocalDate tradeDate;
    private Boolean dataComplete;
    private String dataStatusText;
    private DailyReviewOverviewVO overview;
    private DailyReviewStatusVO reviewStatus;
    private ReviewMarketSectionVO marketSection;
    private ReviewEmotionSectionVO emotionSection;
    private ReviewSimilaritySectionVO similaritySection;
    private ReviewMainlineSectionVO mainlineSection;
    private ReviewLeaderSectionVO leaderSection;
    private ReviewPatternSectionVO patternSection;
    private ReviewRiskSectionVO riskSection;
    private ReviewBacktestSectionVO backtestSection;
    private ManualReviewSectionVO manualSection;
    private NextDayObservationPlanVO nextDayPlan;
    private List<DailyReviewChecklistVO> checklists;
    private List<DailyReviewAuditLogVO> auditLogs;
    private String conclusion;
    private List<String> riskTips;

    public LocalDate getTradeDate() { return tradeDate; }
    public void setTradeDate(LocalDate tradeDate) { this.tradeDate = tradeDate; }


    public Boolean getDataComplete() { return dataComplete; }
    public void setDataComplete(Boolean dataComplete) { this.dataComplete = dataComplete; }


    public String getDataStatusText() { return dataStatusText; }
    public void setDataStatusText(String dataStatusText) { this.dataStatusText = dataStatusText; }


    public DailyReviewOverviewVO getOverview() { return overview; }
    public void setOverview(DailyReviewOverviewVO overview) { this.overview = overview; }


    public DailyReviewStatusVO getReviewStatus() { return reviewStatus; }
    public void setReviewStatus(DailyReviewStatusVO reviewStatus) { this.reviewStatus = reviewStatus; }


    public ReviewMarketSectionVO getMarketSection() { return marketSection; }
    public void setMarketSection(ReviewMarketSectionVO marketSection) { this.marketSection = marketSection; }


    public ReviewEmotionSectionVO getEmotionSection() { return emotionSection; }
    public void setEmotionSection(ReviewEmotionSectionVO emotionSection) { this.emotionSection = emotionSection; }


    public ReviewSimilaritySectionVO getSimilaritySection() { return similaritySection; }
    public void setSimilaritySection(ReviewSimilaritySectionVO similaritySection) { this.similaritySection = similaritySection; }


    public ReviewMainlineSectionVO getMainlineSection() { return mainlineSection; }
    public void setMainlineSection(ReviewMainlineSectionVO mainlineSection) { this.mainlineSection = mainlineSection; }


    public ReviewLeaderSectionVO getLeaderSection() { return leaderSection; }
    public void setLeaderSection(ReviewLeaderSectionVO leaderSection) { this.leaderSection = leaderSection; }


    public ReviewPatternSectionVO getPatternSection() { return patternSection; }
    public void setPatternSection(ReviewPatternSectionVO patternSection) { this.patternSection = patternSection; }


    public ReviewRiskSectionVO getRiskSection() { return riskSection; }
    public void setRiskSection(ReviewRiskSectionVO riskSection) { this.riskSection = riskSection; }


    public ReviewBacktestSectionVO getBacktestSection() { return backtestSection; }
    public void setBacktestSection(ReviewBacktestSectionVO backtestSection) { this.backtestSection = backtestSection; }


    public ManualReviewSectionVO getManualSection() { return manualSection; }
    public void setManualSection(ManualReviewSectionVO manualSection) { this.manualSection = manualSection; }


    public NextDayObservationPlanVO getNextDayPlan() { return nextDayPlan; }
    public void setNextDayPlan(NextDayObservationPlanVO nextDayPlan) { this.nextDayPlan = nextDayPlan; }


    public List<DailyReviewChecklistVO> getChecklists() { return checklists; }
    public void setChecklists(List<DailyReviewChecklistVO> checklists) { this.checklists = checklists; }


    public List<DailyReviewAuditLogVO> getAuditLogs() { return auditLogs; }
    public void setAuditLogs(List<DailyReviewAuditLogVO> auditLogs) { this.auditLogs = auditLogs; }


    public String getConclusion() { return conclusion; }
    public void setConclusion(String conclusion) { this.conclusion = conclusion; }


    public List<String> getRiskTips() { return riskTips; }
    public void setRiskTips(List<String> riskTips) { this.riskTips = riskTips; }



    public static class DailyReviewOverviewVO {
        private String reviewStatus;
        private Boolean systemConclusionAccepted;
        private Boolean hasManualAdjustment;
        private Boolean cycleSampleConfirmed;
        private Boolean summaryGenerated;
        private String overviewText;

        public String getReviewStatus() { return reviewStatus; }
        public void setReviewStatus(String reviewStatus) { this.reviewStatus = reviewStatus; }


        public Boolean getSystemConclusionAccepted() { return systemConclusionAccepted; }
        public void setSystemConclusionAccepted(Boolean systemConclusionAccepted) { this.systemConclusionAccepted = systemConclusionAccepted; }


        public Boolean getHasManualAdjustment() { return hasManualAdjustment; }
        public void setHasManualAdjustment(Boolean hasManualAdjustment) { this.hasManualAdjustment = hasManualAdjustment; }


        public Boolean getCycleSampleConfirmed() { return cycleSampleConfirmed; }
        public void setCycleSampleConfirmed(Boolean cycleSampleConfirmed) { this.cycleSampleConfirmed = cycleSampleConfirmed; }


        public Boolean getSummaryGenerated() { return summaryGenerated; }
        public void setSummaryGenerated(Boolean summaryGenerated) { this.summaryGenerated = summaryGenerated; }


        public String getOverviewText() { return overviewText; }
        public void setOverviewText(String overviewText) { this.overviewText = overviewText; }

    }


    public static class DailyReviewStatusVO {
        private String status;
        private Integer draftVersion;
        private String createdBy;
        private LocalDateTime submittedAt;
        private LocalDateTime lockedAt;

        public String getStatus() { return status; }
        public void setStatus(String status) { this.status = status; }


        public Integer getDraftVersion() { return draftVersion; }
        public void setDraftVersion(Integer draftVersion) { this.draftVersion = draftVersion; }


        public String getCreatedBy() { return createdBy; }
        public void setCreatedBy(String createdBy) { this.createdBy = createdBy; }


        public LocalDateTime getSubmittedAt() { return submittedAt; }
        public void setSubmittedAt(LocalDateTime submittedAt) { this.submittedAt = submittedAt; }


        public LocalDateTime getLockedAt() { return lockedAt; }
        public void setLockedAt(LocalDateTime lockedAt) { this.lockedAt = lockedAt; }

    }


    public static class ReviewMarketSectionVO {
        private String summaryText;
        private List<String> keyEvidences;
        private List<String> keyRisks;

        public String getSummaryText() { return summaryText; }
        public void setSummaryText(String summaryText) { this.summaryText = summaryText; }


        public List<String> getKeyEvidences() { return keyEvidences; }
        public void setKeyEvidences(List<String> keyEvidences) { this.keyEvidences = keyEvidences; }


        public List<String> getKeyRisks() { return keyRisks; }
        public void setKeyRisks(List<String> keyRisks) { this.keyRisks = keyRisks; }

    }


    public static class ReviewEmotionSectionVO {
        private String emotionStage;
        private BigDecimal confidence;
        private String manualStage;
        private String sectionText;

        public String getEmotionStage() { return emotionStage; }
        public void setEmotionStage(String emotionStage) { this.emotionStage = emotionStage; }


        public BigDecimal getConfidence() { return confidence; }
        public void setConfidence(BigDecimal confidence) { this.confidence = confidence; }


        public String getManualStage() { return manualStage; }
        public void setManualStage(String manualStage) { this.manualStage = manualStage; }


        public String getSectionText() { return sectionText; }
        public void setSectionText(String sectionText) { this.sectionText = sectionText; }

    }


    public static class ReviewSimilaritySectionVO {
        private Long topMatchId;
        private BigDecimal similarityScore;
        private String sectionText;

        public Long getTopMatchId() { return topMatchId; }
        public void setTopMatchId(Long topMatchId) { this.topMatchId = topMatchId; }


        public BigDecimal getSimilarityScore() { return similarityScore; }
        public void setSimilarityScore(BigDecimal similarityScore) { this.similarityScore = similarityScore; }


        public String getSectionText() { return sectionText; }
        public void setSectionText(String sectionText) { this.sectionText = sectionText; }

    }


    public static class ReviewMainlineSectionVO {
        private String strongestMainline;
        private String lifecycleStage;
        private String sectionText;

        public String getStrongestMainline() { return strongestMainline; }
        public void setStrongestMainline(String strongestMainline) { this.strongestMainline = strongestMainline; }


        public String getLifecycleStage() { return lifecycleStage; }
        public void setLifecycleStage(String lifecycleStage) { this.lifecycleStage = lifecycleStage; }


        public String getSectionText() { return sectionText; }
        public void setSectionText(String sectionText) { this.sectionText = sectionText; }

    }


    public static class ReviewLeaderSectionVO {
        private String marketLeaderName;
        private Integer leaderCount;
        private String sectionText;

        public String getMarketLeaderName() { return marketLeaderName; }
        public void setMarketLeaderName(String marketLeaderName) { this.marketLeaderName = marketLeaderName; }


        public Integer getLeaderCount() { return leaderCount; }
        public void setLeaderCount(Integer leaderCount) { this.leaderCount = leaderCount; }


        public String getSectionText() { return sectionText; }
        public void setSectionText(String sectionText) { this.sectionText = sectionText; }

    }


    public static class ReviewPatternSectionVO {
        private Integer signalCount;
        private Integer riskVetoCount;
        private String sectionText;

        public Integer getSignalCount() { return signalCount; }
        public void setSignalCount(Integer signalCount) { this.signalCount = signalCount; }


        public Integer getRiskVetoCount() { return riskVetoCount; }
        public void setRiskVetoCount(Integer riskVetoCount) { this.riskVetoCount = riskVetoCount; }


        public String getSectionText() { return sectionText; }
        public void setSectionText(String sectionText) { this.sectionText = sectionText; }

    }


    public static class ReviewRiskSectionVO {
        private String riskLevel;
        private BigDecimal riskScore;
        private String sectionText;

        public String getRiskLevel() { return riskLevel; }
        public void setRiskLevel(String riskLevel) { this.riskLevel = riskLevel; }


        public BigDecimal getRiskScore() { return riskScore; }
        public void setRiskScore(BigDecimal riskScore) { this.riskScore = riskScore; }


        public String getSectionText() { return sectionText; }
        public void setSectionText(String sectionText) { this.sectionText = sectionText; }

    }


    public static class ReviewBacktestSectionVO {
        private Long latestReportId;
        private String backtestSummary;
        private String sectionText;

        public Long getLatestReportId() { return latestReportId; }
        public void setLatestReportId(Long latestReportId) { this.latestReportId = latestReportId; }


        public String getBacktestSummary() { return backtestSummary; }
        public void setBacktestSummary(String backtestSummary) { this.backtestSummary = backtestSummary; }


        public String getSectionText() { return sectionText; }
        public void setSectionText(String sectionText) { this.sectionText = sectionText; }

    }


    public static class ManualReviewSectionVO {
        private String manualConclusion;
        private String disagreementReason;
        private List<String> notes;

        public String getManualConclusion() { return manualConclusion; }
        public void setManualConclusion(String manualConclusion) { this.manualConclusion = manualConclusion; }


        public String getDisagreementReason() { return disagreementReason; }
        public void setDisagreementReason(String disagreementReason) { this.disagreementReason = disagreementReason; }


        public List<String> getNotes() { return notes; }
        public void setNotes(List<String> notes) { this.notes = notes; }

    }


    public static class NextDayObservationPlanVO {
        private List<String> observeMainlines;
        private List<String> observeLeaders;
        private List<String> riskFocus;
        private String planText;

        public List<String> getObserveMainlines() { return observeMainlines; }
        public void setObserveMainlines(List<String> observeMainlines) { this.observeMainlines = observeMainlines; }


        public List<String> getObserveLeaders() { return observeLeaders; }
        public void setObserveLeaders(List<String> observeLeaders) { this.observeLeaders = observeLeaders; }


        public List<String> getRiskFocus() { return riskFocus; }
        public void setRiskFocus(List<String> riskFocus) { this.riskFocus = riskFocus; }


        public String getPlanText() { return planText; }
        public void setPlanText(String planText) { this.planText = planText; }

    }


    public static class DailyReviewChecklistVO {
        private String checklistCode;
        private String checklistName;
        private Boolean required;
        private Boolean completed;
        private Boolean passed;
        private String failedReason;

        public String getChecklistCode() { return checklistCode; }
        public void setChecklistCode(String checklistCode) { this.checklistCode = checklistCode; }


        public String getChecklistName() { return checklistName; }
        public void setChecklistName(String checklistName) { this.checklistName = checklistName; }


        public Boolean getRequired() { return required; }
        public void setRequired(Boolean required) { this.required = required; }


        public Boolean getCompleted() { return completed; }
        public void setCompleted(Boolean completed) { this.completed = completed; }


        public Boolean getPassed() { return passed; }
        public void setPassed(Boolean passed) { this.passed = passed; }


        public String getFailedReason() { return failedReason; }
        public void setFailedReason(String failedReason) { this.failedReason = failedReason; }

    }


    public static class DailyReviewAuditLogVO {
        private String operationType;
        private String operator;
        private LocalDateTime operatedAt;
        private String operationRemark;

        public String getOperationType() { return operationType; }
        public void setOperationType(String operationType) { this.operationType = operationType; }


        public String getOperator() { return operator; }
        public void setOperator(String operator) { this.operator = operator; }


        public LocalDateTime getOperatedAt() { return operatedAt; }
        public void setOperatedAt(LocalDateTime operatedAt) { this.operatedAt = operatedAt; }


        public String getOperationRemark() { return operationRemark; }
        public void setOperationRemark(String operationRemark) { this.operationRemark = operationRemark; }

    }

}
