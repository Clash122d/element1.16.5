// 
// Decompiled by Procyon v0.6.0
// 

package com.jedk1.jedcore.ability.airbending;

import org.bukkit.entity.Entity;
import com.jedk1.jedcore.JedCore;
import java.util.Collection;
import java.util.ArrayList;
import java.util.List;
import com.projectkorra.projectkorra.ability.util.Collision;
import java.util.Iterator;
import com.jedk1.jedcore.collision.Collider;
import com.jedk1.jedcore.collision.CollisionDetector;
import com.projectkorra.projectkorra.util.DamageHandler;
import com.jedk1.jedcore.collision.Sphere;
import com.projectkorra.projectkorra.GeneralMethods;
import com.projectkorra.projectkorra.ability.Ability;
import org.bukkit.configuration.ConfigurationSection;
import com.jedk1.jedcore.configuration.JedCoreConfig;
import com.projectkorra.projectkorra.ability.CoreAbility;
import java.util.concurrent.ConcurrentHashMap;
import org.bukkit.entity.Player;
import org.bukkit.Location;
import java.util.Map;
import com.projectkorra.projectkorra.ability.AddonAbility;
import com.projectkorra.projectkorra.ability.AirAbility;

public class AirPunch extends AirAbility implements AddonAbility
{
    private Map<Location, Double> locations;
    private long cooldown;
    private long threshold;
    private double range;
    private double damage;
    private double entityCollisionRadius;
    private int shots;
    private long lastShotTime;
    
    public AirPunch(final Player player) {
        super(player);
        this.locations = new ConcurrentHashMap<Location, Double>();
        if (!this.bPlayer.canBend((CoreAbility)this)) {
            return;
        }
        if (hasAbility(player, (Class)AirPunch.class)) {
            final AirPunch ap = (AirPunch)getAbility(player, (Class)AirPunch.class);
            ap.createShot();
            return;
        }
        this.setFields();
        this.start();
        this.createShot();
    }
    
    public void setFields() {
        final ConfigurationSection config = JedCoreConfig.getConfig(this.player);
        this.cooldown = config.getLong("Abilities.Air.AirPunch.Cooldown");
        this.threshold = config.getLong("Abilities.Air.AirPunch.Threshold");
        this.shots = config.getInt("Abilities.Air.AirPunch.Shots");
        this.range = config.getDouble("Abilities.Air.AirPunch.Range");
        this.damage = config.getDouble("Abilities.Air.AirPunch.Damage");
        this.entityCollisionRadius = config.getDouble("Abilities.Air.AirPunch.EntityCollisionRadius");
    }
    
    public void progress() {
        this.progressShots();
        if (this.player.isDead() || !this.player.isOnline()) {
            this.remove();
            return;
        }
        if (!this.bPlayer.canBendIgnoreBindsCooldowns((CoreAbility)this)) {
            this.prepareRemove();
            return;
        }
        if (this.shots == 0 || System.currentTimeMillis() > this.lastShotTime + this.threshold) {
            this.prepareRemove();
        }
    }
    
    private void prepareRemove() {
        if (this.player.isOnline() && !this.bPlayer.isOnCooldown((Ability)this)) {
            this.bPlayer.addCooldown((Ability)this);
        }
        if (this.locations.isEmpty()) {
            this.remove();
        }
    }
    
    private void createShot() {
        if (this.shots >= 1) {
            this.lastShotTime = System.currentTimeMillis();
            --this.shots;
            this.locations.put(this.player.getEyeLocation().add(this.player.getLocation().getDirection().multiply(1.5).normalize()), 0.0);
        }
    }
    
    private void progressShots() {
        for (final Location l : this.locations.keySet()) {
            Location loc = l.clone();
            double dist = this.locations.get(l);
            boolean cancel = false;
            for (int i = 0; i < 3; ++i) {
                ++dist;
                if (cancel || dist >= this.range) {
                    cancel = true;
                    break;
                }
                loc = loc.add(loc.getDirection().clone().multiply(1));
                if (GeneralMethods.isSolid(loc.getBlock()) || isWater(loc.getBlock()) || GeneralMethods.isRegionProtectedFromBuild(this.player, "AirPunch", loc)) {
                    cancel = true;
                    break;
                }
                getAirbendingParticles().display((float)Math.random() / 5.0f, (float)Math.random() / 5.0f, (float)Math.random() / 5.0f, 0.0f, 2, loc, 257.0);
                playAirbendingSound(loc);
                cancel = CollisionDetector.checkEntityCollisions(this.player, new Sphere(loc.toVector(), this.entityCollisionRadius), entity -> {
                    DamageHandler.damageEntity(entity, this.damage, (Ability)this);
                    return true;
                });
            }
            if (cancel) {
                this.locations.remove(l);
            }
            else {
                this.locations.remove(l);
                this.locations.put(loc, dist);
            }
        }
    }
    
    public long getCooldown() {
        return this.cooldown;
    }
    
    public double getCollisionRadius() {
        final ConfigurationSection config = JedCoreConfig.getConfig(this.player);
        return config.getDouble("Abilities.Air.AirPunch.AbilityCollisionRadius");
    }
    
    public Location getLocation() {
        return null;
    }
    
    public void handleCollision(final Collision collision) {
        if (collision.isRemovingFirst()) {
            final Location location = collision.getLocationFirst();
            this.locations.remove(location);
        }
    }
    
    public List<Location> getLocations() {
        return new ArrayList<Location>(this.locations.keySet());
    }
    
    public String getName() {
        return "AirPunch";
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
        return "* JedCore Addon *\n" + config.getString("Abilities.Air.AirPunch.Description");
    }
    
    public void load() {
    }
    
    public void stop() {
    }
    
    public boolean isEnabled() {
        final ConfigurationSection config = JedCoreConfig.getConfig(this.player);
        return config.getBoolean("Abilities.Air.AirPunch.Enabled");
    }
}
