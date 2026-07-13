# RsAndGbSystem — 校园拼车 & 拼单系统

Spring Boot 3 + Vue 3 前后端分离的校园拼车（Rs）与团购（Gb）平台。

## Project

| 层 | 技术 | 路径 |
|---|---|---|
| 后端 | Java 21, Spring Boot 3.3.7, MyBatis 3.0.3, MySQL (Druid 1.2.9), Redis, JWT (auth0 4.5.0), OkHttp 4.10, WebSocket | `RsAndGbSys-server-v2/` — 启动: `Application.java` (port 8080) |
| 前端 | Vue 3.5 (Composition API), Vite 7.3, Element Plus 2.13, Axios 1.13, Vue Router 5.0, Sass | `RsAndGbSys-web/pinduoduo/` — 启动: `npm run dev` (port 1145) |

## Commands

### 后端 (`RsAndGbSys-server-v2/`)
```sh
mvn spring-boot:run          # 启动开发服务器（需先配置 application.yml 数据库/Redis）
mvn clean package            # 打包
# Swagger: 启动后访问 http://localhost:8080/swagger-ui/index.html
```

### 前端 (`RsAndGbSys-web/pinduoduo/`)
```sh
npm install            # 首次安装依赖
npm run dev            # 热重载开发 (port 1145)
npm run build          # 生产构建
npm run preview        # 预览生产构建
```

## Architecture

```
用户端 (/user/**)         管理员端 (/admin/**)
    │                          │
    └────┬──── JWT 拦截器 ────┬─┘
         │                    │
   UserController/       AdminController/
   UserJwtInterceptor    AdminJwtInterceptor
         │                    │
    ┌────┴────────────────────┴─────────┐
    │   Service 接口 → Impl 实现        │
    │   DAO 接口 → XML Mapper           │
    └───────────────────────────────────┘
                  │
         MySQL (Druid) + Redis
```

- **角色双端** — `user/` 和 `admin/` 各自独立控制器、JWT 拦截器、Token 类型（`userId` / `adminId`）
- **路由守卫** — Vue Router `beforeEach` 双向拦截：管理员不能访问用户端，反之亦然
- **统一响应** — `ResultVo<T>`: `code=200` 成功 + `data`，`code=500` 失败 + `msg`
- **AI 集成** — 前端 AI 聊天直调阿里云 DashScope (SSE 流式)；后端 `AIUtil` 调豆包模型估算拼车价格
- **前端代理** — Vite 中 `/api` → `localhost:8080`，`/api/dashscope` → `dashscope.aliyuncs.com`，`/myws` → `ws://localhost:8080`
- **登录注册放行** — WebConfig 排除 `/user/login`、`/user/registry`、`/admin/login`，其余需 token

### 核心模块

| 模块 | 角色 | 说明 |
|---|---|---|
| `controller/user/` + `controller/admin/` | 接口层 | `@RestController` + `@RequestMapping("/user"` 或 `"/admin"`) |
| `service/` + `impl/` | 业务层 | 接口 `I*Service` 与 `*ServiceImpl` 分离，`@Service` + `@Resource` 注入 |
| `dao/` | 数据层 | MyBatis Mapper 接口 + `resources/com/intership/dao/*.xml` |
| `pojo/entity/` | 实体 | User, Carpool, GroupBuy, OrderInfo, Notice, CarpoolJoin, GroupJoin, RecommendRecord, Goods, UserTag, Admin, DictData |
| `pojo/vo/` | 视图对象 | `ResultVo<T>` 统一响应封装 |
| `config/` | 配置 | Security (BCrypt + csrf 禁用 + CORS 全放行), Swagger (SpringDoc 2.3.0), Web (拦截器注册) |
| `utils/` | 工具 | JwtUtil, AIUtil (豆包), RandomUtil, CarpoolEncoder |
| `interceptor/` | 鉴权 | AdminJwtInterceptor + UserJwtInterceptor — 验证 token，设 `adminId`/`userId` 到 request attribute |
| `views/` (前端) | 页面 | 登录/注册, 首页, 拼车, 拼单, 个人中心, 我的团, AI 聊天, 管理后台 |
| `api/` (前端) | 请求 | Axios 实例 + 各模块 API 封装 |
| `router/` (前端) | 路由 | `meta: { requiresAuth, role }` 守卫 |

## Conventions

- **代码风格** — 花括号 `{` 写在行尾（类 K&R），缩进 4 空格
- **Controller** — `@RestController` + `@RequestMapping("/user"` 或 `"/admin"`)；方法返回 `ResultVo`；依赖注入用 `@Resource`
- **Service** — 接口 `I*Service` + 实现 `*ServiceImpl`，注解 `@Service`
- **DAO/XML** — MyBatis XML 在 `resources/com/intership/dao/`，启用了 `map-underscore-to-camel-case`
- **前端 API** — 统一通过 `utils/request.js` (axios 实例, baseURL=`/api`)，自动从 `sessionStorage` 携带 `token`
- **密码** — `BCryptPasswordEncoder` 加密
- **JWT** — 密钥 `RsAndGbSys_2026_KEY`，24 小时过期；管理员 token 携带 `adminId` (Long)，用户 token 携带 `userId` (String)
- **日志** — `com.intership.dao` 级别 `debug`，其余 `info`
- **数据库** — MySQL `rsandgbsys`，Redis `0` 号库
- **前端路由守卫** — 所有需鉴权的路由必须声明 `meta: { requiresAuth: true, role: 'user'|'admin' }`

## Notes

（留空供后续添加）
