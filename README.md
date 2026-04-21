# Redbook - 仿小红书微服务项目

## 项目简介

Redbook 是一个仿小红书的多模块微服务项目，采用 Spring Boot 3.x 和 Spring Cloud Alibaba 构建。项目实现了小红书的核心功能模块，包括用户认证、内容管理、分布式ID生成、键值存储等。

## 技术栈

### 后端技术
- **Java 17** - 编程语言
- **Spring Boot 3.0.2** - 应用框架
- **Spring Cloud Alibaba 2022.0.0.0** - 微服务框架
- **Maven** - 项目构建工具
- **MySQL** - 关系型数据库
- **Redis** - 缓存数据库
- **Cassandra** - NoSQL数据库（用于KV存储）
- **RocketMQ** - 消息队列
- **Sa-Token** - 权限认证框架
- **Leaf** - 分布式ID生成器

### 架构特点
- 微服务架构，模块化设计
- API网关统一入口
- 分布式ID生成
- 消息队列异步处理
- 多级缓存策略
- 统一异常处理
- 操作日志记录

## 项目结构

```
redbook/
├── redbook-auth/                    # 认证服务
│   ├── src/main/java/ming/redbookauth/
│   │   ├── Controller/              # 控制器
│   │   ├── service/                 # 服务层
│   │   ├── model/vo/                # 视图对象
│   │   ├── config/                  # 配置类
│   │   ├── constant/                # 常量定义
│   │   ├── enums/                   # 枚举类
│   │   ├── exception/               # 异常处理
│   │   ├── sms/                     # 短信服务
│   │   └── alarm/                   # 告警模块
│   └── src/main/resources/          # 资源配置
│
├── redbook-framework/               # 框架模块
│   ├── redbook-common/              # 公共模块
│   ├── redbook-context/             # 上下文模块
│   ├── redbook-jackson/             # Jackson配置
│   └── redbook-spring-boot-starter-biz-operationlog/ # 操作日志
│
├── redbook-gateway/                 # API网关
│   └── src/main/java/ming/
│       ├── auth/                    # 认证配置
│       ├── config/                  # 网关配置
│       ├── filter/                  # 过滤器
│       └── exception/               # 异常处理
│
├── redbook-distributed-id-generator/ # 分布式ID生成器
│   ├── redbook-distributed-id-generator-api/    # API模块
│   └── redbook-distributed-id-generator-biz/    # 业务模块
│       ├── core/                    # 核心逻辑
│       │   ├── segment/             # 号段模式
│       │   └── snowflake/           # 雪花算法
│       └── service/                 # 服务层
│
├── redbook-kv/                      # 键值存储服务
│   ├── redbook-kv-api/              # API模块
│   └── redbook-kv-biz/              # 业务模块
│       ├── controller/              # 控制器
│       ├── domain/                  # 领域层
│       └── service/                 # 服务层
│
├── redbook-note/                    # 笔记服务
│   ├── redbook-note-api/            # API模块
│   └── redbook-note-biz/            # 业务模块
│       ├── controller/              # 控制器
│       ├── domain/                  # 领域层
│       ├── consumer/                # 消息消费者
│       └── model/vo/                # 视图对象
│
├── redbook-oss/                     # 对象存储服务
│   ├── redbook-oss-api/             # API模块
│   └── redbook-oss-biz/             # 业务模块
│
└── redbook-user-relation/           # 用户关系服务
```

## 功能模块

### 1. 认证服务 (redbook-auth)
- 用户注册、登录、登出
- 短信验证码发送与验证
- 密码加密与验证
- 用户信息管理
- 权限控制

### 2. 网关服务 (redbook-gateway)
- 统一API入口
- 请求路由与转发
- 认证拦截
- 限流熔断
- 请求日志

### 3. 分布式ID生成器 (redbook-distributed-id-generator)
- 基于Leaf框架
- 支持号段模式和雪花算法
- 高可用分布式ID生成
- 监控与管理接口

### 4. 键值存储服务 (redbook-kv)
- 基于Cassandra的键值存储
- 笔记内容存储
- 高可用数据存储
- 数据备份与恢复

### 5. 笔记服务 (redbook-note)
- 笔记发布、编辑、删除
- 笔记分类与标签
- 笔记搜索与推荐
- 笔记权限管理
- 消息队列异步处理

### 6. 对象存储服务 (redbook-oss)
- 文件上传与下载
- 图片处理与压缩
- 文件存储管理
- CDN集成

### 7. 用户关系服务 (redbook-user-relation)
- 关注与粉丝管理
- 用户互动记录
- 社交关系分析

## 快速开始

### 环境要求
- JDK 17+
- Maven 3.6+
- MySQL 8.0+
- Redis 6.0+
- Cassandra 4.0+
- RocketMQ 4.9+

### 数据库初始化
1. 创建数据库：
```sql
CREATE DATABASE redbook CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

2. 执行各模块的SQL脚本（位于各模块的 `src/main/resources/sql/` 目录下）

### 配置修改
1. 复制配置文件模板：
```bash
cp redbook-auth/src/main/resources/config/application-dev.yml.example redbook-auth/src/main/resources/config/application-dev.yml
```

2. 修改各模块的配置文件，配置数据库连接、Redis连接等。

### 启动服务
1. 启动基础服务（MySQL、Redis、Cassandra、RocketMQ）
2. 编译项目：
```bash
mvn clean install -DskipTests
```

3. 启动服务（按依赖顺序）：
```bash
# 启动分布式ID生成器
cd redbook-distributed-id-generator/redbook-distributed-id-generator-biz
mvn spring-boot:run

# 启动认证服务
cd redbook-auth
mvn spring-boot:run

# 启动网关服务
cd redbook-gateway
mvn spring-boot:run

# 启动其他服务...
```

## API文档

### 认证服务接口
- `POST /api/auth/login` - 用户登录
- `POST /api/auth/register` - 用户注册
- `POST /api/auth/send-verification-code` - 发送验证码
- `GET /api/auth/user-info` - 获取用户信息

### 笔记服务接口
- `POST /api/note/publish` - 发布笔记
- `PUT /api/note/{id}` - 更新笔记
- `DELETE /api/note/{id}` - 删除笔记
- `GET /api/note/{id}` - 获取笔记详情
- `GET /api/note/list` - 获取笔记列表

### 分布式ID生成器接口
- `GET /api/snowflake/get/{key}` - 获取雪花算法ID
- `GET /api/segment/get/{key}` - 获取号段模式ID
- `GET /api/cache` - 获取缓存信息

## 配置说明

### 配置文件结构
```
src/main/resources/
├── config/
│   ├── application.yml              # 主配置文件
│   ├── application-dev.yml          # 开发环境配置
│   ├── application-prod.yml         # 生产环境配置
│   └── bootstrap.yml                # 启动配置
├── logback-spring.xml               # 日志配置
└── application.properties           # 属性文件
```

### 关键配置项
- `spring.datasource.url` - 数据库连接
- `spring.redis.host` - Redis主机
- `spring.cassandra.contact-points` - Cassandra连接点
- `rocketmq.name-server` - RocketMQ名称服务器
- `aliyun.sms.access-key-id` - 阿里云短信AccessKey
- `aliyun.sms.access-key-secret` - 阿里云短信Secret

## 部署指南

### Docker部署
```dockerfile
# 构建镜像
docker build -t redbook-auth:latest -f redbook-auth/Dockerfile .

# 运行容器
docker run -d --name redbook-auth \
  -p 8080:8080 \
  -e SPRING_PROFILES_ACTIVE=prod \
  redbook-auth:latest
```

### Kubernetes部署
```yaml
apiVersion: apps/v1
kind: Deployment
metadata:
  name: redbook-auth
spec:
  replicas: 2
  selector:
    matchLabels:
      app: redbook-auth
  template:
    metadata:
      labels:
        app: redbook-auth
    spec:
      containers:
      - name: redbook-auth
        image: redbook-auth:latest
        ports:
        - containerPort: 8080
        env:
        - name: SPRING_PROFILES_ACTIVE
          value: "prod"
```

## 监控与运维

### 健康检查
- `GET /actuator/health` - 服务健康状态
- `GET /actuator/info` - 服务信息
- `GET /actuator/metrics` - 服务指标

### 日志管理
- 日志级别：DEBUG, INFO, WARN, ERROR
- 日志文件：按服务模块和日期分割
- 日志格式：JSON格式，便于ELK收集

### 性能监控
- Spring Boot Actuator
- Prometheus + Grafana
- SkyWalking APM

## 开发指南

### 代码规范
1. 遵循阿里巴巴Java开发规范
2. 使用Lombok减少样板代码
3. 统一异常处理机制
4. 接口返回统一格式

### 分支管理
- `main` - 主分支，生产环境代码
- `develop` - 开发分支，集成测试
- `feature/*` - 功能分支
- `hotfix/*` - 热修复分支

### 提交规范
```
feat: 新增功能
fix: 修复bug
docs: 文档更新
style: 代码格式调整
refactor: 代码重构
test: 测试相关
chore: 构建过程或辅助工具变动
```

## 常见问题

### Q1: 如何修改端口号？
A: 在 `application.yml` 中修改 `server.port` 配置项。

### Q2: 数据库连接失败怎么办？
A: 检查数据库服务是否启动，连接配置是否正确，防火墙是否开放端口。

### Q3: Redis连接超时怎么办？
A: 检查Redis服务状态，网络连通性，以及Redis配置中的超时设置。

### Q4: 如何查看日志？
A: 日志文件位于 `logs/` 目录下，按服务模块和日期分割。

### Q5: 如何调试服务？
A: 使用Spring Boot DevTools，支持热部署和远程调试。

## 贡献指南

1. Fork 本仓库
2. 创建功能分支 (`git checkout -b feature/AmazingFeature`)
3. 提交更改 (`git commit -m 'Add some AmazingFeature'`)
4. 推送到分支 (`git push origin feature/AmazingFeature`)
5. 开启 Pull Request

## 许可证

本项目采用 MIT 许可证 - 查看 [LICENSE](LICENSE) 文件了解详情。

## 联系方式

- 项目维护者：Ming
- 邮箱：[请添加邮箱]
- 问题反馈：[GitHub Issues](https://github.com/FMS-CODER/sharing/issues)

## 更新日志

### v1.0.0 (2024-01-01)
- 项目初始版本发布
- 实现基础微服务架构
- 完成认证、笔记、分布式ID等核心模块
- 提供完整的API文档和部署指南