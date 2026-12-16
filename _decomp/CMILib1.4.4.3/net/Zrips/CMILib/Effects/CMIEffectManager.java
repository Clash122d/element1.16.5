// 
// Decompiled by Procyon v0.6.0
// 

package net.Zrips.CMILib.Effects;

import org.bukkit.Particle;
import java.util.ArrayList;
import java.util.List;
import net.Zrips.CMILib.Items.CMIMaterial;
import net.Zrips.CMILib.Colors.CMIChatColor;
import org.bukkit.Color;
import net.Zrips.CMILib.Version.Version;
import org.bukkit.Effect;
import org.bukkit.Material;

public class CMIEffectManager
{
    public enum CMIParticleType
    {
        SOUND, 
        VISUAL, 
        PARTICLE, 
        NONE;
    }
    
    public enum CMIParticleDataType
    {
        Void, 
        DustOptions, 
        ItemStack, 
        BlockData, 
        MaterialData;
    }
    
    public enum CMIParticle
    {
        CLICK2("null", 0, CMIParticleType.SOUND, (Material)null), 
        CLICK1("null", 1, CMIParticleType.SOUND, (Material)null), 
        BOW_FIRE("null", 2, CMIParticleType.SOUND, (Material)null), 
        DOOR_TOGGLE("null", 3, CMIParticleType.SOUND, (Material)null), 
        IRON_DOOR_TOGGLE("null", 4, CMIParticleType.SOUND, (Material)null), 
        TRAPDOOR_TOGGLE("null", 5, CMIParticleType.SOUND, (Material)null), 
        IRON_TRAPDOOR_TOGGLE("null", 6, CMIParticleType.SOUND, (Material)null), 
        FENCE_GATE_TOGGLE("null", 7, CMIParticleType.SOUND, (Material)null), 
        DOOR_CLOSE("null", 8, CMIParticleType.SOUND, (Material)null), 
        IRON_DOOR_CLOSE("null", 9, CMIParticleType.SOUND, (Material)null), 
        TRAPDOOR_CLOSE("null", 10, CMIParticleType.SOUND, (Material)null), 
        IRON_TRAPDOOR_CLOSE("null", 11, CMIParticleType.SOUND, (Material)null), 
        FENCE_GATE_CLOSE("null", 12, CMIParticleType.SOUND, (Material)null), 
        EXTINGUISH("null", 13, CMIParticleType.SOUND, (Material)null), 
        RECORD_PLAY("null", 14, CMIParticleType.SOUND, (Material)null), 
        GHAST_SHRIEK("null", 15, CMIParticleType.SOUND, (Material)null), 
        GHAST_SHOOT("null", 16, CMIParticleType.SOUND, (Material)null), 
        BLAZE_SHOOT("null", 17, CMIParticleType.SOUND, (Material)null), 
        ZOMBIE_CHEW_WOODEN_DOOR("null", 18, CMIParticleType.SOUND, (Material)null), 
        ZOMBIE_CHEW_IRON_DOOR("null", 19, CMIParticleType.SOUND, (Material)null), 
        ZOMBIE_DESTROY_DOOR("null", 20, CMIParticleType.SOUND, (Material)null), 
        SMOKE("null", 21, CMIParticleType.VISUAL, (Material)null), 
        STEP_SOUND("null", 22, CMIParticleType.SOUND, (Material)null), 
        POTION_BREAK("null", 23, CMIParticleType.VISUAL, (Material)null), 
        ENDER_SIGNAL("null", 24, CMIParticleType.VISUAL, (Material)null), 
        MOBSPAWNER_FLAMES("null", 25, CMIParticleType.VISUAL, (Material)null), 
        BREWING_STAND_BREW("null", 26, CMIParticleType.SOUND, (Material)null), 
        CHORUS_FLOWER_GROW("null", 27, CMIParticleType.SOUND, (Material)null), 
        CHORUS_FLOWER_DEATH("null", 28, CMIParticleType.SOUND, (Material)null), 
        PORTAL_TRAVEL("null", 29, CMIParticleType.SOUND, (Material)null), 
        ENDEREYE_LAUNCH("null", 30, CMIParticleType.SOUND, (Material)null), 
        FIREWORK_SHOOT("null", 31, CMIParticleType.SOUND, (Material)null), 
        VILLAGER_PLANT_GROW("null", 32, CMIParticleType.VISUAL, (Material)null), 
        DRAGON_BREATH("null", 33, CMIParticleType.VISUAL, (Material)null), 
        ANVIL_BREAK("null", 34, CMIParticleType.SOUND, (Material)null), 
        ANVIL_USE("null", 35, CMIParticleType.SOUND, (Material)null), 
        ANVIL_LAND("null", 36, CMIParticleType.SOUND, (Material)null), 
        ENDERDRAGON_SHOOT("null", 37, CMIParticleType.SOUND, (Material)null), 
        WITHER_BREAK_BLOCK("null", 38, CMIParticleType.SOUND, (Material)null), 
        WITHER_SHOOT("null", 39, CMIParticleType.SOUND, (Material)null), 
        ZOMBIE_INFECT("null", 40, CMIParticleType.SOUND, (Material)null), 
        ZOMBIE_CONVERTED_VILLAGER("null", 41, CMIParticleType.SOUND, (Material)null), 
        BAT_TAKEOFF("null", 42, CMIParticleType.SOUND, (Material)null), 
        END_GATEWAY_SPAWN("null", 43, CMIParticleType.VISUAL, (Material)null), 
        ENDERDRAGON_GROWL("null", 44, CMIParticleType.SOUND, (Material)null), 
        FIREWORKS_SPARK("FireworksSpark", 45, CMIParticleType.PARTICLE, CMIMaterial.FIRE_CHARGE.getMaterial()), 
        CRIT("Crit", 46, CMIParticleType.PARTICLE, Material.IRON_SWORD), 
        MAGIC_CRIT("CritMagic", 47, CMIParticleType.PARTICLE, Material.POTION), 
        POTION_SWIRL("MobSpell", "SPELL_MOB", 48, CMIParticleType.PARTICLE, Material.BLAZE_ROD), 
        POTION_SWIRL_TRANSPARENT("MobSpellAmbient", "SPELL_MOB_AMBIENT", 49, CMIParticleType.PARTICLE, Material.BLAZE_POWDER), 
        SPELL("Spell", 50, CMIParticleType.PARTICLE, Material.MILK_BUCKET), 
        INSTANT_SPELL("InstantSpell", "SPELL_INSTANT", 51, CMIParticleType.PARTICLE, Material.GLASS_BOTTLE), 
        WITCH_MAGIC("WitchMagic", "SPELL_WITCH", 52, CMIParticleType.PARTICLE, Material.SPIDER_EYE), 
        NOTE("Note", 53, CMIParticleType.PARTICLE, Material.NOTE_BLOCK), 
        PORTAL("Portal", 54, CMIParticleType.PARTICLE, Material.OBSIDIAN), 
        FLYING_GLYPH("EnchantmentTable", 55, CMIParticleType.PARTICLE, CMIMaterial.ENCHANTING_TABLE.getMaterial()), 
        FLAME("Flame", 56, CMIParticleType.PARTICLE, CMIMaterial.FIRE_CHARGE.getMaterial()), 
        LAVA_POP("Lava", 57, CMIParticleType.PARTICLE, Material.FLINT_AND_STEEL), 
        FOOTSTEP("FootStep", 58, CMIParticleType.PARTICLE, Material.IRON_BOOTS), 
        SPLASH("Splash", "water splash", 59, CMIParticleType.PARTICLE, Material.STICK), 
        PARTICLE_SMOKE("Smoke", "SMOKE_NORMAL", 60, CMIParticleType.PARTICLE, Material.ANVIL), 
        EXPLOSION_HUGE("HugeExplosion", 61, CMIParticleType.PARTICLE, Material.FURNACE), 
        EXPLOSION_LARGE("LargeExplode", 62, CMIParticleType.PARTICLE, Material.FURNACE), 
        EXPLOSION("Explode", "EXPLOSION_NORMAL", 63, CMIParticleType.PARTICLE, Material.TNT), 
        VOID_FOG("DepthSuspend", "SUSPENDED_DEPTH", 64, CMIParticleType.PARTICLE, CMIMaterial.SALMON.getMaterial()), 
        SMALL_SMOKE("TownAura", 65, CMIParticleType.PARTICLE, CMIMaterial.MYCELIUM.getMaterial()), 
        CLOUD("Cloud", 66, CMIParticleType.PARTICLE, CMIMaterial.COBWEB.getMaterial()), 
        COLOURED_DUST("Reddust", "redstone", 67, CMIParticleType.PARTICLE, Material.REDSTONE, CMIParticleDataType.DustOptions), 
        SNOWBALL_BREAK("SnowBallPoof", "SNOWBALL", 68, CMIParticleType.PARTICLE, CMIMaterial.SNOWBALL.getMaterial()), 
        WATERDRIP("DripWater", "WATER_DROP", 69, CMIParticleType.PARTICLE, Material.WATER_BUCKET), 
        LAVADRIP("DripLava", 70, CMIParticleType.PARTICLE, Material.LAVA_BUCKET), 
        SNOW_SHOVEL("SnowShovel", 71, CMIParticleType.PARTICLE, CMIMaterial.DIAMOND_SHOVEL.getMaterial()), 
        SLIME("Slime", 72, CMIParticleType.PARTICLE, Material.SLIME_BALL), 
        HEART("Heart", 73, CMIParticleType.PARTICLE, CMIMaterial.ROSE_RED.getMaterial()), 
        VILLAGER_THUNDERCLOUD("AngryVillager", "VILLAGER_ANGRY", 74, CMIParticleType.PARTICLE, Material.EMERALD), 
        HAPPY_VILLAGER("VillagerHappy", 75, CMIParticleType.PARTICLE, Material.BOOK), 
        LARGE_SMOKE("LargeSmoke", "SMOKE_LARGE", 76, CMIParticleType.PARTICLE, Material.FURNACE), 
        ITEM_BREAK("Iconcrack", 77, CMIParticleType.NONE, Material.DIAMOND_BOOTS), 
        WATER_BUBBLE("WaterBubble", -1, CMIParticleType.PARTICLE, Material.STONE, CMIParticleDataType.Void), 
        WATER_WAKE("WaterWake", -1, CMIParticleType.PARTICLE, Material.STONE, CMIParticleDataType.Void), 
        SUSPENDED("Suspended", -1, CMIParticleType.PARTICLE, Material.STONE, CMIParticleDataType.Void), 
        BARRIER("Barrier", -1, CMIParticleType.PARTICLE, Material.STONE, CMIParticleDataType.Void), 
        MOB_APPEARANCE("MobAppearance", -1, CMIParticleType.PARTICLE, Material.STONE, CMIParticleDataType.Void), 
        END_ROD("EndRod", -1, CMIParticleType.PARTICLE, Material.STONE, CMIParticleDataType.Void), 
        DAMAGE_INDICATOR("DamageIndicator", -1, CMIParticleType.PARTICLE, Material.STONE, CMIParticleDataType.Void), 
        SWEEP_ATTACK("SweepAttack", -1, CMIParticleType.PARTICLE, Material.STONE, CMIParticleDataType.Void), 
        TOTEM("Totem", -1, CMIParticleType.PARTICLE, Material.STONE, CMIParticleDataType.Void), 
        SPIT("Spit", -1, CMIParticleType.PARTICLE, Material.STONE, CMIParticleDataType.Void), 
        SQUID_INK("SquidInk", -1, CMIParticleType.PARTICLE, Material.STONE, CMIParticleDataType.Void), 
        BUBBLE_POP("BubblePop", -1, CMIParticleType.PARTICLE, Material.STONE, CMIParticleDataType.Void), 
        CURRENT_DOWN("CurrentDown", -1, CMIParticleType.PARTICLE, Material.STONE, CMIParticleDataType.Void), 
        BUBBLE_COLUMN_UP("BubbleColumnUp", -1, CMIParticleType.PARTICLE, Material.STONE, CMIParticleDataType.Void), 
        NAUTILUS("Nautilus", -1, CMIParticleType.PARTICLE, Material.STONE, CMIParticleDataType.Void), 
        DOLPHIN("Dolphin", -1, CMIParticleType.PARTICLE, Material.STONE, CMIParticleDataType.Void), 
        WATER_SPLASH("WaterSplash", -1, CMIParticleType.PARTICLE, Material.STONE, CMIParticleDataType.Void), 
        CAMPFIRE_SIGNAL_SMOKE("CampfireSignalSmoke", -1, CMIParticleType.PARTICLE, Material.STONE, CMIParticleDataType.Void), 
        CAMPFIRE_COSY_SMOKE("CampfireCosySmoke", -1, CMIParticleType.PARTICLE, Material.STONE, CMIParticleDataType.Void), 
        SNEEZE("sneeze", -1, CMIParticleType.PARTICLE, Material.STONE, CMIParticleDataType.Void), 
        COMPOSTER("composter", -1, CMIParticleType.PARTICLE, Material.STONE, CMIParticleDataType.Void), 
        FLASH("flash", -1, CMIParticleType.PARTICLE, Material.STONE, CMIParticleDataType.Void), 
        FALLING_LAVA("falling_lava", -1, CMIParticleType.PARTICLE, Material.STONE, CMIParticleDataType.Void), 
        LANDING_LAVA("landing_lava", -1, CMIParticleType.PARTICLE, Material.STONE, CMIParticleDataType.Void), 
        FALLING_WATER("falling_water", -1, CMIParticleType.PARTICLE, Material.STONE, CMIParticleDataType.Void), 
        DRIPPING_HONEY("dripping_honey", -1, CMIParticleType.PARTICLE, Material.STONE, CMIParticleDataType.Void), 
        FALLING_HONEY("falling_honey", -1, CMIParticleType.PARTICLE, Material.STONE, CMIParticleDataType.Void), 
        LANDING_HONEY("landing_honey", -1, CMIParticleType.PARTICLE, Material.STONE, CMIParticleDataType.Void), 
        FALLING_NECTAR("falling_nectar", -1, CMIParticleType.PARTICLE, Material.STONE, CMIParticleDataType.Void), 
        SOUL_FIRE_FLAME("soul_fire_flame", -1, CMIParticleType.PARTICLE, Material.STONE, CMIParticleDataType.Void), 
        ASH("ash", -1, CMIParticleType.PARTICLE, Material.STONE, CMIParticleDataType.Void), 
        CRIMSON_SPORE("crimson_spore", -1, CMIParticleType.PARTICLE, Material.STONE, CMIParticleDataType.Void), 
        WARPED_SPORE("warped_spore", -1, CMIParticleType.PARTICLE, Material.STONE, CMIParticleDataType.Void), 
        SOUL("soul", -1, CMIParticleType.PARTICLE, Material.STONE, CMIParticleDataType.Void), 
        DRIPPING_OBSIDIAN_TEAR("dripping_obsidian_tear", -1, CMIParticleType.PARTICLE, Material.STONE, CMIParticleDataType.Void), 
        FALLING_OBSIDIAN_TEAR("falling_obsidian_tear", -1, CMIParticleType.PARTICLE, Material.STONE, CMIParticleDataType.Void), 
        LANDING_OBSIDIAN_TEAR("landing_obsidian_tear", -1, CMIParticleType.PARTICLE, Material.STONE, CMIParticleDataType.Void), 
        REVERSE_PORTAL("reverse_portal", -1, CMIParticleType.PARTICLE, Material.STONE, CMIParticleDataType.Void), 
        WHITE_ASH("white_ash", -1, CMIParticleType.PARTICLE, Material.STONE, CMIParticleDataType.Void), 
        LIGHT("light", -1, CMIParticleType.PARTICLE, Material.STONE, CMIParticleDataType.Void), 
        FALLING_SPORE_BLOSSOM("falling_spore_blossom", -1, CMIParticleType.PARTICLE, Material.STONE, CMIParticleDataType.Void), 
        SPORE_BLOSSOM_AIR("spore_blossom_air", -1, CMIParticleType.PARTICLE, Material.STONE, CMIParticleDataType.Void), 
        SMALL_FLAME("small_flame", -1, CMIParticleType.PARTICLE, Material.STONE, CMIParticleDataType.Void), 
        SNOWFLAKE("snowflake", -1, CMIParticleType.PARTICLE, Material.STONE, CMIParticleDataType.Void), 
        DRIPPING_DRIPSTONE_LAVA("dripping_dripstone_lava", -1, CMIParticleType.PARTICLE, Material.STONE, CMIParticleDataType.Void), 
        FALLING_DRIPSTONE_LAVA("falling_dripstone_lava", -1, CMIParticleType.PARTICLE, Material.STONE, CMIParticleDataType.Void), 
        DRIPPING_DRIPSTONE_WATER("dripping_dripstone_water", -1, CMIParticleType.PARTICLE, Material.STONE, CMIParticleDataType.Void), 
        FALLING_DRIPSTONE_WATER("falling_dripstone_water", -1, CMIParticleType.PARTICLE, Material.STONE, CMIParticleDataType.Void), 
        GLOW_SQUID_INK("glow_squid_ink", -1, CMIParticleType.PARTICLE, Material.STONE, CMIParticleDataType.Void), 
        GLOW("glow", -1, CMIParticleType.PARTICLE, Material.STONE, CMIParticleDataType.Void), 
        WAX_ON("wax_on", -1, CMIParticleType.PARTICLE, Material.STONE, CMIParticleDataType.Void), 
        WAX_OFF("wax_off", -1, CMIParticleType.PARTICLE, Material.STONE, CMIParticleDataType.Void), 
        ELECTRIC_SPARK("electric_spark", -1, CMIParticleType.PARTICLE, Material.STONE, CMIParticleDataType.Void), 
        SCRAPE("scrape", -1, CMIParticleType.PARTICLE, Material.STONE, CMIParticleDataType.Void), 
        BLOCK_MARKER("Block Marker", -1, CMIParticleType.PARTICLE, CMIMaterial.BARRIER.getMaterial(), CMIParticleDataType.BlockData), 
        SONIC_BOOM("sonic_boom", -1, CMIParticleType.PARTICLE, Material.STONE, CMIParticleDataType.Void), 
        SCULK_SOUL("sculk_soul", -1, CMIParticleType.PARTICLE, Material.STONE, CMIParticleDataType.Void), 
        SCULK_CHARGE_POP("sculk_charge_pop", -1, CMIParticleType.PARTICLE, Material.STONE, CMIParticleDataType.Void), 
        CHERRY_LEAVES("cherry_leaves", -1, CMIParticleType.PARTICLE, Material.STONE, CMIParticleDataType.Void);
        
        private String name;
        private String secondaryName;
        private int id;
        private CMIParticleType type;
        private Material icon;
        private Object particle;
        private Effect effect;
        private Object EnumParticle;
        private int[] extra;
        private CMIParticleDataType dataType;
        
        private CMIParticle(final String name, final int id, final CMIParticleType type) {
            this(name, null, id, type, null);
        }
        
        private CMIParticle(final String name, final int id, final CMIParticleType type, final Material icon) {
            this(name, null, id, type, icon);
        }
        
        private CMIParticle(final String name, final String secondaryName, final int id, final CMIParticleType type, final Material icon) {
            this(name, secondaryName, id, type, icon, CMIParticleDataType.Void);
        }
        
        private CMIParticle(final String name, final int id, final CMIParticleType type, final Material icon, final CMIParticleDataType dataType) {
            this(name, null, id, type, icon, dataType);
        }
        
        private CMIParticle(final String name, final String secondaryName, final int id, final CMIParticleType type, final Material icon, final CMIParticleDataType dataType) {
            this.secondaryName = "";
            this.dataType = CMIParticleDataType.Void;
            this.name = name;
            this.secondaryName = secondaryName;
            this.id = id;
            this.type = type;
            this.icon = icon;
            this.dataType = dataType;
        }
        
        public String getName() {
            return this.name;
        }
        
        public int getId() {
            return this.id;
        }
        
        public CMIParticleType getType() {
            return this.type;
        }
        
        public boolean isParticle() {
            return this.type == CMIParticleType.PARTICLE;
        }
        
        public boolean isColored() {
            return this.equals(CMIParticle.COLOURED_DUST);
        }
        
        public static boolean isParticle(final Effect effect) {
            if (effect == null) {
                return false;
            }
            final CMIParticle cmiEffect = getCMIParticle(effect.toString());
            return cmiEffect != null && cmiEffect.isParticle();
        }
        
        public static Material getSafeIcon(final Effect effect) {
            final CMIParticle cmiEffect = getCMIParticle(effect.toString());
            if (cmiEffect == null) {
                return Material.STONE;
            }
            return (cmiEffect.getIcon() == null) ? Material.STONE : cmiEffect.getIcon();
        }
        
        public Material getSafeIcon() {
            return (this.getIcon() == null) ? Material.STONE : this.getIcon();
        }
        
        public static CMIParticle getCMIParticle(String name) {
            CMIParticle cmiEffect = null;
            if (name == null) {
                return null;
            }
            name = name.replace("_", "").toLowerCase();
            for (final CMIParticle one : values()) {
                if (one.getName() != null && one.getName().replace("_", "").equalsIgnoreCase(name)) {
                    cmiEffect = one;
                    break;
                }
                if (!one.getSecondaryName().isEmpty() && one.getSecondaryName().replace("_", "").equalsIgnoreCase(name)) {
                    cmiEffect = one;
                    break;
                }
                if (one.name().replace("_", "").equalsIgnoreCase(name)) {
                    cmiEffect = one;
                    break;
                }
            }
            if (cmiEffect != null && Version.isCurrentEqualOrHigher(Version.v1_9_R1) && cmiEffect.getParticle() == null) {
                return null;
            }
            if (Version.isCurrentLower(Version.v1_13_R1) && cmiEffect != null && cmiEffect.getEffect() == null) {
                return null;
            }
            return cmiEffect;
        }
        
        public static CMIEffect getCMIEffect(String name) {
            CMIEffect cmiEffect = null;
            if (name == null) {
                return null;
            }
            name = name.replace("_", "").toLowerCase();
            CMIMaterial mat = null;
            Color color = null;
            if (name.contains(":")) {
                final String sub = name.split(":", 2)[1];
                for (final String one : sub.split(":")) {
                    Label_0205: {
                        if (color == null) {
                            if (one.contains(",")) {
                                final String[] split = one.split(",");
                                try {
                                    color = Color.fromRGB(Integer.parseInt(split[0]), Integer.parseInt(split[1]), Integer.parseInt(split[2]));
                                }
                                catch (final Throwable t) {}
                            }
                            if (color == null) {
                                final CMIChatColor c = CMIChatColor.getColor(one);
                                if (c != null) {
                                    color = c.getRGBColor();
                                }
                            }
                            if (color == null) {
                                final CMIChatColor cmicolor = CMIChatColor.getColor(one);
                                if (cmicolor != null) {
                                    color = Color.fromRGB(cmicolor.getRed(), cmicolor.getGreen(), cmicolor.getBlue());
                                }
                            }
                            if (color != null) {
                                break Label_0205;
                            }
                        }
                        mat = CMIMaterial.get(one);
                    }
                }
                name = name.split(":", 2)[0];
            }
            for (final CMIParticle one2 : values()) {
                if (one2.getName() != null && one2.getName().replace("_", "").equalsIgnoreCase(name)) {
                    cmiEffect = new CMIEffect(one2);
                    break;
                }
                if (!one2.getSecondaryName().isEmpty() && one2.getSecondaryName().replace("_", "").equalsIgnoreCase(name)) {
                    cmiEffect = new CMIEffect(one2);
                    break;
                }
                if (one2.name().replace("_", "").equalsIgnoreCase(name)) {
                    cmiEffect = new CMIEffect(one2);
                    break;
                }
            }
            if (cmiEffect != null && Version.isCurrentEqualOrHigher(Version.v1_9_R1) && cmiEffect.getParticle() == null) {
                return null;
            }
            if (Version.isCurrentLower(Version.v1_13_R1) && cmiEffect != null && cmiEffect.getParticle().getEffect() == null) {
                return null;
            }
            if (cmiEffect != null) {
                if (color != null) {
                    cmiEffect.setColor(color);
                }
                if (mat != null && mat.isBlock()) {
                    cmiEffect.setMaterial(mat);
                }
            }
            return cmiEffect;
        }
        
        public Effect getEffect() {
            if (this.effect != null) {
                return this.effect;
            }
            if (!this.isParticle()) {
                return null;
            }
            for (final Effect one : Effect.values()) {
                if (one.toString().replace("_", "").equalsIgnoreCase(this.name().replace("_", ""))) {
                    return this.effect = one;
                }
                if (one.toString().replace("_", "").equalsIgnoreCase(this.getName())) {
                    return this.effect = one;
                }
            }
            for (final Effect one : Effect.values()) {
                if (one.toString().replace("_", "").equalsIgnoreCase(this.name.replace("_", ""))) {
                    try {
                        if (one.getType() != Effect.Type.VISUAL) {
                            return null;
                        }
                    }
                    catch (final Exception | NoSuchMethodError e) {
                        return null;
                    }
                    return this.effect = one;
                }
            }
            return null;
        }
        
        public Material getIcon() {
            return (this.icon == null) ? Material.STONE : this.icon;
        }
        
        public static List<CMIParticle> getParticleList() {
            final List<CMIParticle> ls = new ArrayList<CMIParticle>();
            for (final CMIParticle one : values()) {
                if (one.isParticle()) {
                    if (!Version.isCurrentEqualOrHigher(Version.v1_9_R1) || one.getParticle() != null) {
                        if (!Version.isCurrentLower(Version.v1_13_R1) || one.getEffect() != null) {
                            ls.add(one);
                        }
                    }
                }
            }
            return ls;
        }
        
        public CMIParticle getNextPartcileEffect() {
            final List<CMIParticle> ls = getParticleList();
            for (int i = 0; i < ls.size(); ++i) {
                final CMIParticle next = ls.get(i);
                if (next != null) {
                    if (next.isParticle()) {
                        if (!Version.isCurrentEqualOrHigher(Version.v1_9_R1) || next.getParticle() != null) {
                            if (next.equals(this)) {
                                if (i == ls.size() - 1) {
                                    return ls.get(0);
                                }
                                return ls.get(i + 1);
                            }
                        }
                    }
                }
            }
            return this;
        }
        
        public CMIParticle getPrevParticleEffect() {
            final List<CMIParticle> ls = getParticleList();
            for (int i = 0; i < ls.size(); ++i) {
                final CMIParticle next = ls.get(i);
                if (next != null) {
                    if (!Version.isCurrentEqualOrHigher(Version.v1_9_R1) || next.getParticle() != null) {
                        if (next.isParticle()) {
                            if (next.equals(this)) {
                                if (i == 0) {
                                    return ls.get(ls.size() - 1);
                                }
                                return ls.get(i - 1);
                            }
                        }
                    }
                }
            }
            return this;
        }
        
        public String getSecondaryName() {
            return (this.secondaryName == null) ? "" : this.secondaryName;
        }
        
        public void setSecondaryName(final String secondaryName) {
            this.secondaryName = secondaryName;
        }
        
        public Particle getParticle() {
            if (Version.isCurrentEqualOrLower(Version.v1_8_R3)) {
                return null;
            }
            if (this.particle == null) {
                final String n = this.toString().replace("_", "").toLowerCase();
                for (final Particle one : Particle.values()) {
                    final String name = one.toString().toLowerCase().replace("_", "");
                    if (name.equalsIgnoreCase(n)) {
                        this.particle = one;
                        break;
                    }
                }
            }
            if (this.particle == null) {
                final String n = this.name().replace("_", "").toLowerCase();
                for (final Particle one : Particle.values()) {
                    final String name = one.toString().toLowerCase().replace("_", "");
                    if (name.equalsIgnoreCase(n)) {
                        this.particle = one;
                        break;
                    }
                }
            }
            if (this.particle == null) {
                final String n = this.getName().replace("_", "").toLowerCase();
                for (final Particle one : Particle.values()) {
                    final String name = one.toString().toLowerCase().replace("_", "");
                    if (name.equalsIgnoreCase(n)) {
                        this.particle = one;
                        break;
                    }
                }
            }
            if (this.particle == null) {
                final String n = this.getSecondaryName().replace("_", "").toLowerCase();
                if (!n.isEmpty()) {
                    for (final Particle one : Particle.values()) {
                        final String name = one.toString().toLowerCase().replace("_", "");
                        if (name.equalsIgnoreCase(n)) {
                            this.particle = one;
                            break;
                        }
                    }
                    if (this.particle == null) {
                        for (final Particle one : Particle.values()) {
                            final String name = one.toString().toLowerCase().replace("_", "");
                            if (name.contains(n)) {
                                this.particle = one;
                                break;
                            }
                        }
                    }
                }
            }
            return (this.particle == null) ? null : ((Particle)this.particle);
        }
        
        public Object getEnumParticle() {
            return this.EnumParticle;
        }
        
        public void setEnumParticle(final Object enumParticle) {
            this.EnumParticle = enumParticle;
        }
        
        public int[] getExtra() {
            return this.extra;
        }
        
        public void setExtra(final int[] extra) {
            this.extra = extra;
        }
        
        public CMIParticleDataType getDataType() {
            return this.dataType;
        }
    }
}
