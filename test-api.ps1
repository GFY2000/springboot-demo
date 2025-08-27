# API测试脚本
# 使用PowerShell运行此脚本

Write-Host "Spring Boot Demo API 测试脚本" -ForegroundColor Green
Write-Host "===============================" -ForegroundColor Green

$baseUrl = "http://localhost:8080"

Write-Host "`n1. 测试健康检查..." -ForegroundColor Yellow
try {
    $response = Invoke-RestMethod -Uri "$baseUrl/health" -Method Get
    Write-Host "健康检查成功:" -ForegroundColor Green
    $response | ConvertTo-Json
} catch {
    Write-Host "健康检查失败: $($_.Exception.Message)" -ForegroundColor Red
}

Write-Host "`n2. 测试欢迎页面..." -ForegroundColor Yellow
try {
    $response = Invoke-RestMethod -Uri "$baseUrl/" -Method Get
    Write-Host "欢迎页面访问成功:" -ForegroundColor Green
    $response | ConvertTo-Json
} catch {
    Write-Host "欢迎页面访问失败: $($_.Exception.Message)" -ForegroundColor Red
}

Write-Host "`n3. 创建测试用户..." -ForegroundColor Yellow
$newUser = @{
    username = "testuser"
    email = "test@example.com"
    name = "测试用户"
    phone = "13800138000"
    address = "测试地址"
} | ConvertTo-Json

try {
    $response = Invoke-RestMethod -Uri "$baseUrl/api/users" -Method Post -Body $newUser -ContentType "application/json"
    Write-Host "用户创建成功:" -ForegroundColor Green
    $response | ConvertTo-Json
    $userId = $response.data.id
    Write-Host "创建的用户ID: $userId" -ForegroundColor Cyan
} catch {
    Write-Host "用户创建失败: $($_.Exception.Message)" -ForegroundColor Red
}

Write-Host "`n4. 获取所有用户..." -ForegroundColor Yellow
try {
    $response = Invoke-RestMethod -Uri "$baseUrl/api/users" -Method Get
    Write-Host "获取用户列表成功:" -ForegroundColor Green
    $response | ConvertTo-Json -Depth 3
} catch {
    Write-Host "获取用户列表失败: $($_.Exception.Message)" -ForegroundColor Red
}

if ($userId) {
    Write-Host "`n5. 根据ID获取用户..." -ForegroundColor Yellow
    try {
        $response = Invoke-RestMethod -Uri "$baseUrl/api/users/$userId" -Method Get
        Write-Host "根据ID获取用户成功:" -ForegroundColor Green
        $response | ConvertTo-Json
    } catch {
        Write-Host "根据ID获取用户失败: $($_.Exception.Message)" -ForegroundColor Red
    }

    Write-Host "`n6. 更新用户..." -ForegroundColor Yellow
    $updateUser = @{
        name = "更新的测试用户"
        phone = "13900139000"
        address = "更新的地址"
    } | ConvertTo-Json

    try {
        $response = Invoke-RestMethod -Uri "$baseUrl/api/users/$userId" -Method Put -Body $updateUser -ContentType "application/json"
        Write-Host "用户更新成功:" -ForegroundColor Green
        $response | ConvertTo-Json
    } catch {
        Write-Host "用户更新失败: $($_.Exception.Message)" -ForegroundColor Red
    }

    Write-Host "`n7. 根据姓名搜索用户..." -ForegroundColor Yellow
    try {
        $response = Invoke-RestMethod -Uri "$baseUrl/api/users/search?name=更新" -Method Get
        Write-Host "根据姓名搜索用户成功:" -ForegroundColor Green
        $response | ConvertTo-Json -Depth 3
    } catch {
        Write-Host "根据姓名搜索用户失败: $($_.Exception.Message)" -ForegroundColor Red
    }

    Write-Host "`n8. 删除用户..." -ForegroundColor Yellow
    try {
        $response = Invoke-RestMethod -Uri "$baseUrl/api/users/$userId" -Method Delete
        Write-Host "用户删除成功:" -ForegroundColor Green
        $response | ConvertTo-Json
    } catch {
        Write-Host "用户删除失败: $($_.Exception.Message)" -ForegroundColor Red
    }
}

Write-Host "`n测试完成!" -ForegroundColor Green
Write-Host "如果出现连接错误，请确保Spring Boot应用已启动 (mvn spring-boot:run)" -ForegroundColor Cyan
