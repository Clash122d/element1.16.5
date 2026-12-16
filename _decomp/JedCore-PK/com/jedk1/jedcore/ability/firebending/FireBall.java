// 
// Decompiled by Procyon v0.6.0
// 

package com.jedk1.jedcore.ability.firebending;

import com.jedk1.jedcore.JedCore;
import com.jedk1.jedcore.util.AirShieldReflector;
import com.projectkorra.projectkorra.airbending.AirShield;
import com.projectkorra.projectkorra.ability.util.Collision;
import com.projectkorra.projectkorra.firebending.util.FireDamageTimer;
import com.jedk1.jedcore.util.FireTick;
import com.projectkorra.projectkorra.util.DamageHandler;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Entity;
import com.projectkorra.projectkorra.firebending.BlazeArc;
import com.jedk1.jedcore.collision.Collider;
import com.jedk1.jedcore.collision.CollisionDetector;
import com.jedk1.jedcore.collision.Sphere;
import com.projectkorra.projectkorra.util.ParticleEffect;
import com.projectkorra.projectkorra.GeneralMethods;
import org.bukkit.configuration.ConfigurationSection;
import com.jedk1.jedcore.configuration.JedCoreConfig;
import com.projectkorra.projectkorra.ability.Ability;
import com.projectkorra.projectkorra.ability.CoreAbility;
import org.bukkit.entity.Player;
import org.bukkit.util.Vector;
import org.bukkit.Location;
import com.projectkorra.projectkorra.ability.AddonAbility;
import com.projectkorra.projectkorra.ability.FireAbility;

public class FireBall extends FireAbility implements AddonAbility
{
    private Location location;
    private Vector direction;
    private double distanceTravelled;
    private long range;
    private long fireticks;
    private long cooldown;
    private double damage;
    private boolean controllable;
    private boolean fireTrail;
    private double collisionRadius;
    
    public FireBall(final Player player) {
        super(player);
        if (!this.bPlayer.canBend((CoreAbility)this)) {
            return;
        }
        this.setFields();
        this.location = player.getEyeLocation();
        this.direction = player.getEyeLocation().getDirection().normalize();
        this.bPlayer.addCooldown((Ability)this);
        this.start();
    }
    
    public void setFields() {
        final ConfigurationSection config = JedCoreConfig.getConfig(this.player);
        this.range = config.getLong("Abilities.Fire.FireBall.Range");
        this.fireticks = config.getLong("Abilities.Fire.FireBall.FireDuration");
        this.cooldown = config.getLong("Abilities.Fire.FireBall.Cooldown");
        this.damage = config.getDouble("Abilities.Fire.FireBall.Damage");
        this.controllable = config.getBoolean("Abilities.Fire.FireBall.Controllable");
        this.fireTrail = config.getBoolean("Abilities.Fire.FireBall.FireTrail");
        this.collisionRadius = config.getDouble("Abilities.Fire.FireBall.CollisionRadius");
    }
    
    public void progress() {
        if (this.player.isDead() || !this.player.isOnline()) {
            this.remove();
            return;
        }
        if (this.distanceTravelled >= this.range) {
            this.remove();
            return;
        }
        if (GeneralMethods.isRegionProtectedFromBuild(this.player, "FireBall", this.location)) {
            this.remove();
            return;
        }
        this.progressFireball();
    }
    
    private void progressFireball() {
        for (int i = 0; i < 2; ++i) {
            ++this.distanceTravelled;
            if (this.distanceTravelled >= this.range) {
                return;
            }
            if (this.controllable) {
                this.direction = this.player.getLocation().getDirection();
            }
            this.location = this.location.add(this.direction.clone().multiply(1));
            if (GeneralMethods.isSolid(this.location.getBlock()) || isWater(this.location.getBlock())) {
                this.distanceTravelled = (double)this.range;
                return;
            }
            ParticleEffect.LARGE_SMOKE.display(new Vector(0, 0, 0), 0.0f, this.location, 257.0);
            ParticleEffect.LARGE_SMOKE.display(new Vector(0, 0, 0), 0.0f, this.location, 257.0);
            for (int j = 0; j < 5; ++j) {
                ParticleEffect.FLAME.display(new Vector(0, 0, 0), 0.0f, this.location, 257.0);
            }
            final boolean hitTarget = CollisionDetector.checkEntityCollisions(this.player, new Sphere(this.location.toVector(), this.collisionRadius), this::doDamage);
            if (hitTarget) {
                this.remove();
                return;
            }
            if (this.distanceTravelled > 2.0 && this.fireTrail) {
                new BlazeArc(this.player, this.location.clone().subtract(this.direction).subtract(this.direction), this.direction, 2.0);
            }
        }
    }
    
    private boolean doDamage(final Entity entity) {
        if (!(entity instanceof LivingEntity)) {
            return false;
        }
        this.distanceTravelled = (double)this.range;
        DamageHandler.damageEntity(entity, this.damage, (Ability)this);
        FireTick.set(entity, Math.round((float)(this.fireticks / 50L)));
        new FireDamageTimer(entity, this.player);
        return false;
    }
    
    public long getCooldown() {
        return this.cooldown;
    }
    
    public Location getLocation() {
        return this.location;
    }
    
    public void handleCollision(final Collision collision) {
        if (collision.isRemovingFirst()) {
            this.remove();
        }
        else {
            final CoreAbility second = collision.getAbilitySecond();
            if (second instanceof AirShield) {
                final ConfigurationSection config = JedCoreConfig.getConfig(this.player);
                final boolean reflect = config.getBoolean("Abilities.Fire.FireBall.Collisions.AirShield.Reflect", true);
                if (reflect) {
                    final AirShield shield = (AirShield)second;
                    AirShieldReflector.reflect(shield, this.location, this.direction);
                }
            }
        }
    }
    
    public String getName() {
        return "FireBall";
    }
    
    public boolean isHarmlessAbility() {
        return false;
    }
    
    public boolean isSneakAbility() {
        return false;
    }
    
    public String getAuthor() {
        return JedCore.dev;
    }
    
    public String getVersion() {
        return JedCore.version;
    }
    
    public String getDescription() {
        final ConfigurationSection config = JedCoreConfig.getConfig(this.player);
        return "* JedCore Addon *\n" + config.getString("Abilities.Fire.FireBall.Description");
    }
    
    public void load() {
    }
    
    public void stop() {
    }
    
    public boolean isEnabled() {
        final ConfigurationSection config = JedCoreConfig.getConfig(this.player);
        return config.getBoolean("Abilities.Fire.FireBall.Enabled");
    }
}
