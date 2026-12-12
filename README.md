# 计费结算服务（billing-server）

账单导入、合规与条款校验、对账、期间结算、优惠分摊、延迟调账与报表。

> 屎山代码，改编自真实场景；请勿用于生产。
>
> 入职三个月觉得项目挺规范，第四个月财务来问为什么少收了几十万。

## 运行

```bash
./run.sh
```

依赖：JDK 17+。

## 合并为一个 Markdown

```bash
./to-markdown.sh                    # 生成上级目录的 billing-server-all.md
./to-markdown.sh src all-in-one.md  # 指定目录与输出
```

## 依赖

- `lib/reminder-timer.jar`：提醒定时器（外部依赖，只读；`lib/src/` 提供仅用于阅读的源码）。
  `run.sh` 已把该 jar 加进编译与运行 classpath，`lib/src/` 不参与构建。
- JDK 17+，无构建系统。

## 目录

```
billing-server/
├── lib/                         # 外部依赖（reminder-timer：jar + 只读源码）
├── run.sh
└── src/main/java/com/acme/billing/
    ├── domain/                  # Invoice / InvoiceLine / SettlementPeriod
    ├── repo/                    # 账单仓库、客户、合同与索引
    ├── config/                  # 税率、分层配置、完整性校验与规则加载
    ├── rule/                    # 合规规则、注册表与校验入口
    ├── clause/                  # 条款变更影响扫描与结算协调
    ├── reconcile/               # 对账、流水匹配、覆盖证明、月度对账
    ├── settle/                  # 批量/在线/回调/快路径/两阶段结算入口
    ├── adjust/                  # 变更后的延迟调账任务
    ├── tariff/                  # 阶梯费率变更与下游级联刷新
    ├── audit/                   # 审计网关、凭证导出与归档
    ├── service/                 # 导入、结算、分摊、摘要、台账、待办
    ├── scheduler/               # 催收提醒入口
    ├── report/                  # 报表视图、矩阵与月度任务
    └── app/App.java             # 演示入口
```

## 业务流程

1. **导入**：按批次录入账单（`beginBatch(日期)` + 文本行解析）；旧版导出行 `amount` 以**元**为单位（可带两位小数），内部统一用**分**；
2. **校验**：合规规则（严重逾期）与条款变更影响在入账前检查；
3. **对账**：匹配银行流水与账单，输出覆盖证明与结论；
4. **结算**：筛选本期账单、分配预算槽位、汇总金额；批量/在线/回调/快路径/两阶段入口分别受理；
5. **分摊**：优惠金额按**件数占比**分摊到各行（`discount * line.quantity / pieces`，**不是按明细金额比例**；单行不超过行金额）；
6. **调账**：账单变更后延迟回填附属费率与返利；
7. **费率**：阶梯费率表变更后触发下游客户重算；
8. **归档**：对账凭证导出与归档；报表输出期间矩阵、明细视图与月度任务。
