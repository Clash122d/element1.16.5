// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.trait;

import org.bukkit.event.player.PlayerTeleportEvent;
import net.citizensnpcs.Settings;
import org.bukkit.Bukkit;
import net.citizensnpcs.api.ai.flocking.NPCFlock;
import net.citizensnpcs.api.ai.flocking.SeparationBehavior;
import net.citizensnpcs.api.ai.flocking.FlockBehavior;
import net.citizensnpcs.api.ai.flocking.RadiusNPCFlock;
import org.bukkit.event.EventHandler;
import org.bukkit.entity.Projectile;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import net.citizensnpcs.api.persistence.Persist;
import java.util.UUID;
import net.citizensnpcs.api.ai.flocking.Flocker;
import org.bukkit.entity.Entity;
import net.citizensnpcs.api.trait.TraitName;
import net.citizensnpcs.api.trait.Trait;

@TraitName("followtrait")
public class FollowTrait extends Trait
{
    private Entity entity;
    private Flocker flock;
    @Persist
    private UUID followingUUID;
    @Persist
    private boolean protect;
    
    public FollowTrait() {
        super("followtrait");
    }
    
    public void follow(final Entity entity) {
        this.followingUUID = ((entity == null) ? null : entity.getUniqueId());
        if (this.npc.getNavigator().isNavigating() && this.entity != null && this.npc.getNavigator().getEntityTarget() != null && this.entity == this.npc.getNavigator().getEntityTarget().getTarget()) {
            this.npc.getNavigator().cancelNavigation();
        }
        this.entity = null;
    }
    
    public Entity getFollowing() {
        return this.entity;
    }
    
    public boolean isActive() {
        return this.npc.isSpawned() && this.entity != null;
    }
    
    public boolean isEnabled() {
        return this.followingUUID != null;
    }
    
    @Override
    public void onDespawn() {
        this.flock = null;
    }
    
    @EventHandler
    private void onEntityDamage(final EntityDamageByEntityEvent event) {
        if (this.isActive() && this.protect && event.getEntity().equals(this.entity)) {
            Entity damager = event.getDamager();
            if (event.getEntity() instanceof Projectile) {
                final Projectile projectile = (Projectile)event.getEntity();
                if (projectile.getShooter() instanceof Entity) {
                    damager = (Entity)projectile.getShooter();
                }
            }
            this.npc.getNavigator().setTarget(damager, true);
        }
    }
    
    @Override
    public void onSpawn() {
        this.flock = new Flocker(this.npc, new RadiusNPCFlock(4.0, 0), new FlockBehavior[] { new SeparationBehavior(1.0) });
    }
    
    @Override
    public void run() {
        if (this.entity == null || !this.entity.isValid()) {
            if (this.followingUUID == null) {
                return;
            }
            this.entity = (Entity)Bukkit.getPlayer(this.followingUUID);
            if (this.entity == null) {
                this.entity = Bukkit.getEntity(this.followingUUID);
            }
            if (this.entity == null) {
                return;
            }
        }
        if (!this.isActive()) {
            return;
        }
        if (!this.npc.getEntity().getWorld().equals(this.entity.getWorld())) {
            if (Settings.Setting.FOLLOW_ACROSS_WORLDS.asBoolean()) {
                this.npc.teleport(this.entity.getLocation(), PlayerTeleportEvent.TeleportCause.PLUGIN);
            }
            return;
        }
        if (!this.npc.getNavigator().isNavigating()) {
            this.npc.getNavigator().setTarget(this.entity, false);
        }
        else {
            this.flock.run();
        }
    }
    
    public void setProtect(final boolean protect) {
        this.protect = protect;
    }
}
