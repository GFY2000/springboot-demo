# Spring Boot 学习项目

这是一个完整的Spring Boot CRUD示例项目，用于学习Spring Boot开发。

## 项目特性

- ✅ Spring Boot 3.1.0
- ✅ MySQL 数据库集成
- ✅ JPA/Hibernate ORM
- ✅ RESTful API设计
- ✅ 用户增删改查功能
- ✅ 参数验证
- ✅ 全局异常处理
- ✅ 单元测试和集成测试
- ✅ Lombok减少样板代码

## 项目结构

```
src/
├── main/
│   ├── java/
│   │   └── com/example/demo/
│   │       ├── DemoApplication.java          # 启动类
│   │       ├── controller/                   # 控制器层
│   │       │   ├── UserController.java      # 用户API控制器
│   │       │   └── HealthController.java    # 健康检查控制器
│   │       ├── service/                      # 服务层
│   │       │   └── UserService.java         # 用户业务逻辑
│   │       ├── repository/                   # 数据访问层
│   │       │   └── UserRepository.java      # 用户数据仓库
│   │       ├── entity/                       # 实体类
│   │       │   └── User.java                # 用户实体
│   │       ├── dto/                          # 数据传输对象
│   │       │   ├── CreateUserRequest.java   # 创建用户请求
│   │       │   ├── UpdateUserRequest.java   # 更新用户请求
│   │       │   ├── UserResponse.java        # 用户响应
│   │       │   └── ApiResponse.java         # 统一响应格式
│   │       └── exception/                    # 异常处理
│   │           ├── GlobalExceptionHandler.java
│   │           ├── ResourceNotFoundException.java
│   │           └── DuplicateResourceException.java
│   └── resources/
│       ├── application.properties            # 应用配置
│       └── init.sql                         # 数据库初始化脚本
└── test/                                    # 测试代码
    ├── java/
    │   └── com/example/demo/
    │       ├── service/UserServiceTest.java # 服务层测试
    │       └── controller/UserControllerTest.java # 控制器测试
    └── resources/
        └── application-test.properties      # 测试配置
```

## 快速开始

### 环境要求

- Java 17+
- Maven 3.6+
- MySQL 8.0+

### 1. 克隆项目

已在当前目录创建项目。

### 2. 配置数据库

1. 启动MySQL服务
2. 执行数据库初始化脚本：
```sql
-- 在MySQL中执行 src/main/resources/init.sql
```

3. 修改数据库连接配置（如需要）：
```properties
# src/main/resources/application.properties
spring.datasource.username=your_username
spring.datasource.password=your_password
```

### 3. 启动应用

```bash
# 编译项目
mvn clean compile

# 启动应用
mvn spring-boot:run
```

应用将在 http://localhost:8080 启动

### 4. 测试API

#### 健康检查
```bash
curl http://localhost:8080/health
```

#### 创建用户
```bash
curl -X POST http://localhost:8080/api/users \
  -H "Content-Type: application/json" \
  -d '{
    "username": "testuser",
    "email": "test@example.com",
    "name": "测试用户",
    "phone": "13800138000",
    "address": "测试地址"
  }'
```

#### 获取所有用户
```bash
curl http://localhost:8080/api/users
```

#### 根据ID获取用户
```bash
curl http://localhost:8080/api/users/1
```

#### 更新用户
```bash
curl -X PUT http://localhost:8080/api/users/1 \
  -H "Content-Type: application/json" \
  -d '{
    "name": "更新的用户名",
    "phone": "13900139000"
  }'
```

#### 删除用户
```bash
curl -X DELETE http://localhost:8080/api/users/1
```

#### 根据姓名搜索用户
```bash
curl "http://localhost:8080/api/users/search?name=张"
```

## API文档

### 用户管理API

| 方法 | 路径 | 描述 |
|------|------|------|
| POST | /api/users | 创建用户 |
| GET | /api/users | 获取所有用户 |
| GET | /api/users/{id} | 根据ID获取用户 |
| PUT | /api/users/{id} | 更新用户 |
| DELETE | /api/users/{id} | 删除用户 |
| GET | /api/users/search?name={name} | 根据姓名搜索用户 |

### 通用API

| 方法 | 路径 | 描述 |
|------|------|------|
| GET | / | 欢迎页面 |
| GET | /health | 健康检查 |

## 运行测试

```bash
# 运行所有测试
mvn test

# 运行特定测试类
mvn test -Dtest=UserServiceTest

# 运行测试并生成覆盖率报告
mvn clean test
```

## 学习要点

### 1. Spring Boot自动配置
- `@SpringBootApplication` 注解的作用
- 自动配置如何工作

### 2. 分层架构
- Controller层：处理HTTP请求
- Service层：业务逻辑处理
- Repository层：数据访问
- Entity层：数据模型

### 3. JPA/Hibernate
- 实体映射注解使用
- Repository接口设计
- 查询方法命名规则

### 4. RESTful设计
- HTTP方法的使用
- 路径设计规范
- 响应状态码

### 5. 异常处理
- 全局异常处理器
- 自定义异常类
- 统一响应格式

### 6. 参数验证
- Bean Validation注解使用
- 自定义验证逻辑

### 7. 测试
- 单元测试编写
- Mock对象使用
- 集成测试

## 扩展功能建议

1. **安全认证**: 添加Spring Security
2. **API文档**: 集成Swagger/OpenAPI
3. **缓存**: 添加Redis缓存
4. **日志**: 配置Logback
5. **监控**: 添加Actuator监控端点
6. **分页**: 实现分页查询
7. **文件上传**: 添加文件处理功能

## 故障排除

### 常见问题

1. **数据库连接失败**
   - 检查MySQL服务是否启动
   - 确认数据库连接配置正确

2. **端口被占用**
   - 修改`application.properties`中的`server.port`

3. **测试失败**
   - 确保测试数据库配置正确
   - 检查测试数据准备

## 贡献

欢迎提交Issue和Pull Request来改进这个学习项目！
