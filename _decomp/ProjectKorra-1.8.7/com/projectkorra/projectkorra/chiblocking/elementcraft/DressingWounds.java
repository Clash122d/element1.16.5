// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.chiblocking.elementcraft;

import com.projectkorra.projectkorra.config.skills.SkillConfig;
import com.projectkorra.projectkorra.config.skills.chiblock.DressingWoundsConfig;
import com.projectkorra.projectkorra.data.skill.SkillType;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.event.EventHandler;
import org.bukkit.event.player.PlayerMoveEvent;
import org.bukkit.Sound;
import org.bukkit.plugin.Plugin;
import org.bukkit.Bukkit;
import com.projectkorra.projectkorra.GeneralMethods;
import org.bukkit.Color;
import com.projectkorra.projectkorra.ProjectKorra;
import org.bukkit.entity.Player;
import org.bukkit.Particle;
import org.bukkit.Location;
import org.bukkit.event.Listener;
import com.projectkorra.projectkorra.data.skill.upgrade.Upgradeable;
import com.projectkorra.projectkorra.ability.ChiAbility;

public class DressingWounds extends ChiAbility implements Upgradeable, Listener
{
    private final int level;
    private final long channelTime;
    private final int healAmount;
    private final long cooldown;
    private final boolean removeDebuffs;
    private long startTime;
    private long endTime;
    private Location channelLocation;
    private boolean isChanneling;
    private boolean healingCompleted;
    private final Particle.DustOptions greenDust;
    
    public DressingWounds(final Player player) {
        super(player);
        this.level = ProjectKorra.getSkillUpgradeService().getLevel(this.player, this);
        this.channelTime = this.getSkillConfig().getChannelTime(this.level);
        this.healAmount = this.getSkillConfig().getHealAmount(this.level);
        this.cooldown = this.getSkillConfig().getCooldown(this.level);
        this.removeDebuffs = this.getSkillConfig().isRemoveDebuffs(this.level);
        this.isChanneling = false;
        this.healingCompleted = false;
        this.greenDust = new Particle.DustOptions(Color.fromRGB(0, 255, 0), 1.0f);
        if (GeneralMethods.isRegionProtectedFromBuild(player, "DressingWounds", player.getLocation())) {
            return;
        }
        if (!this.trySetCooldown()) {
            return;
        }
        this.startTime = System.currentTimeMillis();
        this.endTime = this.startTime + this.channelTime;
        this.channelLocation = player.getLocation().clone();
        this.isChanneling = true;
        Bukkit.getPluginManager().registerEvents((Listener)this, (Plugin)ProjectKorra.plugin);
        this.createChannelStartEffect();
        this.start();
    }
    
    private void createChannelStartEffect() {
        final Location playerLoc = this.player.getLocation().add(0.0, 1.0, 0.0);
        for (int i = 0; i < 10; ++i) {
            final double angle = Math.random() * 2.0 * 3.141592653589793;
            final double radius = Math.random() * 1.0;
            final Location particleLoc = playerLoc.clone().add(Math.cos(angle) * radius, Math.random() * 1.0, Math.sin(angle) * radius);
            Particle.REDSTONE.builder().color(this.greenDust.getColor()).location(particleLoc).count(1).spawn();
        }
        this.player.getWorld().playSound(this.player.getLocation(), Sound.BLOCK_ENCHANTMENT_TABLE_USE, 0.5f, 1.5f);
    }
    
    @EventHandler
    public void onPlayerMove(final PlayerMoveEvent event) {
        if (!event.getPlayer().equals(this.player) || !this.isChanneling) {
            return;
        }
        if (event.getTo() != null && (Math.abs(event.getTo().getX() - this.channelLocation.getX()) > 0.1 || Math.abs(event.getTo().getZ() - this.channelLocation.getZ()) > 0.1 || Math.abs(event.getTo().getY() - this.channelLocation.getY()) > 0.5)) {
            this.interruptChanneling();
        }
    }
    
    private void interruptChanneling() {
        this.isChanneling = false;
        Particle.SMOKE_NORMAL.builder().location(this.player.getLocation().add(0.0, 1.0, 0.0)).count(10).spawn();
        this.player.getWorld().playSound(this.player.getLocation(), Sound.BLOCK_FIRE_EXTINGUISH, 0.5f, 1.0f);
        this.remove();
    }
    
    public void progress() {
        if (!this.isChanneling || this.healingCompleted) {
            return;
        }
        final long currentTime = System.currentTimeMillis();
        if (currentTime >= this.endTime) {
            this.completeHealing();
            return;
        }
        if (Bukkit.getCurrentTick() % 5 == 0) {
            this.createChannelEffect();
        }
    }
    
    private void createChannelEffect() {
        final double progress = (System.currentTimeMillis() - this.startTime) / (double)this.channelTime;
        final double height = progress * 2.0;
        for (int i = 0; i < 3; ++i) {
            final double angle = System.currentTimeMillis() / 100.0 + i * 3.141592653589793 * 2.0 / 3.0;
            final double radius = 0.8 * (1.0 - progress * 0.3);
            final Location particleLoc = this.player.getLocation().add(Math.cos(angle) * radius, height, Math.sin(angle) * radius);
            Particle.REDSTONE.builder().color(this.greenDust.getColor()).location(particleLoc).count(1).spawn();
        }
    }
    
    private void completeHealing() {
        this.healingCompleted = true;
        this.isChanneling = false;
        final double currentHealth = this.player.getHealth();
        final double maxHealth = this.player.getMaxHealth();
        final double newHealth = Math.min(maxHealth, currentHealth + this.healAmount);
        this.player.setHealth(newHealth);
        if (this.removeDebuffs) {
            this.removeNegativeEffects();
        }
        this.createHealingCompleteEffect();
        this.player.getWorld().playSound(this.player.getLocation(), Sound.ENTITY_PLAYER_LEVELUP, 0.8f, 1.5f);
        this.remove();
    }
    
    private void removeNegativeEffects() {
        final PotionEffectType[] array;
        final PotionEffectType[] negativeEffects = array = new PotionEffectType[] { PotionEffectType.POISON, PotionEffectType.WITHER, PotionEffectType.SLOW, PotionEffectType.SLOW_DIGGING, PotionEffectType.WEAKNESS, PotionEffectType.CONFUSION, PotionEffectType.BLINDNESS, PotionEffectType.HUNGER, PotionEffectType.LEVITATION, PotionEffectType.UNLUCK };
        for (final PotionEffectType effectType : array) {
            if (this.player.hasPotionEffect(effectType)) {
                this.player.removePotionEffect(effectType);
            }
        }
        Particle.VILLAGER_HAPPY.builder().location(this.player.getLocation().add(0.0, 2.0, 0.0)).count(15).spawn();
    }
    
    private void createHealingCompleteEffect() {
        final Location playerLoc = this.player.getLocation().add(0.0, 1.0, 0.0);
        for (int i = 0; i < 30; ++i) {
            final double angle = Math.random() * 2.0 * 3.141592653589793;
            final double pitch = Math.random() * 3.141592653589793;
            final double radius = Math.random() * 2.0;
            final Location particleLoc = playerLoc.clone().add(Math.cos(angle) * Math.sin(pitch) * radius, Math.cos(pitch) * radius + 0.5, Math.sin(angle) * Math.sin(pitch) * radius);
            Particle.REDSTONE.builder().color(this.greenDust.getColor()).location(particleLoc).count(1).spawn();
        }
        Particle.HEART.builder().location(playerLoc).count(8).spawn();
    }
    
    public void remove() {
        super.remove();
        PlayerMoveEvent.getHandlerList().unregister((Listener)this);
        if (this.isChanneling && !this.healingCompleted) {
            Particle.SMOKE_NORMAL.builder().location(this.player.getLocation().add(0.0, 1.0, 0.0)).count(5).spawn();
        }
    }
    
    public boolean isSneakAbility() {
        return false;
    }
    
    public boolean isHarmlessAbility() {
        return true;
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
        return SkillType.B;
    }
    
    public DressingWoundsConfig getSkillConfig() {
        return DressingWoundsConfig.getInstance();
    }
}
