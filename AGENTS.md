# Cataclysm-Nouveau 工作约定

先读本仓库 `README.md`、`VERSION` 和构建配置，再读相邻 Core 的 [共享流程](../Ars-Conflux/docs/development-workflow.md)。非相邻检出目录按 `confluxCheckout`/`workspace.json` 定位；固定 Core 太旧没有该文档时，读取 `workflow_file` 或由协调者提供，不升级 Core。

- 本附属开发仅修改本任务指定的工作树。Conflux 源码、资源、版本及构建配置不在范围内，API 扩展需求交给独立 Core 任务。
- 并行任务使用独立附属和固定 Core worktree，避免共用构建/测试输出。不写共享人工测试实例，由协调者串行部署。
- 共享代码放 `common/`，平台差异留在各平台入口/适配。已有 Forge 的项目共享根目录 `VERSION`；不宣称没实现的平台也已支持。
- 灾变本体是硬依赖。平台为 NeoForge 1.21.1 与 Forge 1.20.1，资源只做运行时路径引用，不复制灾变素材或源码实现。交付前 `verifyDistributions` 必须同时核对发行包和源码包。
- 使用原模组实际发布 JAR 核对行为，完整考虑服务端、客户端、伤害来源、费用、重复触发和清理。能力类别及排序复用 Core，不给其他附属逐对加兼容。
- 开始新 Boss 系列前读取 [系列完成边界与审计经验](docs/series-development-notes.md)，了解用户已确认的取舍和历史漏项；候选记录不构成自动制作授权。
- 后续灾变 Boss 的整套魔符获取以单名玩家通常击杀 1–3 次学齐为目标；按整套配方的累计消耗和实际掉落量检查，不随能力数量机械增加击杀要求。
- 魔符在 Ars 原有类别内按 Boss／来源系列相邻排列，弹射物替换增强仍在其他增强之后；系列归属统一放在 Ability，展示排序复用 GlyphCatalog 与 Core API。
- 原生海浪使用 living-entity yaw（atan2(-x,z)），与通用 Ars 弹体 yaw 不同；ArsTrajectory 每次推进后在海浪适配器内校正，不改 Core 或其他弹体。模型与原生喷雾共用该角度，纯竖直运动保留上一水平角，原生线性插值需处理 ±180°。
- 按变化选最小必要验证，收拢后测试；不要频繁重复全矩阵。未做客户端人工验证就明确标注。
- 只提交自己的文件。交接固定 Core SHA、提交、JAR 哈希、验证证据和未验证项，参考 [交接模板](../Ars-Conflux/docs/agent-handoff-template.md)。此文件不自动授权推送或发布。
