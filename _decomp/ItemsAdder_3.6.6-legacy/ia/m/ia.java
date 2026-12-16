// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.ChatColor;
import org.bukkit.event.player.PlayerRespawnEvent;
import org.bukkit.event.EventHandler;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.event.Listener;
import org.bukkit.plugin.Plugin;
import org.bukkit.inventory.ItemStack;
import java.util.HashMap;

public class iA implements U
{
    final HashMap<String, ItemStack> DL;
    
    public iA(final Plugin plugin) {
        this.DL = new HashMap<String, ItemStack>();
        sf.a((Listener)this, plugin);
    }
    
    @EventHandler
    public void b(final PlayerDeathEvent playerDeathEvent) {
        this.DL.put(playerDeathEvent.getEntity().getName(), iz.C(playerDeathEvent.getEntity().getLocation()));
    }
    
    @EventHandler
    public void c(final PlayerRespawnEvent playerRespawnEvent) {
        if (!this.DL.containsKey(playerRespawnEvent.getPlayer().getName())) {
            return;
        }
        final ItemStack itemStack = this.DL.get(playerRespawnEvent.getPlayer().getName());
        this.DL.remove(playerRespawnEvent.getPlayer().getName());
        rm.j(itemStack, ChatColor.WHITE + playerRespawnEvent.getPlayer().getName());
        rm.d(playerRespawnEvent.getPlayer(), itemStack);
    }
}
