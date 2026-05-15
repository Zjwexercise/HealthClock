# 健康打卡系统

基于 Spring Boot + MyBatis + H2 的每日健康打卡小应用。

## 技术栈

- Java 8+
- Spring Boot 2.7.18
- MyBatis
- H2 内存数据库

## 功能

- 用户注册 / 登录
- 每日健康打卡（体温、健康状态、备注）
- 打卡记录查询

## 快速启动

```bash
./mvnw spring-boot:run
```

启动后访问 [http://localhost:8080](http://localhost:8080)

- H2 控制台：[http://localhost:8080/h2-console](http://localhost:8080/h2-console)
- 数据库连接：`jdbc:h2:mem:testdb`，用户名 `sa`，无密码

## 项目结构

```
src/main/java/com/health/clock/
├── ClockApplication.java          # 启动类
├── controller/
│   ├── ClockRecordController.java # 打卡记录接口
│   └── UserController.java        # 用户接口
├── entity/
│   ├── ClockRecord.java           # 打卡记录实体
│   └── User.java                  # 用户实体
├── mapper/
│   ├── ClockRecordMapper.java     # 打卡记录 Mapper
│   └── UserMapper.java            # 用户 Mapper
├── service/
│   ├── ClockRecordService.java
│   ├── UserService.java
│   └── impl/
│       ├── ClockRecordServiceImpl.java
│       └── UserServiceImpl.java
src/main/resources/
├── application.yml                # 配置文件
├── schema.sql                     # 数据库初始化
├── mapper/                        # MyBatis XML
└── static/                        # 前端页面
    ├── index.html                 # 打卡页
    ├── login.html                 # 登录页
    ├── register.html              # 注册页
    └── record.html                # 记录页
```
