package org.von.jenkinsdemospring.config;

import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DatabaseConnectionTest {
    private final JdbcTemplate jdbcTemplate;

    @PostConstruct
    public void test() {
        String query = "SELECT 'CONNECTED' FROM DUAL;";
        String result = jdbcTemplate.queryForObject(query, String.class);

        result = result.equals("CONNECTED") ? result : "NOT CONNECTED";

        System.out.println("Oracle DB Status: " + result);

    }
}
