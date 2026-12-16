// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.util;

import org.bukkit.block.Block;
import org.bukkit.entity.Player;

public class BlockSourceInformation
{
    private Player player;
    private Block block;
    private BlockSource.BlockSourceType sourceType;
    private ClickType clickType;
    private long creationTime;
    
    public BlockSourceInformation(final Player player, final Block block, final BlockSource.BlockSourceType sourceType, final ClickType clickType) {
        this.player = player;
        this.block = block;
        this.sourceType = sourceType;
        this.creationTime = System.currentTimeMillis();
        this.clickType = clickType;
    }
    
    public Block getBlock() {
        return this.block;
    }
    
    public void setBlock(final Block block) {
        this.block = block;
    }
    
    public BlockSource.BlockSourceType getSourceType() {
        return this.sourceType;
    }
    
    public void setSourceType(final BlockSource.BlockSourceType sourceType) {
        this.sourceType = sourceType;
    }
    
    public long getCreationTime() {
        return this.creationTime;
    }
    
    public void setCreationTime(final long creationTime) {
        this.creationTime = creationTime;
    }
    
    public Player getPlayer() {
        return this.player;
    }
    
    public void setPlayer(final Player player) {
        this.player = player;
    }
    
    public ClickType getClickType() {
        return this.clickType;
    }
    
    public void setClickType(final ClickType clickType) {
        this.clickType = clickType;
    }
}
