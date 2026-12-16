// 
// Decompiled by Procyon v0.6.0
// 

package com.MobFarmManager.Zrips.Hoppers;

import org.bukkit.event.world.ChunkUnloadEvent;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.inventory.Inventory;
import org.bukkit.block.Hopper;
import org.bukkit.entity.Entity;
import com.MobFarmManager.Zrips.MFM;
import org.bukkit.event.inventory.InventoryMoveItemEvent;
import org.bukkit.event.Listener;

public class HopperListener implements Listener
{
    @EventHandler(priority = EventPriority.NORMAL)
    public void InventoryMoveItemEvent(final InventoryMoveItemEvent inventoryMoveItemEvent) {
        if (!MFM.getInstance().getConfigManager().isHopperControlEnabled()) {
            return;
        }
        final Inventory destination = inventoryMoveItemEvent.getDestination();
        if (destination != null && destination.getHolder() != null) {
            if (destination.getHolder() instanceof Entity) {
                MFM.getInstance().getHopperManager().processHopper(MFM.getInstance().getHopperManager().add((Entity)destination.getHolder()));
            }
            if (destination.getHolder() instanceof Hopper) {
                MFM.getInstance().getHopperManager().processHopper(MFM.getInstance().getHopperManager().add((Hopper)destination.getHolder()));
            }
        }
        final Inventory source = inventoryMoveItemEvent.getSource();
        if (source != null && source.getHolder() != null) {
            if (source.getHolder() instanceof Entity) {
                MFM.getInstance().getHopperManager().processHopper(MFM.getInstance().getHopperManager().add((Entity)source.getHolder()));
            }
            if (source.getHolder() instanceof Hopper) {
                MFM.getInstance().getHopperManager().processHopper(MFM.getInstance().getHopperManager().add((Hopper)source.getHolder()));
            }
        }
    }
    
    @EventHandler(priority = EventPriority.MONITOR)
    public void ChunkUnloadEvent(final ChunkUnloadEvent chunkUnloadEvent) {
        if (!MFM.getInstance().getConfigManager().isHopperControlEnabled()) {
            return;
        }
        MFM.getInstance().getHopperManager().removeChunk(chunkUnloadEvent.getChunk());
    }
}
