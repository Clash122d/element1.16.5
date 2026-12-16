// 
// Decompiled by Procyon v0.6.0
// 

package com.jedk1.jedcore.ability.waterbending;

import com.jedk1.jedcore.util.CollisionInitializer;
import org.bukkit.entity.Entity;
import com.jedk1.jedcore.JedCore;
import com.jedk1.jedcore.collision.Collider;
import com.jedk1.jedcore.collision.CollisionDetector;
import com.projectkorra.projectkorra.util.DamageHandler;
import com.jedk1.jedcore.collision.AABB;
import com.jedk1.jedcore.util.RegenTempBlock;
import org.bukkit.block.BlockFace;
import com.projectkorra.projectkorra.GeneralMethods;
import com.jedk1.jedcore.util.VersionUtil;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import com.projectkorra.projectkorra.ability.Ability;
import org.bukkit.util.Vector;
import org.bukkit.Location;
import com.projectkorra.projectkorra.ability.AddonAbility;
import com.projectkorra.projectkorra.ability.WaterAbility;

public class WaterBlast extends WaterAbility implements AddonAbility
{
    private Location location;
    private Vector direction;
    private Ability ability;
    private double travelled;
    private double range;
    private double damage;
    private double speed;
    private double entityCollisionRadius;
    private double abilityCollisionRadius;
    
    public WaterBlast(final Player player, final Location origin, final double range, final double damage, final double speed, final double entityCollisionRadius, final double abilityCollisionRadius, final Ability ability) {
        super(player);
        this.range = range;
        this.damage = damage;
        this.speed = speed;
        this.ability = ability;
        this.location = origin;
        this.entityCollisionRadius = entityCollisionRadius;
        this.abilityCollisionRadius = abilityCollisionRadius;
        this.start();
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
        if (!this.advanceAttack()) {
            this.remove();
        }
    }
    
    private boolean advanceAttack() {
        final int steps = (int)Math.ceil(this.speed);
        final double remainder = this.speed - Math.floor(this.speed);
        for (int i = 0; i < steps; ++i) {
            double stepSpeed = 1.0;
            if (remainder > 0.0 && i == steps - 1) {
                stepSpeed = remainder;
            }
            this.travelled += stepSpeed;
            if (this.travelled >= this.range) {
                return false;
            }
            if (!this.player.isDead()) {
                Location target = VersionUtil.getTargetedLocation(this.player, this.range, Material.WATER, Material.WATER);
                if (this.location.distanceSquared(target) <= 1.0) {
                    target = target.add(this.player.getLocation().getDirection());
                }
                this.direction = GeneralMethods.getDirection(this.location, target).normalize();
            }
            this.location = this.location.add(this.direction.clone().multiply(stepSpeed));
            if (GeneralMethods.isSolid(this.location.getBlock())) {
                if (GeneralMethods.isSolid(this.location.getBlock().getRelative(BlockFace.UP))) {
                    return false;
                }
                this.location.add(0.0, 1.0, 0.0);
            }
            if (!this.isTransparent(this.location.getBlock()) || GeneralMethods.isRegionProtectedFromBuild((Ability)this, this.location)) {
                return false;
            }
            playWaterbendingSound(this.location);
            RegenTempBlock.addTempRegen(this.location.getBlock(), Material.WATER, (byte)8, 250L);
            if (this.travelled >= 3.0) {
                final AABB collider = AABB.BlockBounds.at(this.location).scale(this.entityCollisionRadius * 2.0);
                final boolean hit = CollisionDetector.checkEntityCollisions(this.player, collider, entity -> {
                    DamageHandler.damageEntity(entity, this.damage, this.ability);
                    return true;
                });
                if (hit) {
                    return false;
                }
            }
        }
        return true;
    }
    
    public long getCooldown() {
        return 0L;
    }
    
    public Location getLocation() {
        return this.location;
    }
    
    public double getCollisionRadius() {
        return this.abilityCollisionRadius;
    }
    
    public String getName() {
        return "WaterBlast";
    }
    
    public boolean isHiddenAbility() {
        return true;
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
        return null;
    }
    
    public void load() {
    }
    
    public void stop() {
    }
    
    public boolean isEnabled() {
        return true;
    }
    
    static {
        CollisionInitializer.abilityMap.put("WaterBlast", "WaterGimbal");
    }
}
