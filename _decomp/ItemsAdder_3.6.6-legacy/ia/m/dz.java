// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.event.Cancellable;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.event.Event;

public class dZ extends ei
{
    final el sQ;
    
    public dZ(final el sq) {
        this.sQ = sq;
    }
    
    public dZ(final String s, final String s2, final int n, final int n2, final boolean b) {
        this(new el(s, s2, n, n2, b));
    }
    
    @Override
    public ep a(final Event event, final eL el, final ItemStack itemStack, final Player player) {
        return this.a(event, player, el, itemStack, player.getLocation().getBlock());
    }
    
    @Override
    public ep a(final Event event, final Block block, final eL el, final ItemStack itemStack, final Player player) {
        return this.a(event, player, el, itemStack, block);
    }
    
    @Override
    public ep a(final cu cu, final eL el, final ItemStack itemStack) {
        final Block block = cu.getBlock();
        final Player player = cu.getPlayer();
        if (block == null) {
            return ep.gu();
        }
        if (!this.sQ.ti.au(block)) {
            return ep.gu();
        }
        if (!rs.b(block, player)) {
            return ep.gu();
        }
        ((Cancellable)cu).setCancelled(true);
        rA.b(() -> this.sQ.at(block2), 5L);
        return ep.gv();
    }
    
    private ep a(final Event event, final Player player, final eL el, final ItemStack itemStack, final Block block) {
        if (block == null) {
            return ep.gu();
        }
        if (itemStack == null || itemStack.getType() == Material.AIR || rm.J(itemStack) || eT.J(itemStack)) {
            return ep.gu();
        }
        if (!rs.b(block, player)) {
            return ep.gu();
        }
        if (!this.sQ.ti.au(block)) {
            return ep.gu();
        }
        if (!rs.b(block, player)) {
            return ep.gu();
        }
        if (event instanceof Cancellable) {
            ((Cancellable)event).setCancelled(true);
        }
        this.sQ.at(block);
        if (this.sQ.tk > 0) {
            eT.a(itemStack, this.sQ.tk, player);
        }
        if (this.sQ.tl > 0) {
            rm.j(itemStack, this.sQ.tl);
        }
        return ep.gv();
    }
}
