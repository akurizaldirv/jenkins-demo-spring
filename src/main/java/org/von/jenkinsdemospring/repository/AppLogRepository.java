package org.von.jenkinsdemospring.repository;

import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class AppLogRepository {
    private final JdbcTemplate jdbcTemplate;

    public void save (String id, String ipAddress, String path, String port, String body) {
        String sql = """
                insert into spring_app.app_logs (id, ip_address, port, path, req_body) values (?, ?, ?, ?, ?);
                """;
        jdbcTemplate.update(sql, id, ipAddress, port, path, body);
    }
}
