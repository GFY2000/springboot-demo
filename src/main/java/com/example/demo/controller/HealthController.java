package com.example.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

/**
 * 健康检查控制器
 * 提供应用状态检查接口
 */
@RestController
public class HealthController {
    
    /**
     * 应用健康检查
     * GET /health
     */
    @GetMapping("/health")
    public Map<String, Object> health() {
        Map<String, Object> response = new HashMap<>();
        response.put("status", "UP");
        response.put("timestamp", LocalDateTime.now());
        response.put("application", "Spring Boot Demo");
        response.put("version", "1.0.0");
        return response;
    }
    
    /**
     * 欢迎页面
     * GET /
     */
    @GetMapping("/")
    public Map<String, Object> welcome() {
        Map<String, Object> response = new HashMap<>();
        response.put("message", "欢迎使用Spring Boot学习项目！");
        response.put("description", "这是一个完整的Spring Boot CRUD示例项目");
        response.put("apiDocumentation", "/api/users - 用户管理API");
        response.put("features", new String[]{
            "用户增删改查",
            "MySQL数据库集成", 
            "参数验证",
            "全局异常处理",
            "RESTful API设计"
        });
        return response;
    }
}
