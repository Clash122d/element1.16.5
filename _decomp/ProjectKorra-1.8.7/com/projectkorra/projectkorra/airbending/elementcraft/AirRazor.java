// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.airbending.elementcraft;

import org.bukkit.entity.Entity;
import com.projectkorra.projectkorra.config.skills.SkillConfig;
import lombok.Generated;
import com.projectkorra.projectkorra.data.skill.SkillType;
import com.projectkorra.projectkorra.config.skills.air.AirRazorConfig;
import java.util.ArrayList;
import java.util.List;
import com.projectkorra.projectkorra.util.collision.Collider;
import com.projectkorra.projectkorra.util.CollisionDetector;
import com.projectkorra.projectkorra.ability.Ability;
import com.projectkorra.projectkorra.util.DamageHandler;
import com.projectkorra.projectkorra.util.collision.Sphere;
import com.projectkorra.projectkorra.GeneralMethods;
import com.projectkorra.projectkorra.ProjectKorra;
import org.bukkit.entity.Player;
import org.bukkit.util.Vector;
import org.bukkit.Location;
import com.projectkorra.projectkorra.data.skill.upgrade.Upgradeable;
import com.projectkorra.projectkorra.ability.AirAbility;

public class AirRazor extends AirAbility implements Upgradeable
{
    int level;
    private Location location;
    private Vector direction;
    private double travelled;
    private double growth;
    private long cooldown;
    private double range;
    private double damage;
    private double entityCollisionRadius;
    
    public AirRazor(final Player player) {
        super(player);
        this.level = ProjectKorra.getSkillUpgradeService().getLevel(this.player, this);
        this.cooldown = this.getSkillConfig().getCooldown(this.level);
        this.range = this.getSkillConfig().getRange(this.level) - 1;
        this.damage = this.getSkillConfig().getDamage(this.level);
        this.entityCollisionRadius = 1.0;
        this.growth = 1.0;
        this.location = player.getEyeLocation().clone();
        this.direction = player.getEyeLocation().getDirection().clone();
        if (GeneralMethods.isRegionProtectedFromBuild(player, "AirRazor", player.getLocation())) {
            return;
        }
        if (GeneralMethods.isRegionProtectedFromBuild(player, "AirRazor", this.location)) {
            return;
        }
        if (!this.trySetCooldown()) {
            return;
        }
        this.start();
    }
    
    @Override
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
            this.location = this.location.add(this.direction.multiply(1));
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
            if (GeneralMethods.isRegionProtectedFromBuild(this.player, "AirRazor", this.location)) {
                this.remove();
                return;
            }
            AirAbility.playAirbendingSound(this.location);
            final double pitch = -this.location.getPitch();
            Location lastLoc = this.location.clone();
            for (double i = -45.0 + pitch; i <= 45.0 + pitch; i += 8.0) {
                final Location tempLoc = this.location.clone();
                tempLoc.setPitch(0.0f);
                final Vector tempDir = tempLoc.getDirection().clone();
                tempDir.setY(0);
                final Vector newDir = tempDir.clone().multiply(this.growth * Math.cos(Math.toRadians(i)));
                tempLoc.add(newDir);
                tempLoc.setY(tempLoc.getY() + this.growth * Math.sin(Math.toRadians(i)));
                if (!GeneralMethods.isRegionProtectedFromBuild(this.player, "AirRazor", tempLoc)) {
                    AirAbility.playAirbendingParticles(tempLoc, 1, (float)Math.random() / 2.0f, (float)Math.random() / 2.0f, (float)Math.random() / 2.0f);
                    if (j == 0 && !lastLoc.getBlock().getLocation().equals((Object)tempLoc.getBlock().getLocation())) {
                        lastLoc = tempLoc;
                        CollisionDetector.checkEntityCollisions(this.player, new Sphere(tempLoc.toVector(), this.entityCollisionRadius), entity -> {
                            if (GeneralMethods.isRegionProtectedFromBuild(this.player, "AirRazor", entity.getLocation())) {
                                return false;
                            }
                            else {
                                DamageHandler.damageEntity(entity, this.damage, this);
                                return true;
                            }
                        });
                    }
                }
            }
        }
    }
    
    @Override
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
            if (!GeneralMethods.isRegionProtectedFromBuild(this.player, "AirRazor", tempLoc)) {
                locations.add(tempLoc);
            }
        }
        return locations;
    }
    
    @Override
    public String getName() {
        return "AirRazor";
    }
    
    @Override
    public boolean isHarmlessAbility() {
        return false;
    }
    
    @Override
    public boolean isSneakAbility() {
        return false;
    }
    
    @Override
    public AirRazorConfig getSkillConfig() {
        return AirRazorConfig.getInstance();
    }
    
    @Override
    public SkillType getSkillType() {
        return SkillType.A;
    }
    
    @Generated
    @Override
    public Location getLocation() {
        return this.location;
    }
    
    @Generated
    @Override
    public long getCooldown() {
        return this.cooldown;
    }
}
