// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import dev.lone.itemsadder.Core.OtherPlugins.mmoitems.MmoItemsHook;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.entity.Player;
import org.bukkit.event.Event;
import org.bukkit.inventory.ItemStack;

public class dH extends ei
{
    public final ItemStack item;
    public final double sg;
    public final int sh;
    public final int si;
    
    public dH(final ItemStack item, final double sg, final int sh, final int si) {
        this.item = item;
        this.sg = sg;
        this.sh = sh;
        this.si = si;
    }
    
    @Override
    public ep a(final Event event, final eL el, final ItemStack itemStack, final Player player) {
        return this.w(player.getEyeLocation());
    }
    
    @Override
    public ep a(final BlockBreakEvent blockBreakEvent, final eL el, final ItemStack itemStack) {
        return this.e(blockBreakEvent.getBlock(), true);
    }
    
    @Override
    public ep b(final eB eb, final eL el, final ItemStack itemStack) {
        return this.e(eb.tK.getLocation().getBlock(), false);
    }
    
    @Override
    public ep a(final cu cu, final eL el, final ItemStack itemStack) {
        return this.e(cu.getBlock(), false);
    }
    
    private ep e(final Block block, final boolean b) {
        if (b && block.getType().getHardness() == 0.0f) {
            return ep.gu();
        }
        if (block.getType() == Material.CHEST || block.getType() == Material.TRAPPED_CHEST || block.getType() == Material.ENDER_CHEST) {
            return ep.gu();
        }
        return this.w(block.getLocation());
    }
    
    private ep w(final Location location) {
        if (this.sg != 100.0 && Math.random() * 100.0 > this.sg) {
            return ep.gu();
        }
        final ItemStack clone = this.item.clone();
        MmoItemsHook.injectMmoItem(clone);
        clone.setAmount(rL.a(this.sh, this.si));
        rR.a(location, clone);
        return ep.gv();
    }
}
