// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.projectiles.ProjectileSource;
import org.bukkit.entity.Entity;
import org.bukkit.event.entity.ProjectileLaunchEvent;
import org.bukkit.event.Event;
import org.bukkit.entity.EntityType;
import org.bukkit.event.entity.EntityShootBowEvent;
import org.bukkit.metadata.FixedMetadataValue;
import dev.lone.itemsadder.Main;
import org.bukkit.entity.ArmorStand;
import org.bukkit.event.entity.ProjectileHitEvent;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.metadata.MetadataValue;
import org.bukkit.event.player.PlayerPickupItemEvent;
import org.bukkit.event.Listener;
import org.bukkit.plugin.Plugin;

public class iB implements U
{
    private final Plugin DM;
    
    public iB(final Plugin dm) {
        sf.a((Listener)this, this.DM = dm);
    }
    
    @EventHandler(ignoreCancelled = true, priority = EventPriority.LOWEST)
    void b(final PlayerPickupItemEvent playerPickupItemEvent) {
        if (!playerPickupItemEvent.getItem().hasMetadata("IAProjectileNamespacedID")) {
            return;
        }
        final eL n = G.k().n(playerPickupItemEvent.getItem().getMetadata("IAProjectileNamespacedID").get(0).asString());
        if (n == null) {
            return;
        }
        playerPickupItemEvent.getItem().setItemStack(n.clone());
    }
    
    @EventHandler(priority = EventPriority.MONITOR)
    void b(final ProjectileHitEvent projectileHitEvent) {
        if (projectileHitEvent.getHitEntity() == null) {
            return;
        }
        if (!projectileHitEvent.getEntity().doesBounce()) {
            return;
        }
        if (!(projectileHitEvent.getHitEntity() instanceof ArmorStand)) {
            return;
        }
        if (((ArmorStand)projectileHitEvent.getHitEntity()).isVisible() || projectileHitEvent.getHitEntity().isInvulnerable()) {
            return;
        }
        if (!projectileHitEvent.getEntity().hasMetadata("Bounce")) {
            projectileHitEvent.getEntity().setMetadata("Bounce", (MetadataValue)new FixedMetadataValue((Plugin)Main.iU(), (Object)1));
        }
        else {
            projectileHitEvent.getEntity().setMetadata("Bounce", (MetadataValue)new FixedMetadataValue((Plugin)Main.iU(), (Object)(projectileHitEvent.getEntity().getMetadata("Bounce").get(0).asInt() + 1)));
        }
        if (projectileHitEvent.getEntity().getMetadata("Bounce").get(0).asInt() > 5) {
            kL.a(projectileHitEvent.getEntity());
        }
    }
    
    @EventHandler(ignoreCancelled = true)
    void c(final EntityShootBowEvent entityShootBowEvent) {
        if (entityShootBowEvent.getEntity().getType() != EntityType.PLAYER) {
            return;
        }
        entityShootBowEvent.getProjectile().setMetadata("playerName", (MetadataValue)new FixedMetadataValue(this.DM, (Object)entityShootBowEvent.getEntity().getName()));
        if (iY.Gb) {
            sf.a((Event)new iF(entityShootBowEvent.getEntity(), entityShootBowEvent.getBow(), entityShootBowEvent.getConsumable(), entityShootBowEvent.getProjectile(), entityShootBowEvent.getHand(), entityShootBowEvent.getForce(), entityShootBowEvent.shouldConsumeItem()));
        }
    }
    
    @EventHandler(ignoreCancelled = true)
    void c(final ProjectileLaunchEvent projectileLaunchEvent) {
        final ProjectileSource shooter = projectileLaunchEvent.getEntity().getShooter();
        if (!(shooter instanceof Entity)) {
            return;
        }
        if (((Entity)shooter).getType() != EntityType.PLAYER) {
            return;
        }
        ((Entity)projectileLaunchEvent.getEntity()).setMetadata("playerName", (MetadataValue)new FixedMetadataValue(this.DM, (Object)((Entity)shooter).getName()));
    }
}
