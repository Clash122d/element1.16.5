// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.plantbending.elementcraft;

import org.bukkit.projectiles.ProjectileSource;
import com.projectkorra.projectkorra.config.skills.SkillConfig;
import com.projectkorra.projectkorra.config.skills.plant.PoisonousThornConfig;
import com.projectkorra.projectkorra.data.skill.SkillType;
import org.bukkit.Material;
import com.projectkorra.projectkorra.ability.ElementalAbility;
import org.bukkit.entity.Entity;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.event.EventHandler;
import org.bukkit.entity.LivingEntity;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.Location;
import org.bukkit.plugin.Plugin;
import org.bukkit.Bukkit;
import com.projectkorra.projectkorra.GeneralMethods;
import org.bukkit.Color;
import com.projectkorra.projectkorra.ProjectKorra;
import org.bukkit.entity.Player;
import org.bukkit.Particle;
import org.bukkit.entity.SmallFireball;
import org.bukkit.event.Listener;
import com.projectkorra.projectkorra.data.skill.upgrade.Upgradeable;
import com.projectkorra.projectkorra.ability.PlantAbility;

public class PoisonousThorn extends PlantAbility implements Upgradeable, Listener
{
    private SmallFireball thorn;
    private final int level;
    private final double velocityMultiplier;
    private final int damage;
    private final int poisonLevel;
    private final int poisonDuration;
    private final long cooldown;
    private final Particle.DustOptions greenDust;
    
    public PoisonousThorn(final Player player) {
        super(player);
        this.level = ProjectKorra.getSkillUpgradeService().getLevel(this.player, this);
        this.velocityMultiplier = this.getSkillConfig().getVelocityMultiplier();
        this.damage = this.getSkillConfig().getDamage(this.level);
        this.poisonLevel = this.getSkillConfig().getPoisonLevel(this.level);
        this.poisonDuration = this.getSkillConfig().getPoisonDuration(this.level);
        this.cooldown = this.getSkillConfig().getCooldown(this.level);
        this.greenDust = new Particle.DustOptions(Color.GREEN, 1.0f);
        if (GeneralMethods.isRegionProtectedFromBuild(player, "PoisonousThorn", player.getLocation())) {
            return;
        }
        if (!this.trySetCooldown()) {
            return;
        }
        if (!this.hasPlantSource(player, this.getSkillConfig().getSourceRange())) {
            return;
        }
        final Location location = player.getEyeLocation();
        this.thorn = (SmallFireball)location.getWorld().spawn(location.add(location.getDirection()), (Class)SmallFireball.class, fireball -> {
            fireball.setShooter((ProjectileSource)player);
            fireball.setVelocity(location.getDirection().multiply(this.velocityMultiplier));
            fireball.setYield(0.0f);
            fireball.setIsIncendiary(false);
        });
        Bukkit.getPluginManager().registerEvents((Listener)this, (Plugin)ProjectKorra.plugin);
        this.start();
    }
    
    @EventHandler
    public void onEntityDamage(final EntityDamageByEntityEvent event) {
        if (event.getDamager().equals(this.thorn) && event.getEntity() instanceof LivingEntity) {
            final LivingEntity target = (LivingEntity)event.getEntity();
            event.setCancelled(true);
            this.hitTarget(target);
        }
    }
    
    public void hitTarget(final LivingEntity entity) {
        final PotionEffect poison = new PotionEffect(PotionEffectType.POISON, this.poisonDuration, this.poisonLevel - 1);
        entity.addPotionEffect(poison);
        entity.damage((double)this.damage, (Entity)this.player);
        Particle.REDSTONE.builder().color(this.greenDust.getColor()).location(entity.getLocation().add(0.0, 1.0, 0.0)).count(10).spawn();
        this.remove();
    }
    
    public void progress() {
        if (this.thorn == null || this.thorn.isDead()) {
            this.remove();
            return;
        }
        if (Bukkit.getCurrentTick() % 2 != 0) {
            return;
        }
        Particle.REDSTONE.builder().color(this.greenDust.getColor()).location(this.thorn.getLocation()).count(3).spawn();
    }
    
    public void remove() {
        super.remove();
        EntityDamageByEntityEvent.getHandlerList().unregister((Listener)this);
        if (this.thorn != null && !this.thorn.isDead()) {
            this.thorn.remove();
        }
    }
    
    private boolean hasPlantSource(final Player player, final double range) {
        final Location center = player.getLocation();
        for (int x = (int)(-range); x <= range; ++x) {
            for (int y = (int)(-range); y <= range; ++y) {
                for (int z = (int)(-range); z <= range; ++z) {
                    final Location loc = center.clone().add((double)x, (double)y, (double)z);
                    final Material type = loc.getBlock().getType();
                    if (ElementalAbility.isPlant(loc.getBlock()) || type == Material.GRASS_BLOCK || type == Material.DIRT || type == Material.MOSSY_COBBLESTONE || type.name().contains("LEAVES") || type.name().contains("LOG") || type.name().contains("WOOD")) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
    
    public boolean isSneakAbility() {
        return false;
    }
    
    public boolean isHarmlessAbility() {
        return false;
    }
    
    public long getCooldown() {
        return this.cooldown;
    }
    
    public String getName() {
        return this.getClass().getSimpleName();
    }
    
    public Location getLocation() {
        return (this.thorn != null) ? this.thorn.getLocation() : this.player.getLocation();
    }
    
    @Override
    public SkillType getSkillType() {
        return SkillType.A;
    }
    
    public PoisonousThornConfig getSkillConfig() {
        return PoisonousThornConfig.getInstance();
    }
}
