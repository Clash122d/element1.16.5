// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.event.Event;

public class dC extends ei
{
    public final int rZ;
    
    public dC(final int rz) {
        this.rZ = rz;
    }
    
    @Override
    public ep a(final Event event, final eL el, final ItemStack itemStack, final Player player) {
        rm.j(itemStack, this.rZ);
        return ep.gv();
    }
}
