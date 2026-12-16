// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.firebending;

import java.util.Collection;
import java.util.ArrayList;
import java.util.List;
import java.util.Iterator;
import java.util.Random;
import com.projectkorra.projectkorra.util.DamageHandler;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Entity;
import com.projectkorra.projectkorra.util.ParticleEffect;
import com.projectkorra.projectkorra.ability.Ability;
import com.projectkorra.projectkorra.GeneralMethods;
import org.bukkit.Material;
import java.util.concurrent.ConcurrentHashMap;
import com.projectkorra.projectkorra.ability.CoreAbility;
import org.bukkit.entity.Player;
import org.bukkit.Location;
import java.util.Map;
import org.bukkit.util.Vector;
import com.projectkorra.projectkorra.ability.FireAbility;

public class FireManipulation extends FireAbility
{
    private long streamCooldown;
    private double streamRange;
    private double streamDamage;
    private double streamSpeed;
    private int streamParticles;
    private boolean streamSneaking;
    private long streamRemoveTime;
    private Vector streamSneakDirection;
    private long shieldCooldown;
    private double shieldRange;
    private double shieldDamage;
    private int shieldParticles;
    private long maxDuration;
    private FireManipulationType fireManipulationType;
    private boolean firing;
    private boolean charging;
    private Map<Location, Long> points;
    private Location shotPoint;
    private Location origin;
    private Location focalPoint;
    
    public FireManipulation(final Player player, final FireManipulationType fireManipulationType) {
        super(player);
        this.streamSneaking = true;
        this.streamRemoveTime = 0L;
        if (!this.bPlayer.canBend(this)) {
            return;
        }
        this.fireManipulationType = fireManipulationType;
        this.setFields();
        this.start();
    }
    
    public void setFields() {
        if (this.fireManipulationType == FireManipulationType.SHIFT) {
            this.streamCooldown = CoreAbility.getConfig().getLong("Abilities.Fire.FireManipulation.Stream.Cooldown");
            this.streamRange = CoreAbility.getConfig().getDouble("Abilities.Fire.FireManipulation.Stream.Range");
            this.streamDamage = CoreAbility.getConfig().getDouble("Abilities.Fire.FireManipulation.Stream.Damage");
            this.streamSpeed = CoreAbility.getConfig().getDouble("Abilities.Fire.FireManipulation.Stream.Speed");
            this.streamParticles = CoreAbility.getConfig().getInt("Abilities.Fire.FireManipulation.Stream.Particles");
            this.shieldCooldown = CoreAbility.getConfig().getLong("Abilities.Fire.FireManipulation.Shield.Cooldown");
            this.shieldRange = CoreAbility.getConfig().getDouble("Abilities.Fire.FireManipulation.Shield.Range");
            this.shieldDamage = CoreAbility.getConfig().getDouble("Abilities.Fire.FireManipulation.Shield.Damage");
            this.shieldParticles = CoreAbility.getConfig().getInt("Abilities.Fire.FireManipulation.Shield.Particles");
            this.maxDuration = CoreAbility.getConfig().getLong("Abilities.Fire.FireManipulation.Shield.MaxDuration");
            this.points = new ConcurrentHashMap<Location, Long>();
        }
        else if (this.fireManipulationType == FireManipulationType.CLICK) {}
    }
    
    public void click() {
        if (System.currentTimeMillis() - this.getStartTime() > 1500L && !this.firing && !this.charging) {
            this.charging = true;
            this.focalPoint = GeneralMethods.getTargetedLocation(this.player, this.shieldRange * 2.0, new Material[0]);
            this.origin = this.player.getLocation().clone();
        }
    }
    
    @Override
    public void progress() {
        if (!this.bPlayer.canBend(this)) {
            this.remove();
            return;
        }
        if (!this.firing && !this.charging) {
            if (!this.player.isSneaking()) {
                this.bPlayer.addCooldown(this, this.shieldCooldown);
                this.remove();
                return;
            }
            if (System.currentTimeMillis() - this.getStartTime() > this.maxDuration) {
                this.bPlayer.addCooldown(this, this.shieldCooldown);
                this.remove();
                return;
            }
            final Location targetLocation = GeneralMethods.getTargetedLocation(this.player, this.shieldRange, new Material[0]);
            this.points.put(targetLocation, System.currentTimeMillis());
            for (final Location point : this.points.keySet()) {
                if (System.currentTimeMillis() - this.points.get(point) > 1500L) {
                    this.points.remove(point);
                    return;
                }
                ParticleEffect.FLAME.display(point, 0.25f, 0.25f, 0.25f, 0.0f, 12);
                ParticleEffect.SMOKE.display(point, 0.25f, 0.25f, 0.25f, 0.0f, 6);
                for (final Entity entity : GeneralMethods.getEntitiesAroundPoint(point, 1.2)) {
                    if (entity instanceof LivingEntity && entity.getUniqueId() != this.player.getUniqueId()) {
                        DamageHandler.damageEntity(entity, this.shieldDamage, this);
                    }
                }
                if (new Random().nextInt(this.points.keySet().size()) != 0) {
                    continue;
                }
                FireAbility.playFirebendingSound(point);
            }
        }
        else if (!this.firing && this.charging) {
            if (!this.player.isSneaking()) {
                this.remove();
                return;
            }
            boolean readyToFire = true;
            for (final Location point : this.points.keySet()) {
                if (point.distance(this.focalPoint) > 1.0) {
                    readyToFire = false;
                }
            }
            if (readyToFire) {
                this.shotPoint = this.focalPoint.clone();
                this.firing = true;
                return;
            }
            for (final Location point : this.points.keySet()) {
                final Vector direction = this.focalPoint.toVector().subtract(point.toVector());
                point.add(direction.clone().multiply(this.streamSpeed / 5.0));
                ParticleEffect.FLAME.display(point, 0.25f, 0.25f, 0.25f, 0.0f, this.shieldParticles);
                ParticleEffect.SMOKE.display(point, 0.25f, 0.25f, 0.25f, 0.0f, this.shieldParticles / 2);
            }
        }
        else {
            Vector direction2 = this.player.getLocation().getDirection().clone();
            if (this.streamSneaking && !this.player.isSneaking()) {
                this.streamSneaking = false;
                this.streamRemoveTime = System.currentTimeMillis();
                this.streamSneakDirection = direction2;
            }
            if (!this.streamSneaking) {
                direction2 = this.streamSneakDirection;
                if (System.currentTimeMillis() - this.streamRemoveTime > 1000L) {
                    this.bPlayer.addCooldown(this, this.streamCooldown);
                    this.remove();
                    return;
                }
            }
            this.shotPoint.add(direction2.multiply(this.streamSpeed));
            if (this.shotPoint.distance(this.origin) > this.streamRange) {
                this.bPlayer.addCooldown(this, this.streamCooldown);
                this.remove();
                return;
            }
            if (GeneralMethods.isSolid(this.shotPoint.getBlock())) {
                this.bPlayer.addCooldown(this);
                this.remove();
                return;
            }
            ParticleEffect.FLAME.display(this.shotPoint, 0.5f, 0.5f, 0.5f, 0.01f, this.streamParticles);
            ParticleEffect.SMOKE.display(this.shotPoint, 0.5f, 0.5f, 0.5f, 0.01f, this.streamParticles / 2);
            for (final Entity entity2 : GeneralMethods.getEntitiesAroundPoint(this.shotPoint, 2.0)) {
                if (entity2 instanceof LivingEntity && entity2.getUniqueId() != this.player.getUniqueId()) {
                    DamageHandler.damageEntity(entity2, this.streamDamage, this);
                }
            }
            if (new Random().nextInt(5) == 0) {
                FireAbility.playFirebendingSound(this.shotPoint);
            }
        }
    }
    
    @Override
    public boolean isSneakAbility() {
        return true;
    }
    
    @Override
    public boolean isHarmlessAbility() {
        return false;
    }
    
    @Override
    public long getCooldown() {
        return 0L;
    }
    
    @Override
    public String getName() {
        return "FireManipulation";
    }
    
    @Override
    public Location getLocation() {
        return null;
    }
    
    @Override
    public List<Location> getLocations() {
        final List<Location> locations = new ArrayList<Location>();
        locations.addAll(this.points.keySet());
        return locations;
    }
    
    public FireManipulationType getFireManipulationType() {
        return this.fireManipulationType;
    }
    
    @Override
    public double getCollisionRadius() {
        return 0.4;
    }
    
    public enum FireManipulationType
    {
        SHIFT, 
        CLICK;
    }
}
