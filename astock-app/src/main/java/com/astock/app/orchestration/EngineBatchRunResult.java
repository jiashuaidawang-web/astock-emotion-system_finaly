package com.astock.app.orchestration;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class EngineBatchRunResult {
    private Long batchId;
    private LocalDate tradeDate;
    private String marketScope;
    private Boolean success;
    private String batchStatus;
    private String failureReason;
    private Integer totalStepCount;
    private Integer successStepCount;
    private Integer failedStepCount;
    private LocalDateTime startedAt;
    private LocalDateTime finishedAt;
    private Long costMillis;
    private List<EngineBatchStepResult> steps = new ArrayList<>();

    public Long getBatchId() { return batchId; }
    public void setBatchId(Long batchId) { this.batchId = batchId; }
    public LocalDate getTradeDate() { return tradeDate; }
    public void setTradeDate(LocalDate tradeDate) { this.tradeDate = tradeDate; }
    public String getMarketScope() { return marketScope; }
    public void setMarketScope(String marketScope) { this.marketScope = marketScope; }
    public Boolean getSuccess() { return success; }
    public void setSuccess(Boolean success) { this.success = success; }
    public String getBatchStatus() { return batchStatus; }
    public void setBatchStatus(String batchStatus) { this.batchStatus = batchStatus; }
    public String getFailureReason() { return failureReason; }
    public void setFailureReason(String failureReason) { this.failureReason = failureReason; }
    public Integer getTotalStepCount() { return totalStepCount; }
    public void setTotalStepCount(Integer totalStepCount) { this.totalStepCount = totalStepCount; }
    public Integer getSuccessStepCount() { return successStepCount; }
    public void setSuccessStepCount(Integer successStepCount) { this.successStepCount = successStepCount; }
    public Integer getFailedStepCount() { return failedStepCount; }
    public void setFailedStepCount(Integer failedStepCount) { this.failedStepCount = failedStepCount; }
    public LocalDateTime getStartedAt() { return startedAt; }
    public void setStartedAt(LocalDateTime startedAt) { this.startedAt = startedAt; }
    public LocalDateTime getFinishedAt() { return finishedAt; }
    public void setFinishedAt(LocalDateTime finishedAt) { this.finishedAt = finishedAt; }
    public Long getCostMillis() { return costMillis; }
    public void setCostMillis(Long costMillis) { this.costMillis = costMillis; }
    public List<EngineBatchStepResult> getSteps() { return steps; }
    public void setSteps(List<EngineBatchStepResult> steps) { this.steps = steps; }
}
