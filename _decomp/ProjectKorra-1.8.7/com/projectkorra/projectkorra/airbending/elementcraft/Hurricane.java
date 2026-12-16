// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.airbending.elementcraft;

import com.projectkorra.projectkorra.config.skills.SkillConfig;
import com.projectkorra.projectkorra.data.skill.SkillType;
import com.projectkorra.projectkorra.config.skills.air.HurricaneConfig;
import org.bukkit.block.Block;
import java.util.Iterator;
import org.bukkit.Material;
import org.bukkit.block.BlockFace;
import java.util.concurrent.ThreadLocalRandom;
import com.projectkorra.projectkorra.ability.Ability;
import com.projectkorra.projectkorra.util.DamageHandler;
import org.bukkit.Bukkit;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Entity;
import com.projectkorra.projectkorra.GeneralMethods;
import com.projectkorra.projectkorra.ProjectKorra;
import org.bukkit.entity.Player;
import com.projectkorra.projectkorra.util.Expireable;
import org.bukkit.Location;
import com.projectkorra.projectkorra.data.skill.upgrade.Upgradeable;
import com.projectkorra.projectkorra.ability.AirAbility;

public class Hurricane extends AirAbility implements Upgradeable
{
    int level;
    int size;
    int spawnDistance;
    double damage;
    int captureRadius;
    long cooldown;
    long duration;
    Location location;
    Expireable expireable;
    int angle;
    
    public Hurricane(final Player player) {
        super(player);
        this.level = ProjectKorra.getSkillUpgradeService().getLevel(this.player, this);
        this.size = 9;
        this.spawnDistance = 9;
        this.damage = this.getSkillConfig().getDamage(this.level);
        this.captureRadius = this.getSkillConfig().getCaptureRadius(this.level);
        this.cooldown = this.getSkillConfig().getCooldown();
        this.duration = this.getSkillConfig().getDuration(this.level);
        this.angle = 0;
        if (GeneralMethods.isRegionProtectedFromBuild(player, "Hurricane", player.getLocation())) {
            return;
        }
        final Location playerLoc = player.getLocation();
        this.location = playerLoc.clone().add(playerLoc.getDirection().multiply(this.spawnDistance));
        if (GeneralMethods.isRegionProtectedFromBuild(player, "Hurricane", this.location)) {
            return;
        }
        this.expireable = new Expireable(this.duration, System.currentTimeMillis());
        if (!this.trySetCooldown()) {
            return;
        }
        this.start();
    }
    
    @Override
    public void progress() {
        if (this.expireable.isExpired()) {
            this.remove();
            return;
        }
        for (int h = 0; h < this.size; ++h) {
            double rad = Math.toRadians(this.angle);
            for (double h2 = 0.0; h2 < this.size; h2 += 0.5) {
                final double radius = this.convertToRadius(h + h2);
                final Location particleLocation = this.location.clone().add(Math.sin(rad) * radius, h + h2, Math.cos(rad) * radius);
                AirAbility.playAirbendingParticles(particleLocation, 1, 0.1f, 0.1f, 0.1f);
                rad += 0.1111111111111111;
            }
        }
        this.angle += 20;
        Location target = null;
        final Location tornadoCenter = this.location.clone().add(0.0, this.size / 4.0, 0.0);
        for (final Entity entity : this.location.getWorld().getNearbyEntities(tornadoCenter, (double)this.captureRadius, (double)this.captureRadius, (double)this.captureRadius)) {
            if (entity == this.player) {
                continue;
            }
            if (entity instanceof Player && GeneralMethods.isRegionProtectedFromBuild((Player)entity, "Hurricane", entity.getLocation())) {
                continue;
            }
            final Location distance = tornadoCenter.clone().subtract(entity.getLocation());
            final double distanceLength = distance.length();
            final double pullStrength = Math.max(0.0, (this.captureRadius - distanceLength) / 20.0);
            entity.setVelocity(distance.toVector().normalize().multiply(pullStrength));
            if (!(entity instanceof LivingEntity)) {
                continue;
            }
            if (Bukkit.getCurrentTick() % 20 == 0 && distanceLength < 2.0 && this.damage > 0.0) {
                DamageHandler.damageEntity(entity, this.damage, this);
            }
            if (distanceLength < 2.0) {
                continue;
            }
            if (target == null) {
                target = entity.getLocation();
            }
            else {
                if (entity.getLocation().distanceSquared(this.location) >= target.distanceSquared(this.location)) {
                    continue;
                }
                target = entity.getLocation();
            }
        }
        int iter;
        for (iter = 5; (target == null || !target.getBlock().isPassable()) && iter-- > 0; target = this.location.clone().add(ThreadLocalRandom.current().nextDouble() * 10.0 - 5.0, 0.0, ThreadLocalRandom.current().nextDouble() * 10.0 - 5.0), target = GeneralMethods.getBottomBlock(target, 3, 3).getLocation()) {}
        if (iter <= 0) {
            return;
        }
        Block tblock;
        while ((tblock = target.getBlock().getRelative(BlockFace.DOWN)).getType() == Material.AIR) {
            target = tblock.getLocation();
        }
        this.location.add(target.subtract(this.location).toVector().normalize().multiply(0.5));
    }
    
    public double convertToRadius(final double height) {
        return 0.1 * Math.pow(height, 1.75);
    }
    
    @Override
    public boolean isSneakAbility() {
        return false;
    }
    
    @Override
    public boolean isHarmlessAbility() {
        return this.damage == 0.0;
    }
    
    @Override
    public long getCooldown() {
        return this.cooldown;
    }
    
    @Override
    public String getName() {
        return this.getClass().getSimpleName();
    }
    
    @Override
    public Location getLocation() {
        return this.location;
    }
    
    @Override
    public HurricaneConfig getSkillConfig() {
        return HurricaneConfig.getInstance();
    }
    
    @Override
    public SkillType getSkillType() {
        return SkillType.U;
    }
}
