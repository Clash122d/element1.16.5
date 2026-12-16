// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.block.Block;
import org.bukkit.Material;
import com.destroystokyo.paper.event.block.BlockDestroyEvent;
import org.bukkit.event.Listener;

public class cV implements Listener
{
    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    private void a(final BlockDestroyEvent blockDestroyEvent) {
        final Block block = blockDestroyEvent.getBlock();
        if (block.getType() == Material.TRIPWIRE) {
            final String w = G.k().b(block).W(block);
            if (w != null) {
                if (G.k().r(w) == null) {
                    return;
                }
                blockDestroyEvent.setCancelled(true);
                rA.b(() -> ej.aw(block2), 1L);
            }
        }
    }
}
