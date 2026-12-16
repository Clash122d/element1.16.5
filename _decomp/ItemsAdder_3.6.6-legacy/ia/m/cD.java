// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.block.Block;
import org.bukkit.block.Jukebox;
import org.bukkit.event.inventory.InventoryType;
import org.bukkit.event.inventory.InventoryMoveItemEvent;

class cd implements U
{
    final /* synthetic */ cc ol;
    
    cd(final cc ol) {
        this.ol = ol;
    }
    
    @EventHandler(ignoreCancelled = true, priority = EventPriority.HIGHEST)
    private void a(final InventoryMoveItemEvent inventoryMoveItemEvent) {
        if (inventoryMoveItemEvent.getDestination().getType() == InventoryType.JUKEBOX) {
            final Block block = ((Jukebox)inventoryMoveItemEvent.getDestination().getHolder()).getBlock();
            final di b = G.k().b(block);
            if (b.X(block) != null) {
                this.ol.a(block, b);
            }
        }
    }
}
