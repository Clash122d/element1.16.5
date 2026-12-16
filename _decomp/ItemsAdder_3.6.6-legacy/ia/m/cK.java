// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.block.BlockFace;
import org.bukkit.event.block.Action;
import org.bukkit.inventory.ItemStack;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.event.Event;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.Listener;
import org.bukkit.plugin.Plugin;

public class ck implements U
{
    private final Plugin oz;
    private final G oA;
    
    public ck(final Plugin oz, final G oa) {
        this.oz = oz;
        this.oA = oa;
        sf.a((Listener)this, oz);
        oa.aZ.a(new dr<Event>((Class<Event>)PlayerInteractEvent.class, (dv<Event>)this::e));
        oa.aZ.a(new dr<Event>((Class<Event>)BlockPlaceEvent.class, (dv<Event>)this::b));
    }
    
    @ds
    private void e(final PlayerInteractEvent playerInteractEvent, final eL el, final ItemStack itemStack) {
        if (playerInteractEvent.isCancelled()) {
            return;
        }
        if (rm.o(playerInteractEvent)) {
            return;
        }
        if (playerInteractEvent.getAction() != Action.RIGHT_CLICK_BLOCK) {
            return;
        }
        if (!el.uu.aJ("sapling")) {
            return;
        }
        final bO bo = (bO)el.uu.aK("sapling");
        playerInteractEvent.setCancelled(true);
        bo.a(itemStack, playerInteractEvent.getPlayer(), playerInteractEvent.getClickedBlock().getRelative(BlockFace.UP));
    }
    
    @ds
    private void b(final BlockPlaceEvent blockPlaceEvent, final eL el, final ItemStack itemStack) {
        if (blockPlaceEvent.isCancelled()) {
            return;
        }
        if (!el.uu.aJ("sapling")) {
            return;
        }
        final bO bo = (bO)el.uu.aK("sapling");
        blockPlaceEvent.setCancelled(true);
        bo.a(itemStack, blockPlaceEvent.getPlayer(), blockPlaceEvent.getBlockPlaced().getLocation().getBlock());
    }
}
