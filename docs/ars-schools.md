# Ars 原生学派整理

这是一轮宽松的默认归类，不定义 Conflux 自有流派，也不改变 Iron/Goety 原生学派、伤害类型、费用、冷却、AI 或显示顺序。未来 Ars Unity 可以覆盖这些默认值。

按能力而非 Boss 整组划分；明显兼具两种性质时使用两个学派。不因 Goety 消耗灵魂就把所有法术归入 Anima。多学派的装备收益遵循消费方原有规则，本附属不追加倍率。

注册时同时更新 `part.spellSchools` 和 `school.getSpellParts()`，替换旧归类时移除旧反向成员，避免旧的“召唤”仍参与装备判断。无每 tick 扫描、无客户端专属引用。

Neo/Ars 5 使用本体 `NECROMANCY`（Anima）。Forge/Ars 4 没有此字段，生命／灵魂类回退到操纵；召唤能力仍保留召唤。不会创建与 Elemental 脱节的同名学派或引入硬依赖。原生元素总类通过四个子学派自然覆盖，不重复添加父类。

Iron 表中以原生法术 ID 为键，让效果与弹射物版本保持一致；未列出的已支持法术保持既有归类。其他附属以魔符路径为键。未知第三方法术不通过名称关键词猜测。

| 标识 | Ars 学派（Neo） |
| --- | --- |
| `glyph_amethyst_cluster` | 土 |
| `glyph_earthquake` | 土 |
| `glyph_fissure` | 土 |
| `glyph_shoulder_check` | 土 |
| `glyph_bone_fracture` | 土 |
| `glyph_ground_quake` | 土 |
| `glyph_remnant_stomp` | 土 |
| `glyph_remnant_triple_quake` | 土 |
| `glyph_remnant_charge` | 土 |
| `glyph_remnant_tail_sweep` | 土 |
| `glyph_aptrgangr_smash` | 土 |
| `glyph_lionfish_spike` | 水 |
| `glyph_wave` | 水 |
| `glyph_water_spear` | 水 |
| `glyph_bolt_strike` | 气 |
| `glyph_ceraunus` | 气 |
| `glyph_lightning_spear` | 气 |
| `glyph_storm_serpent` | 气 |
| `glyph_lightning_storm` | 气 |
| `glyph_lightning_field` | 气 |
| `glyph_storm_burst` | 气 |
| `glyph_spark` | 气 |
| `glyph_thunder_cloud` | 气 |
| `glyph_lightning_row` | 气 |
| `glyph_thunder_combo` | 气 |
| `glyph_anchor_spin` | 水、气 |
| `glyph_anchor_leap` | 水、气 |
| `glyph_water_walking` | 水、防护 |
| `glyph_flame_jet` | 火 |
| `glyph_flare_bomb` | 火 |
| `glyph_flame_ring` | 火 |
| `glyph_ignis_fireball` | 火 |
| `glyph_ignis_blade_fireballs` | 火 |
| `glyph_ignis_air_smash` | 火 |
| `glyph_ignis_sword_combo` | 火 |
| `glyph_ignis_fireball_array` | 火 |
| `glyph_ignis_ultimate` | 火 |
| `glyph_ignis_flame_strike` | 火 |
| `glyph_berserker_cross_slash` | 火 |
| `glyph_berserker_sword_dance` | 火 |
| `glyph_berserker_spin` | 火 |
| `glyph_lava_bomb` | 火、土 |
| `glyph_ignis_earth_shudders` | 火、土 |
| `glyph_ignis_reinforced_smash` | 火、土 |
| `glyph_lava_absorption` | 火、生命／灵魂（Anima） |
| `glyph_ashen_breath` | 火、生命／灵魂（Anima） |
| `glyph_blazing_bone` | 火、生命／灵魂（Anima） |
| `glyph_bone_storm` | 火、生命／灵魂（Anima） |
| `glyph_monstrous` | 防护 |
| `glyph_lava_walking` | 火、防护 |
| `glyph_ignis_abyss_fireball` | 火、操纵 |
| `glyph_void_rune` | 操纵 |
| `glyph_laser_bolt` | 操纵 |
| `glyph_harbinger_charge` | 操纵 |
| `glyph_guardian_bullet` | 操纵 |
| `glyph_void_vortex` | 操纵 |
| `glyph_gravity_punch` | 操纵 |
| `glyph_guardian_uppercut` | 操纵 |
| `glyph_guardian_blink` | 操纵 |
| `glyph_guardian_air_strike` | 操纵 |
| `glyph_guardian_rocket_punch` | 操纵 |
| `glyph_abyss_orb` | 操纵 |
| `glyph_abyss_mine` | 操纵 |
| `glyph_abyss_blast` | 操纵 |
| `glyph_abyss_bombardment` | 操纵 |
| `glyph_dimensional_rift` | 操纵 |
| `glyph_abyss_minefield` | 操纵 |
| `glyph_abyss_bombardment_array` | 操纵 |
| `glyph_abyss_orb_array` | 操纵 |
| `glyph_abyss_triple_blast` | 操纵 |
| `glyph_void_howitzer` | 操纵 |
| `glyph_void_scatter_arrow` | 操纵 |
| `glyph_guardian_stomp` | 土、操纵 |
| `glyph_wither_missile` | 生命／灵魂（Anima） |
| `glyph_homing_missile` | 生命／灵魂（Anima） |
| `glyph_wither_howitzer` | 生命／灵魂（Anima） |
| `glyph_death_laser` | 生命／灵魂（Anima） |
| `glyph_howitzer_volley` | 生命／灵魂（Anima） |
| `glyph_missile_salvo` | 生命／灵魂（Anima） |
| `glyph_wither_smoke` | 生命／灵魂（Anima） |
| `glyph_cursed_rage` | 生命／灵魂（Anima） |
| `glyph_soul_burst` | 生命／灵魂（Anima） |
| `glyph_halberd_cleave` | 生命／灵魂（Anima） |
| `glyph_maledictus_aerial_smash` | 生命／灵魂（Anima） |
| `glyph_maledictus_rush` | 生命／灵魂（Anima） |
| `glyph_maledictus_shockwave` | 生命／灵魂（Anima） |
| `glyph_maledictus_uppercut` | 生命／灵魂（Anima） |
| `glyph_maledictus_melee_combo` | 生命／灵魂（Anima） |
| `glyph_maledictus_spin_slashes` | 生命／灵魂（Anima） |
| `glyph_axe_blade` | 生命／灵魂（Anima） |
| `glyph_phantom_arrow` | 召唤、生命／灵魂（Anima） |
| `glyph_phantom_halberd` | 召唤、生命／灵魂（Anima） |
| `glyph_phantom_spiral` | 召唤、生命／灵魂（Anima） |
| `glyph_phantom_rings` | 召唤、生命／灵魂（Anima） |
| `glyph_phantom_aerial_volley` | 召唤、生命／灵魂（Anima） |
| `glyph_tidal_tentacle` | 召唤、水 |
| `glyph_sandstorm_ring` | 土、气 |
| `glyph_desert_stele` | 召唤、土 |
| `glyph_desert_stele_array` | 召唤、土 |
| `glyph_cursed_sandstorm` | 土、生命／灵魂（Anima） |
| `glyph_abyss_mark` | 水、操纵 |
| `glyph_priest_glare` | 水、操纵 |
