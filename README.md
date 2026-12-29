# 在线药店药品管理系统

[99源码网 · 项目介绍与原系统资料](https://ym.maptoface.com/archives/58678)

前台提供药品目录、收藏和购物车，管理端维护商品、分类及订单。运行图保留原项目水印，仅用于展示历史界面。

## 原系统运行截图

图片来自原项目的运行记录。公开仓库只提供空表结构，初始化后不会自动出现图中的业务数据。

**图 1　商城首页与商品分类**

![商城首页与商品分类](docs/1.png)

**图 2　商品详情与购买入口**

![商品详情与购买入口](docs/2.png)

**图 3　购物车明细**

![购物车明细](docs/3.png)

**图 4　后台统计图表**

![后台统计图表](docs/4.png)

## 架构与源码导航

| 文件 | 作用 |
| --- | --- |
| [ProductController.java](src/com/ischoolbar/programmer/controller/admin/ProductController.java) | 业务请求入口与参数处理 |
| [Web 应用描述](WebContent/WEB-INF/web.xml) | 过滤器、请求映射与欢迎页 |
| [数据源](src/config/db.properties) | JDBC 连接地址与本地配置 |
| [Maven 工程](pom.xml) | 依赖与打包方式 |

### 关键数据关系

分类与商品分别使用 `product_category` 和 `product`。购物车见 `cart`，订单及订单明细见 `orders` 和 `order_item`。

## 在本地运行

建议在隔离的 JDK 8、Maven 3、Tomcat 9 和 MySQL 5.7 环境中复现。原项目采用 src 与 WebContent 布局。仓库根据原依赖目录补充了 Maven 构建文件，未附带二进制 JAR，版本兼容性仍需在本地验证。

### 1. 准备数据库

在 MySQL 客户端中使用独立的测试库，先将 SOURCE 后的路径替换为 [schema.sql](schema.sql) 的绝对路径。脚本共定义 17 张表。

~~~sql
CREATE DATABASE db_medicine CHARACTER SET utf8mb4;
USE db_medicine;
SOURCE D:/demo/medicine-shop-ssm/schema.sql;
SHOW TABLES;
~~~

### 2. 配置与启动

在 db.properties 配置 datasource.connection.username 与 datasource.connection.password。原工程含第三方 spring-ylrc-1.1.0.jar，仓库不附该二进制文件。如需相关功能，请从原作者获取合法依赖并遵循授权要求。

1. 将工程作为 Maven 项目导入，确认数据库名为 `db_medicine`。不要将填写凭据后的配置提交到版本库。
2. 执行 `mvn clean package -DskipTests`。将 target 下生成的 WAR 复制到 Tomcat 的 webapps 目录并命名为 `db_medicine.war`。
3. 启动 Tomcat，确认控制台没有数据源或 Spring 容器初始化异常。

### 3. 验证入口与排错

打开 `http://localhost:8080/db_medicine/index.jsp`。如返回 404，先核对 WAR 文件名及上下文，再检查 web.xml 的映射。数据库脚本不含默认账号、业务记录和上传素材，请按工程登录逻辑初始化本地测试账号。

### 4. 业务验证建议

仅使用虚构条目演示分类筛选、加入购物车与数量核对，不接入真实交易。

## 适用范围

已核对源码入口、数据库表名和配图路径。以上为本地复现步骤，未完成整套系统的编译、数据库导入与联机测试。旧依赖及原有权限逻辑需要进一步审查，仅建议在隔离环境学习。请使用虚构数据，不要开放公网访问。

## 许可

自有代码使用 [MIT](LICENSE)。保留原作者注释，第三方库、界面组件与素材按各自许可使用。
