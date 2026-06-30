package com.astock.app.orchestration;

import java.time.LocalDateTime;
import java.util.List;

public class EngineBatchStepResult {
    private Integer stepNo;
    private String stepCode;
    private String stepName;
    private String engineName;
    private Boolean success;
    private Long taskId;
    private Integer outputRowCount;
    private List<String> outputTables;
    private String failureReason;
    private String summaryText;
    private LocalDateTime startedAt;
    private LocalDateTime finishedAt;
    private Long costMillis;

    public Integer getStepNo() { return stepNo; }
    public void setStepNo(Integer stepNo) { this.stepNo = stepNo; }
    public String getStepCode() { return stepCode; }
    public void setStepCode(String stepCode) { this.stepCode = stepCode; }
    public String getStepName() { return stepName; }
    public void setStepName(String stepName) { this.stepName = stepName; }
    public String getEngineName() { return engineName; }
    public void setEngineName(String engineName) { this.engineName = engineName; }
    public Boolean getSuccess() { return success; }
    public void setSuccess(Boolean success) { this.success = success; }
    public Long getTaskId() { return taskId; }
    public void setTaskId(Long taskId) { this.taskId = taskId; }
    public Integer getOutputRowCount() { return outputRowCount; }
    public void setOutputRowCount(Integer outputRowCount) { this.outputRowCount = outputRowCount; }
    public List<String> getOutputTables() { return outputTables; }
    public void setOutputTables(List<String> outputTables) { this.outputTables = outputTables; }
    public String getFailureReason() { return failureReason; }
    public void setFailureReason(String failureReason) { this.failureReason = failureReason; }
    public String getSummaryText() { return summaryText; }
    public void setSummaryText(String summaryText) { this.summaryText = summaryText; }
    public LocalDateTime getStartedAt() { return startedAt; }
    public void setStartedAt(LocalDateTime startedAt) { this.startedAt = startedAt; }
    public LocalDateTime getFinishedAt() { return finishedAt; }
    public void setFinishedAt(LocalDateTime finishedAt) { this.finishedAt = finishedAt; }
    public Long getCostMillis() { return costMillis; }
    public void setCostMillis(Long costMillis) { this.costMillis = costMillis; }
}
