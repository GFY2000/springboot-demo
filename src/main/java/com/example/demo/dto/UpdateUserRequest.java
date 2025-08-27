package com.example.demo.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 用户更新请求DTO
 * 用于接收前端更新用户的请求数据
 * 所有字段都是可选的，只更新提供的字段
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class UpdateUserRequest {
    
    @Size(min = 2, max = 50, message = "用户名长度必须在2-50之间")
    private String username;
    
    @Email(message = "邮箱格式不正确")
    private String email;
    
    @Size(min = 2, max = 100, message = "姓名长度必须在2-100之间")
    private String name;
    
    @Size(max = 20, message = "电话号码长度不能超过20")
    private String phone;
    
    private String address;
}
