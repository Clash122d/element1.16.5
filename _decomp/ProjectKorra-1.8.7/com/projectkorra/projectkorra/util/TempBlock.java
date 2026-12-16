// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.util;

import lombok.Generated;
import org.bukkit.block.data.BlockData;
import org.bukkit.block.data.Levelled;
import org.bukkit.Location;
import org.bukkit.block.BlockState;
import org.bukkit.Material;
import org.bukkit.block.Block;

public class TempBlock implements Comparable<TempBlock>
{
    private final Block block;
    private Material newType;
    private int level;
    private final boolean ignoreBreak;
    private RevertTask revertTask;
    private final BlockState state;
    private boolean suffocate;
    private boolean reverted;
    private long revertTime;
    
    public TempBlock(final Block block, final Material newType, final int level, final boolean ignoreBreak, final RevertTask revertTask, final long revertTime) {
        this.suffocate = false;
        this.reverted = false;
        this.block = block;
        this.newType = newType;
        this.level = level;
        this.ignoreBreak = ignoreBreak;
        this.revertTask = revertTask;
        this.revertTime = revertTime + System.currentTimeMillis();
        this.state = block.getState();
    }
    
    public TempBlock(final Block block, final Material newType, final boolean ignoreBreak, final RevertTask revertTask, final long revertTime) {
        this.suffocate = false;
        this.reverted = false;
        this.block = block;
        this.newType = newType;
        this.ignoreBreak = ignoreBreak;
        this.revertTask = revertTask;
        this.revertTime = revertTime + System.currentTimeMillis();
        this.state = block.getState();
    }
    
    public Location getLocation() {
        return this.block.getLocation();
    }
    
    public void setType(final Material material, final int level) {
        this.setType(material.createBlockData());
        if (material == Material.WATER || material == Material.LAVA) {
            final Levelled liquidData = (Levelled)this.block.getBlockData();
            liquidData.setLevel(level);
            this.block.setBlockData((BlockData)liquidData, level != 0);
        }
    }
    
    public void setType(final Material material) {
        this.setType(material.createBlockData());
    }
    
    public void setType(final BlockData blockData) {
        this.block.setBlockData(blockData);
    }
    
    public TempBlock setRevertTime(final long revertTime) {
        this.revertTime = revertTime + System.currentTimeMillis();
        return this;
    }
    
    public void revertBlock() {
        if (this.reverted) {
            return;
        }
        if (!this.ignoreBreak && !this.isSameBlock(this.newType)) {
            this.block.breakNaturally();
        }
        this.state.update(true);
        if (this.revertTask != null) {
            this.revertTask.onRegen(this.block);
        }
        TempBlockManager.removeBlock(this.block);
        this.reverted = true;
    }
    
    public boolean isSameBlock(final Material material) {
        return this.block.getType() == material;
    }
    
    @Override
    public int compareTo(final TempBlock other) {
        return (int)(this.revertTime - other.getRevertTime());
    }
    
    @Generated
    public Block getBlock() {
        return this.block;
    }
    
    @Generated
    public Material getNewType() {
        return this.newType;
    }
    
    @Generated
    public int getLevel() {
        return this.level;
    }
    
    @Generated
    public boolean isIgnoreBreak() {
        return this.ignoreBreak;
    }
    
    @Generated
    public RevertTask getRevertTask() {
        return this.revertTask;
    }
    
    @Generated
    public BlockState getState() {
        return this.state;
    }
    
    @Generated
    public boolean isSuffocate() {
        return this.suffocate;
    }
    
    @Generated
    public boolean isReverted() {
        return this.reverted;
    }
    
    @Generated
    public long getRevertTime() {
        return this.revertTime;
    }
    
    @Generated
    public void setNewType(final Material newType) {
        this.newType = newType;
    }
    
    @Generated
    public void setLevel(final int level) {
        this.level = level;
    }
    
    @Generated
    public void setRevertTask(final RevertTask revertTask) {
        this.revertTask = revertTask;
    }
    
    @Generated
    public void setSuffocate(final boolean suffocate) {
        this.suffocate = suffocate;
    }
    
    @Generated
    public void setReverted(final boolean reverted) {
        this.reverted = reverted;
    }
    
    @Generated
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof TempBlock)) {
            return false;
        }
        final TempBlock other = (TempBlock)o;
        if (!other.canEqual(this)) {
            return false;
        }
        if (this.getLevel() != other.getLevel()) {
            return false;
        }
        if (this.isIgnoreBreak() != other.isIgnoreBreak()) {
            return false;
        }
        if (this.isSuffocate() != other.isSuffocate()) {
            return false;
        }
        if (this.isReverted() != other.isReverted()) {
            return false;
        }
        if (this.getRevertTime() != other.getRevertTime()) {
            return false;
        }
        final Object this$block = this.getBlock();
        final Object other$block = other.getBlock();
        Label_0131: {
            if (this$block == null) {
                if (other$block == null) {
                    break Label_0131;
                }
            }
            else if (this$block.equals(other$block)) {
                break Label_0131;
            }
            return false;
        }
        final Object this$newType = this.getNewType();
        final Object other$newType = other.getNewType();
        Label_0168: {
            if (this$newType == null) {
                if (other$newType == null) {
                    break Label_0168;
                }
            }
            else if (this$newType.equals(other$newType)) {
                break Label_0168;
            }
            return false;
        }
        final Object this$revertTask = this.getRevertTask();
        final Object other$revertTask = other.getRevertTask();
        Label_0205: {
            if (this$revertTask == null) {
                if (other$revertTask == null) {
                    break Label_0205;
                }
            }
            else if (this$revertTask.equals(other$revertTask)) {
                break Label_0205;
            }
            return false;
        }
        final Object this$state = this.getState();
        final Object other$state = other.getState();
        if (this$state == null) {
            if (other$state == null) {
                return true;
            }
        }
        else if (this$state.equals(other$state)) {
            return true;
        }
        return false;
    }
    
    @Generated
    protected boolean canEqual(final Object other) {
        return other instanceof TempBlock;
    }
    
    @Generated
    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = result * 59 + this.getLevel();
        result = result * 59 + (this.isIgnoreBreak() ? 79 : 97);
        result = result * 59 + (this.isSuffocate() ? 79 : 97);
        result = result * 59 + (this.isReverted() ? 79 : 97);
        final long $revertTime = this.getRevertTime();
        result = result * 59 + (int)($revertTime >>> 32 ^ $revertTime);
        final Object $block = this.getBlock();
        result = result * 59 + (($block == null) ? 43 : $block.hashCode());
        final Object $newType = this.getNewType();
        result = result * 59 + (($newType == null) ? 43 : $newType.hashCode());
        final Object $revertTask = this.getRevertTask();
        result = result * 59 + (($revertTask == null) ? 43 : $revertTask.hashCode());
        final Object $state = this.getState();
        result = result * 59 + (($state == null) ? 43 : $state.hashCode());
        return result;
    }
    
    @Generated
    @Override
    public String toString() {
        return "TempBlock(block=" + String.valueOf(this.getBlock()) + ", newType=" + String.valueOf(this.getNewType()) + ", level=" + this.getLevel() + ", ignoreBreak=" + this.isIgnoreBreak() + ", revertTask=" + String.valueOf(this.getRevertTask()) + ", state=" + String.valueOf(this.getState()) + ", suffocate=" + this.isSuffocate() + ", reverted=" + this.isReverted() + ", revertTime=" + this.getRevertTime();
    }
    
    public interface RevertTask
    {
        void onRegen(final Block block);
    }
}
