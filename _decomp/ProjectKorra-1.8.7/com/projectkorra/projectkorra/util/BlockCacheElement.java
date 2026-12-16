// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.util;

import lombok.Generated;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;

public class BlockCacheElement
{
    private Player player;
    private Block block;
    private String ability;
    private boolean allowed;
    private long time;
    
    @Generated
    public Player getPlayer() {
        return this.player;
    }
    
    @Generated
    public Block getBlock() {
        return this.block;
    }
    
    @Generated
    public String getAbility() {
        return this.ability;
    }
    
    @Generated
    public boolean isAllowed() {
        return this.allowed;
    }
    
    @Generated
    public long getTime() {
        return this.time;
    }
    
    @Generated
    public void setPlayer(final Player player) {
        this.player = player;
    }
    
    @Generated
    public void setBlock(final Block block) {
        this.block = block;
    }
    
    @Generated
    public void setAbility(final String ability) {
        this.ability = ability;
    }
    
    @Generated
    public void setAllowed(final boolean allowed) {
        this.allowed = allowed;
    }
    
    @Generated
    public void setTime(final long time) {
        this.time = time;
    }
    
    @Generated
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof BlockCacheElement)) {
            return false;
        }
        final BlockCacheElement other = (BlockCacheElement)o;
        if (!other.canEqual(this)) {
            return false;
        }
        if (this.isAllowed() != other.isAllowed()) {
            return false;
        }
        if (this.getTime() != other.getTime()) {
            return false;
        }
        final Object this$player = this.getPlayer();
        final Object other$player = other.getPlayer();
        Label_0092: {
            if (this$player == null) {
                if (other$player == null) {
                    break Label_0092;
                }
            }
            else if (this$player.equals(other$player)) {
                break Label_0092;
            }
            return false;
        }
        final Object this$block = this.getBlock();
        final Object other$block = other.getBlock();
        Label_0129: {
            if (this$block == null) {
                if (other$block == null) {
                    break Label_0129;
                }
            }
            else if (this$block.equals(other$block)) {
                break Label_0129;
            }
            return false;
        }
        final Object this$ability = this.getAbility();
        final Object other$ability = other.getAbility();
        if (this$ability == null) {
            if (other$ability == null) {
                return true;
            }
        }
        else if (this$ability.equals(other$ability)) {
            return true;
        }
        return false;
    }
    
    @Generated
    protected boolean canEqual(final Object other) {
        return other instanceof BlockCacheElement;
    }
    
    @Generated
    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = result * 59 + (this.isAllowed() ? 79 : 97);
        final long $time = this.getTime();
        result = result * 59 + (int)($time >>> 32 ^ $time);
        final Object $player = this.getPlayer();
        result = result * 59 + (($player == null) ? 43 : $player.hashCode());
        final Object $block = this.getBlock();
        result = result * 59 + (($block == null) ? 43 : $block.hashCode());
        final Object $ability = this.getAbility();
        result = result * 59 + (($ability == null) ? 43 : $ability.hashCode());
        return result;
    }
    
    @Generated
    @Override
    public String toString() {
        return "BlockCacheElement(player=" + String.valueOf(this.getPlayer()) + ", block=" + String.valueOf(this.getBlock()) + ", ability=" + this.getAbility() + ", allowed=" + this.isAllowed() + ", time=" + this.getTime();
    }
    
    @Generated
    public BlockCacheElement(final Player player, final Block block, final String ability, final boolean allowed, final long time) {
        this.player = player;
        this.block = block;
        this.ability = ability;
        this.allowed = allowed;
        this.time = time;
    }
    
    @Generated
    public BlockCacheElement() {
    }
}
