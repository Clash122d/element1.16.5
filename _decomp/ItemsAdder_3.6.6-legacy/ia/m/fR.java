// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.plugin.Plugin;
import org.bukkit.event.Listener;

public class fR implements Listener
{
    public fR(final Plugin plugin) {
        sf.a((Listener)this, plugin);
    }
    
    @EventHandler(ignoreCancelled = true, priority = EventPriority.MONITOR)
    public void c(final PlayerJoinEvent playerJoinEvent) {
        nK.br(playerJoinEvent.getPlayer());
    }
}
