package com.gateway.server.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/mysql")
public class MySQLController {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @GetMapping("/test-connection")
    public Map<String, Object> testConnection() {
        try {
            String query = "SELECT 1 as test";
            Map<String, Object> result = jdbcTemplate.queryForMap(query);
            return Map.of(
                "status", "success",
                "message", "MySQL connection successful",
                "data", result
            );
        } catch (Exception e) {
            return Map.of(
                "status", "error",
                "message", "MySQL connection failed: " + e.getMessage()
            );
        }
    }

    @GetMapping("/tables")
    public Map<String, Object> getTables() {
        try {
            String query = "SHOW TABLES";
            List<Map<String, Object>> tables = jdbcTemplate.queryForList(query);
            return Map.of(
                "status", "success",
                "tables", tables
            );
        } catch (Exception e) {
            return Map.of(
                "status", "error",
                "message", "Failed to fetch tables: " + e.getMessage()
            );
        }
    }

    @GetMapping("/query")
    public Map<String, Object> executeQuery(@RequestParam String sql) {
        try {
            List<Map<String, Object>> results = jdbcTemplate.queryForList(sql);
            return Map.of(
                "status", "success",
                "results", results
            );
        } catch (Exception e) {
            return Map.of(
                "status", "error",
                "message", "Query execution failed: " + e.getMessage()
            );
        }
    }

    @PostMapping("/execute")
    public Map<String, Object> executeUpdate(@RequestBody Map<String, String> request) {
        try {
            String sql = request.get("sql");
            if (sql == null || sql.trim().isEmpty()) {
                return Map.of(
                    "status", "error",
                    "message", "SQL query is required"
                );
            }
            
            int rowsAffected = jdbcTemplate.update(sql);
            return Map.of(
                "status", "success",
                "message", "Query executed successfully",
                "rowsAffected", rowsAffected
            );
        } catch (Exception e) {
            return Map.of(
                "status", "error",
                "message", "Query execution failed: " + e.getMessage()
            );
        }
    }
}
