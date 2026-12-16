// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.plantbending.elementcraft;

import com.projectkorra.projectkorra.config.skills.SkillConfig;
import com.projectkorra.projectkorra.config.skills.plant.BlackthornConfig;
import com.projectkorra.projectkorra.data.skill.SkillType;
import org.bukkit.Material;
import com.projectkorra.projectkorra.ability.ElementalAbility;
import org.bukkit.entity.Entity;
import org.bukkit.Bukkit;
import org.bukkit.Sound;
import com.projectkorra.projectkorra.GeneralMethods;
import org.bukkit.Color;
import com.projectkorra.projectkorra.ProjectKorra;
import org.bukkit.entity.Player;
import org.bukkit.Particle;
import org.bukkit.Location;
import org.bukkit.entity.LivingEntity;
import com.projectkorra.projectkorra.data.skill.upgrade.Upgradeable;
import com.projectkorra.projectkorra.ability.PlantAbility;

public class Blackthorn extends PlantAbility implements Upgradeable
{
    private final int level;
    private final int range;
    private final long duration;
    private final long cooldown;
    private final int basePoisonDamage;
    private final int movementPoisonDamage;
    private LivingEntity target;
    private long endTime;
    private Location lastTargetLocation;
    private final Particle.DustOptions greenDust;
    private final Particle.DustOptions redDust;
    
    public Blackthorn(final Player player) {
        super(player);
        this.level = ProjectKorra.getSkillUpgradeService().getLevel(this.player, this);
        this.range = this.getSkillConfig().getRange(this.level);
        this.duration = this.getSkillConfig().getDuration(this.level);
        this.cooldown = this.getSkillConfig().getCooldown(this.level);
        this.basePoisonDamage = this.getSkillConfig().getBasePoisonDamage();
        this.movementPoisonDamage = this.getSkillConfig().getMovementPoisonDamage();
        this.greenDust = new Particle.DustOptions(Color.fromRGB(34, 139, 34), 1.0f);
        this.redDust = new Particle.DustOptions(Color.RED, 1.0f);
        if (GeneralMethods.isRegionProtectedFromBuild(player, "Blackthorn", player.getLocation())) {
            return;
        }
        if (!this.trySetCooldown()) {
            return;
        }
        if (!this.hasPlantSource(player, this.getSkillConfig().getSourceRange())) {
            return;
        }
        this.target = (LivingEntity)GeneralMethods.getTargetedEntity(player, this.range);
        if (this.target == null || this.target.equals(player)) {
            return;
        }
        this.endTime = System.currentTimeMillis() + this.duration;
        this.lastTargetLocation = this.target.getLocation().clone();
        this.applyBlackthorn();
        this.start();
    }
    
    private void applyBlackthorn() {
        for (int i = 0; i < 20; ++i) {
            final double angle = Math.random() * 2.0 * 3.141592653589793;
            final double radius = Math.random() * 2.0;
            final Location particleLoc = this.target.getLocation().clone().add(Math.cos(angle) * radius, Math.random() * 2.0, Math.sin(angle) * radius);
            Particle.REDSTONE.builder().color(this.greenDust.getColor()).location(particleLoc).count(1).spawn();
        }
        this.target.getWorld().playSound(this.target.getLocation(), Sound.BLOCK_GRASS_BREAK, 1.0f, 0.5f);
    }
    
    @Override
    public void progress() {
        if (System.currentTimeMillis() >= this.endTime || this.target == null || this.target.isDead()) {
            this.remove();
            return;
        }
        if (Bukkit.getCurrentTick() % 20 == 0) {
            this.applyPoisonDamage();
        }
        if (Bukkit.getCurrentTick() % 5 == 0) {
            this.createVisualEffects();
        }
    }
    
    private void applyPoisonDamage() {
        final Location currentLocation = this.target.getLocation();
        boolean hasMovedSignificantly = false;
        if (this.lastTargetLocation != null) {
            final double distance = currentLocation.distance(this.lastTargetLocation);
            hasMovedSignificantly = (distance >= 1.0);
        }
        final int damage = hasMovedSignificantly ? this.movementPoisonDamage : this.basePoisonDamage;
        this.target.damage((double)damage, (Entity)this.player);
        Particle.REDSTONE.builder().color(hasMovedSignificantly ? this.redDust.getColor() : this.greenDust.getColor()).location(this.target.getLocation().add(0.0, 1.0, 0.0)).count(hasMovedSignificantly ? 15 : 8).spawn();
        this.lastTargetLocation = currentLocation.clone();
    }
    
    private void createVisualEffects() {
        if (this.target == null) {
            return;
        }
        for (int i = 0; i < 8; ++i) {
            final double angle = 6.283185307179586 * i / 8.0 + System.currentTimeMillis() / 500.0;
            final double radius = 1.5;
            final Location particleLoc = this.target.getLocation().clone().add(Math.cos(angle) * radius, Math.sin(System.currentTimeMillis() / 300.0) * 0.5 + 1.0, Math.sin(angle) * radius);
            Particle.REDSTONE.builder().color(this.greenDust.getColor()).location(particleLoc).count(1).spawn();
        }
    }
    
    @Override
    public void remove() {
        super.remove();
        if (this.target != null && !this.target.isDead()) {
            Particle.VILLAGER_HAPPY.builder().location(this.target.getLocation().add(0.0, 1.0, 0.0)).count(10).spawn();
        }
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
        return (this.target != null) ? this.target.getLocation() : this.player.getLocation();
    }
    
    @Override
    public SkillType getSkillType() {
        return SkillType.U;
    }
    
    @Override
    public BlackthornConfig getSkillConfig() {
        return BlackthornConfig.getInstance();
    }
}
