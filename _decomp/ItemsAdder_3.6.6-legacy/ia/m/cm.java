// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.block.Block;
import com.destroystokyo.paper.event.block.BlockDestroyEvent;
import org.bukkit.event.Listener;

public class cm implements Listener
{
    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    private void a(final BlockDestroyEvent blockDestroyEvent) {
        final Block block = blockDestroyEvent.getBlock();
        if (eZ.aC(block)) {
            final di b = G.k().b(block);
            final String y = b.Y(block);
            if (y == null) {
                return;
            }
            final eZ ez = G.k().a(eZ.class, y);
            if (ez == null) {
                return;
            }
            blockDestroyEvent.setCancelled(true);
            if (ra.bv(block)) {
                ez.y(block.getLocation());
            }
            else {
                rR.a(block.getLocation(), ez.clone().clone());
            }
            b.a(block, true, true);
        }
    }
}
