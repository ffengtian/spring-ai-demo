# Spring AI 城市推荐系统

这是一个基于 Spring AI 1.0.0 和 Spring Boot 3.4.9 的城市推荐系统，使用 DeepSeek 大模型为用户推荐城市的好玩地方和美食。

## 技术栈

- **Java**: JDK 17
- **Spring Boot**: 3.4.9
- **Spring AI**: 1.0.0
- **AI 模型**: DeepSeek
- **前端**: HTML + CSS + JavaScript

## 功能特性

- 🏙️ 根据用户输入的城市名称，智能推荐好玩的地方
- 🍜 推荐当地特色美食
- 🌐 提供简洁美观的 Web 界面
- 🔄 支持 RESTful API 调用
- ⚡ 快速响应，实时获取 AI 推荐

## 快速开始

### 1. 环境要求

- JDK 17 或更高版本
- Maven 3.6 或更高版本

### 2. 配置

项目已经配置了 DeepSeek API，配置文件位于 `src/main/resources/application.properties`：

```properties
spring.ai.openai.api-key=sk-f0ae9fc467c841758d3e4bbad0bd9fad
spring.ai.openai.base-url=https://api.deepseek.com/v1
spring.ai.openai.chat.options.model=deepseek-chat
spring.ai.openai.chat.options.temperature=0.7
```

### 3. 运行项目

```bash
# 克隆项目
git clone <repository-url>
cd spring-ai-demo

# 编译项目
mvn clean compile

# 运行项目
mvn spring-boot:run
```

### 4. 访问应用

- **Web 界面**: http://localhost:8080
- **API 接口**: http://localhost:8080/api/city/recommendations?cityName=北京

## API 文档

### 获取城市推荐

**GET** `/api/city/recommendations`

**参数**:
- `cityName` (string, required): 城市名称

**响应示例**:
```json
{
  "success": true,
  "city": "北京",
  "recommendations": "## 好玩的地方\n- 故宫：明清两代皇宫，世界文化遗产\n- 长城：万里长城，中华民族的象征\n- 天坛：明清两代帝王祭天的场所\n\n## 好吃的美食\n- 北京烤鸭：全聚德烤鸭，皮酥肉嫩\n- 炸酱面：老北京特色面食\n- 豆汁：传统北京小吃"
}
```

**POST** `/api/city/recommendations`

**请求体**:
```json
{
  "cityName": "北京"
}
```

## 项目结构

```
src/
├── main/
│   ├── java/
│   │   └── com/learn/peppa/spring/ai/demo/
│   │       ├── SpringAiDemoApplication.java    # 主应用类
│   │       ├── controller/
│   │       │   └── CityRecommendationController.java  # REST 控制器
│   │       └── service/
│   │           └── CityRecommendationService.java     # 业务服务类
│   └── resources/
│       ├── application.properties              # 配置文件
│       └── static/
│           └── index.html                     # 前端页面
```

## 开发说明

### 核心组件

1. **CityRecommendationController**: REST API 控制器，处理 HTTP 请求
2. **CityRecommendationService**: 业务服务类，调用 Spring AI 的 ChatClient
3. **ChatClient**: Spring AI 提供的聊天客户端，用于与 DeepSeek 模型交互

### Spring AI 集成

项目使用 Spring AI 1.0.0 的简化 API：

```java
@Autowired
private ChatClient chatClient;

public String getCityRecommendations(String cityName) {
    String prompt = "请为城市'" + cityName + "'推荐好玩的地方和好吃的美食...";
    return chatClient.prompt(prompt).call().content();
}
```

## 注意事项

1. 确保 DeepSeek API Key 有效且有足够的配额
2. 网络连接正常，能够访问 DeepSeek API
3. 首次启动可能需要下载依赖，请耐心等待

## 许可证

MIT License
