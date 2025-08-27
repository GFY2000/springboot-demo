package com.example.demo.controller;

import com.example.demo.dto.*;
import com.example.demo.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 用户控制器
 * 提供用户相关的RESTful API接口
 */
@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
@Slf4j
@CrossOrigin(origins = "*") // 允许跨域请求（生产环境中应该配置具体的域名）
public class UserController {
    
    private final UserService userService;
    
    /**
     * 创建用户
     * POST /api/users
     */
    @PostMapping
    public ResponseEntity<ApiResponse<UserResponse>> createUser(@Valid @RequestBody CreateUserRequest request) {
        log.info("接收创建用户请求: {}", request.getUsername());
        UserResponse user = userService.createUser(request);
        ApiResponse<UserResponse> response = ApiResponse.success(user);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
    
    /**
     * 根据ID获取用户
     * GET /api/users/{id}
     */
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<UserResponse>> getUserById(@PathVariable Long id) {
        log.info("接收获取用户请求，ID: {}", id);
        UserResponse user = userService.getUserById(id);
        ApiResponse<UserResponse> response = ApiResponse.success(user);
        return ResponseEntity.ok(response);
    }
    
    /**
     * 获取所有用户
     * GET /api/users
     */
    @GetMapping
    public ResponseEntity<ApiResponse<List<UserResponse>>> getAllUsers() {
        log.info("接收获取所有用户请求");
        List<UserResponse> users = userService.getAllUsers();
        ApiResponse<List<UserResponse>> response = ApiResponse.success(users);
        return ResponseEntity.ok(response);
    }
    
    /**
     * 根据姓名模糊查询用户
     * GET /api/users/search?name=xxx
     */
    @GetMapping("/search")
    public ResponseEntity<ApiResponse<List<UserResponse>>> getUsersByName(@RequestParam String name) {
        log.info("接收根据姓名查找用户请求: {}", name);
        List<UserResponse> users = userService.getUsersByName(name);
        ApiResponse<List<UserResponse>> response = ApiResponse.success(users);
        return ResponseEntity.ok(response);
    }
    
    /**
     * 更新用户
     * PUT /api/users/{id}
     */
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<UserResponse>> updateUser(
            @PathVariable Long id,
            @Valid @RequestBody UpdateUserRequest request) {
        log.info("接收更新用户请求，ID: {}", id);
        UserResponse user = userService.updateUser(id, request);
        ApiResponse<UserResponse> response = ApiResponse.success(user);
        return ResponseEntity.ok(response);
    }
    
    /**
     * 删除用户
     * DELETE /api/users/{id}
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteUser(@PathVariable Long id) {
        log.info("接收删除用户请求，ID: {}", id);
        userService.deleteUser(id);
        ApiResponse<Void> response = ApiResponse.success("用户删除成功");
        return ResponseEntity.ok(response);
    }
}
