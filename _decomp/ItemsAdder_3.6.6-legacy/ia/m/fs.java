// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.entity.Player;
import java.util.ArrayList;
import java.util.List;
import org.bukkit.inventory.ItemStack;
import org.bukkit.event.Event;
import org.bukkit.event.player.PlayerPickupItemEvent;
import org.bukkit.plugin.Plugin;
import org.bukkit.event.Listener;

public class fS implements Listener
{
    private final nH<?, ?> xZ;
    
    public fS(final Plugin plugin, final nH<?, ?> xz) {
        this.xZ = xz;
        G.k().aZ.a(new dr<Event>((Class<Event>)PlayerPickupItemEvent.class, (dv<Event>)this::c));
        sf.a((Listener)this, plugin);
    }
    
    @ds
    private void c(final PlayerPickupItemEvent playerPickupItemEvent, final eL el, final ItemStack itemStack) {
        final Player player = playerPickupItemEvent.getPlayer();
        if (this.xZ.MJ.containsKey(player)) {
            final List list = this.xZ.MJ.get(player);
            if (list != null && list.contains(el)) {
                return;
            }
        }
        ((List<eL>)this.xZ.MJ.computeIfAbsent(player, p0 -> new ArrayList())).add(el);
        if (R.ea) {
            nK.a(player, G.k().bC.o(el));
        }
        else if (R.eb) {
            nK.a(player, G.k().bC.p(el));
        }
    }
}
