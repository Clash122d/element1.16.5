// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.bukkit.listeners.v1_8to1_9;

import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.block.Block;
import com.viaversion.viaversion.api.minecraft.BlockPosition;
import com.viaversion.viaversion.protocols.v1_8to1_9.storage.EntityTracker1_9;
import org.bukkit.event.block.BlockPlaceEvent;
import com.viaversion.viaversion.api.protocol.Protocol;
import com.viaversion.viaversion.protocols.v1_8to1_9.Protocol1_8To1_9;
import org.bukkit.plugin.Plugin;
import com.viaversion.viaversion.bukkit.listeners.ViaBukkitListener;

public class BlockListener extends ViaBukkitListener
{
    public BlockListener(final Plugin plugin) {
        super(plugin, Protocol1_8To1_9.class);
    }
    
    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void placeBlock(final BlockPlaceEvent e) {
        if (this.isOnPipe(e.getPlayer())) {
            final Block b = e.getBlockPlaced();
            final EntityTracker1_9 tracker = this.getUserConnection(e.getPlayer()).getEntityTracker(Protocol1_8To1_9.class);
            tracker.addBlockInteraction(new BlockPosition(b.getX(), b.getY(), b.getZ()));
        }
    }
}
