// 
// Decompiled by Procyon v0.6.0
// 

package wgextender.features.regionprotect.regionbased;

import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.block.BlockExplodeEvent;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import java.util.Iterator;
import org.bukkit.Location;
import java.util.function.Predicate;
import org.bukkit.block.Block;
import wgextender.utils.WGRegionUtils;
import org.bukkit.event.entity.EntityExplodeEvent;
import org.bukkit.entity.TNTPrimed;
import org.bukkit.entity.Player;
import org.bukkit.entity.Entity;
import wgextender.Config;
import org.bukkit.event.Listener;

public class Explode implements Listener
{
    protected final Config config;
    
    public Explode(final Config config) {
        this.config = config;
    }
    
    protected static Player findExplosionSource(final Entity exploded) {
        if (exploded instanceof final TNTPrimed tntPrimed) {
            final Entity source = tntPrimed.getSource();
            if (source instanceof final Player player) {
                return player;
            }
        }
        return null;
    }
    
    @EventHandler(priority = EventPriority.LOW, ignoreCancelled = true)
    public void onEntityExplode(final EntityExplodeEvent event) {
        if (!this.config.checkExplosionBlockDamage) {
            return;
        }
        final Player source = findExplosionSource(event.getEntity());
        Predicate<Location> shouldProtectBlockPredicate = null;
        if (source != null) {
            final boolean canBypass = WGRegionUtils.canBypassProtection(source);
            shouldProtectBlockPredicate = (location -> !canBypass && !WGRegionUtils.canBuild(source, location));
        }
        else {
            shouldProtectBlockPredicate = WGRegionUtils::isInWGRegion;
        }
        final Iterator<Block> it = event.blockList().iterator();
        while (it.hasNext()) {
            if (shouldProtectBlockPredicate.test(it.next().getLocation())) {
                it.remove();
            }
        }
    }
    
    @EventHandler(priority = EventPriority.LOW, ignoreCancelled = true)
    public void onBlockExplode(final BlockExplodeEvent event) {
        if (!this.config.checkExplosionBlockDamage) {
            return;
        }
        final Iterator<Block> it = event.blockList().iterator();
        while (it.hasNext()) {
            if (WGRegionUtils.isInWGRegion(it.next().getLocation())) {
                it.remove();
            }
        }
    }
    
    @EventHandler(priority = EventPriority.LOW, ignoreCancelled = true)
    public void onEntityDamageByExplosion(final EntityDamageEvent e) {
        if (!this.config.checkExplosionEntityDamage) {
            return;
        }
        if (e.getCause() == EntityDamageEvent.DamageCause.BLOCK_EXPLOSION || e.getCause() == EntityDamageEvent.DamageCause.ENTITY_EXPLOSION) {
            final Location locaiton = e.getEntity().getLocation();
            if (WGRegionUtils.isInWGRegion(locaiton)) {
                if (e instanceof final EntityDamageByEntityEvent entityDamageByEntityEvent) {
                    final Player source = findExplosionSource(entityDamageByEntityEvent.getDamager());
                    if (source == null || (!WGRegionUtils.canBypassProtection(source) && !WGRegionUtils.canBuild(source, locaiton))) {
                        e.setCancelled(true);
                    }
                }
                else {
                    e.setCancelled(true);
                }
            }
        }
    }
}
