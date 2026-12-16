// 
// Decompiled by Procyon v0.6.0
// 

package com.jedk1.jedcore.ability.waterbending;

import com.jedk1.jedcore.JedCore;
import org.bukkit.configuration.ConfigurationSection;
import com.jedk1.jedcore.configuration.JedCoreConfig;
import com.projectkorra.projectkorra.ability.AirAbility;
import org.bukkit.inventory.ItemStack;
import org.bukkit.Material;
import org.bukkit.block.Block;
import com.projectkorra.projectkorra.util.TempBlockManager;
import com.projectkorra.projectkorra.chiblocking.Smokescreen;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.potion.PotionEffect;
import org.bukkit.Location;
import java.util.Random;
import org.bukkit.entity.Damageable;
import com.projectkorra.projectkorra.util.ParticleEffect;
import org.bukkit.entity.LivingEntity;
import com.projectkorra.projectkorra.GeneralMethods;
import org.bukkit.entity.Entity;
import java.util.Iterator;
import com.projectkorra.projectkorra.BendingPlayer;
import org.bukkit.Server;
import org.bukkit.entity.Player;
import com.projectkorra.projectkorra.ability.AddonAbility;
import com.projectkorra.projectkorra.ability.HealingAbility;

public class HealingWaters extends HealingAbility implements AddonAbility
{
    private static long time;
    private static boolean enabled;
    
    public HealingWaters(final Player player) {
        super(player);
    }
    
    public static void heal(final Server server) {
        if (HealingWaters.enabled && System.currentTimeMillis() - HealingWaters.time >= 1000L) {
            HealingWaters.time = System.currentTimeMillis();
            for (final Player player : server.getOnlinePlayers()) {
                final BendingPlayer bPlayer = BendingPlayer.getBendingPlayer(player);
                if (bPlayer != null && bPlayer.canBend(getAbility("HealingWaters"))) {
                    heal(player);
                }
            }
        }
    }
    
    private static void heal(final Player player) {
        if (inWater((Entity)player)) {
            if (player.isSneaking()) {
                final Entity entity = GeneralMethods.getTargetedEntity(player, getRange(player));
                if (entity instanceof LivingEntity && inWater(entity)) {
                    final Location playerLoc = entity.getLocation();
                    playerLoc.add(0.0, 1.0, 0.0);
                    ParticleEffect.MOB_SPELL_AMBIENT.display(playerLoc, (float)Math.random(), (float)Math.random(), (float)Math.random(), 0.0f, 3);
                    ParticleEffect.WAKE.display(playerLoc, 0.0f, 0.0f, 0.0f, 0.05f, 25);
                    giveHPToEntity((LivingEntity)entity);
                }
            }
            else {
                final Location playerLoc2 = player.getLocation();
                playerLoc2.add(0.0, 1.0, 0.0);
                ParticleEffect.MOB_SPELL_AMBIENT.display(playerLoc2, (float)Math.random(), (float)Math.random(), (float)Math.random(), 0.0f, 3);
                ParticleEffect.WAKE.display(playerLoc2, 0.0f, 0.0f, 0.0f, 0.05f, 25);
                giveHP(player);
            }
        }
        else if (hasWaterSupply(player) && player.isSneaking()) {
            final Entity entity = GeneralMethods.getTargetedEntity(player, getRange(player));
            if (entity != null) {
                if (entity instanceof LivingEntity) {
                    final Damageable dLe = (Damageable)entity;
                    if (dLe.getHealth() < dLe.getMaxHealth()) {
                        final Location playerLoc3 = entity.getLocation();
                        playerLoc3.add(0.0, 1.0, 0.0);
                        ParticleEffect.MOB_SPELL_AMBIENT.display(playerLoc3, (float)Math.random(), (float)Math.random(), (float)Math.random(), 0.0f, 3);
                        ParticleEffect.WAKE.display(playerLoc3, 0.0f, 0.0f, 0.0f, 0.05f, 25);
                        giveHPToEntity((LivingEntity)entity);
                        entity.setFireTicks(0);
                        final Random rand = new Random();
                        if (rand.nextInt(getDrainChance(player)) == 0) {
                            drainWaterSupply(player);
                        }
                    }
                }
            }
            else {
                final Location playerLoc = player.getLocation();
                playerLoc.add(0.0, 1.0, 0.0);
                ParticleEffect.MOB_SPELL_AMBIENT.display(playerLoc, (float)Math.random(), (float)Math.random(), (float)Math.random(), 0.0f, 3);
                ParticleEffect.WAKE.display(playerLoc, 0.0f, 0.0f, 0.0f, 0.05f, 25);
                giveHP(player);
                player.setFireTicks(0);
                final Random rand2 = new Random();
                if (rand2.nextInt(getDrainChance(player)) == 0) {
                    drainWaterSupply(player);
                }
            }
        }
    }
    
    private static void giveHPToEntity(final LivingEntity le) {
        if (!le.isDead() && le.getHealth() < le.getMaxHealth()) {
            applyHealingToEntity(le);
        }
        for (final PotionEffect effect : le.getActivePotionEffects()) {
            if (isNegativeEffect(effect.getType())) {
                le.removePotionEffect(effect.getType());
            }
        }
    }
    
    private static void giveHP(final Player player) {
        if (!player.isDead() && player.getHealth() < 20.0) {
            applyHealing(player);
        }
        for (final PotionEffect effect : player.getActivePotionEffects()) {
            if (isNegativeEffect(effect.getType())) {
                if (effect.getType() == PotionEffectType.BLINDNESS && Smokescreen.getBlindedTimes().containsKey(player.getName())) {
                    return;
                }
                player.removePotionEffect(effect.getType());
            }
        }
    }
    
    private static boolean inWater(final Entity entity) {
        final Block block = entity.getLocation().getBlock();
        return isWater(block) && !TempBlockManager.isTempBlock(block);
    }
    
    private static boolean hasWaterSupply(final Player player) {
        final ItemStack heldItem = player.getInventory().getItemInMainHand();
        return heldItem.getType() == Material.POTION || heldItem.getType() == Material.WATER_BUCKET;
    }
    
    private static void drainWaterSupply(final Player player) {
        final ItemStack heldItem = player.getInventory().getItemInMainHand();
        if (heldItem.getType() == Material.POTION) {
            player.getInventory().setItemInMainHand(new ItemStack(Material.GLASS_BOTTLE, 1));
        }
    }
    
    private static void applyHealing(final Player player) {
        if (!GeneralMethods.isRegionProtectedFromBuild(player, "HealingWaters", player.getLocation()) && player.getHealth() < player.getMaxHealth()) {
            player.addPotionEffect(new PotionEffect(PotionEffectType.REGENERATION, 70, getPower(player)));
            AirAbility.breakBreathbendingHold((Entity)player);
        }
    }
    
    private static void applyHealingToEntity(final LivingEntity le) {
        if (le.getHealth() < le.getMaxHealth()) {
            le.addPotionEffect(new PotionEffect(PotionEffectType.REGENERATION, 70, 1));
            AirAbility.breakBreathbendingHold((Entity)le);
        }
    }
    
    public static int getPower(final Player player) {
        final ConfigurationSection config = JedCoreConfig.getConfig(player);
        return config.getInt("Abilities.Water.HealingWaters.Power");
    }
    
    public static double getRange(final Player player) {
        final ConfigurationSection config = JedCoreConfig.getConfig(player);
        return config.getDouble("Abilities.Water.HealingWaters.Range");
    }
    
    public static int getDrainChance(final Player player) {
        final ConfigurationSection config = JedCoreConfig.getConfig(player);
        return config.getInt("Abilities.Water.HealingWaters.DrainChance");
    }
    
    public long getCooldown() {
        return 0L;
    }
    
    public Location getLocation() {
        return null;
    }
    
    public String getName() {
        return "HealingWaters";
    }
    
    public boolean isHarmlessAbility() {
        return true;
    }
    
    public boolean isSneakAbility() {
        return true;
    }
    
    public String getAuthor() {
        return JedCore.dev;
    }
    
    public String getVersion() {
        return JedCore.version;
    }
    
    public String getDescription() {
        final ConfigurationSection config = JedCoreConfig.getConfig(this.player);
        return "* JedCore Addon *\n" + config.getString("Abilities.Water.HealingWaters.Description");
    }
    
    public void load() {
    }
    
    public void stop() {
    }
    
    public boolean isEnabled() {
        final ConfigurationSection config = JedCoreConfig.getConfig(this.player);
        return HealingWaters.enabled = config.getBoolean("Abilities.Water.HealingWaters.Enabled");
    }
    
    public void progress() {
    }
    
    static {
        HealingWaters.time = 0L;
        HealingWaters.enabled = true;
    }
}
