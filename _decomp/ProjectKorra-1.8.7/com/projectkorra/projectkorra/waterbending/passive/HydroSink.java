// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.waterbending.passive;

import org.bukkit.Location;
import org.bukkit.block.Block;
import com.projectkorra.projectkorra.ability.ElementalAbility;
import org.bukkit.Material;
import com.projectkorra.projectkorra.util.TempBlockManager;
import org.bukkit.block.BlockFace;
import com.projectkorra.projectkorra.configuration.ConfigManager;
import com.projectkorra.projectkorra.command.Commands;
import org.bukkit.entity.Player;
import com.projectkorra.projectkorra.ability.PassiveAbility;
import com.projectkorra.projectkorra.ability.WaterAbility;

public class HydroSink extends WaterAbility implements PassiveAbility
{
    public HydroSink(final Player player) {
        super(player);
    }
    
    public static boolean applyNoFall(final Player player) {
        if (Commands.isToggledForAll && ConfigManager.defaultConfig.get().getBoolean("Properties.TogglePassivesWithAllBending")) {
            return false;
        }
        final Block block = player.getLocation().getBlock();
        final Block fallBlock = block.getRelative(BlockFace.DOWN);
        return (TempBlockManager.isTempBlock(fallBlock) && fallBlock.getType().equals((Object)Material.ICE)) || (WaterAbility.isWaterbendable(player, null, block) && !ElementalAbility.isPlant(block)) || fallBlock.getType() == Material.AIR || (WaterAbility.isWaterbendable(player, null, fallBlock) && !ElementalAbility.isPlant(fallBlock)) || fallBlock.getType() == Material.SNOW_BLOCK;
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
        return "HydroSink";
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
}
