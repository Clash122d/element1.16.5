// 
// Decompiled by Procyon v0.6.0
// 

package me.simplicitee.project.addons.ability.sound;

import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Entity;
import com.projectkorra.projectkorra.util.DamageHandler;
import lombok.Generated;
import me.simplicitee.project.addons.util.AbilityUtils;
import com.projectkorra.projectkorra.ability.Ability;
import org.bukkit.Sound;
import java.util.Iterator;
import com.projectkorra.projectkorra.util.ParticleEffect;
import com.projectkorra.projectkorra.GeneralMethods;
import com.projectkorra.projectkorra.ability.CoreAbility;
import com.projectkorra.projectkorra.util.VectorUtils;
import me.simplicitee.project.addons.ProjectAddons;
import org.bukkit.entity.Player;
import org.bukkit.Location;
import org.bukkit.util.Vector;
import java.util.List;
import com.projectkorra.projectkorra.ability.AddonAbility;

public class NoiseBlast extends SoundAbility implements AddonAbility
{
    private final long duration;
    private final long cooldown;
    private final double radius;
    private final double explosion;
    private final double hitbox;
    private final double damage;
    private final double distance;
    private final double speed;
    private final long revert;
    private final List<Vector> particles;
    private int particlesTick;
    private final Location origin;
    private Projectile projectile;
    
    public NoiseBlast(final Player player) {
        super(player);
        this.particlesTick = 0;
        this.projectile = null;
        this.duration = ProjectAddons.instance.getConfig().getLong("Abilities.Air.NoiseBlast.Duration");
        this.cooldown = ProjectAddons.instance.getConfig().getLong("Abilities.Air.NoiseBlast.Cooldown");
        this.radius = ProjectAddons.instance.getConfig().getDouble("Abilities.Air.NoiseBlast.Radius");
        this.explosion = ProjectAddons.instance.getConfig().getDouble("Abilities.Air.NoiseBlast.Explosion");
        this.hitbox = ProjectAddons.instance.getConfig().getDouble("Abilities.Air.NoiseBlast.HitBox");
        this.damage = ProjectAddons.instance.getConfig().getDouble("Abilities.Air.NoiseBlast.Damage");
        this.distance = ProjectAddons.instance.getConfig().getDouble("Abilities.Air.NoiseBlast.Distance");
        this.speed = ProjectAddons.instance.getConfig().getDouble("Abilities.Air.NoiseBlast.Speed");
        this.revert = ProjectAddons.instance.getConfig().getLong("Abilities.Air.NoiseBlast.Revert");
        this.particles = VectorUtils.createSphere(this.radius, 0.15, 0.15);
        this.origin = player.getLocation();
        if (hasAbility(player, (Class)this.getClass())) {
            return;
        }
        this.start();
    }
    
    public void progress() {
        if (!this.player.isOnline() || this.player.isDead()) {
            this.remove();
            return;
        }
        if (!this.bPlayer.canBendIgnoreBindsCooldowns((CoreAbility)this)) {
            this.remove();
            return;
        }
        if (this.getStartTime() + this.duration < System.currentTimeMillis()) {
            this.remove();
            return;
        }
        if (this.projectile == null) {
            if (this.particlesTick >= 2) {
                this.particlesTick = 0;
                final Location location = GeneralMethods.getMainHandLocation(this.player);
                for (final Vector vector : this.particles) {
                    ParticleEffect.ENCHANTMENT_TABLE.display(location.clone().subtract(0.0, 1.0, 0.0).add(vector), 0.1f, 0.1f, 0.1f, 0.0f, 1);
                }
            }
            else {
                ++this.particlesTick;
            }
            return;
        }
        if (!this.projectile.handle()) {
            this.remove();
        }
    }
    
    public void click() {
        if (this.projectile != null) {
            return;
        }
        final Location location = this.player.getEyeLocation().clone();
        final Vector direction = location.getDirection().normalize().multiply(this.speed);
        this.projectile = new Projectile(this, GeneralMethods.getMainHandLocation(this.player), direction);
        location.getWorld().playSound(location, Sound.ENTITY_ENDERMITE_DEATH, 1.0f, 1.0f);
    }
    
    public void remove() {
        this.bPlayer.addCooldown((Ability)this);
        super.remove();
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
        return "NoiseBlast";
    }
    
    public Location getLocation() {
        return this.player.getLocation();
    }
    
    public void load() {
    }
    
    public void stop() {
    }
    
    public String getAuthor() {
        return "BoomEaro";
    }
    
    public String getVersion() {
        return "1.0";
    }
    
    public boolean isEnabled() {
        return ProjectAddons.instance.getConfig().getBoolean("Abilities.Air.NoiseBlast.Enabled");
    }
    
    public void playExplosion(final Location loc) {
        AbilityUtils.playExplosion(loc, (Ability)this, (float)this.explosion, this.revert);
    }
    
    @Generated
    public long getDuration() {
        return this.duration;
    }
    
    @Generated
    public double getRadius() {
        return this.radius;
    }
    
    @Generated
    public double getExplosion() {
        return this.explosion;
    }
    
    @Generated
    public double getHitbox() {
        return this.hitbox;
    }
    
    @Generated
    public double getDamage() {
        return this.damage;
    }
    
    @Generated
    public double getDistance() {
        return this.distance;
    }
    
    @Generated
    public double getSpeed() {
        return this.speed;
    }
    
    @Generated
    public long getRevert() {
        return this.revert;
    }
    
    @Generated
    public List<Vector> getParticles() {
        return this.particles;
    }
    
    @Generated
    public int getParticlesTick() {
        return this.particlesTick;
    }
    
    @Generated
    public Location getOrigin() {
        return this.origin;
    }
    
    @Generated
    public Projectile getProjectile() {
        return this.projectile;
    }
    
    private static class Projectile
    {
        private final NoiseBlast where;
        private final Location location;
        private final Vector direction;
        
        public boolean handle() {
            for (final Vector vector : this.where.getParticles()) {
                ParticleEffect.ENCHANTMENT_TABLE.display(this.location.clone().add(vector), 0.1f, 0.1f, 0.1f, 0.0f, 1);
            }
            if (this.location.getWorld() != this.where.getOrigin().getWorld()) {
                return false;
            }
            if (this.location.distanceSquared(this.where.getOrigin()) > this.where.getDistance() * this.where.getDistance()) {
                return false;
            }
            final boolean damaged = AbilityUtils.getEntityCollision(this.location, this.where.getPlayer(), this.where.getHitbox(), livingEntity -> {
                DamageHandler.damageEntity((Entity)livingEntity, this.where.getDamage(), (Ability)this.where);
                return true;
            });
            if (damaged || GeneralMethods.isSolid(this.location.getBlock())) {
                this.where.playExplosion(this.location);
                return false;
            }
            this.location.add(this.direction);
            return true;
        }
        
        @Generated
        public Projectile(final NoiseBlast where, final Location location, final Vector direction) {
            this.where = where;
            this.location = location;
            this.direction = direction;
        }
    }
}
