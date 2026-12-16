// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import java.util.Locale;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;
import org.bukkit.entity.Player;

public final class lW
{
    private final lV Lm;
    public static lW Ln;
    
    lW() {
        this.Lm = iR.l(lV.class);
    }
    
    private static lW kD() {
        if (lW.Ln == null) {
            lW.Ln = new lW();
        }
        return lW.Ln;
    }
    
    public static lV kE() {
        return kD().Lm;
    }
    
    public static void b(final Player player, final ItemStack itemStack, final int n) {
        a(player, itemStack, n, kE().aX(player));
    }
    
    public static void a(final Player player, ItemStack itemStack, final int n, final int n2) {
        if (itemStack == null) {
            itemStack = new ItemStack(Material.AIR);
        }
        nr nr;
        if (iY.Gd) {
            nr = new ns();
        }
        else {
            nr = new nr();
        }
        nr.R(n2);
        nr.ag(itemStack);
        nr.S(n);
        nr.bk(player);
    }
    
    public static Material bS(final String s) {
        try {
            return Material.getMaterial(s.toUpperCase(Locale.ROOT));
        }
        catch (final Throwable t) {
            return null;
        }
    }
}
