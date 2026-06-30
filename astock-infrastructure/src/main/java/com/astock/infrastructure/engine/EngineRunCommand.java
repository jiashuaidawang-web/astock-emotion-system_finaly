package com.astock.infrastructure.engine;

import java.time.LocalDate;
import java.util.List;

public class EngineRunCommand {
    private Long taskId;
    private String taskName;
    private String taskType;
    private LocalDate tradeDate;
    private String marketScope;
    private String ruleCode;
    private Long ruleVersionId;
    private String paramJson;
    private List<String> inputTables;
    private List<String> outputTables;
    private boolean dataCheckEnabled = true;
    private boolean failIfNoOutputRows = false;

    public Long getTaskId() { return taskId; }
    public void setTaskId(Long taskId) { this.taskId = taskId; }
    public String getTaskName() { return taskName; }
    public void setTaskName(String taskName) { this.taskName = taskName; }
    public String getTaskType() { return taskType; }
    public void setTaskType(String taskType) { this.taskType = taskType; }
    public LocalDate getTradeDate() { return tradeDate; }
    public void setTradeDate(LocalDate tradeDate) { this.tradeDate = tradeDate; }
    public String getMarketScope() { return marketScope; }
    public void setMarketScope(String marketScope) { this.marketScope = marketScope; }
    public String getRuleCode() { return ruleCode; }
    public void setRuleCode(String ruleCode) { this.ruleCode = ruleCode; }
    public Long getRuleVersionId() { return ruleVersionId; }
    public void setRuleVersionId(Long ruleVersionId) { this.ruleVersionId = ruleVersionId; }
    public String getParamJson() { return paramJson; }
    public void setParamJson(String paramJson) { this.paramJson = paramJson; }
    public List<String> getInputTables() { return inputTables; }
    public void setInputTables(List<String> inputTables) { this.inputTables = inputTables; }
    public List<String> getOutputTables() { return outputTables; }
    public void setOutputTables(List<String> outputTables) { this.outputTables = outputTables; }
    public boolean isDataCheckEnabled() { return dataCheckEnabled; }
    public void setDataCheckEnabled(boolean dataCheckEnabled) { this.dataCheckEnabled = dataCheckEnabled; }
    public boolean isFailIfNoOutputRows() { return failIfNoOutputRows; }
    public void setFailIfNoOutputRows(boolean failIfNoOutputRows) { this.failIfNoOutputRows = failIfNoOutputRows; }
}
