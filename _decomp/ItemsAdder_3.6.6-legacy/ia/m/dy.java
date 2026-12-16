// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.event.Event;
import org.bukkit.potion.PotionEffectType;

public class dY extends ei
{
    public final PotionEffectType sP;
    
    public dY(final PotionEffectType sp) {
        this.sP = sp;
    }
    
    @Override
    public ep a(final Event event, final eL el, final ItemStack itemStack, final Player player) {
        if (player.hasPotionEffect(this.sP)) {
            player.removePotionEffect(this.sP);
            return ep.gv();
        }
        return ep.gu();
    }
}
