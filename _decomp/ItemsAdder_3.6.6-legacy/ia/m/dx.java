// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.potion.PotionEffect;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.event.Event;
import org.bukkit.potion.PotionEffectType;

public class dX extends ei
{
    public final PotionEffectType sL;
    public final int sM;
    public final int sN;
    public final boolean sO;
    
    public dX(final PotionEffectType sl, final int sm, final int sn, final boolean so) {
        this.sL = sl;
        this.sM = sm;
        this.sN = sn;
        this.sO = so;
    }
    
    @Override
    public ep a(final Event event, final eL el, final ItemStack itemStack, final Player player) {
        if (player.addPotionEffect(new PotionEffect(this.sL, this.sN, this.sM, this.sO))) {
            return ep.gv();
        }
        return ep.gu();
    }
}
