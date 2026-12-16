// 
// Decompiled by Procyon v0.6.0
// 

package com.jedk1.jedcore.ability.firebending;

import org.bukkit.entity.Entity;
import com.jedk1.jedcore.collision.Collider;
import com.jedk1.jedcore.collision.CollisionDetector;
import com.projectkorra.projectkorra.firebending.util.FireDamageTimer;
import com.jedk1.jedcore.util.FireTick;
import com.projectkorra.projectkorra.util.DamageHandler;
import com.jedk1.jedcore.collision.Sphere;
import com.projectkorra.projectkorra.ability.ElementalAbility;
import org.bukkit.util.Vector;
import com.jedk1.jedcore.JedCore;
import java.util.Optional;
import com.jedk1.jedcore.util.AirShieldReflector;
import com.projectkorra.projectkorra.airbending.AirShield;
import java.util.function.Consumer;
import java.util.Objects;
import com.projectkorra.projectkorra.ability.util.Collision;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.awt.Color;
import java.util.Random;
import com.projectkorra.projectkorra.util.ParticleEffect;
import com.projectkorra.projectkorra.GeneralMethods;
import org.bukkit.Location;
import com.projectkorra.projectkorra.ability.Ability;
import org.bukkit.configuration.ConfigurationSection;
import com.jedk1.jedcore.configuration.JedCoreConfig;
import com.projectkorra.projectkorra.ability.CoreAbility;
import java.util.ArrayList;
import org.bukkit.entity.Player;
import java.util.List;
import com.projectkorra.projectkorra.ability.AddonAbility;
import com.projectkorra.projectkorra.ability.FireAbility;

public class FireShots extends FireAbility implements AddonAbility
{
    public int amount;
    private final List<FireShot> shots;
    private long cooldown;
    private int startAmount;
    private int fireTicks;
    private int range;
    private double damage;
    private double collisionRadius;
    private int redParticlesChance;
    
    public FireShots(final Player player) {
        super(player);
        this.shots = new ArrayList<FireShot>();
        if (!this.bPlayer.canBend((CoreAbility)this) || hasAbility(player, (Class)this.getClass())) {
            return;
        }
        this.setFields();
        this.amount = this.startAmount;
        this.start();
    }
    
    public static void fireShot(final Player player) {
        final FireShots fs = (FireShots)getAbilitySuper(player, (Class)FireShots.class, (Class)FireShotsAdm.class);
        if (fs != null) {
            fs.fireShot();
        }
    }
    
    public void setFields() {
        final String name = this.getName();
        final ConfigurationSection config = JedCoreConfig.getConfig(this.player);
        this.cooldown = config.getLong("Abilities.Fire." + name + ".Cooldown");
        this.startAmount = config.getInt("Abilities.Fire." + name + ".FireBalls");
        this.fireTicks = config.getInt("Abilities.Fire." + name + ".FireDuration");
        this.range = config.getInt("Abilities.Fire." + name + ".Range");
        this.damage = config.getDouble("Abilities.Fire." + name + ".Damage");
        this.collisionRadius = config.getDouble("Abilities.Fire." + name + ".CollisionRadius");
        this.redParticlesChance = config.getInt("Abilities.Fire." + name + ".RedParticlesChance");
    }
    
    public void progress() {
        if (this.player.isDead() || !this.player.isOnline()) {
            this.remove();
            return;
        }
        if (!this.bPlayer.canBendIgnoreCooldowns((CoreAbility)this)) {
            this.amount = 0;
            if (!this.bPlayer.isOnCooldown((Ability)this)) {
                this.bPlayer.addCooldown((Ability)this);
            }
        }
        this.shots.removeIf(shot -> !shot.progress());
        if (this.amount <= 0 && this.shots.isEmpty()) {
            this.remove();
            return;
        }
        if (this.amount > 0) {
            this.displayFireBalls();
        }
    }
    
    public void fireShot() {
        if (this.amount >= 1) {
            if (--this.amount <= 0) {
                this.bPlayer.addCooldown((Ability)this);
            }
            this.shots.add(new FireShot((Ability)this, this.player, this.getRightHandPos(), this.range, this.fireTicks, this.damage));
        }
    }
    
    public Location getRightHandPos() {
        return GeneralMethods.getRightSide(this.player.getLocation(), 0.55).add(0.0, 1.2, 0.0);
    }
    
    private void displayFireBalls() {
        final Location loc = this.getRightHandPos().toVector().add(this.player.getEyeLocation().getDirection().clone().multiply(0.8)).toLocation(this.player.getWorld());
        ParticleEffect.FLAME.display(loc, 0.0f, 0.0f, 0.0f, 0.01f, 3);
        ParticleEffect.SMOKE.display(loc, 0.0f, 0.0f, 0.0f, 0.01f, 3);
        this.displayRedParticles(loc);
    }
    
    private void displayRedParticles(final Location loc) {
        if (new Random().nextInt(100) < this.redParticlesChance) {
            for (int i = 0; i < 3; ++i) {
                GeneralMethods.displayColoredParticle(loc.clone(), Color.RED, 0.5f, 0.5f, 0.5f);
            }
        }
    }
    
    public long getCooldown() {
        return this.cooldown;
    }
    
    public Location getLocation() {
        return null;
    }
    
    public List<Location> getLocations() {
        return this.shots.stream().map(shot -> shot.location).collect((Collector<? super Object, ?, List<Location>>)Collectors.toList());
    }
    
    public void handleCollision(final Collision collision) {
        if (collision.isRemovingFirst()) {
            final Optional<FireShot> any;
            final Optional<FireShot> collidedShot = any = this.shots.stream().filter(shot -> shot.location.equals((Object)collision.getLocationFirst())).findAny();
            final List<FireShot> shots = this.shots;
            Objects.requireNonNull(shots);
            any.ifPresent(shots::remove);
        }
        else {
            final CoreAbility second = collision.getAbilitySecond();
            if (second instanceof AirShield) {
                final ConfigurationSection config = JedCoreConfig.getConfig(this.player);
                final boolean reflect = config.getBoolean("Abilities.Fire." + this.getName() + ".Collisions.AirShield.Reflect", true);
                if (reflect) {
                    final Optional<FireShot> collidedShot2 = this.shots.stream().filter(shot -> shot.location.equals((Object)collision.getLocationFirst())).findAny();
                    if (collidedShot2.isPresent()) {
                        final FireShot fireShot = collidedShot2.get();
                        final AirShield shield = (AirShield)second;
                        fireShot.direction = this.player.getLocation().getDirection().clone();
                        AirShieldReflector.reflect(shield, fireShot.location, fireShot.direction);
                    }
                }
            }
        }
    }
    
    public String getName() {
        return "FireShots";
    }
    
    public boolean isHarmlessAbility() {
        return false;
    }
    
    public boolean isSneakAbility() {
        return true;
    }
    
    public String getAuthor() {
        return JedCore.dev;
    }
    
    public String getVersion() {
        return JedCore.version;
    }
    
    public String getDescription() {
        final ConfigurationSection config = JedCoreConfig.getConfig(this.player);
        return "* JedCore Addon *\n" + config.getString("Abilities.Fire." + this.getName() + ".Description");
    }
    
    public void load() {
    }
    
    public void stop() {
    }
    
    public boolean isEnabled() {
        final ConfigurationSection config = JedCoreConfig.getConfig(this.player);
        return config.getBoolean("Abilities.Fire." + this.getName() + ".Enabled");
    }
    
    public class FireShot
    {
        private final Ability ability;
        private final Player player;
        private Location location;
        private final int range;
        private final int fireTicks;
        private double distanceTravelled;
        private final double damage;
        private Vector direction;
        
        public FireShot(final Ability ability, final Player player, final Location location, final int range, final int fireTicks, final double damage) {
            this.direction = null;
            this.ability = ability;
            this.player = player;
            this.location = location;
            this.range = range;
            this.fireTicks = fireTicks;
            this.damage = damage;
        }
        
        public boolean progress() {
            if (this.player.isDead() || !this.player.isOnline()) {
                return false;
            }
            if (this.distanceTravelled >= this.range) {
                return false;
            }
            for (int i = 0; i < 2; ++i) {
                ++this.distanceTravelled;
                if (this.distanceTravelled >= this.range) {
                    return false;
                }
                Vector dir = this.direction;
                if (dir == null) {
                    dir = this.player.getLocation().getDirection().clone();
                }
                this.location = this.location.add(dir);
                if (GeneralMethods.isSolid(this.location.getBlock()) || ElementalAbility.isWater(this.location.getBlock())) {
                    return false;
                }
                ParticleEffect.SMOKE.display(this.location, 0.0f, 0.0f, 0.0f, 0.01f, 2);
                ParticleEffect.FLAME.display(this.location, 0.0f, 0.0f, 0.0f, 0.02f, 5);
                FireShots.this.displayRedParticles(this.location);
                final Sphere collider = new Sphere(this.location.toVector(), FireShots.this.collisionRadius);
                final boolean hit = CollisionDetector.checkEntityCollisions(this.player, collider, entity -> {
                    DamageHandler.damageEntity(entity, this.damage, this.ability);
                    FireTick.set(entity, Math.round((float)(this.fireTicks / 50)));
                    new FireDamageTimer(entity, this.player);
                    return true;
                });
                if (hit) {
                    return false;
                }
            }
            return true;
        }
    }
}
