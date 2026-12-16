// 
// Decompiled by Procyon v0.6.0
// 

package me.simplicitee.project.addons.ability.fire;

import java.util.Iterator;
import java.util.List;
import org.bukkit.block.Block;
import com.projectkorra.projectkorra.util.DamageHandler;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Entity;
import java.util.Collection;
import com.projectkorra.projectkorra.util.VectorUtils;
import org.bukkit.util.Vector;
import java.util.ArrayList;
import com.projectkorra.projectkorra.GeneralMethods;
import lombok.Generated;
import com.projectkorra.projectkorra.ability.CoreAbility;
import com.projectkorra.projectkorra.ability.Ability;
import me.simplicitee.project.addons.ProjectAddons;
import org.bukkit.entity.Player;
import org.bukkit.Location;
import com.projectkorra.projectkorra.ability.AddonAbility;
import com.projectkorra.projectkorra.ability.FireAbility;

public class FireSpear extends FireAbility implements AddonAbility
{
    private final Location origin;
    private final long cooldown;
    private final int radius;
    private final double hitBox;
    private final double damage;
    private final double speed;
    private SpearProjectile projectile;
    private boolean firstTick;
    
    public FireSpear(final Player player) {
        super(player);
        this.projectile = null;
        this.firstTick = false;
        this.origin = this.player.getEyeLocation();
        this.cooldown = ProjectAddons.instance.getConfig().getLong("Abilities.Fire.FireSpear.Cooldown");
        this.radius = ProjectAddons.instance.getConfig().getInt("Abilities.Fire.FireSpear.Radius");
        this.hitBox = ProjectAddons.instance.getConfig().getDouble("Abilities.Fire.FireSpear.HitBox");
        this.damage = ProjectAddons.instance.getConfig().getDouble("Abilities.Fire.FireSpear.Damage");
        this.speed = ProjectAddons.instance.getConfig().getDouble("Abilities.Fire.FireSpear.Speed");
        if (hasAbility(player, (Class)FireSpear.class)) {
            return;
        }
        if (this.bPlayer.isOnCooldown((Ability)this)) {
            return;
        }
        this.start();
    }
    
    public void progress() {
        if (!this.bPlayer.canBendIgnoreCooldowns((CoreAbility)this)) {
            this.remove();
            return;
        }
        if (!this.player.isOnline() || this.player.isDead()) {
            this.remove();
            return;
        }
        if (!this.firstTick) {
            this.firstTick = true;
            this.fireProjectiles();
            return;
        }
        this.handleProjectile();
    }
    
    public boolean isSneakAbility() {
        return true;
    }
    
    public boolean isHarmlessAbility() {
        return false;
    }
    
    public long getCooldown() {
        return this.cooldown;
    }
    
    public String getName() {
        return "FireSpear";
    }
    
    public Location getLocation() {
        return null;
    }
    
    public void load() {
    }
    
    public void stop() {
    }
    
    public String getAuthor() {
        return "ElementCraft";
    }
    
    public String getVersion() {
        return "1.0";
    }
    
    public void remove() {
        this.bPlayer.addCooldown((Ability)this);
        super.remove();
    }
    
    private void fireProjectiles() {
        this.projectile = new SpearProjectile(this, this.player.getEyeLocation().clone());
    }
    
    private void handleProjectile() {
        if (this.projectile != null && this.projectile.handle()) {
            return;
        }
        this.projectile = null;
        this.remove();
    }
    
    @Generated
    public Location getOrigin() {
        return this.origin;
    }
    
    @Generated
    public int getRadius() {
        return this.radius;
    }
    
    @Generated
    public double getHitBox() {
        return this.hitBox;
    }
    
    @Generated
    public double getDamage() {
        return this.damage;
    }
    
    @Generated
    public double getSpeed() {
        return this.speed;
    }
    
    private static class SpearProjectile
    {
        private final FireSpear where;
        private final Location location;
        
        public boolean handle() {
            final Vector direction = this.where.getPlayer().getEyeLocation().getDirection().clone().normalize().multiply(this.where.getSpeed());
            this.location.add(direction);
            final Player player = this.where.getPlayer();
            if (player.getLocation().getWorld() != this.location.getWorld()) {
                return false;
            }
            final int radius = this.where.getRadius();
            if (this.where.getOrigin().distanceSquared(this.location) > radius * radius) {
                return false;
            }
            if (GeneralMethods.isRegionProtectedFromBuild((Ability)this.where, this.location)) {
                return false;
            }
            final Block block = this.location.getBlock();
            if (block.getType().isSolid()) {
                return false;
            }
            FireAbility.playFirebendingSound(this.location);
            final List<Vector> particleLocations = new ArrayList<Vector>();
            final Vector backDir = direction.clone().multiply(-1).normalize().multiply(0.25);
            final Location locParticle = this.location.clone();
            for (double i = 0.05; i <= 1.0; i += 0.05) {
                particleLocations.addAll(VectorUtils.createCircle(locParticle, i, 35.0, backDir));
                particleLocations.add(locParticle.toVector());
                locParticle.add(backDir);
            }
            for (final Vector vector : particleLocations) {
                FireAbility.playFirebendingParticles(new Location(this.location.getWorld(), vector.getX(), vector.getY(), vector.getZ()), 1, 0.0f, 0.0f, 0.0f);
            }
            for (final Entity entity : GeneralMethods.getEntitiesAroundPoint(this.location, this.where.getHitBox(), true)) {
                if (entity == player) {
                    continue;
                }
                if (entity instanceof final LivingEntity livingEntity) {
                    DamageHandler.damageEntity((Entity)livingEntity, this.where.getDamage(), (Ability)this.where);
                    return true;
                }
            }
            return true;
        }
        
        @Generated
        public SpearProjectile(final FireSpear where, final Location location) {
            this.where = where;
            this.location = location;
        }
    }
}
