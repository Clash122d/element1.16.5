// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.chiblocking.elementcraft;

import com.projectkorra.projectkorra.config.skills.SkillConfig;
import com.projectkorra.projectkorra.config.skills.chiblock.ParalysisConfig;
import com.projectkorra.projectkorra.data.skill.SkillType;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import com.projectkorra.projectkorra.ability.Ability;
import org.bukkit.event.entity.ProjectileHitEvent;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.entity.Projectile;
import org.bukkit.entity.LivingEntity;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.Location;
import org.bukkit.Sound;
import org.bukkit.plugin.Plugin;
import org.bukkit.Bukkit;
import com.projectkorra.projectkorra.GeneralMethods;
import org.bukkit.Color;
import com.projectkorra.projectkorra.ProjectKorra;
import org.bukkit.entity.Player;
import org.bukkit.Particle;
import org.bukkit.event.Listener;
import com.projectkorra.projectkorra.data.skill.upgrade.Upgradeable;
import com.projectkorra.projectkorra.ability.ChiAbility;

public class Paralysis extends ChiAbility implements Upgradeable, Listener
{
    private final int level;
    private final long windowDuration;
    private final int paralysisDuration;
    private final long cooldown;
    private long endTime;
    private boolean isActive;
    private final Particle.DustOptions purpleDust;
    
    public Paralysis(final Player player) {
        super(player);
        this.level = ProjectKorra.getSkillUpgradeService().getLevel(this.player, this);
        this.windowDuration = this.getSkillConfig().getWindowDuration(this.level);
        this.paralysisDuration = this.getSkillConfig().getParalysisDuration(this.level);
        this.cooldown = this.getSkillConfig().getCooldown(this.level);
        this.isActive = false;
        this.purpleDust = new Particle.DustOptions(Color.fromRGB(128, 0, 128), 1.0f);
        if (GeneralMethods.isRegionProtectedFromBuild(player, "Paralysis", player.getLocation())) {
            return;
        }
        if (!this.trySetCooldown()) {
            return;
        }
        this.endTime = System.currentTimeMillis() + this.windowDuration;
        this.isActive = true;
        Bukkit.getPluginManager().registerEvents((Listener)this, (Plugin)ProjectKorra.plugin);
        this.createActivationEffect();
        this.start();
    }
    
    private void createActivationEffect() {
        final Location playerLoc = this.player.getLocation().add(0.0, 1.0, 0.0);
        for (int i = 0; i < 15; ++i) {
            final double angle = Math.random() * 2.0 * 3.141592653589793;
            final double radius = Math.random() * 1.5;
            final Location particleLoc = playerLoc.clone().add(Math.cos(angle) * radius, Math.random() * 1.5 - 0.75, Math.sin(angle) * radius);
            Particle.REDSTONE.builder().color(this.purpleDust.getColor()).location(particleLoc).count(1).spawn();
        }
        this.player.getWorld().playSound(this.player.getLocation(), Sound.ENTITY_WITCH_CELEBRATE, 1.0f, 1.5f);
        this.player.sendMessage("§5\u041f\u0430\u0440\u0430\u043b\u0438\u0447 \u0430\u043a\u0442\u0438\u0432\u0438\u0440\u043e\u0432\u0430\u043d! \u0423 \u0432\u0430\u0441 \u0435\u0441\u0442\u044c 5 \u0441\u0435\u043a\u0443\u043d\u0434 \u0434\u043b\u044f \u0430\u0442\u0430\u043a\u0438.");
    }
    
    @EventHandler(priority = EventPriority.HIGH)
    public void onEntityDamage(final EntityDamageByEntityEvent event) {
        if (!this.isActive) {
            return;
        }
        LivingEntity target = null;
        boolean isValidAttack = false;
        if (event.getDamager() instanceof Player && event.getDamager().equals(this.player)) {
            if (event.getEntity() instanceof final LivingEntity livingEntity) {
                target = livingEntity;
                isValidAttack = true;
            }
        }
        else if (event.getDamager() instanceof final Projectile projectile) {
            if (projectile.getShooter() instanceof Player && projectile.getShooter().equals(this.player) && event.getEntity() instanceof LivingEntity) {
                target = (LivingEntity)event.getEntity();
                isValidAttack = true;
            }
        }
        if (isValidAttack && target != null) {
            this.applyParalysis(target);
        }
    }
    
    @EventHandler
    public void onProjectileHit(final ProjectileHitEvent event) {
        if (!this.isActive) {
            return;
        }
        final Projectile projectile = event.getEntity();
        if (projectile.getShooter() instanceof Player && projectile.getShooter().equals(this.player) && event.getHitEntity() instanceof LivingEntity) {
            final LivingEntity target = (LivingEntity)event.getHitEntity();
            this.applyParalysis(target);
        }
    }
    
    private void applyParalysis(final LivingEntity target) {
        if (GeneralMethods.isRegionProtectedFromBuild(this, target.getLocation())) {
            return;
        }
        final PotionEffect paralysisSlowness = new PotionEffect(PotionEffectType.SLOW, this.paralysisDuration * 20, 255, false, true);
        target.addPotionEffect(paralysisSlowness);
        final PotionEffect jumpReduction = new PotionEffect(PotionEffectType.SLOW_FALLING, this.paralysisDuration * 20, 0, false, false);
        target.addPotionEffect(jumpReduction);
        this.createParalysisEffect(target.getLocation());
        target.getWorld().playSound(target.getLocation(), Sound.ENTITY_WITCH_HURT, 1.0f, 0.8f);
        this.player.sendMessage("§5\u041f\u0430\u0440\u0430\u043b\u0438\u0447 \u043f\u0440\u0438\u043c\u0435\u043d\u0435\u043d!");
        if (target instanceof final Player player) {
            player.sendMessage("§5\u0412\u044b \u043f\u0430\u0440\u0430\u043b\u0438\u0437\u043e\u0432\u0430\u043d\u044b!");
        }
        this.isActive = false;
        this.remove();
    }
    
    private void createParalysisEffect(final Location location) {
        final Location effectLoc = location.add(0.0, 1.0, 0.0);
        for (int i = 0; i < 20; ++i) {
            final double angle = Math.random() * 2.0 * 3.141592653589793;
            final double radius = Math.random() * 1.2;
            final Location particleLoc = effectLoc.clone().add(Math.cos(angle) * radius, Math.random() * 2.0 - 1.0, Math.sin(angle) * radius);
            Particle.REDSTONE.builder().color(this.purpleDust.getColor()).location(particleLoc).count(1).spawn();
        }
        Particle.SPELL_WITCH.builder().location(effectLoc).count(10).spawn();
    }
    
    public void progress() {
        if (!this.isActive) {
            this.remove();
            return;
        }
        if (System.currentTimeMillis() >= this.endTime) {
            this.player.sendMessage("§5\u0412\u0440\u0435\u043c\u044f \u0434\u043b\u044f \u043f\u0440\u0438\u043c\u0435\u043d\u0435\u043d\u0438\u044f \u043f\u0430\u0440\u0430\u043b\u0438\u0447\u0430 \u0438\u0441\u0442\u0435\u043a\u043b\u043e.");
            this.remove();
            return;
        }
        if (Bukkit.getCurrentTick() % 10 == 0) {
            this.createActiveEffect();
        }
    }
    
    private void createActiveEffect() {
        final Location handLoc = GeneralMethods.getMainHandLocation(this.player);
        for (int i = 0; i < 2; ++i) {
            final Location particleLoc = handLoc.clone().add((Math.random() - 0.5) * 0.3, (Math.random() - 0.5) * 0.3, (Math.random() - 0.5) * 0.3);
            Particle.REDSTONE.builder().color(this.purpleDust.getColor()).location(particleLoc).count(1).spawn();
        }
    }
    
    public void remove() {
        super.remove();
        EntityDamageByEntityEvent.getHandlerList().unregister((Listener)this);
        ProjectileHitEvent.getHandlerList().unregister((Listener)this);
        this.isActive = false;
        if (this.player.isOnline()) {
            Particle.REDSTONE.builder().color(this.purpleDust.getColor()).location(this.player.getLocation().add(0.0, 1.0, 0.0)).count(5).spawn();
        }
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
        return this.player.getLocation();
    }
    
    @Override
    public SkillType getSkillType() {
        return SkillType.H;
    }
    
    public ParalysisConfig getSkillConfig() {
        return ParalysisConfig.getInstance();
    }
}
