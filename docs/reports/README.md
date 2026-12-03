# 课程实验报告（Java EE 及高级开发）

张胜雄　24110741019　24 软工 1 班

八次实验报告的 Word 定稿，以及与报告插图对应的原始截图。技术基线：Java 8 + Spring Boot 2.7.18（Servlet 4.0、javax.*）+ 外置 Tomcat 9.0.124（WAR）+ MyBatis-Plus 3.5.5 + MySQL 8，未使用 jakarta.*。

## 报告清单

| 实验 | 文件 | 主题 |
| --- | --- | --- |
| 一 | 实验1_环境与Servlet基础.docx | JDK / Maven / Tomcat 基线、HelloServlet 与 404 排查 |
| 二 | 实验2_JSP_MVC与JDBC_CRUD.docx | 图书借阅 MVC 与 JDBC CRUD |
| 三 | 实验3_会话_过滤器_JSTL与重构.docx | HttpSession、Filter 链、JSTL/EL、分层重构 |
| 四 | 实验4_AI辅助编程与正式选题.docx | AI 辅助与选题定稿（智慧仓储） |
| 五 | 实验5_业务闭环与首次外部部署.docx | 入库 / 出库 / 预警闭环、WAR 首次部署 |
| 六 | 实验6_配对编程互部署搭档项目.docx | 部署搭档项目（studentscore）与只读走查 |
| 七 | 实验7_双向部署确认与部署加固.docx | 双向确认四判据、三项加固、工件清单 |
| 八 | 实验8_GitHub最终提交与课程总结.docx | 仓库十项检查、演示脚本、课程总结 |

## 截图

`screenshots/` 下是报告里插图的原始文件：

- `8_5_demo.png` — 八步功能回归的终端一屏（列表 6 条 / 搜“耳机” 1 条 / 重复 SKU 400 / 入库 +50 / 出库 -20 / 超量出库 400 / 预警扫描 / 预警列表）
- `7_3_pair.png` — 同一 Tomcat 9 容器内两应用均 200 + 两库关键表行数
- `7_4_after.png` — 加固①回归：逻辑删除后按名称 / SKU / 条码三路搜索 total 均为 0
- `7_5_pair.png` — 加固②前后对照：超量出库由 code=200（库存 -992）变为 code=400（库存不变）

## 代码分支说明

- `main`：课程基线版本（WAR + 外置 Tomcat 9）。
- `fix/guards`：实验七的两处加固（出库可用库存校验、关键字查询显式 `and()` 包裹）与重复 SKU 返回 400 的统一异常处理，已实测通过，尚未合并到 `main`。
