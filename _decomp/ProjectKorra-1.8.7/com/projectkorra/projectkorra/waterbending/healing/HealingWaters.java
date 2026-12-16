// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.waterbending.healing;

import java.util.HashMap;
import org.bukkit.inventory.PlayerInventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.Material;
import org.bukkit.util.Vector;
import org.bukkit.block.Block;
import com.projectkorra.projectkorra.util.TempBlockManager;
import com.projectkorra.projectkorra.ability.AirAbility;
import java.util.Iterator;
import com.projectkorra.projectkorra.chiblocking.Smokescreen;
import org.bukkit.potion.PotionEffectType;
import com.projectkorra.projectkorra.ability.ElementalAbility;
import org.bukkit.potion.PotionEffect;
import org.bukkit.entity.Entity;
import com.projectkorra.projectkorra.GeneralMethods;
import com.projectkorra.projectkorra.waterbending.util.WaterReturn;
import com.projectkorra.projectkorra.ability.Ability;
import com.projectkorra.projectkorra.ability.CoreAbility;
import org.bukkit.Location;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import com.projectkorra.projectkorra.ability.HealingAbility;

public class HealingWaters extends HealingAbility
{
    public boolean charged;
    private long cooldown;
    private double range;
    private long interval;
    private long chargeTime;
    private int power;
    private int potDuration;
    private long duration;
    private boolean enableParticles;
    private Player player;
    private LivingEntity target;
    private Location origin;
    private Location location;
    private long currTime;
    private int pstage;
    private int tstage1;
    private int tstage2;
    private boolean healing;
    private boolean healingSelf;
    private boolean bottle;
    private boolean hasReached;
    private String hex;
    
    public HealingWaters(final Player player) {
        super(player);
        this.charged = false;
        this.healing = false;
        this.healingSelf = false;
        this.bottle = false;
        this.hasReached = false;
        if (!this.bPlayer.canBend(this)) {
            this.remove();
            return;
        }
        this.setFields();
        this.player = player;
        this.origin = player.getLocation().clone().add(player.getLocation().getDirection()).add(0.0, 1.5, 0.0);
        this.location = this.origin.clone();
        this.currTime = System.currentTimeMillis();
        this.pstage = 0;
        this.tstage1 = 0;
        this.tstage2 = 18;
        this.start();
    }
    
    public void setFields() {
        this.cooldown = CoreAbility.getConfig().getLong("Abilities.Water.HealingWaters.Cooldown");
        this.range = CoreAbility.getConfig().getDouble("Abilities.Water.HealingWaters.Range");
        this.interval = CoreAbility.getConfig().getLong("Abilities.Water.HealingWaters.Interval");
        this.chargeTime = CoreAbility.getConfig().getLong("Abilities.Water.HealingWaters.ChargeTime");
        this.power = CoreAbility.getConfig().getInt("Abilities.Water.HealingWaters.Power");
        this.potDuration = CoreAbility.getConfig().getInt("Abilities.Water.HealingWaters.HealingDuration");
        this.duration = CoreAbility.getConfig().getLong("Abilities.Water.HealingWaters.Duration");
        this.enableParticles = CoreAbility.getConfig().getBoolean("Abilities.Water.HealingWaters.EnableParticles");
        this.hex = "00ffff";
    }
    
    @Override
    public void progress() {
        if (!this.bPlayer.canBend(this)) {
            this.remove();
            return;
        }
        if (this.duration != 0L && System.currentTimeMillis() >= this.getStartTime() + this.duration) {
            this.bPlayer.addCooldown(this);
            this.remove();
            return;
        }
        if (!this.player.isSneaking()) {
            this.bPlayer.addCooldown(this);
            this.remove();
            return;
        }
        if (!this.inWater(this.player) && !WaterReturn.hasWaterBottle(this.player) && !this.charged) {
            this.bPlayer.addCooldown(this);
            this.remove();
            return;
        }
        if (WaterReturn.hasWaterBottle(this.player)) {
            this.bottle = true;
        }
        if (System.currentTimeMillis() >= this.getStartTime() + this.chargeTime) {
            if (!this.charged) {
                this.charged = true;
                WaterReturn.emptyWaterBottle(this.player);
            }
        }
        else {
            GeneralMethods.displayColoredParticle(this.origin, this.hex);
        }
        if (this.charged) {
            if (this.target != null) {
                this.displayHealingWater(this.target);
            }
            else {
                this.displayHealingWater((LivingEntity)this.player);
            }
            if (System.currentTimeMillis() - this.currTime >= this.interval) {
                this.heal(this.player);
                this.currTime = System.currentTimeMillis();
            }
            if (this.healing && this.enableParticles) {
                if (this.healingSelf) {
                    this.displayHealingParticlesSelf();
                }
                else {
                    this.displayHealingParticlesOther();
                }
            }
        }
    }
    
    public void click() {
        final Entity target = GeneralMethods.getTargetedEntity(this.player, this.range);
        if (target != null && !target.equals(this.target) && target instanceof LivingEntity) {
            this.hasReached = false;
            this.target = (LivingEntity)target;
        }
        else if (target != null && target.equals(this.target) && target instanceof LivingEntity) {
            this.hasReached = false;
            this.target = null;
        }
    }
    
    private void heal(final Player player) {
        final Entity target = GeneralMethods.getTargetedEntity(player, this.range);
        if (target != null && this.target != null && target instanceof LivingEntity) {
            if (this.target.getEntityId() == target.getEntityId() && this.hasReached) {
                this.giveHP(this.target);
            }
        }
        else if (this.hasReached) {
            this.giveHP(player);
            this.target = null;
        }
    }
    
    private void giveHP(final Player player) {
        if (!player.isDead() && player.getHealth() < player.getMaxHealth()) {
            this.applyHealing(player);
        }
        else {
            this.healing = false;
        }
        for (final PotionEffect effect : player.getActivePotionEffects()) {
            if (ElementalAbility.isNegativeEffect(effect.getType())) {
                if (effect.getType() == PotionEffectType.BLINDNESS && Smokescreen.getBlindedTimes().containsKey(player.getName())) {
                    return;
                }
                player.removePotionEffect(effect.getType());
            }
        }
    }
    
    private void giveHP(final LivingEntity livingEntity) {
        if (!livingEntity.isDead() && livingEntity.getHealth() < livingEntity.getMaxHealth()) {
            this.applyHealing(livingEntity);
        }
        else {
            this.healing = false;
        }
        for (final PotionEffect effect : livingEntity.getActivePotionEffects()) {
            if (ElementalAbility.isNegativeEffect(effect.getType())) {
                livingEntity.removePotionEffect(effect.getType());
            }
        }
    }
    
    private void applyHealing(final Player player) {
        if (!GeneralMethods.isRegionProtectedFromBuild(player, "HealingWaters", player.getLocation())) {
            player.addPotionEffect(new PotionEffect(PotionEffectType.REGENERATION, this.potDuration, this.power));
            AirAbility.breakBreathbendingHold((Entity)player);
            this.healing = true;
            this.healingSelf = true;
        }
    }
    
    private void applyHealing(final LivingEntity livingEntity) {
        if (livingEntity.getHealth() < livingEntity.getMaxHealth()) {
            livingEntity.addPotionEffect(new PotionEffect(PotionEffectType.REGENERATION, this.potDuration, this.power));
            AirAbility.breakBreathbendingHold((Entity)livingEntity);
            this.healing = true;
            this.healingSelf = false;
        }
    }
    
    private boolean inWater(final Player player) {
        final Block block = player.getLocation().getBlock();
        return ElementalAbility.isWater(block) && !TempBlockManager.isTempBlock(block);
    }
    
    public void displayHealingParticlesSelf() {
        if (this.hasReached) {
            final Location centre = this.player.getLocation().clone().add(0.0, 1.0, 0.0);
            final double increment = 0.17453292519943295;
            final double angle = this.pstage * 0.17453292519943295;
            final double x = centre.getX() + 0.75 * Math.cos(angle);
            final double z = centre.getZ() + 0.75 * Math.sin(angle);
            GeneralMethods.displayColoredParticle(new Location(centre.getWorld(), x, centre.getY(), z), this.hex);
            if (this.pstage >= 36) {
                this.pstage = 0;
            }
            ++this.pstage;
        }
    }
    
    public void displayHealingParticlesOther() {
        if (this.target != null && this.hasReached) {
            final Location centre = this.target.getLocation().clone().add(0.0, 1.0, 0.0);
            final double increment = 0.17453292519943295;
            final double angle1 = this.tstage1 * 0.17453292519943295;
            final double angle2 = this.tstage2 * 0.17453292519943295;
            final double x1 = centre.getX() + 0.75 * Math.cos(angle1);
            final double z1 = centre.getZ() + 0.75 * Math.sin(angle1);
            final double x2 = centre.getX() + 0.75 * Math.cos(angle2);
            final double z2 = centre.getZ() + 0.75 * Math.sin(angle2);
            GeneralMethods.displayColoredParticle(new Location(centre.getWorld(), x1, centre.getY() + 0.75 * Math.cos(angle1), z1), this.hex);
            GeneralMethods.displayColoredParticle(new Location(centre.getWorld(), x2, centre.getY() + 0.75 * -Math.cos(angle2), z2), this.hex);
            if (this.tstage1 >= 36) {
                this.tstage1 = 0;
            }
            ++this.tstage1;
            if (this.tstage2 >= 36) {
                this.tstage2 = 0;
            }
            ++this.tstage2;
        }
    }
    
    public void displayHealingWater(final LivingEntity target) {
        final double factor = 0.2;
        final Location targetLoc = target.getLocation().clone().add(0.0, 1.0, 0.0);
        double distance = 0.0;
        if (this.location.getWorld().equals(targetLoc.getWorld())) {
            distance = this.location.distance(targetLoc);
        }
        final Vector vec = new Vector(targetLoc.getX() - this.location.getX(), targetLoc.getY() - this.location.getY(), targetLoc.getZ() - this.location.getZ()).normalize();
        if (this.location.getWorld().equals(targetLoc.getWorld()) && this.location.distance(targetLoc) <= distance) {
            this.location = this.location.clone().add(vec.clone().multiply(0.2));
            this.hasReached = (this.location.distance(targetLoc) <= 0.5);
        }
        GeneralMethods.displayColoredParticle(this.location, this.hex);
    }
    
    private void fillBottle() {
        final PlayerInventory inventory = this.player.getInventory();
        if (inventory.contains(Material.GLASS_BOTTLE)) {
            final int index = inventory.first(Material.GLASS_BOTTLE);
            final ItemStack item = inventory.getItem(index);
            if (item.getAmount() == 1) {
                inventory.setItem(index, new ItemStack(Material.POTION));
            }
            else {
                item.setAmount(item.getAmount() - 1);
                inventory.setItem(index, item);
                final HashMap<Integer, ItemStack> leftover = inventory.addItem(new ItemStack[] { new ItemStack(Material.POTION) });
                for (final int left : leftover.keySet()) {
                    this.player.getWorld().dropItemNaturally(this.player.getLocation(), (ItemStack)leftover.get(left));
                }
            }
        }
    }
    
    @Override
    public void remove() {
        if (this.bottle && this.charged) {
            this.fillBottle();
        }
        super.remove();
    }
    
    @Override
    public boolean isSneakAbility() {
        return true;
    }
    
    @Override
    public boolean isHarmlessAbility() {
        return true;
    }
    
    @Override
    public long getCooldown() {
        return this.cooldown;
    }
    
    @Override
    public String getName() {
        return "HealingWaters";
    }
    
    @Override
    public Location getLocation() {
        return this.location;
    }
}
