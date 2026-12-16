// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import dev.lone.itemsadder.Core.OtherPlugins.mmoitems.MmoItemsHook;
import org.bukkit.entity.Player;
import org.bukkit.event.Event;
import org.bukkit.inventory.ItemStack;

public class dL extends ei
{
    public final ItemStack sp;
    
    public dL(final ItemStack itemStack, final int amount) {
        (this.sp = itemStack.clone()).setAmount(amount);
    }
    
    @Override
    public ep a(final Event event, final eL el, final ItemStack itemStack, final Player player) {
        MmoItemsHook.injectMmoItem(this.sp);
        rm.d(player, this.sp);
        return ep.gv();
    }
}
