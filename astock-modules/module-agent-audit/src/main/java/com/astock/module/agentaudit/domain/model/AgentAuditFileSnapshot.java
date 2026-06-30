package com.astock.module.agentaudit.domain.model;

import java.nio.file.Path;

public class AgentAuditFileSnapshot {
    private Path path;
    private String relativePath;
    private String moduleName;
    private String fileType;
    private String content;

    public Path getPath() { return path; }
    public void setPath(Path path) { this.path = path; }
    public String getRelativePath() { return relativePath; }
    public void setRelativePath(String relativePath) { this.relativePath = relativePath; }
    public String getModuleName() { return moduleName; }
    public void setModuleName(String moduleName) { this.moduleName = moduleName; }
    public String getFileType() { return fileType; }
    public void setFileType(String fileType) { this.fileType = fileType; }
    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }
}
