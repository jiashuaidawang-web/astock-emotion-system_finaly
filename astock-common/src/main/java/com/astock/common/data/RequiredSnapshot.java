package com.astock.common.data;

public class RequiredSnapshot {
    private final String dataDomain;
    private final String tableName;
    private final boolean critical;

    public RequiredSnapshot(String dataDomain, String tableName, boolean critical) {
        this.dataDomain = dataDomain;
        this.tableName = tableName;
        this.critical = critical;
    }

    public String getDataDomain() { return dataDomain; }
    public String getTableName() { return tableName; }
    public boolean isCritical() { return critical; }
}
