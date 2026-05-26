# TLIAS 教学管理系统

一个基于 Spring Boot + MyBatis 构建的教学管理系统，提供员工、部门、学生、班级等核心管理功能，支持 JWT 认证、操作日志记录、文件上传等企业级特性。

## 技术栈

- **后端框架**：Spring Boot 2.x
- **持久层**：MyBatis + MySQL
- **认证**：JWT（JSON Web Token）
- **文件存储**：阿里云 OSS
- **日志**：SLF4J + Logback
- **其他**：Lombok、Spring AOP

## 系统架构

```
com.itheima/
├── anno/           # 自定义注解
│   └── Log        # 操作日志记录注解
├── aop/            # AOP 切面
│   └── OperationLogAspect  # 操作日志切面实现
├── config/         # 配置类
│   └── WebConfig  # Web MVC 配置
├── controller/     # 控制器层
│   ├── ClazzController    # 班级管理
│   ├── DeptController     # 部门管理
│   ├── EmpController     # 员工管理
│   ├── LoginController   # 登录认证
│   ├── ReportController  # 数据报表
│   ├── SessionController # Session 测试
│   ├── StudentController # 学生管理
│   └── UploadController  # 文件上传
├── exception/      # 异常处理
│   ├── BusinessException     # 业务异常
│   └── GlobalExceptionHandler # 全局异常处理器
├── filter/         # Servlet 过滤器
│   ├── DemoFilter    # 示例过滤器
│   ├── TokenFilter  # Token 验证过滤器
│   └── XyzFilter    # 备用过滤器
├── interceptor/    # Spring MVC 拦截器
│   ├── DemoInterceptor    # 示例拦截器
│   └── TokenInterceptor  # Token 拦截器
├── mapper/         # MyBatis Mapper 接口
│   ├── ClazzMapper
│   ├── DeptMapper
│   ├── EmpExprMapper
│   ├── EmpLogMapper
│   ├── EmpMapper
│   ├── OperateLogMapper
│   └── StudentMapper
├── pojo/           # 实体类
│   ├── Clazz            # 班级
│   ├── ClazzCountOption # 班级统计数据
│   ├── Dept             # 部门
│   ├── Emp              # 员工
│   ├── EmpExpr          # 员工工作经历
│   ├── EmpLog           # 员工操作日志
│   ├── EmpQueryParam    # 员工查询参数
│   ├── JobOption        # 职位统计数据
│   ├── LoginInfo        # 登录信息
│   ├── OperateLog       # 操作日志
│   ├── PageResult       # 分页结果
│   ├── Result          # 统一响应结果
│   └── Student         # 学生
├── service/        # 业务接口及实现
│   └── impl/       # 业务实现层
└── utils/          # 工具类
    ├── AliyunOSSOperator    # 阿里云 OSS 操作
    ├── AliyunOSSProperties  # 阿里云 OSS 配置
    ├── CurrentHolder         # 当前用户线程上下文
    └── JwtUtils             # JWT 工具类
```

## 主要功能

### 🔐 认证授权
- JWT Token 生成与验证
- 用户登录验证
- 基于 ThreadLocal 的当前用户上下文管理

### 👥 人员管理
- 员工信息的增删改查
- 员工任职经历管理
- 部门管理（支持关联查询）

### 🎓 学生管理
- 学生基本信息管理
- 违规记分处理
- 班级归属管理
- 分页条件查询

### 📚 班级管理
- 班级信息维护
- 班主任分配
- 开班/结课日期管理
- 班级状态管理

### 📊 数据报表
- 员工岗位分布统计
- 员工性别比例统计
- 学生学历分布统计
- 各班级学生数量统计

### 📁 文件管理
- 阿里云 OSS 云存储集成
- 支持 MultipartFile 文件上传

### 📝 操作日志
- AOP 自动记录业务操作
- 记录操作人、操作时间、耗时、方法参数等详细信息

## 快速开始

### 环境要求

- JDK 1.8+
- Maven 3.x+
- MySQL 5.7+

### 配置说明

在 `application.yml` 中配置数据库连接：

```yaml
server:
  port: 8080

spring:
  datasource:
    url: jdbc:mysql://localhost:3306/tlias
    username: root
    password: your_password
```

配置阿里云 OSS（如需使用文件上传功能）：

```yaml
aliyun:
  oss:
    endpoint: oss-cn-shenzhen.aliyuncs.com
    bucketName: your_bucket
    accessKeyId: your_access_key
    accessKeySecret: your_secret
    region: cn-shenzhen
```

### 运行项目

```bash
# 编译打包
mvn clean package

# 运行 JAR 包
java -jar target/tlias-web-management-1.0-SNAPSHOT.jar

# 或使用 Spring Boot 插件运行
mvn spring-boot:run
```

服务启动后访问 `http://localhost:8080` 即可。

## API 接口

| 模块 | 方法 | 路径 | 说明 |
|------|------|------|------|
| 登录 | POST | `/login` | 用户登录 |
| 部门 | GET | `/depts` | 获取部门列表 |
| 部门 | POST | `/depts` | 新增部门 |
| 部门 | PUT | `/depts` | 更新部门 |
| 部门 | DELETE | `/depts` | 删除部门 |
| 员工 | GET | `/emps` | 分页查询员工 |
| 员工 | POST | `/emps` | 新增员工 |
| 员工 | PUT | `/emps` | 更新员工 |
| 员工 | DELETE | `/emps` | 删除员工 |
| 员工 | GET | `/emps/list` | 查询所有员工 |
| 班级 | GET | `/clazzs` | 分页查询班级 |
| 班级 | GET | `/clazzs/list` | 获取全部班级 |
| 班级 | GET | `/clazzs/{id}` | 获取班级详情 |
| 班级 | POST | `/clazzs` | 新增班级 |
| 班级 | PUT | `/clazzs` | 更新班级 |
| 班级 | DELETE | `/clazzs/{id}` | 删除班级 |
| 学生 | GET | `/students` | 分页查询学生 |
| 学生 | GET | `/students/{id}` | 获取学生详情 |
| 学生 | POST | `/students` | 新增学生 |
| 学生 | PUT | `/students` | 更新学生 |
| 学生 | DELETE | `/students/{ids}` | 删除学生 |
| 学生 | PUT | `/students/violation/{id}/{score}` | 违规记分处理 |
| 上传 | POST | `/upload` | 文件上传 |
| 报表 | GET | `/report/empJobData` | 员工岗位数据统计 |
| 报表 | GET | `/report/empGenderData` | 员工性别数据统计 |
| 报表 | GET | `/report/studentDegreeData` | 学生学历数据统计 |
| 报表 | GET | `/report/studentCountData` | 学生数量数据统计 |

## 项目结构

- **controller**：负责接收请求、调用 service、返回响应
- **service**：业务逻辑处理层（接口 + 实现分离）
- **mapper**：数据访问层，MyBatis Mapper 接口定义
- **pojo**：实体对象，描述数据模型
- **utils**：工具类（JWT、OSS、线程上下文）
- **exception**：异常处理（全局异常捕获）
- **filter/interceptor**：请求过滤与拦截
- **aop**：面向切面编程，实现日志记录

## 许可证

本项目仅供学习交流使用。
