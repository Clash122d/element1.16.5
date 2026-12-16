// 
// Decompiled by Procyon v0.6.0
// 

package com.jedk1.jedcore.ability.airbending;

import org.bukkit.entity.Entity;
import com.jedk1.jedcore.JedCore;
import java.util.ArrayList;
import java.util.List;
import com.jedk1.jedcore.collision.Collider;
import com.jedk1.jedcore.collision.CollisionDetector;
import com.projectkorra.projectkorra.util.DamageHandler;
import com.jedk1.jedcore.collision.Sphere;
import com.projectkorra.projectkorra.GeneralMethods;
import org.bukkit.configuration.ConfigurationSection;
import com.jedk1.jedcore.configuration.JedCoreConfig;
import com.projectkorra.projectkorra.ability.Ability;
import com.projectkorra.projectkorra.ability.CoreAbility;
import org.bukkit.entity.Player;
import org.bukkit.util.Vector;
import org.bukkit.Location;
import com.projectkorra.projectkorra.ability.AddonAbility;
import com.projectkorra.projectkorra.ability.AirAbility;

public class AirBlade extends AirAbility implements AddonAbility
{
    private Location location;
    private Vector direction;
    private double travelled;
    private double growth;
    private long cooldown;
    private double range;
    private double damage;
    private double entityCollisionRadius;
    
    public AirBlade(final Player player) {
        super(player);
        this.growth = 1.0;
        if (!this.bPlayer.canBend((CoreAbility)this)) {
            return;
        }
        this.setFields();
        this.location = player.getEyeLocation().clone();
        this.direction = player.getEyeLocation().getDirection().clone();
        this.bPlayer.addCooldown((Ability)this);
        this.start();
    }
    
    public void setFields() {
        final ConfigurationSection config = JedCoreConfig.getConfig(this.player);
        this.cooldown = config.getLong("Abilities.Air.AirBlade.Cooldown");
        this.range = config.getDouble("Abilities.Air.AirBlade.Range");
        this.damage = config.getDouble("Abilities.Air.AirBlade.Damage");
        this.entityCollisionRadius = config.getDouble("Abilities.Air.AirBlade.EntityCollisionRadius");
    }
    
    public void progress() {
        if (this.player.isDead() || !this.player.isOnline()) {
            this.remove();
            return;
        }
        if (this.travelled >= this.range) {
            this.remove();
            return;
        }
        this.progressBlade();
    }
    
    private void progressBlade() {
        for (int j = 0; j < 2; ++j) {
            playAirbendingSound(this.location = this.location.add(this.direction.multiply(1)));
            ++this.travelled;
            this.growth += 0.125;
            if (this.travelled >= this.range) {
                this.remove();
                return;
            }
            if (!this.isTransparent(this.location.getBlock())) {
                this.remove();
                return;
            }
            if (GeneralMethods.isRegionProtectedFromBuild(this.player, "AirBlade", this.player.getLocation())) {
                this.remove();
                return;
            }
            final double pitch = -this.location.getPitch();
            Location lastLoc = this.location.clone();
            for (double i = -90.0 + pitch; i <= 90.0 + pitch; i += 8.0) {
                final Location tempLoc = this.location.clone();
                tempLoc.setPitch(0.0f);
                final Vector tempDir = tempLoc.getDirection().clone();
                tempDir.setY(0);
                final Vector newDir = tempDir.clone().multiply(this.growth * Math.cos(Math.toRadians(i)));
                tempLoc.add(newDir);
                tempLoc.setY(tempLoc.getY() + this.growth * Math.sin(Math.toRadians(i)));
                playAirbendingParticles(tempLoc, 1, (float)Math.random() / 2.0f, (float)Math.random() / 2.0f, (float)Math.random() / 2.0f);
                if (j == 0 && !lastLoc.getBlock().getLocation().equals((Object)tempLoc.getBlock().getLocation())) {
                    lastLoc = tempLoc;
                    final boolean hit = CollisionDetector.checkEntityCollisions(this.player, new Sphere(tempLoc.toVector(), this.entityCollisionRadius), entity -> {
                        DamageHandler.damageEntity(entity, this.damage, (Ability)this);
                        this.remove();
                        return true;
                    });
                    if (hit) {
                        this.remove();
                        return;
                    }
                }
            }
        }
    }
    
    public Player getPlayer() {
        return this.player;
    }
    
    public Location getLocation() {
        return this.location;
    }
    
    public List<Location> getLocations() {
        final List<Location> locations = new ArrayList<Location>();
        for (double pitch = -this.location.getPitch(), i = -90.0 + pitch; i <= 90.0 + pitch; i += 8.0) {
            final Location tempLoc = this.location.clone();
            tempLoc.setPitch(0.0f);
            final Vector tempDir = tempLoc.getDirection().clone();
            tempDir.setY(0);
            final Vector newDir = tempDir.clone().multiply(this.growth * Math.cos(Math.toRadians(i)));
            tempLoc.add(newDir);
            tempLoc.setY(tempLoc.getY() + this.growth * Math.sin(Math.toRadians(i)));
            locations.add(tempLoc);
        }
        return locations;
    }
    
    public double getCollisionRadius() {
        final ConfigurationSection config = JedCoreConfig.getConfig(this.player);
        return config.getDouble("Abilities.Air.AirBlade.AbilityCollisionRadius");
    }
    
    public long getCooldown() {
        return this.cooldown;
    }
    
    public void setCooldown(final long cooldown) {
        this.cooldown = cooldown;
    }
    
    public String getName() {
        return "AirBlade";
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
        return "* JedCore Addon *\n" + config.getString("Abilities.Air.AirBlade.Description");
    }
    
    public void load() {
    }
    
    public void stop() {
    }
    
    public boolean isEnabled() {
        final ConfigurationSection config = JedCoreConfig.getConfig(this.player);
        return config.getBoolean("Abilities.Air.AirBlade.Enabled");
    }
}
