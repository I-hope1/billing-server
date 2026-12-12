# lib/reminder-timer.jar — 外部依赖（只读）

`ReminderTimer` / `ReminderTask` 属于外部依赖，与业务代码分属不同模块：

- **`lib/reminder-timer.jar`**：实际被编译/运行使用的产物（Java 17 字节码）。
- **`lib/src/`**：仅供阅读的源码，用来了解它的 API 与锁域；**不要修改**。
  - `./run.sh` 只编译 `src/main/java/`，`lib/src/` 不参与构建；
  - 改这里的源码不会生效——要让改动生效必须重新打包 jar，而真实项目里你拿不到这个权限。
- 重新打包（维护者用）：`javac --release 17 -d /tmp/cls $(find lib/src -name '*.java') && jar cf lib/reminder-timer.jar -C /tmp/cls .`

