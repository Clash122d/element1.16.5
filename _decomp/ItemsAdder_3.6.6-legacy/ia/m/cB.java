// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import java.util.UUID;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.event.EventPriority;
import org.bukkit.entity.Wither;
import org.bukkit.entity.WitherSkull;
import org.bukkit.event.entity.ProjectileLaunchEvent;
import org.bukkit.event.entity.EntityDamageEvent$DamageCause;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.entity.Arrow;
import org.bukkit.entity.Player;
import me.libraryaddict.disguise.DisguiseAPI;
import org.bukkit.entity.EntityType;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.EventHandler;
import dev.lone.itemsadder.api.Events.ItemsAdderLoadDataEvent;
import java.util.Iterator;
import java.util.Map;
import org.bukkit.entity.Entity;
import org.bukkit.Location;
import org.bukkit.event.Listener;
import org.bukkit.plugin.Plugin;

public class cb implements U
{
    private final Plugin oh;
    private db oi;
    
    public cb(final Plugin oh) {
        sf.a((Listener)this, this.oh = oh);
    }
    
    public dc a(final bL bl, final Location location) {
        final dc b = dc.b(bl, location);
        db.qO.put(b.fC().getEntity().getUniqueId(), b);
        if (bl.nj) {
            db.qP.put(b.fC().getEntity().getUniqueId(), b);
        }
        return b;
    }
    
    public void a(final bL bl, final Entity entity) {
        final dc b = dc.b(bl, entity);
        db.qO.put(b.fC().getEntity().getUniqueId(), b);
        if (bl.nj) {
            db.qP.put(b.fC().getEntity().getUniqueId(), b);
        }
    }
    
    private void eM() {
        rA.a(p0 -> {
            db.qO.entrySet().iterator();
            final Iterator iterator;
            while (iterator.hasNext()) {
                final Map.Entry<K, dc> entry = iterator.next();
                if (!entry.getValue().fC().getEntity().isValid()) {
                    this.oi.C(entry.getValue().fC().getEntity());
                }
                else {
                    entry.getValue().fG();
                }
            }
        }, 0L, 10L);
    }
    
    @EventHandler
    private void a(final ItemsAdderLoadDataEvent itemsAdderLoadDataEvent) {
        this.oi = new db(this.oh);
        if (this.oi.qM) {
            this.oi.fy();
            this.oi.fB();
            this.eM();
        }
    }
    
    @EventHandler(ignoreCancelled = true)
    private void c(final EntityDamageByEntityEvent entityDamageByEntityEvent) {
        if (sf.g(entityDamageByEntityEvent)) {
            return;
        }
        final Entity damager = entityDamageByEntityEvent.getDamager();
        if (damager.getType() != EntityType.PLAYER && damager.getType() != EntityType.ARROW) {
            return;
        }
        if (entityDamageByEntityEvent.getEntity().getType() == EntityType.PLAYER) {
            return;
        }
        if (!DisguiseAPI.isDisguised(entityDamageByEntityEvent.getEntity())) {
            return;
        }
        if (!db.qO.containsKey(entityDamageByEntityEvent.getEntity().getUniqueId())) {
            return;
        }
        final dc dc = db.qO.get(entityDamageByEntityEvent.getEntity().getUniqueId());
        dc.e(entityDamageByEntityEvent.getFinalDamage());
        Player player = null;
        if (entityDamageByEntityEvent.getDamager().getType() == EntityType.PLAYER) {
            player = (Player)entityDamageByEntityEvent.getDamager();
        }
        else if (entityDamageByEntityEvent.getDamager().getType() == EntityType.ARROW) {
            final Arrow arrow = (Arrow)entityDamageByEntityEvent.getDamager();
            if (arrow.getShooter() instanceof Player) {
                player = (Player)arrow.getShooter();
            }
        }
        if (player == null) {
            return;
        }
        dc.fK();
    }
    
    @EventHandler(ignoreCancelled = true)
    private void a(final EntityDamageEvent entityDamageEvent) {
        if (entityDamageEvent.getEntity().getType() == EntityType.PLAYER) {
            return;
        }
        if (entityDamageEvent.getCause() == EntityDamageEvent$DamageCause.ENTITY_ATTACK || entityDamageEvent.getCause() == EntityDamageEvent$DamageCause.PROJECTILE) {
            return;
        }
        if (!DisguiseAPI.isDisguised(entityDamageEvent.getEntity())) {
            return;
        }
        if (!db.qO.containsKey(entityDamageEvent.getEntity().getUniqueId())) {
            return;
        }
        db.qO.get(entityDamageEvent.getEntity().getUniqueId()).e(entityDamageEvent.getFinalDamage());
    }
    
    @EventHandler(ignoreCancelled = true)
    private void b(final EntityDamageByEntityEvent entityDamageByEntityEvent) {
        if (sf.g(entityDamageByEntityEvent)) {
            return;
        }
        if (!DisguiseAPI.isDisguised(entityDamageByEntityEvent.getDamager())) {
            return;
        }
        if (!db.qO.containsKey(entityDamageByEntityEvent.getDamager().getUniqueId())) {
            return;
        }
        db.qO.get(entityDamageByEntityEvent.getDamager().getUniqueId()).fJ();
    }
    
    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    private void a(final ProjectileLaunchEvent projectileLaunchEvent) {
        if (!(projectileLaunchEvent.getEntity() instanceof WitherSkull)) {
            return;
        }
        final WitherSkull witherSkull = (WitherSkull)projectileLaunchEvent.getEntity();
        if (!(witherSkull.getShooter() instanceof Wither)) {
            return;
        }
        final Wither wither = (Wither)witherSkull.getShooter();
        if (!DisguiseAPI.isDisguised((Entity)wither)) {
            return;
        }
        if (!db.qO.containsKey(wither.getUniqueId())) {
            return;
        }
        db.qO.get(wither.getUniqueId()).fD().a(projectileLaunchEvent, witherSkull);
    }
}
