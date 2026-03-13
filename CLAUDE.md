# Project Context

Spring Boot roommate showcase application with three-tier architecture.

## Project Location

- Root: `D:\trae-project\springboot-exercise`
- Main module: `roommate-show/`

## Key Paths

```
roommate-show/
├── pom.xml                                    # Maven 配置
├── src/main/java/org/example/roommateshow/
│   ├── RoommateShowApplication.java          # 启动类
│   ├── person/Person.java                     # 实体类
│   ├── controller/PersonController.java       # REST 控制器
│   ├── service/
│   │   ├── PersonService.java                 # 业务接口
│   │   └── impl/PersonServiceImpl.java        # 业务实现
│   └── dao/
│       ├── PersonDao.java                      # 数据访问接口
│       └── impl/FilePersonDao.java             # 文件数据访问实现
├── src/main/resources/
│   ├── application.properties                 # 配置
│   ├── static/                                 # 静态资源 (HTML/CSS/JS)
│   └── roommate.json                           # 人员数据
└── README.md                                   # 项目文档
```

## Architecture

Three-tier architecture:
- **Controller** - 接收请求，调用 Service
- **Service** - 业务逻辑，调用 Dao
- **Dao** - 数据访问（当前从 JSON 文件读取）

Dependency injection via Spring annotations:
- `@RestController` - Controller 层
- `@Service` - Service 层
- `@Repository` - Dao 层

## Common Commands

```bash
# Run application
cd roommate-show
mvn spring-boot:run

# Build
mvn clean package
```

## Important Notes

- Java 17, Spring Boot 4.0.3
- Data source: `src/main/resources/roommate.json`
- API endpoint: `GET /api/persons/list`
- Frontend: `http://localhost:8080`

## Adding New Features

Follow the three-tier pattern:
1. Add method to `PersonDao` interface, implement in `FilePersonDao`
2. Add method to `PersonService` interface, implement in `PersonServiceImpl`
3. Add endpoint in `PersonController`

## Switching Data Source

To switch from file to database:
1. Create new Dao implementation (e.g., `DbPersonDao`)
2. Add `@Repository` and `@Primary` annotations
3. Add database dependency to `pom.xml`
