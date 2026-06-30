package com.astock.common.api;

import java.util.List;

public class PageResult<T> {
    private Integer pageNo;
    private Integer pageSize;
    private Long total;
    private Integer totalPage;
    private List<T> records;

    public PageResult() {}

    public PageResult(Integer pageNo, Integer pageSize, Long total, List<T> records) {
        this.pageNo = pageNo;
        this.pageSize = pageSize;
        this.total = total;
        this.records = records;
        this.totalPage = pageSize == null || pageSize == 0 ? 0 : (int) Math.ceil(total * 1.0 / pageSize);
    }

    public Integer getPageNo() { return pageNo; }
    public Integer getPageSize() { return pageSize; }
    public Long getTotal() { return total; }
    public Integer getTotalPage() { return totalPage; }
    public List<T> getRecords() { return records; }
}
