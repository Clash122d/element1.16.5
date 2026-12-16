// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.event.Event;

public class dO extends ei
{
    public int qI;
    
    public dO(final int qi) {
        this.qI = 1;
        this.qI = qi;
    }
    
    @Override
    public ep a(final Event event, final eL el, final ItemStack itemStack, final Player player) {
        final int g = eT.G(itemStack);
        eT.h(itemStack, this.qI);
        return (g != eT.G(itemStack)) ? ep.gv() : ep.gu();
    }
}
