// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.event.block.BlockDropItemEvent;
import org.bukkit.event.block.BlockFromToEvent;
import org.bukkit.event.player.PlayerBucketEmptyEvent;
import org.bukkit.event.block.BlockPlaceEvent;
import java.util.Iterator;
import org.bukkit.block.Block;
import dev.lone.itemsadder.Main;
import org.bukkit.block.data.type.Tripwire;
import org.bukkit.event.block.BlockPhysicsEvent;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.Material;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.Listener;
import org.bukkit.plugin.Plugin;
import org.bukkit.entity.Player;
import java.util.WeakHashMap;

public final class cU implements U
{
    WeakHashMap<Player, Long> qw;
    
    public cU() {
        this.qw = new WeakHashMap<Player, Long>();
    }
    
    public void register(final Plugin plugin) {
        sf.a((Listener)this, plugin);
        if (iY.FW) {
            try {
                sf.a((Listener)new cV(), plugin);
            }
            catch (final Throwable t) {
                ru.b("Failed to register Paper event listener for tripwires.", t);
            }
        }
    }
    
    @EventHandler(ignoreCancelled = true, priority = EventPriority.MONITOR)
    private void h(final PlayerInteractEvent playerInteractEvent) {
        if (playerInteractEvent.getAction() == Action.PHYSICAL) {
            if (playerInteractEvent.getClickedBlock().getType() != Material.TRIPWIRE) {
                return;
            }
            playerInteractEvent.setCancelled(true);
        }
    }
    
    @EventHandler(priority = EventPriority.MONITOR)
    private void d(final BlockPhysicsEvent blockPhysicsEvent) {
        final Block block = blockPhysicsEvent.getBlock();
        if (block.getType() == Material.TRIPWIRE) {
            final Material type = blockPhysicsEvent.getSourceBlock().getType();
            blockPhysicsEvent.setCancelled(true);
            final di b = G.k().b(block);
            if (b.isCustomBlock(block)) {
                final eJ r = G.k().r(b.W(block));
                if (r == null) {
                    return;
                }
                block.getType();
                if (type == Material.NOTE_BLOCK) {
                    rA.b(() -> {
                        if (block2.getType() == material && ej.getNamespacedID().equals(di.W(block2))) {
                            ej.f(block2, false);
                        }
                    }, 5L);
                }
                else {
                    r.f(block, false);
                }
            }
            else if (((Tripwire)block.getBlockData()).isAttached() || type == Material.TRIPWIRE_HOOK) {
                kY.ku().d(block, Material.AIR);
                rA.b(() -> {
                    rs.a(block3.getLocation(), 10).iterator();
                    final Iterator iterator;
                    while (iterator.hasNext()) {
                        final Player player = iterator.next();
                        if (!this.qw.containsKey(player) || (this.qw.containsKey(player) && System.currentTimeMillis() - this.qw.get(player) > 1000L)) {
                            ru.n(player, Main.Ax.dR("tripwires-disabled"));
                        }
                        this.qw.put(player, System.currentTimeMillis());
                    }
                }, 2L);
            }
            else {
                kY.ku().d(block, Material.TRIPWIRE);
                rA.b(() -> {
                    rs.a(block4.getLocation(), 32).iterator();
                    final Iterator iterator2;
                    while (iterator2.hasNext()) {
                        iterator2.next().sendBlockChange(block4.getLocation(), cG.pF);
                    }
                }, 2L);
            }
        }
    }
    
    @EventHandler(ignoreCancelled = true, priority = EventPriority.MONITOR)
    private void g(final BlockPlaceEvent blockPlaceEvent) {
        if (sf.j(blockPlaceEvent)) {
            return;
        }
        if (blockPlaceEvent.getBlock().getType() == Material.TRIPWIRE) {
            blockPlaceEvent.setCancelled(true);
            rm.av(blockPlaceEvent.getItemInHand());
            rA.b(() -> {
                block.setBlockData(cG.pF, false);
                cv.k(block);
            }, 2L);
        }
    }
    
    @EventHandler(ignoreCancelled = true, priority = EventPriority.MONITOR)
    public void b(final PlayerBucketEmptyEvent playerBucketEmptyEvent) {
        final Block block = playerBucketEmptyEvent.getBlock();
        if (G.k().b(block).isCustomBlock(block)) {
            playerBucketEmptyEvent.setCancelled(true);
        }
    }
    
    @EventHandler(ignoreCancelled = true, priority = EventPriority.MONITOR)
    public void a(final BlockFromToEvent blockFromToEvent) {
        if (blockFromToEvent.getToBlock().getType() == Material.TRIPWIRE) {
            blockFromToEvent.setCancelled(true);
        }
    }
    
    @EventHandler(ignoreCancelled = true, priority = EventPriority.MONITOR)
    public void a(final BlockDropItemEvent blockDropItemEvent) {
        if (blockDropItemEvent.getItems().size() > 0 && blockDropItemEvent.getBlockState().getType() == Material.TRIPWIRE) {
            final Block block = blockDropItemEvent.getBlock();
            if (G.k().b(block).isCustomBlock(block)) {
                blockDropItemEvent.getItems().clear();
                blockDropItemEvent.setCancelled(true);
            }
        }
    }
}
