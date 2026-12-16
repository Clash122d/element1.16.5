// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.ability;

import java.util.List;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Entity;
import com.projectkorra.rpg.event.EventManager;
import com.projectkorra.projectkorra.patch.MaterialData;
import com.projectkorra.projectkorra.configuration.ConfigManager;
import org.bukkit.block.Block;
import org.bukkit.World;
import java.util.Collection;
import java.util.HashSet;
import java.util.Arrays;
import com.projectkorra.projectkorra.GeneralMethods;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.potion.PotionEffectType;
import java.util.Set;

public abstract class ElementalAbility extends CoreAbility
{
    private static final Set<PotionEffectType> POSITIVE_EFFECTS;
    private static final Set<PotionEffectType> NEUTRAL_EFFECTS;
    private static final Set<PotionEffectType> NEGATIVE_EFFECTS;
    
    public ElementalAbility(final Player player) {
        super(player);
    }
    
    public static Material[] getTransparentMaterials() {
        return GeneralMethods.NON_OPAQUE;
    }
    
    public static Set<Material> getTransparentMaterialSet() {
        return new HashSet<Material>(Arrays.asList(getTransparentMaterials()));
    }
    
    public static boolean isDay(final World world) {
        final long time = world.getTime();
        return world.getEnvironment() == World.Environment.NETHER || world.getEnvironment() == World.Environment.THE_END || time >= 23500L || time <= 12500L;
    }
    
    public static boolean isEarth(final Block block) {
        return block != null && ConfigManager.getEarthBlocks().contains(block);
    }
    
    public static boolean isEarth(final MaterialData materialData) {
        return materialData != null && ConfigManager.getEarthBlocks().contains(materialData);
    }
    
    public static boolean isAir(final Material material) {
        return material == Material.AIR || material == Material.CAVE_AIR || material == Material.VOID_AIR;
    }
    
    public static boolean isFullMoon(final World world) {
        if (GeneralMethods.hasRPG()) {
            final String event = EventManager.marker.get(world);
            return event != null && event.equalsIgnoreCase("FullMoon");
        }
        final long days = world.getFullTime() / 24000L;
        final long phase = days % 8L;
        return phase == 0L;
    }
    
    public static boolean isIce(final Block block) {
        return block != null && ConfigManager.getIceBlocks().contains(block);
    }
    
    public static boolean isIce(final MaterialData materialData) {
        return materialData != null && ConfigManager.getIceBlocks().contains(materialData);
    }
    
    public static boolean isLava(final Block block) {
        return block != null && isLava(block.getType());
    }
    
    public static boolean isLava(final Material material) {
        return material == Material.LAVA;
    }
    
    public static boolean isSnow(final Block block) {
        return block != null && ConfigManager.getSnowBlocks().contains(block);
    }
    
    public static boolean isSnow(final MaterialData materialData) {
        return materialData != null && ConfigManager.getSnowBlocks().contains(materialData);
    }
    
    public static boolean isLunarEclipse(final World world) {
        if (world == null || !GeneralMethods.hasRPG()) {
            return false;
        }
        final String event = EventManager.marker.get(world);
        return event != null && event.equalsIgnoreCase("LunarEclipse");
    }
    
    public static boolean isSolarEclipse(final World world) {
        if (world == null || !GeneralMethods.hasRPG() || !EventManager.marker.containsKey(world)) {
            return false;
        }
        final String event = EventManager.marker.get(world);
        return event != null && event.equalsIgnoreCase("SolarEclipse");
    }
    
    public static boolean isMeltable(final Block block) {
        return block.getType() == Material.ICE || block.getType() == Material.SNOW;
    }
    
    public static boolean isMetal(final Block block) {
        return block != null && ConfigManager.getMetalBlocks().contains(block);
    }
    
    public static boolean isMetal(final MaterialData materialData) {
        return materialData != null && ConfigManager.getMetalBlocks().contains(materialData);
    }
    
    public static boolean isMetalBlock(final Block block) {
        return block.getType() == Material.GOLD_BLOCK || block.getType() == Material.IRON_BLOCK || block.getType() == Material.IRON_ORE || block.getType() == Material.GOLD_ORE || block.getType() == Material.QUARTZ_BLOCK || block.getType() == Material.NETHER_QUARTZ_ORE;
    }
    
    public static boolean isNegativeEffect(final PotionEffectType effect) {
        return ElementalAbility.NEGATIVE_EFFECTS.contains(effect);
    }
    
    public static boolean isNeutralEffect(final PotionEffectType effect) {
        return ElementalAbility.NEUTRAL_EFFECTS.contains(effect);
    }
    
    public static boolean isNight(final World world) {
        if (world.getEnvironment() == World.Environment.NETHER || world.getEnvironment() == World.Environment.THE_END) {
            return false;
        }
        final long time = world.getTime();
        return time >= 12950L && time <= 23050L;
    }
    
    public static boolean isPlant(final Block block) {
        return block != null && ConfigManager.getPlantsBlocks().contains(block);
    }
    
    public static boolean isPlant(final MaterialData materialData) {
        return materialData != null && ConfigManager.getPlantsBlocks().contains(materialData);
    }
    
    public static boolean isPositiveEffect(final PotionEffectType effect) {
        return ElementalAbility.POSITIVE_EFFECTS.contains(effect);
    }
    
    public static boolean isSand(final Block block) {
        return block != null && ConfigManager.getSandBlocks().contains(block);
    }
    
    public static boolean isSand(final MaterialData materialData) {
        return materialData != null && ConfigManager.getSandBlocks().contains(materialData);
    }
    
    public static boolean isSozinsComet(final World world) {
        if (world == null || !GeneralMethods.hasRPG()) {
            return false;
        }
        final String event = EventManager.marker.get(world);
        return event != null && event.equalsIgnoreCase("SozinsComet");
    }
    
    public static boolean isTransparent(final Player player, final Block block) {
        return isTransparent(player, null, block);
    }
    
    public static boolean isTransparent(final Player player, final String abilityName, final Block block) {
        return Arrays.asList(getTransparentMaterials()).contains(block.getType()) && !GeneralMethods.isRegionProtectedFromBuild(player, abilityName, block.getLocation());
    }
    
    public static boolean isUndead(final Entity entity) {
        return entity != null && (entity.getType() == EntityType.ZOMBIE || entity.getType() == EntityType.BLAZE || entity.getType() == EntityType.GIANT || entity.getType() == EntityType.IRON_GOLEM || entity.getType() == EntityType.MAGMA_CUBE || entity.getType() == EntityType.ZOMBIFIED_PIGLIN || entity.getType() == EntityType.SKELETON || entity.getType() == EntityType.SLIME || entity.getType() == EntityType.SNOWMAN || entity.getType() == EntityType.ZOMBIE);
    }
    
    public static boolean isWater(final Block block) {
        return block != null && isWater(block.getType());
    }
    
    public static boolean isWater(final Material material) {
        return material == Material.WATER;
    }
    
    public boolean isTransparent(final Block block) {
        return isTransparent(this.player, this.getName(), block);
    }
    
    static {
        POSITIVE_EFFECTS = new HashSet<PotionEffectType>(Arrays.asList(PotionEffectType.ABSORPTION, PotionEffectType.DAMAGE_RESISTANCE, PotionEffectType.FAST_DIGGING, PotionEffectType.FIRE_RESISTANCE, PotionEffectType.HEAL, PotionEffectType.HEALTH_BOOST, PotionEffectType.INCREASE_DAMAGE, PotionEffectType.JUMP, PotionEffectType.NIGHT_VISION, PotionEffectType.REGENERATION, PotionEffectType.SATURATION, PotionEffectType.SPEED, PotionEffectType.WATER_BREATHING));
        NEUTRAL_EFFECTS = new HashSet<PotionEffectType>(List.of(PotionEffectType.INVISIBILITY));
        NEGATIVE_EFFECTS = new HashSet<PotionEffectType>(Arrays.asList(PotionEffectType.POISON, PotionEffectType.BLINDNESS, PotionEffectType.CONFUSION, PotionEffectType.HARM, PotionEffectType.HUNGER, PotionEffectType.SLOW, PotionEffectType.SLOW_DIGGING, PotionEffectType.WEAKNESS, PotionEffectType.WITHER));
    }
}
