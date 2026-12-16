// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.earthbending.passive;

import org.bukkit.Location;
import org.bukkit.block.data.BlockData;
import org.bukkit.block.data.Openable;
import org.bukkit.Sound;
import org.bukkit.block.data.type.TrapDoor;
import org.bukkit.block.BlockFace;
import org.bukkit.block.data.Bisected;
import org.bukkit.block.data.type.Door;
import com.projectkorra.projectkorra.ability.Ability;
import com.projectkorra.projectkorra.GeneralMethods;
import org.bukkit.Material;
import java.util.Set;
import com.projectkorra.projectkorra.ability.CoreAbility;
import org.bukkit.entity.Player;
import org.bukkit.block.Block;
import com.projectkorra.projectkorra.ability.PassiveAbility;
import com.projectkorra.projectkorra.ability.MetalAbility;

public class FerroControl extends MetalAbility implements PassiveAbility
{
    private Block block;
    
    public FerroControl(final Player player) {
        super(player);
    }
    
    @Override
    public void progress() {
        if (!this.player.isSneaking() || !this.bPlayer.canBendPassive(this)) {
            return;
        }
        boolean used = false;
        boolean tDoor = false;
        boolean open = false;
        this.block = this.player.getTargetBlock((Set)null, 5);
        if (this.block.getType().isAir()) {
            return;
        }
        BlockData blockData = this.block.getBlockData();
        if (this.block.getType() == Material.IRON_DOOR && !GeneralMethods.isRegionProtectedFromBuild(this, this.block.getLocation())) {
            if (blockData instanceof final Door door) {
                if (door.getHalf() == Bisected.Half.TOP) {
                    this.block = this.block.getRelative(BlockFace.DOWN);
                    blockData = this.block.getBlockData();
                }
                open = door.isOpen();
                used = true;
            }
        }
        else if (this.block.getType() == Material.IRON_TRAPDOOR && !GeneralMethods.isRegionProtectedFromBuild(this, this.block.getLocation()) && blockData instanceof TrapDoor) {
            final TrapDoor trapdoor = (TrapDoor)blockData;
            open = trapdoor.isOpen();
            used = true;
            tDoor = true;
        }
        if (used) {
            final String soundName = "BLOCK_IRON_" + (tDoor ? "TRAPDOOR" : "DOOR") + "_" + (open ? "CLOSE" : "OPEN");
            final Sound sound = Sound.valueOf(soundName);
            this.block.getWorld().playSound(this.block.getLocation(), sound, 0.5f, 0.0f);
            this.bPlayer.addCooldown(this, 200L);
            if (blockData instanceof final Openable openable) {
                openable.setOpen(!open);
                this.block.setBlockData((BlockData)openable);
            }
        }
    }
    
    @Override
    public boolean isSneakAbility() {
        return true;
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
        return "FerroControl";
    }
    
    @Override
    public Location getLocation() {
        return (this.block != null) ? this.block.getLocation() : null;
    }
    
    @Override
    public boolean isInstantiable() {
        return true;
    }
    
    @Override
    public boolean isProgressable() {
        return true;
    }
}
