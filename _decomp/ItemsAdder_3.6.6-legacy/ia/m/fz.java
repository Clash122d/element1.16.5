// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.event.EventHandler;
import org.bukkit.block.BlockState;
import org.bukkit.block.Furnace;
import org.bukkit.event.inventory.FurnaceStartSmeltEvent;
import org.bukkit.plugin.Plugin;
import dev.lone.itemsadder.Main;
import org.bukkit.event.Listener;

public class fZ implements Listener
{
    public fZ() {
        sf.b((Listener)this, (Plugin)Main.iU());
    }
    
    @EventHandler
    private void a(final FurnaceStartSmeltEvent furnaceStartSmeltEvent) {
        final fW z = G.k().bE.Z(furnaceStartSmeltEvent.getSource());
        if (z == null) {
            return;
        }
        if (!jr.aW(furnaceStartSmeltEvent.getBlock())) {
            return;
        }
        final BlockState state = furnaceStartSmeltEvent.getBlock().getState();
        if (state instanceof Furnace) {
            furnaceStartSmeltEvent.setTotalCookTime(z.yi);
            nK.ll().a((Furnace)state);
        }
    }
}
