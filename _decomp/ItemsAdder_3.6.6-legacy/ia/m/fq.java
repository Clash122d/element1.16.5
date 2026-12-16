// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import java.util.ArrayList;
import java.util.List;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.event.Event;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.plugin.Plugin;
import org.bukkit.event.Listener;

public class fQ implements Listener
{
    private final nH<?, ?> xY;
    
    public fQ(final Plugin plugin, final nH<?, ?> xy) {
        this.xY = xy;
        G.k().aZ.a(new dr<Event>((Class<Event>)InventoryClickEvent.class, (dv<Event>)this::f));
        sf.a((Listener)this, plugin);
    }
    
    @ds
    private void f(final InventoryClickEvent inventoryClickEvent, final eL el, final ItemStack itemStack) {
        if (!(inventoryClickEvent.getWhoClicked() instanceof Player)) {
            return;
        }
        final Player key = (Player)inventoryClickEvent.getWhoClicked();
        if (this.xY.MJ.containsKey(key)) {
            final List list = this.xY.MJ.get(key);
            if (list != null && list.contains(el)) {
                return;
            }
        }
        ((List<eL>)this.xY.MJ.computeIfAbsent(key, p0 -> new ArrayList())).add(el);
        if (R.ec) {
            nK.a(key, G.k().bC.o(el));
        }
        else if (R.ed) {
            nK.a(key, G.k().bC.p(el));
        }
    }
}
