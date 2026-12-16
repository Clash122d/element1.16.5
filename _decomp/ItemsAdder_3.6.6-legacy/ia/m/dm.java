// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import java.util.List;
import java.util.Iterator;
import org.bukkit.Location;
import java.util.ArrayList;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.event.Event;
import org.bukkit.Material;
import org.bukkit.util.Vector;

public class dM extends ei
{
    public final Vector sq;
    public final Material sr;
    public final int ss;
    
    public dM(final Material sr, final int n, final int n2, final int n3, final int ss) {
        this.sr = sr;
        this.ss = ss;
        this.sq = new Vector(n, n2, n3);
    }
    
    @Override
    public ep a(final Event event, final eL el, final ItemStack itemStack, final Player player) {
        if (!iY.Gd) {
            return ep.gu();
        }
        final Location location = player.getLocation();
        final int blockX = location.getBlockX();
        final int blockY = location.getBlockY();
        final int blockZ = location.getBlockZ();
        final ArrayList list = new ArrayList();
    Label_0342:
        for (double n = blockX - this.sq.getX(); n <= blockX + this.sq.getX(); ++n) {
            for (double n2 = blockZ - this.sq.getZ(); n2 <= blockZ + this.sq.getZ(); ++n2) {
                for (double n3 = blockY - this.sq.getY(); n3 < blockY + this.sq.getY(); ++n3) {
                    if ((blockX - n) * (blockX - n) + (blockZ - n2) * (blockZ - n2) + (blockY - n3) * (blockY - n3) < this.sq.getX() * this.sq.getX()) {
                        final Location location2 = new Location(location.getWorld(), n, n3 + 2.0, n2);
                        if (location2.getBlock().getType() == this.sr) {
                            final Location clone = location2.clone();
                            clone.setX(clone.getX() + 0.5);
                            clone.setZ(clone.getZ() + 0.5);
                            if (list.size() > 100) {
                                break Label_0342;
                            }
                            list.add(kL.ks().F(clone));
                        }
                    }
                }
            }
        }
        if (list.size() > 0) {
            rA.a(() -> {
                list2.iterator();
                final Iterator iterator;
                while (iterator.hasNext()) {
                    final Integer n4 = iterator.next();
                    rs.J(location3).iterator();
                    final Iterator iterator2;
                    while (iterator2.hasNext()) {
                        kL.ks().e(iterator2.next(), n4);
                    }
                }
                return;
            }, (long)this.ss);
            return ep.gv();
        }
        return ep.gu();
    }
}
