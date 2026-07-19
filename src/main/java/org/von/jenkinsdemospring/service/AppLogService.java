package org.von.jenkinsdemospring.service;

public interface AppLogService {
    public void insertAuditLogRequest(String ipAddress, String port, String path, String body);
}
