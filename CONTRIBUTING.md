# 贡献指南

感谢您考虑为 Redbook 项目做出贡献！本指南将帮助您了解如何参与项目开发。

## 开发流程

### 1. 环境准备
- 安装 JDK 17+
- 安装 Maven 3.6+
- 安装 Git
- 配置开发环境（IDE推荐 IntelliJ IDEA）

### 2. 获取代码
```bash
# Fork 项目到自己的 GitHub 账户
# 克隆代码到本地
git clone https://github.com/your-username/sharing.git
cd sharing

# 添加上游仓库
git remote add upstream https://github.com/FMS-CODER/sharing.git
```

### 3. 创建分支
```bash
# 同步最新代码
git fetch upstream
git checkout main
git merge upstream/main

# 创建功能分支
git checkout -b feature/your-feature-name
```

### 4. 开发规范

#### 代码风格
- 遵循阿里巴巴Java开发规范
- 使用 Lombok 减少样板代码
- 保持代码简洁、可读
- 添加必要的注释和文档

#### 提交规范
使用约定式提交消息格式：
```
类型(范围): 描述

详细说明（可选）

关闭 #issue编号（可选）
```

类型包括：
- `feat`: 新功能
- `fix`: 修复bug
- `docs`: 文档更新
- `style`: 代码格式调整
- `refactor`: 代码重构
- `test`: 测试相关
- `chore`: 构建过程或辅助工具变动

示例：
```
feat(auth): 添加短信验证码登录功能

- 实现短信验证码发送接口
- 添加验证码验证逻辑
- 更新用户登录流程

关闭 #123
```

### 5. 测试要求
- 新功能必须包含单元测试
- 修改现有代码需要更新相关测试
- 确保所有测试通过
- 测试覆盖率不低于80%

### 6. 提交代码
```bash
# 添加更改
git add .

# 提交更改
git commit -m "feat: 添加新功能描述"

# 推送到远程仓库
git push origin feature/your-feature-name
```

### 7. 创建 Pull Request
1. 访问 GitHub 仓库页面
2. 点击 "New Pull Request"
3. 选择你的分支
4. 填写 PR 描述，说明修改内容和原因
5. 关联相关 Issue（如果有）
6. 等待代码审查

## 代码审查标准

### 必须满足的条件
- [ ] 代码符合项目编码规范
- [ ] 有适当的单元测试
- [ ] 所有测试通过
- [ ] 文档已更新（如果需要）
- [ ] 没有引入新的警告或错误
- [ ] 代码逻辑清晰，易于理解

### 建议改进的方面
- [ ] 性能优化
- [ ] 代码复用性
- [ ] 错误处理完整性
- [ ] 日志记录适当性
- [ ] 安全性考虑

## 问题反馈

### 报告 Bug
1. 在 Issues 页面搜索是否已有类似问题
2. 如果没有，创建新的 Issue
3. 使用 Bug 报告模板
4. 提供详细的重现步骤
5. 包括环境信息和错误日志

### 功能建议
1. 在 Issues 页面搜索是否已有类似建议
2. 如果没有，创建新的 Issue
3. 使用功能请求模板
4. 详细描述功能需求和场景
5. 提供实现思路（可选）

## 开发环境配置

### IntelliJ IDEA 配置
1. 安装插件：
   - Lombok
   - CheckStyle-IDEA
   - SonarLint
2. 导入代码风格设置
3. 配置代码检查规则

### 运行配置
```bash
# 编译项目
mvn clean compile

# 运行测试
mvn test

# 打包项目
mvn clean package -DskipTests

# 运行单个服务
cd redbook-auth
mvn spring-boot:run
```

## 沟通交流

### 讨论渠道
- GitHub Issues: 功能讨论、问题反馈
- Pull Requests: 代码审查、技术讨论
- 项目文档: 使用说明、开发指南

### 行为准则
- 保持友好和尊重的态度
- 提供建设性的反馈
- 尊重不同的观点和经验
- 帮助新成员融入社区

## 成为维护者

如果您对项目有持续的贡献，并且希望成为维护者，请：
1. 在 Issues 中表达意愿
2. 现有维护者会进行评估
3. 通过评估后获得相应权限

维护者职责：
- 审查 Pull Requests
- 处理 Issues
- 维护代码质量
- 发布新版本
- 指导新贡献者

## 许可证

通过向本项目提交代码，您同意您的贡献将在 MIT 许可证下发布。

感谢您的贡献！