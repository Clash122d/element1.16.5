// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.event.Event;

public class dK extends ei
{
    public final int sn;
    public final float so;
    
    public dK(final int sn, final float so) {
        this.sn = sn;
        this.so = so;
    }
    
    @Override
    public ep a(final Event event, final eL el, final ItemStack itemStack, final Player player) {
        final int foodLevel = player.getFoodLevel();
        final float saturation = player.getSaturation();
        final int min = Math.min(foodLevel + this.sn, 20);
        final float min2 = Math.min(saturation + this.so, (float)min);
        player.setFoodLevel(min);
        player.setSaturation(min2);
        if (foodLevel == min && saturation == min2) {
            return ep.gu();
        }
        return ep.gv();
    }
}
