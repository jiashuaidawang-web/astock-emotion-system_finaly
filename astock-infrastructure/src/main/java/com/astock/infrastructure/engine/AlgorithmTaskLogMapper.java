package com.astock.infrastructure.engine;

import org.apache.ibatis.annotations.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Mapper
public interface AlgorithmTaskLogMapper {

    @Insert("insert into algorithm_task_log " +
            "(task_name, task_type, trade_date, task_status, started_at, input_json, created_at, updated_at, is_deleted) " +
            "values " +
            "(#{taskName}, #{taskType}, #{tradeDate}, #{taskStatus}, #{startedAt}, #{inputJson}, now(), now(), 0)")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insertStart(AlgorithmTaskLogRecord record);

    @Update("update algorithm_task_log " +
            "set task_status = #{taskStatus}, " +
            "finished_at = #{finishedAt}, " +
            "cost_millis = #{costMillis}, " +
            "output_json = #{outputJson}, " +
            "failure_reason = #{failureReason}, " +
            "updated_at = now() " +
            "where id = #{id}")
    int finish(AlgorithmTaskLogRecord record);

    class AlgorithmTaskLogRecord {
        private Long id;
        private String taskName;
        private String taskType;
        private LocalDate tradeDate;
        private String taskStatus;
        private LocalDateTime startedAt;
        private LocalDateTime finishedAt;
        private Long costMillis;
        private String inputJson;
        private String outputJson;
        private String failureReason;

        public Long getId() { return id; }
        public void setId(Long id) { this.id = id; }
        public String getTaskName() { return taskName; }
        public void setTaskName(String taskName) { this.taskName = taskName; }
        public String getTaskType() { return taskType; }
        public void setTaskType(String taskType) { this.taskType = taskType; }
        public LocalDate getTradeDate() { return tradeDate; }
        public void setTradeDate(LocalDate tradeDate) { this.tradeDate = tradeDate; }
        public String getTaskStatus() { return taskStatus; }
        public void setTaskStatus(String taskStatus) { this.taskStatus = taskStatus; }
        public LocalDateTime getStartedAt() { return startedAt; }
        public void setStartedAt(LocalDateTime startedAt) { this.startedAt = startedAt; }
        public LocalDateTime getFinishedAt() { return finishedAt; }
        public void setFinishedAt(LocalDateTime finishedAt) { this.finishedAt = finishedAt; }
        public Long getCostMillis() { return costMillis; }
        public void setCostMillis(Long costMillis) { this.costMillis = costMillis; }
        public String getInputJson() { return inputJson; }
        public void setInputJson(String inputJson) { this.inputJson = inputJson; }
        public String getOutputJson() { return outputJson; }
        public void setOutputJson(String outputJson) { this.outputJson = outputJson; }
        public String getFailureReason() { return failureReason; }
        public void setFailureReason(String failureReason) { this.failureReason = failureReason; }
    }
}
