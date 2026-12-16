// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.earthbending.passive;

import java.util.concurrent.ConcurrentHashMap;
import org.bukkit.Location;
import java.util.Iterator;
import com.projectkorra.projectkorra.util.TempBlockManager;
import org.bukkit.Material;
import com.projectkorra.projectkorra.GeneralMethods;
import com.projectkorra.projectkorra.ability.ElementalAbility;
import com.projectkorra.projectkorra.BendingPlayer;
import org.bukkit.block.BlockFace;
import com.projectkorra.projectkorra.configuration.ConfigManager;
import com.projectkorra.projectkorra.command.Commands;
import org.bukkit.entity.Player;
import org.bukkit.material.MaterialData;
import org.bukkit.block.Block;
import java.util.Map;
import com.projectkorra.projectkorra.ability.PassiveAbility;
import com.projectkorra.projectkorra.ability.EarthAbility;

public class DensityShift extends EarthAbility implements PassiveAbility
{
    private static final Map<Block, Long> SAND_BLOCKS;
    private static final Map<Block, MaterialData> SAND_ID_ENTITIES;
    
    public DensityShift(final Player player) {
        super(player);
    }
    
    public static boolean softenLanding(final Player player) {
        if (Commands.isToggledForAll && ConfigManager.defaultConfig.get().getBoolean("Properties.TogglePassivesWithAllBending")) {
            return false;
        }
        final Block block = player.getLocation().getBlock().getRelative(BlockFace.DOWN);
        final BendingPlayer bPlayer = BendingPlayer.getBendingPlayer(player);
        if (bPlayer == null) {
            return false;
        }
        if (bPlayer.canMetalbend() && ElementalAbility.isMetalBlock(block)) {
            return true;
        }
        if (ElementalAbility.isEarth(block) || ElementalAbility.isTransparent(player, block)) {
            if (!ElementalAbility.isTransparent(player, block)) {
                final MaterialData type = block.getState().getData();
                if (GeneralMethods.isSolid(block.getRelative(BlockFace.DOWN))) {
                    if (type.getItemType() == Material.RED_SANDSTONE) {
                        final byte data = 1;
                        block.setType(Material.SAND);
                    }
                    else {
                        block.setType(Material.SAND);
                    }
                    if (!DensityShift.SAND_BLOCKS.containsKey(block)) {
                        DensityShift.SAND_ID_ENTITIES.put(block, type);
                        DensityShift.SAND_BLOCKS.put(block, System.currentTimeMillis());
                    }
                }
            }
            for (final Block affectedBlock : GeneralMethods.getBlocksAroundPoint(block.getLocation(), 2.0)) {
                if (ElementalAbility.isEarth(affectedBlock) && GeneralMethods.isSolid(affectedBlock.getRelative(BlockFace.DOWN))) {
                    final MaterialData type2 = affectedBlock.getState().getData();
                    if (type2.getItemType() == Material.RED_SANDSTONE) {
                        final byte data2 = 1;
                        affectedBlock.setType(Material.SAND);
                    }
                    else {
                        affectedBlock.setType(Material.SAND);
                    }
                    if (DensityShift.SAND_BLOCKS.containsKey(affectedBlock)) {
                        continue;
                    }
                    DensityShift.SAND_ID_ENTITIES.put(affectedBlock, type2);
                    DensityShift.SAND_BLOCKS.put(affectedBlock, System.currentTimeMillis());
                }
            }
            return true;
        }
        return (TempBlockManager.isTempBlock(block) && EarthAbility.isEarthbendable(TempBlockManager.getTempBlock(block).getBlock(), true, true, false)) || EarthAbility.isEarthbendable(block, true, true, false) || ElementalAbility.isTransparent(player, block);
    }
    
    public static boolean isPassiveSand(final Block block) {
        return DensityShift.SAND_BLOCKS.containsKey(block);
    }
    
    public static void revertSand(final Block block) {
        final MaterialData materialdata = DensityShift.SAND_ID_ENTITIES.get(block);
        DensityShift.SAND_ID_ENTITIES.remove(block);
        DensityShift.SAND_BLOCKS.remove(block);
        if (block.getType() == Material.SAND) {
            block.setType(materialdata.getItemType());
        }
    }
    
    public static void revertSands() {
        for (final Block block : DensityShift.SAND_BLOCKS.keySet()) {
            if (System.currentTimeMillis() >= DensityShift.SAND_BLOCKS.get(block) + getDuration()) {
                revertSand(block);
            }
        }
    }
    
    public static void revertAllSand() {
        for (final Block block : DensityShift.SAND_BLOCKS.keySet()) {
            revertSand(block);
        }
    }
    
    public static void removeAll() {
        revertAllSand();
    }
    
    public static Map<Block, Long> getSandBlocks() {
        return DensityShift.SAND_BLOCKS;
    }
    
    public static Map<Block, MaterialData> getSandIdEntities() {
        return DensityShift.SAND_ID_ENTITIES;
    }
    
    public static long getDuration() {
        return ConfigManager.getConfig().getLong("Abilities.Earth.Passive.Duration");
    }
    
    @Override
    public void progress() {
    }
    
    @Override
    public boolean isSneakAbility() {
        return false;
    }
    
    @Override
    public boolean isHarmlessAbility() {
        return true;
    }
    
    @Override
    public long getCooldown() {
        return 0L;
    }
    
    @Override
    public String getName() {
        return "DensityShift";
    }
    
    @Override
    public Location getLocation() {
        return this.player.getLocation();
    }
    
    @Override
    public boolean isInstantiable() {
        return false;
    }
    
    @Override
    public boolean isProgressable() {
        return false;
    }
    
    static {
        SAND_BLOCKS = new ConcurrentHashMap<Block, Long>();
        SAND_ID_ENTITIES = new ConcurrentHashMap<Block, MaterialData>();
    }
}
