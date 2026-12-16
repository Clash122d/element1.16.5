// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.event.block.Action;
import org.bukkit.Location;
import org.bukkit.util.Vector;
import org.bukkit.inventory.ItemStack;
import org.bukkit.event.player.PlayerItemConsumeEvent;
import org.bukkit.event.Event;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.Listener;
import org.bukkit.plugin.Plugin;

public class cn implements U
{
    private final Plugin oD;
    private final G oE;
    
    public cn(final Plugin od, final G oe) {
        this.oD = od;
        this.oE = oe;
        sf.a((Listener)this, od);
        oe.aZ.a(new dr<Event>((Class<Event>)PlayerInteractEvent.class, (dv<Event>)this::e));
        oe.aZ.a(new dr<Event>((Class<Event>)PlayerItemConsumeEvent.class, (dv<Event>)this::a));
    }
    
    @ds
    private void a(final PlayerItemConsumeEvent playerItemConsumeEvent, final eL el, final ItemStack itemStack) {
        if (!el.uu.aJ("spawn_egg")) {
            return;
        }
        final bP bp = (bP)el.uu.aK("spawn_egg");
        playerItemConsumeEvent.setCancelled(true);
        final Location add = playerItemConsumeEvent.getPlayer().getLocation().clone().add(playerItemConsumeEvent.getPlayer().getLocation().clone().getDirection().multiply(2).add(new Vector(0, 2, 0)));
        if (bp.eA()) {
            G.k().bt.a(bp.ez(), add);
        }
        else {
            add.getWorld().spawnEntity(add, bp.gX);
        }
        rm.av(playerItemConsumeEvent.getItem());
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
        if (!el.uu.aJ("spawn_egg")) {
            return;
        }
        final bP bp = (bP)el.uu.aK("spawn_egg");
        playerInteractEvent.setCancelled(true);
        final Location add = playerInteractEvent.getClickedBlock().getLocation().clone().add(0.0, 2.0, 0.0);
        if (bp.eA()) {
            G.k().bt.a(bp.ez(), add);
        }
        else {
            add.getWorld().spawnEntity(add, bp.gX);
        }
        rm.av(playerInteractEvent.getItem());
    }
}
