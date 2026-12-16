// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.event.Event;

public class dD extends ei
{
    public int qI;
    
    public dD(final int qi) {
        this.qI = 1;
        this.qI = qi;
    }
    
    @Override
    public ep a(final Event event, final eL el, final ItemStack itemStack, final Player player) {
        final short durability = itemStack.getDurability();
        eT.a(itemStack, this.qI, player, false, true);
        if (itemStack.getDurability() == durability) {
            return ep.l(itemStack);
        }
        return ep.gv();
    }
}
