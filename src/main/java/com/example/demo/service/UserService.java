package com.example.demo.service;

import com.example.demo.dto.CreateUserRequest;
import com.example.demo.dto.UpdateUserRequest;
import com.example.demo.dto.UserResponse;
import com.example.demo.entity.User;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.exception.DuplicateResourceException;
import com.example.demo.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

/**
 * 用户服务类
 * 处理用户相关的业务逻辑
 */
@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class UserService {
    
    private final UserRepository userRepository;
    
    /**
     * 创建用户
     */
    public UserResponse createUser(CreateUserRequest request) {
        log.info("创建用户: {}", request.getUsername());
        
        // 检查用户名是否已存在
        if (userRepository.existsByUsername(request.getUsername())) {
            throw new DuplicateResourceException("用户名已存在: " + request.getUsername());
        }
        
        // 检查邮箱是否已存在
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new DuplicateResourceException("邮箱已存在: " + request.getEmail());
        }
        
        // 创建用户实体
        User user = new User(
            request.getUsername(),
            request.getEmail(),
            request.getName(),
            request.getPhone(),
            request.getAddress()
        );
        
        // 保存用户
        User savedUser = userRepository.save(user);
        log.info("用户创建成功，ID: {}", savedUser.getId());
        
        return convertToResponse(savedUser);
    }
    
    /**
     * 根据ID查找用户
     */
    @Transactional(readOnly = true)
    public UserResponse getUserById(Long id) {
        log.info("查找用户，ID: {}", id);
        User user = userRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("用户不存在，ID: " + id));
        return convertToResponse(user);
    }
    
    /**
     * 获取所有用户
     */
    @Transactional(readOnly = true)
    public List<UserResponse> getAllUsers() {
        log.info("获取所有用户");
        List<User> users = userRepository.findAllOrderByCreatedAtDesc();
        return users.stream()
            .map(this::convertToResponse)
            .collect(Collectors.toList());
    }
    
    /**
     * 根据姓名模糊查询用户
     */
    @Transactional(readOnly = true)
    public List<UserResponse> getUsersByName(String name) {
        log.info("根据姓名查找用户: {}", name);
        List<User> users = userRepository.findByNameContaining(name);
        return users.stream()
            .map(this::convertToResponse)
            .collect(Collectors.toList());
    }
    
    /**
     * 更新用户
     */
    public UserResponse updateUser(Long id, UpdateUserRequest request) {
        log.info("更新用户，ID: {}", id);
        
        User existingUser = userRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("用户不存在，ID: " + id));
        
        // 检查用户名是否重复（排除当前用户）
        if (request.getUsername() != null && !request.getUsername().equals(existingUser.getUsername())) {
            if (userRepository.existsByUsername(request.getUsername())) {
                throw new DuplicateResourceException("用户名已存在: " + request.getUsername());
            }
        }
        
        // 检查邮箱是否重复（排除当前用户）
        if (request.getEmail() != null && !request.getEmail().equals(existingUser.getEmail())) {
            if (userRepository.existsByEmail(request.getEmail())) {
                throw new DuplicateResourceException("邮箱已存在: " + request.getEmail());
            }
        }
        
        // 更新字段（只更新非空字段）
        if (request.getUsername() != null) {
            existingUser.setUsername(request.getUsername());
        }
        if (request.getEmail() != null) {
            existingUser.setEmail(request.getEmail());
        }
        if (request.getName() != null) {
            existingUser.setName(request.getName());
        }
        if (request.getPhone() != null) {
            existingUser.setPhone(request.getPhone());
        }
        if (request.getAddress() != null) {
            existingUser.setAddress(request.getAddress());
        }
        
        User updatedUser = userRepository.save(existingUser);
        log.info("用户更新成功，ID: {}", updatedUser.getId());
        
        return convertToResponse(updatedUser);
    }
    
    /**
     * 删除用户
     */
    public void deleteUser(Long id) {
        log.info("删除用户，ID: {}", id);
        
        if (!userRepository.existsById(id)) {
            throw new ResourceNotFoundException("用户不存在，ID: " + id);
        }
        
        userRepository.deleteById(id);
        log.info("用户删除成功，ID: {}", id);
    }
    
    /**
     * 将User实体转换为UserResponse
     */
    private UserResponse convertToResponse(User user) {
        UserResponse response = new UserResponse();
        BeanUtils.copyProperties(user, response);
        return response;
    }
}
