// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.event.player.PlayerRespawnEvent;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import java.util.Iterator;
import org.bukkit.entity.Player;
import java.util.ArrayList;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.event.Listener;
import org.bukkit.plugin.Plugin;
import org.bukkit.inventory.ItemStack;
import java.util.List;
import java.util.UUID;
import java.util.HashMap;

public class bY implements U
{
    HashMap<UUID, List<ItemStack>> od;
    
    public bY(final Plugin plugin, final G g) {
        this.od = new HashMap<UUID, List<ItemStack>>();
        sf.a((Listener)this, plugin);
    }
    
    @EventHandler(priority = EventPriority.LOWEST)
    private void b(final PlayerDeathEvent playerDeathEvent) {
        final G k = G.k();
        final Player entity = playerDeathEvent.getEntity();
        this.od.remove(entity.getUniqueId());
        final Iterator iterator = playerDeathEvent.getDrops().iterator();
        while (iterator.hasNext()) {
            final ItemStack itemStack = (ItemStack)iterator.next();
            final eL c = k.c(itemStack);
            if (c != null && c.uu.aJ("keep_on_death")) {
                iterator.remove();
                this.od.computeIfAbsent(entity.getUniqueId(), p0 -> new ArrayList()).add(itemStack);
            }
        }
    }
    
    @EventHandler(priority = EventPriority.MONITOR)
    private void b(final PlayerRespawnEvent playerRespawnEvent) {
        final Player player = playerRespawnEvent.getPlayer();
        final List list = this.od.get(player.getUniqueId());
        if (list != null) {
            final Iterator iterator = list.iterator();
            while (iterator.hasNext()) {
                if (player.getInventory().contains((ItemStack)iterator.next())) {
                    iterator.remove();
                }
            }
            final Iterator iterator2 = list.iterator();
            while (iterator2.hasNext()) {
                final ItemStack itemStack = (ItemStack)iterator2.next();
                iterator2.remove();
                rm.d(player, itemStack);
            }
        }
        this.od.remove(player.getUniqueId());
    }
}
