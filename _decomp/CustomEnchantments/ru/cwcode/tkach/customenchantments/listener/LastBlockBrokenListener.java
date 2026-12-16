// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.customenchantments.listener;

import lombok.Generated;
import org.bukkit.event.EventHandler;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.block.Block;
import ru.cwcode.tkach.minedi.annotation.Service;
import org.bukkit.event.Listener;

@Service
public class LastBlockBrokenListener implements Listener
{
    Block lastBlock;
    
    @EventHandler
    void onBlockBreak(final BlockBreakEvent event) {
        this.lastBlock = event.getBlock();
    }
    
    @Generated
    public Block getLastBlock() {
        return this.lastBlock;
    }
}
