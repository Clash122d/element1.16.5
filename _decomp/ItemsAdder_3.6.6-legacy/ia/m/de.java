// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import dev.lone.itemsadder.Main;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.event.Event;

public class dE extends ei
{
    final String sa;
    final float sb;
    
    public dE(final String sa, final float sb) {
        this.sa = sa;
        this.sb = sb;
    }
    
    @Override
    public ep a(final Event event, final eL el, final ItemStack itemStack, final Player player) {
        G.k().aV.a(player, this.sa, G.k().aV.b(player, this.sa, 0.0f) - this.sb);
        if (Main.Aw.cP("debug.huds.log-triggers")) {
            ru.dT("DecrementPlayerStatValue " + this.sa + ": " + this.sb);
        }
        return ep.gv();
    }
}
