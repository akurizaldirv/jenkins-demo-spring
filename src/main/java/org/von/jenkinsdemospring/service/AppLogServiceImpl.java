package org.von.jenkinsdemospring.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.von.jenkinsdemospring.repository.AppLogRepository;

import java.util.UUID;

@Transactional(rollbackFor = Exception.class)
@Service
@RequiredArgsConstructor
public class AppLogServiceImpl implements AppLogService {

    private final AppLogRepository repository;

    @Override
    public void insertAuditLogRequest(String ipAddress, String port, String path, String body) {
        repository.save(UUID.randomUUID().toString(),
                ipAddress, path, port, body);
    }
}
