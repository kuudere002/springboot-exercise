# Roommate Show

合租室友展示应用，基于 Spring Boot 的 Web 应用。

## 技术栈

- **Spring Boot** 4.0.3
- **Java** 17
- **Jackson** - JSON 序列化/反序列化
- **Lombok** - 简化代码

## 项目结构

```
src/main/java/org/example/roommateshow/
├── RoommateShowApplication.java    # 启动类
├── person/
│   └── Person.java                 # 人员实体类
├── controller/
│   └── PersonController.java       # REST 控制器
├── service/
│   ├── PersonService.java          # 业务接口
│   └── impl/
│       └── PersonServiceImpl.java  # 业务实现
└── dao/
    ├── PersonDao.java              # 数据访问接口
    └── impl/
        └── FilePersonDao.java      # 文件数据访问实现
```

## 三层架构

```
┌──────────────────────────────────────┐
│           Controller 层             │
│  PersonController                   │
│  - 接收 HTTP 请求                    │
│  - 调用 Service                      │
│  - 返回响应                          │
└──────────────────────────────────────┘
                 ↓
┌──────────────────────────────────────┐
│            Service 层                │
│  PersonService (接口)                │
│  PersonServiceImpl (实现)            │
│  - 处理业务逻辑                      │
│  - 调用 Dao 层                       │
└──────────────────────────────────────┘
                 ↓
┌──────────────────────────────────────┐
│             Dao 层                   │
│  PersonDao (接口)                   │
│  FilePersonDao (当前实现)            │
│  - 数据获取                          │
│  - 当前从 JSON 文件读取               │
└──────────────────────────────────────┘
```

## 数据源

当前数据源：`src/main/resources/roommate.json`

### Person 实体字段

| 字段 | 类型 | 说明 |
|------|------|------|
| name | String | 姓名 |
| age | Integer | 年龄 |
| gender | String | 性别 |
| occupation | String | 职业 |
| hobby | List<String> | 爱好 |
| intro | String | 自我介绍 |
| avatar | String | 头像 URL |

## API 接口

| 方法 | 路径 | 说明 |
|------|------|------|
| GET | /api/persons/list | 获取所有人员列表 |

## 运行项目

```bash
cd roommate-show
mvn spring-boot:run
```

访问 http://localhost:8080 查看前端页面。

## 切换数据源

当前从 JSON 文件读取数据，如需切换到数据库或网络：

### 1. 创建新的 Dao 实现类

```java
@Repository
@Primary  // 优先使用此实现
public class DbPersonDao implements PersonDao {
    @Override
    public List<Person> findAll() {
        // 从数据库获取
    }
}
```

### 2. 添加数据库依赖 (pom.xml)

```xml
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-data-jpa</artifactId>
</dependency>
```

### 3. Spring 自动注入

Spring 会根据 `@Repository` 注解自动注入合适的实现类。如有多个实现，使用 `@Primary` 标注优先实现，或使用 `@Qualifier` 指定。

## 扩展开发

### 添加新功能

1. **Dao 层**：在 `PersonDao` 接口添加新方法，在 `FilePersonDao` 实现
2. **Service 层**：在 `PersonService` 接口添加方法，在 `PersonServiceImpl` 实现
3. **Controller 层**：在 `PersonController` 添加新的 REST 端点

### 添加新实体

1. 在 `person/` 包下创建新实体类
2. 按照三层架构创建对应的 Dao、Service

## 配置文件

主要配置在 `src/main/resources/application.properties` (如存在)。

## 构建

```bash
mvn clean package
```

生成的可执行 JAR：`target/roommate-show-0.0.1-SNAPSHOT.jar`
