package dev.cataclysmnouveau;

import com.hollingsworth.arsnouveau.api.spell.AbstractSpellPart;
import com.hollingsworth.arsnouveau.api.spell.SpellSchool;
import com.hollingsworth.arsnouveau.api.spell.SpellSchools;
import java.util.LinkedHashSet;
import java.util.List;

/** Approximate native Ars defaults, independent of Conflux's data-driven schools.
 * Applied once at registration; future integrations may replace either membership later. */
public final class ArsSchoolAssignments {
    private ArsSchoolAssignments() {}
    private static final SpellSchool ANIMA = anima();

    // Ars 4 does not expose NECROMANCY. Do not manufacture a disconnected school
    // or add an Elemental dependency; use Manipulation on that platform.
    private static SpellSchool anima() {
        try { return (SpellSchool) SpellSchools.class.getField("NECROMANCY").get(null); }
        catch (ReflectiveOperationException absentInArs4) { return SpellSchools.MANIPULATION; }
    }

    public static List<SpellSchool> schools(String key) {
        return switch (key) {
            case "glyph_amethyst_cluster", "glyph_earthquake", "glyph_fissure", "glyph_shoulder_check",
                    "glyph_bone_fracture", "glyph_ground_quake", "glyph_remnant_stomp", "glyph_remnant_triple_quake",
                    "glyph_remnant_charge", "glyph_remnant_tail_sweep", "glyph_aptrgangr_smash" -> List.of(SpellSchools.ELEMENTAL_EARTH);
            case "glyph_lionfish_spike", "glyph_wave", "glyph_water_spear" -> List.of(SpellSchools.ELEMENTAL_WATER);
            case "glyph_bolt_strike", "glyph_ceraunus", "glyph_lightning_spear", "glyph_storm_serpent",
                    "glyph_lightning_storm", "glyph_lightning_field", "glyph_storm_burst", "glyph_spark",
                    "glyph_thunder_cloud", "glyph_lightning_row", "glyph_thunder_combo" -> List.of(SpellSchools.ELEMENTAL_AIR);
            case "glyph_anchor_spin", "glyph_anchor_leap" -> List.of(SpellSchools.ELEMENTAL_WATER, SpellSchools.ELEMENTAL_AIR);
            case "glyph_water_walking" -> List.of(SpellSchools.ELEMENTAL_WATER, SpellSchools.ABJURATION);
            case "glyph_flame_jet", "glyph_flare_bomb", "glyph_flame_ring", "glyph_ignis_fireball",
                    "glyph_ignis_blade_fireballs", "glyph_ignis_air_smash", "glyph_ignis_sword_combo", "glyph_ignis_fireball_array",
                    "glyph_ignis_ultimate", "glyph_ignis_flame_strike", "glyph_berserker_cross_slash", "glyph_berserker_sword_dance",
                    "glyph_berserker_spin" -> List.of(SpellSchools.ELEMENTAL_FIRE);
            case "glyph_lava_bomb", "glyph_ignis_earth_shudders", "glyph_ignis_reinforced_smash" -> List.of(SpellSchools.ELEMENTAL_FIRE, SpellSchools.ELEMENTAL_EARTH);
            case "glyph_lava_absorption", "glyph_ashen_breath", "glyph_blazing_bone", "glyph_bone_storm" -> List.of(SpellSchools.ELEMENTAL_FIRE, ANIMA);
            case "glyph_monstrous" -> List.of(SpellSchools.ABJURATION);
            case "glyph_lava_walking" -> List.of(SpellSchools.ELEMENTAL_FIRE, SpellSchools.ABJURATION);
            case "glyph_ignis_abyss_fireball" -> List.of(SpellSchools.ELEMENTAL_FIRE, SpellSchools.MANIPULATION);
            case "glyph_void_rune", "glyph_laser_bolt", "glyph_harbinger_charge", "glyph_guardian_bullet",
                    "glyph_void_vortex", "glyph_gravity_punch", "glyph_guardian_uppercut", "glyph_guardian_blink",
                    "glyph_guardian_air_strike", "glyph_guardian_rocket_punch", "glyph_abyss_orb", "glyph_abyss_mine",
                    "glyph_abyss_blast", "glyph_abyss_bombardment", "glyph_dimensional_rift", "glyph_abyss_minefield",
                    "glyph_abyss_bombardment_array", "glyph_abyss_orb_array", "glyph_abyss_triple_blast", "glyph_void_howitzer",
                    "glyph_void_scatter_arrow" -> List.of(SpellSchools.MANIPULATION);
            case "glyph_guardian_stomp" -> List.of(SpellSchools.ELEMENTAL_EARTH, SpellSchools.MANIPULATION);
            case "glyph_wither_missile", "glyph_homing_missile", "glyph_wither_howitzer", "glyph_death_laser",
                    "glyph_howitzer_volley", "glyph_missile_salvo", "glyph_wither_smoke", "glyph_cursed_rage",
                    "glyph_soul_burst", "glyph_halberd_cleave", "glyph_maledictus_aerial_smash", "glyph_maledictus_rush",
                    "glyph_maledictus_shockwave", "glyph_maledictus_uppercut", "glyph_maledictus_melee_combo", "glyph_maledictus_spin_slashes",
                    "glyph_axe_blade" -> List.of(ANIMA);
            case "glyph_phantom_arrow", "glyph_phantom_halberd", "glyph_phantom_spiral", "glyph_phantom_rings",
                    "glyph_phantom_aerial_volley" -> List.of(SpellSchools.CONJURATION, ANIMA);
            case "glyph_tidal_tentacle" -> List.of(SpellSchools.CONJURATION, SpellSchools.ELEMENTAL_WATER);
            case "glyph_sandstorm_ring" -> List.of(SpellSchools.ELEMENTAL_EARTH, SpellSchools.ELEMENTAL_AIR);
            case "glyph_desert_stele", "glyph_desert_stele_array" -> List.of(SpellSchools.CONJURATION, SpellSchools.ELEMENTAL_EARTH);
            case "glyph_cursed_sandstorm" -> List.of(SpellSchools.ELEMENTAL_EARTH, ANIMA);
            case "glyph_abyss_mark", "glyph_priest_glare" -> List.of(SpellSchools.ELEMENTAL_WATER, SpellSchools.MANIPULATION);
            default -> List.of();
        };
    }

    public static void apply(AbstractSpellPart part, String key) {
        var schools = schools(key);
        if (schools.isEmpty()) return; // Preserve explicit defaults for unknown external abilities.
        for (var old : List.copyOf(part.spellSchools)) old.getSpellParts().remove(part);
        part.spellSchools.clear();
        for (var school : new LinkedHashSet<>(schools)) {
            part.spellSchools.add(school);
            school.addSpellPart(part);
        }
    }

    public static void apply(AbstractSpellPart part) {
        apply(part, part.getRegistryName().getPath());
    }
}
