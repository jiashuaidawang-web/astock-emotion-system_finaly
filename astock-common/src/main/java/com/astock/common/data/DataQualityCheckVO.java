package com.astock.common.data;

import java.math.BigDecimal;
import java.time.LocalDate;

public class DataQualityCheckVO {
    private LocalDate tradeDate;
    private String dataDomain;
    private String dataDomainName;
    private String checkStatus;
    private Boolean critical;
    private Integer expectedCount;
    private Integer actualCount;
    private Integer missingCount;
    private BigDecimal completenessRatio;
    private Boolean impactPage;
    private String checkText;

    public LocalDate getTradeDate() { return tradeDate; }
    public void setTradeDate(LocalDate tradeDate) { this.tradeDate = tradeDate; }
    public String getDataDomain() { return dataDomain; }
    public void setDataDomain(String dataDomain) { this.dataDomain = dataDomain; }
    public String getDataDomainName() { return dataDomainName; }
    public void setDataDomainName(String dataDomainName) { this.dataDomainName = dataDomainName; }
    public String getCheckStatus() { return checkStatus; }
    public void setCheckStatus(String checkStatus) { this.checkStatus = checkStatus; }
    public Boolean getCritical() { return critical; }
    public void setCritical(Boolean critical) { this.critical = critical; }
    public Integer getExpectedCount() { return expectedCount; }
    public void setExpectedCount(Integer expectedCount) { this.expectedCount = expectedCount; }
    public Integer getActualCount() { return actualCount; }
    public void setActualCount(Integer actualCount) { this.actualCount = actualCount; }
    public Integer getMissingCount() { return missingCount; }
    public void setMissingCount(Integer missingCount) { this.missingCount = missingCount; }
    public BigDecimal getCompletenessRatio() { return completenessRatio; }
    public void setCompletenessRatio(BigDecimal completenessRatio) { this.completenessRatio = completenessRatio; }
    public Boolean getImpactPage() { return impactPage; }
    public void setImpactPage(Boolean impactPage) { this.impactPage = impactPage; }
    public String getCheckText() { return checkText; }
    public void setCheckText(String checkText) { this.checkText = checkText; }
}
