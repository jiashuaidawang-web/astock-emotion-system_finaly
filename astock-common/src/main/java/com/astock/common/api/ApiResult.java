package com.astock.common.api;

import java.time.LocalDateTime;

public class ApiResult<T> {
    private Boolean success;
    private String code;
    private String message;
    private T data;
    private String traceId;
    private LocalDateTime serverTime;

    public static <T> ApiResult<T> success(T data) {
        ApiResult<T> result = new ApiResult<>();
        result.success = true;
        result.code = "SUCCESS";
        result.message = "成功";
        result.data = data;
        result.serverTime = LocalDateTime.now();
        return result;
    }

    public static ApiResult<Void> success() {
        return success(null);
    }

    public static <T> ApiResult<T> fail(String code, String message) {
        ApiResult<T> result = new ApiResult<>();
        result.success = false;
        result.code = code;
        result.message = message;
        result.serverTime = LocalDateTime.now();
        return result;
    }

    public Boolean getSuccess() { return success; }
    public String getCode() { return code; }
    public String getMessage() { return message; }
    public T getData() { return data; }
    public String getTraceId() { return traceId; }
    public LocalDateTime getServerTime() { return serverTime; }

    public void setTraceId(String traceId) { this.traceId = traceId; }
}
