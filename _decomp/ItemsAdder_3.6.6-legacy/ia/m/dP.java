// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import dev.lone.itemsadder.Main;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.event.Event;

public class dP extends ei
{
    final String su;
    final float sv;
    
    public dP(final String su, final float sv) {
        this.su = su;
        this.sv = sv;
    }
    
    @Override
    public ep a(final Event event, final eL el, final ItemStack itemStack, final Player player) {
        final float b = G.k().aV.b(player, this.su, 0.0f);
        final float n = b + this.sv;
        G.k().aV.a(player, this.su, n);
        G.k().aW.K(player);
        if (Main.Aw.cP("debug.huds.log-triggers")) {
            ru.dT("IncrementPlayerStatValue " + this.su + ": " + this.sv);
        }
        if (b != n) {
            return ep.gv();
        }
        return ep.gu();
    }
}
