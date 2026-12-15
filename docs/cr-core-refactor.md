# CR Core 重构

## 身份与兼容性

- Mod ID：`cr_core`。
- Java 根包：`com.p1nero.crcore`。
- 入口类：`CRCoreMod`；项目内原有 `TCR` 类名前缀统一改为 `CR`。
- 不提供旧注册 ID、旧任务存档或旧网络协议的兼容层，请使用新存档。
- 第三方模组的 `tcr_bosses`、`tcrmeshes` 等命名保持不变。

## 已移除

- 自定义任务定义、启动、完成、奖励回调、追踪、地图任务标记、界面、按键、配置和调试命令。
- 玩家任务列表、已完成任务列表、当前追踪任务及其存储与同步。
- NPC 对话树、对话处理器、对话扩展、对话 Mixin 和对话交互回调。
- 剧情开场、重开游戏、结局画面及对应网络包和字幕文本。
- FTB Quests 集成、任务书配置、任务资源，以及自定义 Bountiful 悬赏生成逻辑与配置。
- 任务前置条件对物品拾取、共鸣石使用、维度进入和战斗开始的限制。
- FTB Quests 图鉴解锁进度、百兵图与死灵法卷物品及掉落、强制显示进度的 Mixin、专用背景贴图和任务主题包启用项。
- FTB Teams 与直接声明的 FTB Library 依赖、团队事件、进度与武器解锁同步、祈福与奖励共享、地图标记广播，以及配套按键、翻译和界面资源。玩家数据及奖励仅作用于本人，登录仍同步个人数据到自己的客户端。

## 保留的独立功能

- 祭坛、祈福、Boss 掉落、战斗与技能、世界生成、维度管理、装备和物品。
- NPC 模型、动画与交易；Aine 的各系交易合并到直接右键打开的交易界面。
- 神之眼拾取标记与特效不再依赖任务，供祭坛等独立功能使用。
- 原先由对话开启的 Boss 不再等待对话；生成时启用战斗，解除相关无敌和 AI 锁定。
- 网络基础接口由本项目维护，不再从对话库导入；对话库仅作为土地公模组必需的运行时依赖保留。
- 内置世界和结构中的本模组资源 ID 同步迁移到新命名空间。

## 包结构

| 包 | 职责 |
| --- | --- |
| `block`、`entity`、`item`、`effect`、`sound` | 游戏内容及其注册 |
| `capability.player`、`capability.entity` | 玩家与实体的独立数据 |
| `combat`、`combat.skill` | 战斗资源、技能和武器预设 |
| `client` | 客户端界面、摄像机、渲染、声音播放和网络处理 |
| `event.client`、`event.server`、`event.gameplay` | 客户端、服务端与通用玩法事件 |
| `network`、`network.packet` | 网络通道、基础接口和双向数据包 |
| `world.data`、`world.teleport`、`worldgen` | 世界数据、传送器与世界生成 |
| `compat` | JourneyMap、Xaero 等第三方集成 |
| `datagen` | 数据与语言资源生成 |
| `mixin` | 按目标模组组织的 Mixin |
| `util` | 跨功能共享工具 |

## 验证

编译与打包：`./gradlew clean build`。

数据生成：`./gradlew runData`，需要完整且相互兼容的开发运行时模组环境。

此前重构验证结果：

- `./gradlew build` 成功，生成 `build/libs/cr_core-2.8.8.jar`。
- Java 语法、包路径、打包后的 Mixin 类引用及 `git diff --check` 检查通过。
- 项目没有测试源码，Gradle 测试任务显示 `NO-SOURCE`。
- `runData` 未完成：第三方 `combat_evolution` 的 `CEKeyMappings` 静态初始化触发 `KeyMappingLookup.put` 的 `ConcurrentModificationException`；未修改该第三方模组。
- 尚未进行游戏内交互验证。

### FTB Teams 清理验证（2026-10-29）

- 源码、构建声明与发布资源未发现 FTB Teams、Library 集成及团队同步引用；283 个内置 NBT/区域资源也未发现相关引用。
- 修改的语言 JSON、Mixin 配置和本次改动范围内的空白检查通过。
- 本次构建未完成：在线构建等待远程依赖时中止；离线重试报告大量第三方依赖缓存缺失及 Gradle daemon 通信失败，未完成编译验证。
- 尚未进行游戏内多人验证。
