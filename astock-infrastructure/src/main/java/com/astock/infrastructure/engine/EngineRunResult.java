package com.astock.infrastructure.engine;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class EngineRunResult {
    private Boolean success;
    private Long taskId;
    private LocalDate tradeDate;
    private Long ruleVersionId;
    private List<String> outputTables = new ArrayList<>();
    private Integer outputRowCount = 0;
    private Boolean dataComplete;
    private Boolean futureLeakageCheckPassed;
    private String failureReason;
    private String summaryText;

    public Boolean getSuccess() { return success; }
    public void setSuccess(Boolean success) { this.success = success; }
    public Long getTaskId() { return taskId; }
    public void setTaskId(Long taskId) { this.taskId = taskId; }
    public LocalDate getTradeDate() { return tradeDate; }
    public void setTradeDate(LocalDate tradeDate) { this.tradeDate = tradeDate; }
    public Long getRuleVersionId() { return ruleVersionId; }
    public void setRuleVersionId(Long ruleVersionId) { this.ruleVersionId = ruleVersionId; }
    public List<String> getOutputTables() { return outputTables; }
    public void setOutputTables(List<String> outputTables) { this.outputTables = outputTables; }
    public Integer getOutputRowCount() { return outputRowCount; }
    public void setOutputRowCount(Integer outputRowCount) { this.outputRowCount = outputRowCount; }
    public Boolean getDataComplete() { return dataComplete; }
    public void setDataComplete(Boolean dataComplete) { this.dataComplete = dataComplete; }
    public Boolean getFutureLeakageCheckPassed() { return futureLeakageCheckPassed; }
    public void setFutureLeakageCheckPassed(Boolean futureLeakageCheckPassed) { this.futureLeakageCheckPassed = futureLeakageCheckPassed; }
    public String getFailureReason() { return failureReason; }
    public void setFailureReason(String failureReason) { this.failureReason = failureReason; }
    public String getSummaryText() { return summaryText; }
    public void setSummaryText(String summaryText) { this.summaryText = summaryText; }
}
