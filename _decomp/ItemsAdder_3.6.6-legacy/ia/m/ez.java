// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.Location;
import java.util.Iterator;
import org.bukkit.inventory.ItemStack;
import org.bukkit.block.Block;
import java.util.ArrayList;
import java.util.List;
import org.bukkit.Material;

public class eZ extends eL
{
    public final Material vx;
    public final List<fm> vy;
    
    public eZ(final boolean b, final rd rd, final String s, final String s2, final Material material, final Material vx) {
        super(b, rd, s, s2, material);
        this.vx = vx;
        this.vy = new ArrayList<fm>();
    }
    
    public List<fm> hl() {
        return this.vy;
    }
    
    public fm a(final fm fm) {
        this.vy.add(fm);
        return fm;
    }
    
    public void aB(final Block block) {
        block.setType(this.vx);
    }
    
    public List<ItemStack> S(final ItemStack itemStack) {
        final ArrayList list = new ArrayList();
        for (final fm fm : this.vy) {
            if (!fm.hM()) {
                continue;
            }
            list.add(fm.d(itemStack, true));
        }
        return list;
    }
    
    public void b(final ItemStack itemStack, final Location location) {
        for (final fm fm : this.vy) {
            if (!fm.hM()) {
                continue;
            }
            rR.a(location, fm.d(itemStack, true));
        }
    }
    
    public void y(final Location location) {
        for (final fm fm : this.vy) {
            if (!fm.hM()) {
                continue;
            }
            rR.a(location, fm.K(true));
        }
    }
    
    public static boolean aC(final Block block) {
        return block != null && (block.getType() == Material.BEETROOTS || block.getType() == Material.CARROTS || block.getType() == Material.NETHER_WART || block.getType() == Material.POTATOES || block.getType() == Material.SWEET_BERRY_BUSH || block.getType() == Material.WHEAT);
    }
}
