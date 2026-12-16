// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.firebending;

import lombok.Generated;
import org.bukkit.Location;
import com.projectkorra.projectkorra.util.TempBlockManager;
import com.projectkorra.projectkorra.GeneralMethods;
import org.bukkit.block.BlockFace;
import com.projectkorra.projectkorra.Element;
import com.projectkorra.projectkorra.ability.Ability;
import com.projectkorra.projectkorra.ability.CoreAbility;
import org.bukkit.entity.Player;
import org.bukkit.block.Block;
import org.bukkit.Material;
import com.projectkorra.projectkorra.ability.PassiveAbility;
import com.projectkorra.projectkorra.ability.FireAbility;

public class Illumination extends FireAbility implements PassiveAbility
{
    private final int lightThreshold;
    private byte normalData;
    private long cooldown;
    private double range;
    private Material normalType;
    private Block block;
    
    public Illumination(final Player player) {
        super(player);
        this.range = this.getDayFactor(CoreAbility.getConfig().getDouble("Abilities.Fire.Illumination.Range"));
        this.cooldown = CoreAbility.getConfig().getLong("Abilities.Fire.Illumination.Cooldown");
        this.lightThreshold = CoreAbility.getConfig().getInt("Abilities.Fire.Illumination.LightThreshold");
        final Illumination oldIllumination = CoreAbility.getAbility(player, Illumination.class);
        if (oldIllumination != null) {
            oldIllumination.remove();
            return;
        }
        if (this.bPlayer.isOnCooldown(this)) {
            return;
        }
        this.bPlayer.addCooldown(this);
        this.start();
    }
    
    @Override
    public long getProgressDelay() {
        return 1000L;
    }
    
    @Override
    public void progress() {
        if (!this.bPlayer.canBendIgnoreBindsCooldowns(this)) {
            this.remove();
            return;
        }
        if (!this.bPlayer.isIlluminating()) {
            this.remove();
            return;
        }
        if (this.bPlayer.hasElement(Element.EARTH) && this.bPlayer.isTremorSensing()) {
            this.remove();
            return;
        }
        if (this.player.getLocation().getBlock().getLightLevel() <= this.lightThreshold) {
            this.set();
        }
        if (this.block != null) {
            if (this.player.getWorld() != this.block.getWorld()) {
                this.remove();
                return;
            }
            if (this.player.getLocation().distanceSquared(this.block.getLocation()) > this.range * this.range) {
                this.remove();
            }
            this.setTorch(this.block);
        }
    }
    
    @Override
    public void remove() {
        super.remove();
        this.revert();
    }
    
    private void revert() {
        if (this.block != null) {
            this.player.sendBlockChange(this.block.getLocation(), this.block.getBlockData());
        }
    }
    
    private void set() {
        final Block standingBlock = this.player.getLocation().getBlock();
        final Block standBlock = standingBlock.getRelative(BlockFace.DOWN);
        if (!BlazeArc.isIgnitable(this.player, standingBlock)) {
            return;
        }
        if (!GeneralMethods.isSolid(standBlock)) {
            return;
        }
        if (this.block != null && standingBlock == this.block) {
            return;
        }
        if (standBlock.getType() == Material.OAK_LEAVES || standBlock.getType() == Material.BIRCH_LEAVES || standBlock.getType() == Material.GLOWSTONE) {
            return;
        }
        if (TempBlockManager.isTempBlock(standingBlock)) {
            return;
        }
        this.revert();
        this.setTorch(standingBlock);
    }
    
    private void setTorch(final Block block) {
        this.block = block;
        this.player.sendBlockChange(block.getLocation(), Material.TORCH.createBlockData());
    }
    
    @Override
    public String getName() {
        return "Illumination";
    }
    
    @Override
    public Location getLocation() {
        return (this.player != null) ? this.player.getLocation() : null;
    }
    
    @Override
    public boolean isInstantiable() {
        return true;
    }
    
    @Override
    public boolean isProgressable() {
        return true;
    }
    
    @Override
    public long getCooldown() {
        return this.cooldown;
    }
    
    @Override
    public boolean isSneakAbility() {
        return true;
    }
    
    @Override
    public boolean isHarmlessAbility() {
        return true;
    }
    
    @Generated
    public int getLightThreshold() {
        return this.lightThreshold;
    }
    
    @Generated
    public byte getNormalData() {
        return this.normalData;
    }
    
    @Generated
    public double getRange() {
        return this.range;
    }
    
    @Generated
    public Material getNormalType() {
        return this.normalType;
    }
    
    @Generated
    public Block getBlock() {
        return this.block;
    }
    
    @Generated
    public void setNormalData(final byte normalData) {
        this.normalData = normalData;
    }
    
    @Generated
    public void setCooldown(final long cooldown) {
        this.cooldown = cooldown;
    }
    
    @Generated
    public void setRange(final double range) {
        this.range = range;
    }
    
    @Generated
    public void setNormalType(final Material normalType) {
        this.normalType = normalType;
    }
    
    @Generated
    public void setBlock(final Block block) {
        this.block = block;
    }
}
