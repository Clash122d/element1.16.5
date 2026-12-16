// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.plantbending.elementcraft;

import com.projectkorra.projectkorra.config.skills.SkillConfig;
import com.projectkorra.projectkorra.config.skills.plant.BarbedShotConfig;
import com.projectkorra.projectkorra.data.skill.SkillType;
import com.projectkorra.projectkorra.ability.ElementalAbility;
import org.bukkit.Sound;
import org.bukkit.Material;
import java.util.Iterator;
import org.bukkit.entity.LivingEntity;
import com.projectkorra.projectkorra.GeneralMethods;
import org.bukkit.Color;
import java.util.ArrayList;
import com.projectkorra.projectkorra.ProjectKorra;
import org.bukkit.entity.Player;
import org.bukkit.Particle;
import org.bukkit.entity.Entity;
import java.util.List;
import org.bukkit.util.Vector;
import org.bukkit.Location;
import com.projectkorra.projectkorra.data.skill.upgrade.Upgradeable;
import com.projectkorra.projectkorra.ability.PlantAbility;

public class BarbedShot extends PlantAbility implements Upgradeable
{
    private final int level;
    private final int damage;
    private final long cooldown;
    private final double range;
    private final double velocityMultiplier;
    private Location currentLocation;
    private Vector direction;
    private double distanceTraveled;
    private List<Entity> hitEntities;
    private final Particle.DustOptions brownDust;
    
    public BarbedShot(final Player player) {
        super(player);
        this.level = ProjectKorra.getSkillUpgradeService().getLevel(this.player, this);
        this.damage = this.getSkillConfig().getDamage(this.level);
        this.cooldown = this.getSkillConfig().getCooldown(this.level);
        this.range = this.getSkillConfig().getRange();
        this.velocityMultiplier = this.getSkillConfig().getVelocityMultiplier();
        this.distanceTraveled = 0.0;
        this.hitEntities = new ArrayList<Entity>();
        this.brownDust = new Particle.DustOptions(Color.fromRGB(139, 69, 19), 1.0f);
        if (GeneralMethods.isRegionProtectedFromBuild(player, "BarbedShot", player.getLocation())) {
            return;
        }
        if (!this.trySetCooldown()) {
            return;
        }
        if (!this.hasPlantSource(player, this.getSkillConfig().getSourceRange())) {
            return;
        }
        this.currentLocation = player.getEyeLocation().clone();
        this.direction = player.getLocation().getDirection().normalize().multiply(this.velocityMultiplier);
        this.start();
    }
    
    @Override
    public void progress() {
        if (this.distanceTraveled >= this.range) {
            this.remove();
            return;
        }
        this.currentLocation.add(this.direction);
        this.distanceTraveled += this.direction.length();
        Particle.REDSTONE.builder().color(this.brownDust.getColor()).location(this.currentLocation).count(3).spawn();
        for (final Entity entity : this.currentLocation.getWorld().getNearbyEntities(this.currentLocation, 1.0, 1.0, 1.0)) {
            if (entity instanceof LivingEntity && entity != this.player && !this.hitEntities.contains(entity)) {
                this.hitTarget((LivingEntity)entity);
                this.hitEntities.add(entity);
            }
        }
        if (this.currentLocation.getBlock().getType().isSolid()) {
            this.remove();
        }
    }
    
    private void hitTarget(final LivingEntity target) {
        target.damage((double)this.damage, (Entity)this.player);
        Particle.BLOCK_CRACK.builder().location(target.getLocation().add(0.0, 1.0, 0.0)).count(15).data((Object)Material.OAK_LEAVES.createBlockData()).spawn();
        target.getWorld().playSound(target.getLocation(), Sound.BLOCK_GRASS_BREAK, 1.0f, 0.8f);
    }
    
    private boolean hasPlantSource(final Player player, final double range) {
        final Location center = player.getLocation();
        for (int x = (int)(-range); x <= range; ++x) {
            for (int y = (int)(-range); y <= range; ++y) {
                for (int z = (int)(-range); z <= range; ++z) {
                    final Location loc = center.clone().add((double)x, (double)y, (double)z);
                    final Material type = loc.getBlock().getType();
                    if (ElementalAbility.isPlant(loc.getBlock()) || type == Material.GRASS_BLOCK || type == Material.DIRT || type.name().contains("LEAVES") || type.name().contains("LOG") || type.name().contains("WOOD")) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
    
    @Override
    public boolean isSneakAbility() {
        return false;
    }
    
    @Override
    public boolean isHarmlessAbility() {
        return false;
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
        return (this.currentLocation != null) ? this.currentLocation : this.player.getLocation();
    }
    
    @Override
    public SkillType getSkillType() {
        return SkillType.D;
    }
    
    @Override
    public BarbedShotConfig getSkillConfig() {
        return BarbedShotConfig.getInstance();
    }
}
