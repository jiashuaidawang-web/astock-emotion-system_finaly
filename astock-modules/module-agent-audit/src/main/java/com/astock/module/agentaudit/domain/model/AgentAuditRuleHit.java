package com.astock.module.agentaudit.domain.model;

public class AgentAuditRuleHit {
    private String ruleCode;
    private String ruleName;
    private String hitStatus;
    private Integer hitCount;
    private Integer blockerCount;
    private String evidenceJson;

    public String getRuleCode() { return ruleCode; }
    public void setRuleCode(String ruleCode) { this.ruleCode = ruleCode; }
    public String getRuleName() { return ruleName; }
    public void setRuleName(String ruleName) { this.ruleName = ruleName; }
    public String getHitStatus() { return hitStatus; }
    public void setHitStatus(String hitStatus) { this.hitStatus = hitStatus; }
    public Integer getHitCount() { return hitCount; }
    public void setHitCount(Integer hitCount) { this.hitCount = hitCount; }
    public Integer getBlockerCount() { return blockerCount; }
    public void setBlockerCount(Integer blockerCount) { this.blockerCount = blockerCount; }
    public String getEvidenceJson() { return evidenceJson; }
    public void setEvidenceJson(String evidenceJson) { this.evidenceJson = evidenceJson; }
}
