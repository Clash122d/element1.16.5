// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.Location;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.EventHandler;
import org.bukkit.inventory.ItemStack;
import org.bukkit.SoundCategory;
import dev.lone.LoneLibs.chat.Comp;
import dev.lone.itemsadder.Main;
import org.bukkit.block.Jukebox;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.PlayerInteractEvent;
import java.util.Iterator;
import org.bukkit.Material;
import org.bukkit.Particle;
import org.bukkit.event.Listener;
import org.bukkit.plugin.Plugin;
import org.bukkit.block.Block;
import java.util.concurrent.ConcurrentHashMap;

public class cc implements U
{
    private final ConcurrentHashMap<Block, Integer> oj;
    cd ok;
    
    public cc(final Plugin plugin) {
        this.oj = new ConcurrentHashMap<Block, Integer>();
        sf.a((Listener)this, plugin);
        if (iY.Gl) {
            sf.a((Listener)(this.ok = new cd(this)), plugin);
        }
        rA.a(p0 -> {
            this.oj.keySet().iterator();
            final Iterator iterator;
            while (iterator.hasNext()) {
                final Block key = iterator.next();
                if (rs.by(key)) {
                    key.getWorld().spawnParticle(Particle.NOTE, rs.bx(key), 1);
                    if (key.getType() != Material.JUKEBOX) {
                        rA.d(() -> this.h(block));
                    }
                    else {
                        continue;
                    }
                }
                else {
                    this.oj.remove(key);
                }
            }
        }, 20L, 20L);
    }
    
    @Override
    public void unregister() {
        super.unregister();
        U.a(this.ok);
    }
    
    @EventHandler
    private void a(final PlayerInteractEvent playerInteractEvent) {
        if (rm.o(playerInteractEvent)) {
            return;
        }
        final Block clickedBlock = playerInteractEvent.getClickedBlock();
        if (playerInteractEvent.getAction() != Action.RIGHT_CLICK_BLOCK || clickedBlock.getType() != Material.JUKEBOX) {
            return;
        }
        final Jukebox jukebox = (Jukebox)clickedBlock.getState();
        if (jukebox.isPlaying() || jukebox.getRecord().getType() != Material.AIR) {
            return;
        }
        final di b = G.k().b(clickedBlock);
        if (b.X(clickedBlock) == null) {
            if (!eL.isCustomItem(playerInteractEvent.getItem())) {
                return;
            }
            final eL c = G.k().c(playerInteractEvent.getItem());
            if (c != null) {
                if (!c.uu.aJ("music_disc")) {
                    return;
                }
                final bN bn = (bN)c.uu.aK("music_disc");
                if (bn.nA == null) {
                    return;
                }
                final ItemStack clone = playerInteractEvent.getItem().clone();
                clone.setAmount(1);
                jf.jQ().a(playerInteractEvent.getPlayer(), Comp.componentToNms(Comp.text(Main.Ax.dR("now-playing").replace("{value}", rL.f(bn.nz)))));
                b.a(clickedBlock, clone);
                b.a(clickedBlock, bn.nA);
                rK.a(clickedBlock.getLocation(), bn.nA, SoundCategory.RECORDS, 1.0f, 1.0f);
                rm.bI(playerInteractEvent.getPlayer());
                this.oj.put(clickedBlock, -1);
            }
        }
        else {
            this.a(clickedBlock, b);
        }
    }
    
    @EventHandler(ignoreCancelled = true)
    private void a(final BlockBreakEvent blockBreakEvent) {
        if (sf.g(blockBreakEvent)) {
            return;
        }
        if (blockBreakEvent.getBlock().getType() != Material.JUKEBOX) {
            return;
        }
        this.h(blockBreakEvent.getBlock());
    }
    
    private void h(final Block block) {
        this.a(block, G.k().b(block));
    }
    
    private void a(final Block key, final di di) {
        final String x = di.X(key);
        if (x == null) {
            return;
        }
        rK.a(key.getLocation(), SoundCategory.RECORDS, x);
        final ItemStack t = di.T(key);
        if (t == null) {
            ru.dV("Failed to drop custom music disc from jukebox: " + rs.K(key.getLocation()));
        }
        else {
            final Location bx = rs.bx(key);
            bx.subtract(0.5, 0.0, 0.5);
            key.getWorld().dropItemNaturally(bx, t);
            di.ae(key);
        }
        this.oj.remove(key);
    }
}
