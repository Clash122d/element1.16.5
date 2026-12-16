// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.plantbending.elementcraft;

import org.bukkit.projectiles.ProjectileSource;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import com.projectkorra.projectkorra.config.skills.SkillConfig;
import com.projectkorra.projectkorra.config.skills.plant.PoisonCloudConfig;
import com.projectkorra.projectkorra.data.skill.SkillType;
import org.bukkit.Material;
import com.projectkorra.projectkorra.ability.ElementalAbility;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Sound;
import com.projectkorra.projectkorra.GeneralMethods;
import org.bukkit.Color;
import com.projectkorra.projectkorra.ProjectKorra;
import org.bukkit.entity.Player;
import org.bukkit.Particle;
import org.bukkit.entity.AreaEffectCloud;
import com.projectkorra.projectkorra.data.skill.upgrade.Upgradeable;
import com.projectkorra.projectkorra.ability.PlantAbility;

public class PoisonCloud extends PlantAbility implements Upgradeable
{
    private final int level;
    private final int radius;
    private final long duration;
    private final long cooldown;
    private AreaEffectCloud cloud;
    private final Particle.DustOptions greenDust;
    
    public PoisonCloud(final Player player) {
        super(player);
        this.level = ProjectKorra.getSkillUpgradeService().getLevel(this.player, this);
        this.radius = this.getSkillConfig().getRadius(this.level);
        this.duration = this.getSkillConfig().getDuration(this.level);
        this.cooldown = this.getSkillConfig().getCooldown(this.level);
        this.greenDust = new Particle.DustOptions(Color.GREEN, 1.0f);
        if (GeneralMethods.isRegionProtectedFromBuild(player, "PoisonCloud", player.getLocation())) {
            return;
        }
        if (!this.trySetCooldown()) {
            return;
        }
        if (!this.hasPlantSource(player, this.getSkillConfig().getSourceRange())) {
            return;
        }
        this.createPoisonCloud();
        this.start();
    }
    
    private void createPoisonCloud() {
        final Location cloudLocation = this.player.getLocation().add(0.0, 3.0, 0.0);
        this.cloud = (AreaEffectCloud)this.player.getWorld().spawn(cloudLocation, (Class)AreaEffectCloud.class, areaCloud -> {
            areaCloud.setRadius((float)this.radius);
            areaCloud.setDuration((int)(this.duration / 50L));
            areaCloud.setRadiusOnUse(0.0f);
            areaCloud.setRadiusPerTick(0.0f);
            areaCloud.addCustomEffect(new PotionEffect(PotionEffectType.POISON, (int)(this.duration / 50L), 0), true);
            areaCloud.setParticle(Particle.SPELL_MOB);
            areaCloud.setColor(Color.GREEN);
            areaCloud.setSource((ProjectileSource)this.player);
        });
        this.player.getWorld().playSound(cloudLocation, Sound.ENTITY_SPLASH_POTION_BREAK, 1.0f, 0.8f);
    }
    
    @Override
    public void progress() {
        if (this.cloud == null || this.cloud.isDead()) {
            this.remove();
            return;
        }
        if (Bukkit.getCurrentTick() % 5 == 0) {
            final Location cloudLoc = this.cloud.getLocation();
            for (int i = 0; i < 10; ++i) {
                final double angle = Math.random() * 2.0 * 3.141592653589793;
                final double cloudRadius = Math.random() * this.radius;
                final Location particleLoc = cloudLoc.clone().add(Math.cos(angle) * cloudRadius, Math.random() * 2.0 - 1.0, Math.sin(angle) * cloudRadius);
                Particle.REDSTONE.builder().color(this.greenDust.getColor()).location(particleLoc).count(1).spawn();
            }
        }
    }
    
    @Override
    public void remove() {
        super.remove();
        if (this.cloud != null && !this.cloud.isDead()) {
            this.cloud.remove();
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
        return (this.cloud != null) ? this.cloud.getLocation() : this.player.getLocation();
    }
    
    @Override
    public SkillType getSkillType() {
        return SkillType.H;
    }
    
    @Override
    public PoisonCloudConfig getSkillConfig() {
        return PoisonCloudConfig.getInstance();
    }
}
