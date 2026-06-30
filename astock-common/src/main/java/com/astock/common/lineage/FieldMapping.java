package com.astock.common.lineage;

public class FieldMapping {
    private final String voField;
    private final String sourceType;
    private final String sourceTable;
    private final String sourceColumn;
    private final String formula;
    private final boolean required;

    public FieldMapping(String voField, String sourceType, String sourceTable, String sourceColumn, String formula, boolean required) {
        this.voField = voField;
        this.sourceType = sourceType;
        this.sourceTable = sourceTable;
        this.sourceColumn = sourceColumn;
        this.formula = formula;
        this.required = required;
    }

    public String getVoField() { return voField; }
    public String getSourceType() { return sourceType; }
    public String getSourceTable() { return sourceTable; }
    public String getSourceColumn() { return sourceColumn; }
    public String getFormula() { return formula; }
    public boolean isRequired() { return required; }
}
