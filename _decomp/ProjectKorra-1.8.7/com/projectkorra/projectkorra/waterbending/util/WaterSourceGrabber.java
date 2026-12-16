// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.waterbending.util;

import lombok.Generated;
import com.projectkorra.projectkorra.util.TempBlockManager;
import java.util.Iterator;
import org.bukkit.util.Vector;
import java.util.Set;
import com.projectkorra.projectkorra.GeneralMethods;
import com.projectkorra.projectkorra.ability.WaterAbility;
import java.util.HashMap;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import com.projectkorra.projectkorra.util.TempBlock;
import org.bukkit.block.Block;
import java.util.Map;

public class WaterSourceGrabber
{
    private final Map<Block, TempBlock> affectedBlocks;
    private Player player;
    private byte data;
    private double animationSpeed;
    private AnimationState state;
    private Material material;
    private Location currentLoc;
    
    public WaterSourceGrabber(final Player player, final Location origin) {
        this(player, origin, 1.0);
    }
    
    public WaterSourceGrabber(final Player player, final Location origin, final double animationSpeed) {
        this.player = player;
        this.animationSpeed = animationSpeed;
        this.material = Material.WATER;
        this.data = 0;
        this.currentLoc = origin.clone();
        this.state = AnimationState.RISING;
        this.affectedBlocks = new HashMap<Block, TempBlock>();
    }
    
    public void progress() {
        if (this.state == AnimationState.FAILED || this.state == AnimationState.FINISHED) {
            return;
        }
        if (this.state == AnimationState.RISING) {
            this.revertBlocks();
            final double locDiff = this.player.getEyeLocation().getY() - this.currentLoc.getY();
            this.currentLoc.add(0.0, this.animationSpeed * Math.signum(locDiff), 0.0);
            final Block block = this.currentLoc.getBlock();
            if ((!WaterAbility.isWaterbendable(this.player, null, block) && block.getType() != Material.AIR) || GeneralMethods.isRegionProtectedFromBuild(this.player, "WaterSpout", block.getLocation())) {
                this.remove();
                return;
            }
            this.createBlock(block, this.material);
            if (Math.abs(locDiff) < 1.0) {
                this.state = AnimationState.TOWARD;
            }
        }
        else {
            this.revertBlocks();
            final Location eyeLoc = this.player.getTargetBlock((Set)null, 2).getLocation();
            eyeLoc.setY(this.player.getEyeLocation().getY());
            final Vector vec = GeneralMethods.getDirection(this.currentLoc, eyeLoc);
            this.currentLoc.add(vec.normalize().multiply(this.animationSpeed));
            final Block block = this.currentLoc.getBlock();
            if ((!WaterAbility.isWaterbendable(this.player, null, block) && block.getType() != Material.AIR) || GeneralMethods.isRegionProtectedFromBuild(this.player, "WaterManipulation", block.getLocation())) {
                this.remove();
                return;
            }
            this.createBlock(block, this.material);
            if (this.currentLoc.distanceSquared(eyeLoc) < 1.2) {
                this.state = AnimationState.FINISHED;
                this.revertBlocks();
            }
        }
    }
    
    public void remove() {
        this.state = AnimationState.FAILED;
    }
    
    public void revertBlocks() {
        final Iterator<Map.Entry<Block, TempBlock>> iterator = this.affectedBlocks.entrySet().iterator();
        while (iterator.hasNext()) {
            final Map.Entry<Block, TempBlock> entry = iterator.next();
            entry.getValue().revertBlock();
            iterator.remove();
        }
    }
    
    public void createBlock(final Block block, final Material mat) {
        this.affectedBlocks.put(block, TempBlockManager.createTempBlock(block, mat));
    }
    
    @Generated
    public Map<Block, TempBlock> getAffectedBlocks() {
        return this.affectedBlocks;
    }
    
    @Generated
    public Player getPlayer() {
        return this.player;
    }
    
    @Generated
    public byte getData() {
        return this.data;
    }
    
    @Generated
    public double getAnimationSpeed() {
        return this.animationSpeed;
    }
    
    @Generated
    public AnimationState getState() {
        return this.state;
    }
    
    @Generated
    public Material getMaterial() {
        return this.material;
    }
    
    @Generated
    public Location getCurrentLoc() {
        return this.currentLoc;
    }
    
    @Generated
    public void setPlayer(final Player player) {
        this.player = player;
    }
    
    @Generated
    public void setData(final byte data) {
        this.data = data;
    }
    
    @Generated
    public void setAnimationSpeed(final double animationSpeed) {
        this.animationSpeed = animationSpeed;
    }
    
    @Generated
    public void setState(final AnimationState state) {
        this.state = state;
    }
    
    @Generated
    public void setMaterial(final Material material) {
        this.material = material;
    }
    
    @Generated
    public void setCurrentLoc(final Location currentLoc) {
        this.currentLoc = currentLoc;
    }
    
    public enum AnimationState
    {
        RISING, 
        TOWARD, 
        FINISHED, 
        FAILED;
    }
}
