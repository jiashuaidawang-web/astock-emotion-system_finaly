package com.astock.infrastructure.engine;

import org.springframework.stereotype.Service;
import java.time.Duration;
import java.time.LocalDateTime;

@Service
public class EngineTaskLogService {
    private final AlgorithmTaskLogMapper mapper;

    public EngineTaskLogService(AlgorithmTaskLogMapper mapper) {
        this.mapper = mapper;
    }

    public AlgorithmTaskLogMapper.AlgorithmTaskLogRecord start(EngineRunCommand command) {
        AlgorithmTaskLogMapper.AlgorithmTaskLogRecord record = new AlgorithmTaskLogMapper.AlgorithmTaskLogRecord();
        record.setTaskName(command.getTaskName());
        record.setTaskType(command.getTaskType());
        record.setTradeDate(command.getTradeDate());
        record.setTaskStatus(EngineConstants.RUNNING);
        record.setStartedAt(LocalDateTime.now());
        record.setInputJson(command.getParamJson());
        mapper.insertStart(record);
        return record;
    }

    public void finish(AlgorithmTaskLogMapper.AlgorithmTaskLogRecord record,
                       String status,
                       String outputJson,
                       String failureReason) {
        record.setTaskStatus(status);
        record.setFinishedAt(LocalDateTime.now());
        record.setCostMillis(Duration.between(record.getStartedAt(), record.getFinishedAt()).toMillis());
        record.setOutputJson(outputJson);
        record.setFailureReason(failureReason);
        mapper.finish(record);
    }
}
