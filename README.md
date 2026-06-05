# 在线教育平台

## 项目简介

在线教育平台是一个基于 Java Spring Boot 构建的全功能教育管理系统，支持课程管理、学生注册、作业提交、在线评分和学习进度跟踪。系统采用经典的 MVC 架构，使用 Thymeleaf 模板引擎渲染页面，H2 文件数据库持久化数据，开箱即用。

## 适用场景

- 高校课程管理与成绩管理
- 培训机构在线教学管理
- 企业内部培训平台
- 编程教育班级管理

## 核心功能

- **课程管理**：创建、编辑、删除课程，支持分类和容量设置
- **学生注册**：学生选课/退课，查看已选课程列表
- **作业管理**：创建作业、设置截止日期和满分，学生在线提交作业
- **在线评分**：教师对学生提交的作业进行评分和反馈
- **进度跟踪**：学生可查看个人成绩和平均分
- **教师仪表盘**：统计教师评分情况和学生成绩概览

## 技术栈

- Java 17
- Spring Boot 3.2.5
- Spring Data JPA
- Spring Security
- Thymeleaf
- H2 Database (文件存储)
- Maven

## 目录结构

```
repo/
├── pom.xml
├── src/main/java/com/edu/
│   ├── EduPlatformApplication.java
│   ├── config/
│   │   ├── SecurityConfig.java
│   │   └── DataInitializer.java
│   ├── controller/
│   │   ├── HomeController.java
│   │   ├── CourseController.java
│   │   ├── StudentController.java
│   │   ├── AssignmentController.java
│   │   └── GradeController.java
│   ├── model/
│   │   ├── User.java
│   │   ├── Course.java
│   │   ├── Enrollment.java
│   │   ├── Assignment.java
│   │   ├── Submission.java
│   │   └── Grade.java
│   ├── repository/
│   │   ├── UserRepository.java
│   │   ├── CourseRepository.java
│   │   ├── EnrollmentRepository.java
│   │   ├── AssignmentRepository.java
│   │   ├── SubmissionRepository.java
│   │   └── GradeRepository.java
│   └── service/
│       ├── CourseService.java
│       ├── EnrollmentService.java
│       ├── AssignmentService.java
│       └── GradeService.java
└── src/main/resources/
    ├── application.properties
    ├── templates/
    │   ├── index.html
    │   ├── layout.html
    │   ├── courses/
    │   │   ├── list.html
    │   │   ├── detail.html
    │   │   ├── create.html
    │   │   └── edit.html
    │   ├── students/
    │   │   ├── list.html
    │   │   └── profile.html
    │   ├── assignments/
    │   │   ├── list.html
    │   │   ├── detail.html
    │   │   └── create.html
    │   └── dashboard/
    │       └── overview.html
    └── static/
        ├── css/style.css
        └── js/main.js
```

## Docker 启动方式

```bash
# 构建镜像
docker build -t edu-platform .

# 运行容器
docker run -d -p 8080:8080 -p 2222:22 edu-platform
```

启动后访问 http://localhost:8080 即可使用平台。

## 本地启动方式

```bash
# 进入项目目录
cd repo

# 编译打包
mvn package -DskipTests

# 运行
java -jar target/edu-platform-1.0.0.jar
```

或使用 Maven 直接运行：

```bash
cd repo
mvn spring-boot:run
```

启动后访问 http://localhost:8080

## 默认账号

- 管理员账号：`admin` / `admin123`
- H2 控制台：http://localhost:8080/h2-console （JDBC URL: `jdbc:h2:file:./data/eduplatform`）

## 可扩展方向

- 引入 Spring Security OAuth2 实现第三方登录
- 添加课程视频上传和在线播放功能
- 实现消息通知系统（作业提醒、成绩通知）
- 集成 Elasticsearch 实现课程搜索
- 添加数据导出功能（Excel/PDF 成绩单）
- 引入 WebSocket 实现实时答疑
- 迁移至 MySQL/PostgreSQL 支持更大规模部署
- 添加 RESTful API 支持移动端接入
