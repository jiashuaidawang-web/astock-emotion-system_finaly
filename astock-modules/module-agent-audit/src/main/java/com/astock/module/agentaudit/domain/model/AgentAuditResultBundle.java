package com.astock.module.agentaudit.domain.model;

import java.util.List;

public class AgentAuditResultBundle {
    private List<AgentAuditIssue> issues;
    private List<AgentAuditRuleHit> ruleHits;
    private List<AgentAuditLineageIssue> lineageIssues;
    private List<AgentReleaseGateCheck> gateChecks;

    public List<AgentAuditIssue> getIssues() { return issues; }
    public void setIssues(List<AgentAuditIssue> issues) { this.issues = issues; }
    public List<AgentAuditRuleHit> getRuleHits() { return ruleHits; }
    public void setRuleHits(List<AgentAuditRuleHit> ruleHits) { this.ruleHits = ruleHits; }
    public List<AgentAuditLineageIssue> getLineageIssues() { return lineageIssues; }
    public void setLineageIssues(List<AgentAuditLineageIssue> lineageIssues) { this.lineageIssues = lineageIssues; }
    public List<AgentReleaseGateCheck> getGateChecks() { return gateChecks; }
    public void setGateChecks(List<AgentReleaseGateCheck> gateChecks) { this.gateChecks = gateChecks; }
}
