package com.astock.app.orchestration;

import org.apache.ibatis.annotations.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Mapper
public interface EngineBatchRunLogMapper {

    @Insert("insert into engine_batch_run_log " +
            "(trade_date, market_scope, batch_status, started_at, request_json, created_at, updated_at, is_deleted) " +
            "values " +
            "(#{tradeDate}, #{marketScope}, #{batchStatus}, #{startedAt}, #{requestJson}, now(), now(), 0)")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insertBatchStart(EngineBatchRunRecord record);

    @Update("update engine_batch_run_log set " +
            "batch_status = #{batchStatus}, " +
            "finished_at = #{finishedAt}, " +
            "cost_millis = #{costMillis}, " +
            "total_step_count = #{totalStepCount}, " +
            "success_step_count = #{successStepCount}, " +
            "failed_step_count = #{failedStepCount}, " +
            "failure_reason = #{failureReason}, " +
            "updated_at = now() " +
            "where id = #{id}")
    int finishBatch(EngineBatchRunRecord record);

    @Insert("insert into engine_batch_step_log " +
            "(batch_id, step_no, step_code, step_name, engine_name, step_status, task_id, output_row_count, " +
            "output_tables, failure_reason, summary_text, started_at, finished_at, cost_millis, created_at, updated_at, is_deleted) " +
            "values " +
            "(#{batchId}, #{stepNo}, #{stepCode}, #{stepName}, #{engineName}, #{stepStatus}, #{taskId}, #{outputRowCount}, " +
            "#{outputTables}, #{failureReason}, #{summaryText}, #{startedAt}, #{finishedAt}, #{costMillis}, now(), now(), 0)")
    int insertStep(EngineBatchStepRecord record);

    class EngineBatchRunRecord {
        private Long id;
        private LocalDate tradeDate;
        private String marketScope;
        private String batchStatus;
        private LocalDateTime startedAt;
        private LocalDateTime finishedAt;
        private Long costMillis;
        private Integer totalStepCount;
        private Integer successStepCount;
        private Integer failedStepCount;
        private String requestJson;
        private String failureReason;

        public Long getId() { return id; }
        public void setId(Long id) { this.id = id; }
        public LocalDate getTradeDate() { return tradeDate; }
        public void setTradeDate(LocalDate tradeDate) { this.tradeDate = tradeDate; }
        public String getMarketScope() { return marketScope; }
        public void setMarketScope(String marketScope) { this.marketScope = marketScope; }
        public String getBatchStatus() { return batchStatus; }
        public void setBatchStatus(String batchStatus) { this.batchStatus = batchStatus; }
        public LocalDateTime getStartedAt() { return startedAt; }
        public void setStartedAt(LocalDateTime startedAt) { this.startedAt = startedAt; }
        public LocalDateTime getFinishedAt() { return finishedAt; }
        public void setFinishedAt(LocalDateTime finishedAt) { this.finishedAt = finishedAt; }
        public Long getCostMillis() { return costMillis; }
        public void setCostMillis(Long costMillis) { this.costMillis = costMillis; }
        public Integer getTotalStepCount() { return totalStepCount; }
        public void setTotalStepCount(Integer totalStepCount) { this.totalStepCount = totalStepCount; }
        public Integer getSuccessStepCount() { return successStepCount; }
        public void setSuccessStepCount(Integer successStepCount) { this.successStepCount = successStepCount; }
        public Integer getFailedStepCount() { return failedStepCount; }
        public void setFailedStepCount(Integer failedStepCount) { this.failedStepCount = failedStepCount; }
        public String getRequestJson() { return requestJson; }
        public void setRequestJson(String requestJson) { this.requestJson = requestJson; }
        public String getFailureReason() { return failureReason; }
        public void setFailureReason(String failureReason) { this.failureReason = failureReason; }
    }

    class EngineBatchStepRecord {
        private Long batchId;
        private Integer stepNo;
        private String stepCode;
        private String stepName;
        private String engineName;
        private String stepStatus;
        private Long taskId;
        private Integer outputRowCount;
        private String outputTables;
        private String failureReason;
        private String summaryText;
        private LocalDateTime startedAt;
        private LocalDateTime finishedAt;
        private Long costMillis;

        public Long getBatchId() { return batchId; }
        public void setBatchId(Long batchId) { this.batchId = batchId; }
        public Integer getStepNo() { return stepNo; }
        public void setStepNo(Integer stepNo) { this.stepNo = stepNo; }
        public String getStepCode() { return stepCode; }
        public void setStepCode(String stepCode) { this.stepCode = stepCode; }
        public String getStepName() { return stepName; }
        public void setStepName(String stepName) { this.stepName = stepName; }
        public String getEngineName() { return engineName; }
        public void setEngineName(String engineName) { this.engineName = engineName; }
        public String getStepStatus() { return stepStatus; }
        public void setStepStatus(String stepStatus) { this.stepStatus = stepStatus; }
        public Long getTaskId() { return taskId; }
        public void setTaskId(Long taskId) { this.taskId = taskId; }
        public Integer getOutputRowCount() { return outputRowCount; }
        public void setOutputRowCount(Integer outputRowCount) { this.outputRowCount = outputRowCount; }
        public String getOutputTables() { return outputTables; }
        public void setOutputTables(String outputTables) { this.outputTables = outputTables; }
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
}
