// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.chiblocking.elementcraft;

import com.projectkorra.projectkorra.config.skills.SkillConfig;
import com.projectkorra.projectkorra.config.skills.chiblock.SpiritualStrikeConfig;
import com.projectkorra.projectkorra.data.skill.SkillType;
import org.bukkit.event.player.PlayerItemHeldEvent;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.entity.Entity;
import com.projectkorra.projectkorra.ability.Ability;
import org.bukkit.entity.LivingEntity;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.Location;
import org.bukkit.Sound;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.Plugin;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import com.projectkorra.projectkorra.GeneralMethods;
import org.bukkit.Color;
import com.projectkorra.projectkorra.ProjectKorra;
import org.bukkit.entity.Player;
import org.bukkit.Particle;
import org.bukkit.event.Listener;
import com.projectkorra.projectkorra.data.skill.upgrade.Upgradeable;
import com.projectkorra.projectkorra.ability.ChiAbility;

public class SpiritualStrike extends ChiAbility implements Upgradeable, Listener
{
    private final int level;
    private final long duration;
    private final long cooldown;
    private long endTime;
    private final Particle.DustOptions whiteDust;
    
    public SpiritualStrike(final Player player) {
        super(player);
        this.level = ProjectKorra.getSkillUpgradeService().getLevel(this.player, this);
        this.duration = this.getSkillConfig().getDuration(this.level);
        this.cooldown = this.getSkillConfig().getCooldown(this.level);
        this.whiteDust = new Particle.DustOptions(Color.WHITE, 1.0f);
        if (GeneralMethods.isRegionProtectedFromBuild(player, "SpiritualStrike", player.getLocation())) {
            return;
        }
        if (!this.trySetCooldown()) {
            return;
        }
        final ItemStack mainHand = player.getInventory().getItemInMainHand();
        if (mainHand != null && mainHand.getType() != Material.AIR) {
            return;
        }
        this.endTime = System.currentTimeMillis() + this.duration;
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
            Particle.REDSTONE.builder().color(this.whiteDust.getColor()).location(particleLoc).count(1).spawn();
        }
        this.player.getWorld().playSound(this.player.getLocation(), Sound.ENTITY_PLAYER_ATTACK_SWEEP, 1.0f, 1.5f);
    }
    
    @EventHandler(priority = EventPriority.HIGH)
    public void onEntityDamage(final EntityDamageByEntityEvent event) {
        if (!(event.getDamager() instanceof Player) || !event.getDamager().equals(this.player)) {
            return;
        }
        if (!(event.getEntity() instanceof LivingEntity)) {
            return;
        }
        final ItemStack mainHand = this.player.getInventory().getItemInMainHand();
        if (mainHand != null && mainHand.getType() != Material.AIR) {
            return;
        }
        final LivingEntity target = (LivingEntity)event.getEntity();
        if (GeneralMethods.isRegionProtectedFromBuild(this, target.getLocation())) {
            return;
        }
        event.setCancelled(true);
        target.damage(1.0, (Entity)this.player);
        this.createHitEffect(target.getLocation().add(0.0, 1.0, 0.0));
        target.getWorld().playSound(target.getLocation(), Sound.ENTITY_PLAYER_ATTACK_CRIT, 1.0f, 1.2f);
    }
    
    @EventHandler
    public void onPlayerItemHeld(final PlayerItemHeldEvent event) {
        if (event.getPlayer().equals(this.player)) {
            final ItemStack newItem = this.player.getInventory().getItem(event.getNewSlot());
            if (newItem != null && newItem.getType() != Material.AIR) {
                this.remove();
            }
        }
    }
    
    private void createHitEffect(final Location location) {
        for (int i = 0; i < 10; ++i) {
            final double angle = Math.random() * 2.0 * 3.141592653589793;
            final double radius = Math.random() * 0.8;
            final Location particleLoc = location.clone().add(Math.cos(angle) * radius, Math.random() * 0.5, Math.sin(angle) * radius);
            Particle.REDSTONE.builder().color(this.whiteDust.getColor()).location(particleLoc).count(1).spawn();
        }
    }
    
    public void progress() {
        if (System.currentTimeMillis() >= this.endTime) {
            this.remove();
            return;
        }
        final ItemStack mainHand = this.player.getInventory().getItemInMainHand();
        if (mainHand != null && mainHand.getType() != Material.AIR) {
            this.remove();
            return;
        }
        if (Bukkit.getCurrentTick() % 10 == 0) {
            this.createActiveEffect();
        }
    }
    
    private void createActiveEffect() {
        final Location handLoc = GeneralMethods.getMainHandLocation(this.player);
        for (int i = 0; i < 3; ++i) {
            final Location particleLoc = handLoc.clone().add((Math.random() - 0.5) * 0.4, (Math.random() - 0.5) * 0.4, (Math.random() - 0.5) * 0.4);
            Particle.REDSTONE.builder().color(this.whiteDust.getColor()).location(particleLoc).count(1).spawn();
        }
    }
    
    public void remove() {
        super.remove();
        EntityDamageByEntityEvent.getHandlerList().unregister((Listener)this);
        PlayerItemHeldEvent.getHandlerList().unregister((Listener)this);
        if (this.player.isOnline()) {
            Particle.REDSTONE.builder().color(this.whiteDust.getColor()).location(this.player.getLocation().add(0.0, 1.0, 0.0)).count(5).spawn();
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
        return SkillType.A;
    }
    
    public SpiritualStrikeConfig getSkillConfig() {
        return SpiritualStrikeConfig.getInstance();
    }
}
