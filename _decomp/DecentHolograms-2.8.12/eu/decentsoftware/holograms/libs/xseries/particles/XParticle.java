// 
// Decompiled by Procyon v0.6.0
// 

package eu.decentsoftware.holograms.libs.xseries.particles;

import java.util.EnumMap;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import org.bukkit.Particle;
import org.bukkit.MinecraftExperimental;

public enum XParticle
{
    POOF(new String[0]), 
    EXPLOSION(new String[] { "EXPLOSION_NORMAL" }), 
    EXPLOSION_EMITTER(new String[] { "EXPLOSION_LARGE" }), 
    FIREWORK(new String[] { "FIREWORKS_SPARK" }), 
    BUBBLE(new String[0]), 
    SPLASH(new String[0]), 
    FISHING(new String[0]), 
    UNDERWATER(new String[0]), 
    CRIT(new String[] { "CRIT_MAGIC" }), 
    ENCHANTED_HIT(new String[0]), 
    SMOKE(new String[0]), 
    LARGE_SMOKE(new String[] { "SMOKE_LARGE" }), 
    EFFECT(new String[0]), 
    INSTANT_EFFECT(new String[0]), 
    ENTITY_EFFECT(new String[] { "SPELL_MOB_AMBIENT" }), 
    WITCH(new String[] { "SPELL_WITCH" }), 
    DRIPPING_WATER(new String[0]), 
    DRIPPING_LAVA(new String[] { "DRIP_LAVA" }), 
    ANGRY_VILLAGER(new String[] { "VILLAGER_ANGRY" }), 
    HAPPY_VILLAGER(new String[] { "VILLAGER_HAPPY" }), 
    MYCELIUM(new String[0]), 
    NOTE(new String[0]), 
    PORTAL(new String[0]), 
    ENCHANT(new String[] { "ENCHANTMENT_TABLE" }), 
    FLAME(new String[0]), 
    LAVA(new String[0]), 
    CLOUD(new String[0]), 
    DUST(new String[] { "REDSTONE" }), 
    ITEM_SNOWBALL(new String[0]), 
    ITEM_SLIME(new String[0]), 
    HEART(new String[0]), 
    ITEM(new String[0]), 
    BLOCK(new String[0]), 
    RAIN(new String[0]), 
    ELDER_GUARDIAN(new String[] { "MOB_APPEARANCE" }), 
    DRAGON_BREATH(new String[0]), 
    END_ROD(new String[0]), 
    DAMAGE_INDICATOR(new String[0]), 
    SWEEP_ATTACK(new String[0]), 
    FALLING_DUST(new String[0]), 
    TOTEM_OF_UNDYING(new String[0]), 
    SPIT(new String[0]), 
    SQUID_INK(new String[0]), 
    BUBBLE_POP(new String[0]), 
    CURRENT_DOWN(new String[0]), 
    BUBBLE_COLUMN_UP(new String[0]), 
    NAUTILUS(new String[0]), 
    DOLPHIN(new String[0]), 
    SNEEZE(new String[0]), 
    CAMPFIRE_COSY_SMOKE(new String[0]), 
    CAMPFIRE_SIGNAL_SMOKE(new String[0]), 
    COMPOSTER(new String[0]), 
    FLASH(new String[0]), 
    FALLING_LAVA(new String[0]), 
    LANDING_LAVA(new String[0]), 
    FALLING_WATER(new String[] { "WATER_DROP" }), 
    DRIPPING_HONEY(new String[0]), 
    FALLING_HONEY(new String[0]), 
    LANDING_HONEY(new String[0]), 
    FALLING_NECTAR(new String[0]), 
    SOUL_FIRE_FLAME(new String[0]), 
    ASH(new String[0]), 
    CRIMSON_SPORE(new String[0]), 
    WARPED_SPORE(new String[0]), 
    SOUL(new String[0]), 
    DRIPPING_OBSIDIAN_TEAR(new String[0]), 
    FALLING_OBSIDIAN_TEAR(new String[0]), 
    LANDING_OBSIDIAN_TEAR(new String[0]), 
    REVERSE_PORTAL(new String[0]), 
    WHITE_ASH(new String[0]), 
    DUST_COLOR_TRANSITION(new String[0]), 
    VIBRATION(new String[0]), 
    FALLING_SPORE_BLOSSOM(new String[0]), 
    SPORE_BLOSSOM_AIR(new String[0]), 
    SMALL_FLAME(new String[0]), 
    SNOWFLAKE(new String[0]), 
    DRIPPING_DRIPSTONE_LAVA(new String[0]), 
    FALLING_DRIPSTONE_LAVA(new String[0]), 
    DRIPPING_DRIPSTONE_WATER(new String[0]), 
    FALLING_DRIPSTONE_WATER(new String[0]), 
    GLOW_SQUID_INK(new String[0]), 
    GLOW(new String[0]), 
    WAX_ON(new String[0]), 
    WAX_OFF(new String[0]), 
    ELECTRIC_SPARK(new String[0]), 
    SCRAPE(new String[0]), 
    SONIC_BOOM(new String[0]), 
    SCULK_SOUL(new String[0]), 
    SCULK_CHARGE(new String[0]), 
    SCULK_CHARGE_POP(new String[0]), 
    SHRIEK(new String[0]), 
    CHERRY_LEAVES(new String[0]), 
    EGG_CRACK(new String[0]), 
    DUST_PLUME(new String[0]), 
    WHITE_SMOKE(new String[0]), 
    @MinecraftExperimental(MinecraftExperimental.Requires.UPDATE_1_21)
    GUST(new String[0]), 
    @MinecraftExperimental(MinecraftExperimental.Requires.UPDATE_1_21)
    SMALL_GUST(new String[0]), 
    @MinecraftExperimental(MinecraftExperimental.Requires.UPDATE_1_21)
    GUST_EMITTER_LARGE(new String[0]), 
    @MinecraftExperimental(MinecraftExperimental.Requires.UPDATE_1_21)
    GUST_EMITTER_SMALL(new String[0]), 
    @MinecraftExperimental(MinecraftExperimental.Requires.UPDATE_1_21)
    TRIAL_SPAWNER_DETECTION(new String[0]), 
    @MinecraftExperimental(MinecraftExperimental.Requires.UPDATE_1_21)
    TRIAL_SPAWNER_DETECTION_OMINOUS(new String[0]), 
    @MinecraftExperimental(MinecraftExperimental.Requires.UPDATE_1_21)
    VAULT_CONNECTION(new String[0]), 
    @MinecraftExperimental(MinecraftExperimental.Requires.UPDATE_1_21)
    INFESTED(new String[0]), 
    @MinecraftExperimental(MinecraftExperimental.Requires.UPDATE_1_21)
    ITEM_COBWEB(new String[0]), 
    @MinecraftExperimental(MinecraftExperimental.Requires.UPDATE_1_21)
    DUST_PILLAR(new String[0]), 
    @MinecraftExperimental(MinecraftExperimental.Requires.UPDATE_1_21)
    OMINOUS_SPAWNING(new String[0]), 
    @MinecraftExperimental(MinecraftExperimental.Requires.UPDATE_1_21)
    RAID_OMEN(new String[0]), 
    @MinecraftExperimental(MinecraftExperimental.Requires.UPDATE_1_21)
    TRIAL_OMEN(new String[0]), 
    BLOCK_MARKER(new String[0]);
    
    private final Particle particle;
    
    private XParticle(final String[] alts) {
        Particle testParticle = tryGetParticle(this.name());
        Data.NAME_MAPPING.put(this.name(), this);
        for (final String alt : alts) {
            if (testParticle != null) {
                break;
            }
            testParticle = tryGetParticle(alt);
            Data.NAME_MAPPING.put(alt, this);
        }
        this.particle = testParticle;
        if (this.particle != null) {
            Data.BUKKIT_MAPPING.put(this.particle, this);
        }
    }
    
    public Particle get() {
        return this.particle;
    }
    
    public boolean isSupported() {
        return this.particle != null;
    }
    
    private static Particle tryGetParticle(final String particle) {
        try {
            return Particle.valueOf(particle);
        }
        catch (final IllegalArgumentException ignored) {
            return null;
        }
    }
    
    public static XParticle of(final Particle particle) {
        Objects.requireNonNull(particle, "Cannot match null particle");
        final XParticle mapping = Data.BUKKIT_MAPPING.get(particle);
        if (mapping != null) {
            return mapping;
        }
        throw new UnsupportedOperationException("Unknown particle: " + particle);
    }
    
    public static XParticle of(final String particle) {
        Objects.requireNonNull(particle, "Cannot match null particle");
        return Data.NAME_MAPPING.get(particle);
    }
    
    public static final class Data
    {
        private static final Map<String, XParticle> NAME_MAPPING;
        private static final Map<Particle, XParticle> BUKKIT_MAPPING;
        
        static {
            NAME_MAPPING = new HashMap<String, XParticle>();
            BUKKIT_MAPPING = new EnumMap<Particle, XParticle>(Particle.class);
        }
    }
}
