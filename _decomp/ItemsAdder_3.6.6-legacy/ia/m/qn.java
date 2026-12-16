// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.command.CommandSender;
import org.bukkit.event.player.PlayerCommandPreprocessEvent;
import org.bukkit.event.EventHandler;
import org.bukkit.event.server.ServerCommandEvent;
import org.bukkit.event.Listener;
import org.bukkit.plugin.Plugin;

public class qN implements U
{
    private final qH Sv;
    
    public qN(final Plugin plugin, final qH sv) {
        this.Sv = sv;
        sf.a((Listener)this, plugin);
    }
    
    public void nJ() {
        sf.a((Listener)this);
    }
    
    @EventHandler
    private void b(final ServerCommandEvent serverCommandEvent) {
        if (!this.Sv.St) {
            return;
        }
        if (serverCommandEvent.getCommand().equalsIgnoreCase("acceptprivacy")) {
            this.Sv.b(serverCommandEvent.getSender(), true);
            serverCommandEvent.setCancelled(true);
        }
        else if (serverCommandEvent.getCommand().equalsIgnoreCase("declineprivacy")) {
            this.Sv.b(serverCommandEvent.getSender(), false);
            serverCommandEvent.setCancelled(true);
        }
    }
    
    @EventHandler
    private void c(final PlayerCommandPreprocessEvent playerCommandPreprocessEvent) {
        if (!this.Sv.St) {
            return;
        }
        if (playerCommandPreprocessEvent.getMessage().equalsIgnoreCase("/acceptprivacy")) {
            this.Sv.b((CommandSender)playerCommandPreprocessEvent.getPlayer(), true);
            playerCommandPreprocessEvent.setCancelled(true);
        }
        else if (playerCommandPreprocessEvent.getMessage().equalsIgnoreCase("/declineprivacy")) {
            this.Sv.b((CommandSender)playerCommandPreprocessEvent.getPlayer(), false);
            playerCommandPreprocessEvent.setCancelled(true);
        }
    }
}
