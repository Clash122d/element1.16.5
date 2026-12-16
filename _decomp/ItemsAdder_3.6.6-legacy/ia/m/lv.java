// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.inventory.ItemStack;
import org.bukkit.Material;
import lonelibs.net.kyori.adventure.text.Component;
import org.bukkit.entity.Player;

public interface lV
{
    void l(final Player p0, final String p1);
    
    void b(final Player p0, final Component p1);
    
    int aX(final Player p0);
    
    String E(final Material p0);
    
    default String af(final ItemStack itemStack) {
        return this.E(itemStack.getType());
    }
}
