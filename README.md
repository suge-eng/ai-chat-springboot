# AI Chat SpringBoot 聊天机器人系统

## 📖 项目介绍
基于 SpringBoot + 通义千问大模型开发的前后端分离AI聊天机器人，实现了用户登录认证、AI智能问答、聊天记录持久化、历史记录查询等完整功能，前端采用仿豆包UI设计，交互流畅，可直接演示运行。

## ✨ 核心功能
- 🔐 用户登录/注册：基于 JWT + 拦截器实现身份认证，保障接口安全
- 🤖 AI智能对话：对接阿里云通义千问大模型API，实现自然语言对话
- 💾 聊天记录存储：MySQL + MyBatis-Plus 实现聊天记录持久化，支持历史查询
- 🎨 仿豆包前端界面：实现回车发送、自动滚动、加载动画等交互效果
- 🌐 前后端联调：解决跨域问题，完成前后端完整交互

## 🛠 技术栈
- **后端**：SpringBoot、MyBatis-Plus、MySQL、JWT、MD5加密
- **前端**：HTML、CSS、JavaScript
- **AI**：阿里云通义千问大模型API
- **工具**：IDEA、Postman、Git、GitHub

## 🚀 项目部署
1. 克隆项目到本地：`git clone https://github.com/suge-eng/ai-chat-springboot.git`
2. 配置MySQL数据库，修改`application.yml`中的数据库连接信息
3. 配置通义千问API Key（在`AiUtil.java`中配置）
4. 启动`AiChatApplication.java`，访问前端页面即可使用

## 📝 项目亮点
- 独立完成从需求分析、数据库设计、接口开发到前后端联调的全流程
- 解决前后端跨域、JWT认证、API调用异常等实际开发问题
- 代码结构清晰，分层明确（Controller/Service/Mapper/Entity）
- 可直接演示运行，适合作为Java后端实习求职项目


