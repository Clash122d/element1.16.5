// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.waterbending.plant;

import lombok.Generated;
import org.bukkit.Location;
import org.bukkit.inventory.ItemStack;
import com.projectkorra.projectkorra.GeneralMethods;
import org.bukkit.block.Container;
import com.projectkorra.projectkorra.ability.ElementalAbility;
import org.bukkit.block.BlockFace;
import com.projectkorra.projectkorra.ability.CoreAbility;
import org.bukkit.entity.Player;
import org.bukkit.block.Block;
import org.bukkit.Material;
import org.bukkit.block.data.BlockData;
import com.projectkorra.projectkorra.ability.PlantAbility;

public class PlantRegrowth extends PlantAbility
{
    private BlockData data;
    private long time;
    private long regrowTime;
    private Material type;
    private Block block;
    
    public PlantRegrowth(final Player player, final Block block) {
        super(player);
        this.regrowTime = CoreAbility.getConfig().getLong("Abilities.Water.Plantbending.RegrowTime");
        if (this.regrowTime != 0L) {
            this.block = block;
            this.type = block.getType();
            this.data = block.getBlockData();
            if (block.getType() == Material.SUNFLOWER) {
                if (block.getRelative(BlockFace.DOWN).getType() == Material.SUNFLOWER) {
                    this.block = block.getRelative(BlockFace.DOWN);
                    this.data = block.getRelative(BlockFace.DOWN).getBlockData();
                    block.getRelative(BlockFace.DOWN).setType(Material.AIR);
                    block.setType(Material.AIR);
                }
                else {
                    block.setType(Material.AIR);
                    block.getRelative(BlockFace.UP).setType(Material.AIR);
                }
            }
            this.time = System.currentTimeMillis() + this.regrowTime / 2L + (long)(Math.random() * this.regrowTime) / 2L;
            this.start();
        }
    }
    
    @Override
    public void remove() {
        super.remove();
        if (ElementalAbility.isAir(this.block.getType())) {
            this.block.setType(this.type);
            this.block.setBlockData(this.data);
            if (this.type == Material.TALL_GRASS) {
                this.block.getRelative(BlockFace.UP).setType(Material.TALL_GRASS);
            }
        }
        else {
            if (this.block.getState() instanceof Container) {
                return;
            }
            GeneralMethods.dropItems(this.block, GeneralMethods.getDrops(this.block, this.type, null));
        }
    }
    
    @Override
    public void progress() {
        if (this.time < System.currentTimeMillis()) {
            this.remove();
        }
    }
    
    @Override
    public String getName() {
        return "PlantRegrowth";
    }
    
    @Override
    public Location getLocation() {
        return (this.block != null) ? this.block.getLocation() : null;
    }
    
    @Override
    public boolean isHiddenAbility() {
        return true;
    }
    
    @Override
    public long getCooldown() {
        return 0L;
    }
    
    @Override
    public boolean isSneakAbility() {
        return false;
    }
    
    @Override
    public boolean isHarmlessAbility() {
        return true;
    }
    
    @Generated
    public BlockData getData() {
        return this.data;
    }
    
    @Generated
    public long getTime() {
        return this.time;
    }
    
    @Generated
    public long getRegrowTime() {
        return this.regrowTime;
    }
    
    @Generated
    public Material getType() {
        return this.type;
    }
    
    @Generated
    public Block getBlock() {
        return this.block;
    }
    
    @Generated
    public void setData(final BlockData data) {
        this.data = data;
    }
    
    @Generated
    public void setTime(final long time) {
        this.time = time;
    }
    
    @Generated
    public void setRegrowTime(final long regrowTime) {
        this.regrowTime = regrowTime;
    }
    
    @Generated
    public void setType(final Material type) {
        this.type = type;
    }
    
    @Generated
    public void setBlock(final Block block) {
        this.block = block;
    }
}
