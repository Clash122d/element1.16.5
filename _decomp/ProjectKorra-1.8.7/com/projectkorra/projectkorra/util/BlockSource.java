// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.util;

import org.bukkit.Location;
import org.bukkit.Material;
import com.projectkorra.projectkorra.configuration.ConfigManager;
import ru.elementcraft.commons.__libraries__.io.github.blackbaroness.fastutilextender.common.map.FastMap;
import com.projectkorra.projectkorra.ability.CoreAbility;
import org.bukkit.block.Block;
import com.projectkorra.projectkorra.ability.EarthAbility;
import com.projectkorra.projectkorra.ability.ElementalAbility;
import com.projectkorra.projectkorra.ability.WaterAbility;
import com.projectkorra.projectkorra.BendingPlayer;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.entity.Player;
import java.util.Map;

public class BlockSource
{
    private static final Map<Player, Map<BlockSourceType, Map<ClickType, BlockSourceInformation>>> PLAYER_SOURCES;
    private static final FileConfiguration CONFIG;
    private static final double MAX_RANGE;
    
    public static void update(final Player player, final ClickType clickType) {
        final BendingPlayer bPlayer = BendingPlayer.getBendingPlayer(player);
        if (bPlayer == null) {
            return;
        }
        final CoreAbility coreAbil = bPlayer.getBoundAbility();
        if (coreAbil == null) {
            return;
        }
        if (coreAbil instanceof WaterAbility) {
            final Block waterBlock = WaterAbility.getWaterSourceBlock(player, BlockSource.MAX_RANGE, true);
            if (waterBlock != null) {
                putSource(player, waterBlock, BlockSourceType.WATER, clickType);
                if (ElementalAbility.isPlant(waterBlock)) {
                    putSource(player, waterBlock, BlockSourceType.PLANT, clickType);
                }
                if (ElementalAbility.isIce(waterBlock)) {
                    putSource(player, waterBlock, BlockSourceType.ICE, clickType);
                }
                if (WaterAbility.isSnow(waterBlock)) {
                    putSource(player, waterBlock, BlockSourceType.SNOW, clickType);
                }
            }
        }
        else if (coreAbil instanceof EarthAbility) {
            final Block earthBlock = EarthAbility.getEarthSourceBlock(player, null, BlockSource.MAX_RANGE);
            if (earthBlock != null) {
                putSource(player, earthBlock, BlockSourceType.EARTH, clickType);
                if (ElementalAbility.isMetal(earthBlock)) {
                    putSource(player, earthBlock, BlockSourceType.METAL, clickType);
                }
            }
            final Block lavaBlock = EarthAbility.getLavaSourceBlock(player, BlockSource.MAX_RANGE);
            final double earthDist = (earthBlock != null) ? earthBlock.getLocation().distanceSquared(player.getLocation()) : Double.MAX_VALUE;
            final double lavaDist = (lavaBlock != null) ? lavaBlock.getLocation().distanceSquared(player.getLocation()) : Double.MAX_VALUE;
            if (lavaBlock != null && lavaDist <= earthDist) {
                putSource(player, null, BlockSourceType.EARTH, clickType);
                putSource(player, lavaBlock, BlockSourceType.LAVA, clickType);
            }
        }
    }
    
    private static void putSource(final Player player, final Block block, final BlockSourceType sourceType, final ClickType clickType) {
        if (!BlockSource.PLAYER_SOURCES.containsKey(player)) {
            BlockSource.PLAYER_SOURCES.put(player, (Map<BlockSourceType, Map<ClickType, BlockSourceInformation>>)FastMap.newMap());
        }
        if (!BlockSource.PLAYER_SOURCES.get(player).containsKey(sourceType)) {
            BlockSource.PLAYER_SOURCES.get(player).put((Object)sourceType, (Object)FastMap.newMap());
        }
        final BlockSourceInformation info = new BlockSourceInformation(player, block, sourceType, clickType);
        ((Map)BlockSource.PLAYER_SOURCES.get(player).get(sourceType)).put(clickType, info);
    }
    
    public static BlockSourceInformation getBlockSourceInformation(final Player player, final BlockSourceType sourceType, final ClickType clickType) {
        if (!BlockSource.PLAYER_SOURCES.containsKey(player)) {
            return null;
        }
        if (!BlockSource.PLAYER_SOURCES.get(player).containsKey(sourceType)) {
            return null;
        }
        if (!((Map)BlockSource.PLAYER_SOURCES.get(player).get(sourceType)).containsKey(clickType)) {
            return null;
        }
        return ((Map)BlockSource.PLAYER_SOURCES.get(player).get(sourceType)).get(clickType);
    }
    
    public static BlockSourceInformation getValidBlockSourceInformation(final Player player, final double range, final BlockSourceType sourceType, final ClickType clickType) {
        final BlockSourceInformation blockInfo = getBlockSourceInformation(player, sourceType, clickType);
        return isStillAValidSource(blockInfo, range, clickType) ? blockInfo : null;
    }
    
    public static Block getSourceBlock(final Player player, final double range, final BlockSourceType sourceType, final ClickType clickType) {
        final BlockSourceInformation info = getValidBlockSourceInformation(player, range, sourceType, clickType);
        if (info == null) {
            return null;
        }
        return info.getBlock();
    }
    
    public static Block getWaterSourceBlock(final Player player, final double range) {
        return getWaterSourceBlock(player, range, ClickType.LEFT_CLICK);
    }
    
    public static Block getWaterSourceBlock(final Player player, final double range, final ClickType clickType) {
        return getWaterSourceBlock(player, range, clickType, true, true, true);
    }
    
    public static Block getWaterSourceBlock(final Player player, final double range, final boolean allowWater, final boolean allowIce, final boolean allowPlant) {
        return getWaterSourceBlock(player, range, ClickType.LEFT_CLICK, allowWater, allowIce, allowPlant);
    }
    
    public static Block getWaterSourceBlock(final Player player, final double range, final ClickType clickType, final boolean allowWater, final boolean allowIce, final boolean allowPlant) {
        return getWaterSourceBlock(player, range, clickType, allowWater, allowIce, allowPlant, true, true);
    }
    
    public static Block getWaterSourceBlock(final Player player, final double range, final ClickType clickType, final boolean allowWater, final boolean allowIce, final boolean allowPlant, final boolean allowSnow, final boolean allowWaterBottles) {
        Block sourceBlock = null;
        if (allowWaterBottles) {
            sourceBlock = WaterAbility.getWaterSourceBlock(player, range, allowPlant);
            if (sourceBlock == null || (sourceBlock.getWorld().equals(player.getWorld()) && sourceBlock.getLocation().distance(player.getEyeLocation()) > 3.0)) {
                sourceBlock = null;
            }
        }
        final boolean dynamic = ConfigManager.getConfig().getBoolean("Properties.Water.DynamicSourcing");
        if (dynamic && sourceBlock == null) {
            if (allowWater && sourceBlock == null) {
                sourceBlock = getSourceBlock(player, range, BlockSourceType.WATER, clickType);
            }
            if (allowIce && sourceBlock == null) {
                sourceBlock = getSourceBlock(player, range, BlockSourceType.ICE, clickType);
            }
            if (allowPlant && sourceBlock == null) {
                sourceBlock = getSourceBlock(player, range, BlockSourceType.PLANT, clickType);
            }
            if (allowSnow && sourceBlock == null) {
                sourceBlock = getSourceBlock(player, range, BlockSourceType.SNOW, clickType);
            }
        }
        else {
            sourceBlock = WaterAbility.getWaterSourceBlock(player, range, allowPlant);
        }
        if (sourceBlock == null || sourceBlock.getType().equals((Object)Material.AIR) || (!ElementalAbility.isWater(sourceBlock) && !ElementalAbility.isPlant(sourceBlock) && !WaterAbility.isSnow(sourceBlock) && !ElementalAbility.isIce(sourceBlock))) {
            return null;
        }
        if (TempBlockManager.isTempBlock(sourceBlock) && !WaterAbility.isBendableWaterTempBlock(sourceBlock)) {
            return null;
        }
        return sourceBlock;
    }
    
    public static Block getEarthSourceBlock(final Player player, final double range, final ClickType clickType) {
        return getEarthSourceBlock(player, range, clickType, true);
    }
    
    public static Block getEarthSourceBlock(final Player player, final double range, final ClickType clickType, final boolean allowNearbySubstitute) {
        Block sourceBlock = getSourceBlock(player, range, BlockSourceType.EARTH, clickType);
        final boolean dynamic = ConfigManager.getConfig().getBoolean("Properties.Earth.DynamicSourcing");
        if (dynamic && sourceBlock == null && allowNearbySubstitute) {
            final BlockSourceInformation blockInfo = getBlockSourceInformation(player, BlockSourceType.EARTH, clickType);
            if (blockInfo == null) {
                return null;
            }
            final Block tempBlock = blockInfo.getBlock();
            if (tempBlock == null) {
                return null;
            }
            final Location loc = tempBlock.getLocation();
            sourceBlock = EarthAbility.getNearbyEarthBlock(loc, 3.0, 1);
            if (sourceBlock == null || !sourceBlock.getLocation().getWorld().equals(player.getWorld()) || Math.abs(sourceBlock.getLocation().distance(player.getEyeLocation())) > range || !EarthAbility.isEarthbendable(player, sourceBlock)) {
                return null;
            }
        }
        else {
            sourceBlock = getSourceBlock(player, range, BlockSourceType.EARTH, clickType);
        }
        return sourceBlock;
    }
    
    public static Block getLavaSourceBlock(final Player player, final double range, final ClickType clickType) {
        return getSourceBlock(player, range, BlockSourceType.LAVA, clickType);
    }
    
    public static Block getEarthOrLavaSourceBlock(final Player player, final double range, final ClickType clickType) {
        final Block earthBlock = getEarthSourceBlock(player, range, clickType);
        final BlockSourceInformation lavaBlockInfo = getValidBlockSourceInformation(player, range, BlockSourceType.LAVA, clickType);
        if (earthBlock != null) {
            return earthBlock;
        }
        if (lavaBlockInfo != null) {
            return lavaBlockInfo.getBlock();
        }
        return null;
    }
    
    private static boolean isStillAValidSource(final BlockSourceInformation info, final double range, final ClickType clickType) {
        return info != null && info.getBlock() != null && info.getClickType() == clickType && info.getPlayer().getWorld().equals(info.getBlock().getWorld()) && Math.abs(info.getPlayer().getLocation().distance(info.getBlock().getLocation())) <= range && (info.getSourceType() != BlockSourceType.WATER || WaterAbility.isWaterbendable(info.getPlayer(), null, info.getBlock())) && (info.getSourceType() != BlockSourceType.ICE || WaterAbility.isIcebendable(info.getPlayer(), info.getBlock(), false)) && (info.getSourceType() != BlockSourceType.PLANT || (ElementalAbility.isPlant(info.getBlock()) && WaterAbility.isWaterbendable(info.getPlayer(), null, info.getBlock()))) && (info.getSourceType() != BlockSourceType.EARTH || EarthAbility.isEarthbendable(info.getPlayer(), info.getBlock())) && (info.getSourceType() != BlockSourceType.METAL || (ElementalAbility.isMetal(info.getBlock()) && EarthAbility.isEarthbendable(info.getPlayer(), info.getBlock()))) && (info.getSourceType() != BlockSourceType.LAVA || (ElementalAbility.isLava(info.getBlock()) && EarthAbility.isLavabendable(info.getPlayer(), info.getBlock())));
    }
    
    static {
        PLAYER_SOURCES = (Map)FastMap.newMap();
        CONFIG = ConfigManager.defaultConfig.get();
        MAX_RANGE = BlockSource.CONFIG.getDouble("Abilities.Water.WaterManipulation.SelectRange");
    }
    
    public enum BlockSourceType
    {
        WATER, 
        ICE, 
        PLANT, 
        EARTH, 
        METAL, 
        LAVA, 
        SNOW;
    }
}
