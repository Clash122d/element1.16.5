// 
// Decompiled by Procyon v0.6.0
// 

package com.jedk1.jedcore.ability.waterbending;

import lombok.Generated;
import java.util.Collection;
import com.projectkorra.projectkorra.ability.AirAbility;
import org.bukkit.util.Vector;
import org.bukkit.Material;
import org.bukkit.entity.Arrow;
import org.bukkit.potion.Potion;
import org.bukkit.potion.PotionType;
import org.bukkit.entity.ThrownPotion;
import org.bukkit.entity.Witch;
import org.bukkit.entity.Blaze;
import org.bukkit.entity.Fireball;
import org.bukkit.entity.Ghast;
import org.bukkit.entity.Creeper;
import org.bukkit.projectiles.ProjectileSource;
import org.bukkit.entity.Skeleton;
import com.projectkorra.projectkorra.command.Commands;
import java.util.Iterator;
import org.bukkit.Location;
import java.util.List;
import org.bukkit.metadata.MetadataValue;
import org.bukkit.plugin.Plugin;
import org.bukkit.metadata.FixedMetadataValue;
import com.jedk1.jedcore.JedCore;
import org.bukkit.entity.Creature;
import com.projectkorra.projectkorra.ability.Ability;
import com.projectkorra.projectkorra.util.DamageHandler;
import com.projectkorra.projectkorra.BendingPlayer;
import com.projectkorra.projectkorra.waterbending.blood.Bloodbending;
import com.projectkorra.projectkorra.GeneralMethods;
import com.jedk1.jedcore.util.VersionUtil;
import java.util.Set;
import org.bukkit.entity.Entity;
import java.util.ArrayList;
import com.projectkorra.projectkorra.ability.CoreAbility;
import org.bukkit.configuration.ConfigurationSection;
import com.jedk1.jedcore.configuration.JedCoreConfig;
import org.bukkit.entity.Player;
import org.bukkit.entity.LivingEntity;
import java.util.Random;
import com.projectkorra.projectkorra.ability.TargetableAbility;
import com.projectkorra.projectkorra.ability.AddonAbility;
import com.projectkorra.projectkorra.ability.BloodAbility;

public class BloodPuppet extends BloodAbility implements AddonAbility, TargetableAbility
{
    private static final Random RANDOM;
    public LivingEntity entityTarget;
    private boolean nightOnly;
    private boolean fullMoonOnly;
    private boolean undeadMobs;
    private boolean bloodPuppetThroughBlocks;
    private int distance;
    private long holdTime;
    private long cooldown;
    private long time;
    private long lastDamageTime;
    
    public BloodPuppet(final Player player) {
        super(player);
        this.lastDamageTime = 0L;
        if (!this.isEligible(player, true)) {
            return;
        }
        this.setFields();
        this.time = System.currentTimeMillis() + this.holdTime;
        if (this.grab()) {
            this.start();
        }
    }
    
    public static void attack(final Player player) {
        final BloodPuppet bloodPuppet = (BloodPuppet)getAbility(player, (Class)BloodPuppet.class);
        if (bloodPuppet == null) {
            return;
        }
        bloodPuppet.attack();
    }
    
    public void setFields() {
        final ConfigurationSection config = JedCoreConfig.getConfig(this.player);
        this.nightOnly = config.getBoolean("Abilities.Water.BloodPuppet.NightOnly");
        this.fullMoonOnly = config.getBoolean("Abilities.Water.BloodPuppet.FullMoonOnly");
        this.undeadMobs = config.getBoolean("Abilities.Water.BloodPuppet.UndeadMobs");
        this.bloodPuppetThroughBlocks = config.getBoolean("Abilities.Water.BloodPuppet.IgnoreWalls");
        this.distance = config.getInt("Abilities.Water.BloodPuppet.Distance");
        this.holdTime = config.getLong("Abilities.Water.BloodPuppet.HoldTime");
        this.cooldown = config.getLong("Abilities.Water.BloodPuppet.Cooldown");
    }
    
    public boolean isEligible(final Player player, final boolean hasAbility) {
        return this.bPlayer.canBend((CoreAbility)this) && this.bPlayer.canBloodbend() && (!hasAbility || !hasAbility(player, (Class)BloodPuppet.class)) && (!this.nightOnly || isNight(player.getWorld()) || this.bPlayer.canBloodbendAtAnytime()) && (!this.fullMoonOnly || isFullMoon(player.getWorld()) || this.bPlayer.canBloodbendAtAnytime());
    }
    
    private boolean canAttack() {
        switch (this.entityTarget.getType()) {
            case SKELETON:
            case SPIDER:
            case GIANT:
            case ZOMBIE:
            case SLIME:
            case GHAST:
            case ZOMBIFIED_PIGLIN:
            case ENDERMAN:
            case CAVE_SPIDER:
            case SILVERFISH:
            case BLAZE:
            case MAGMA_CUBE:
            case WITCH:
            case ENDERMITE:
            case PLAYER: {
                return true;
            }
            default: {
                return false;
            }
        }
    }
    
    private boolean grab() {
        List<Entity> entities = new ArrayList<Entity>();
        for (int i = 0; i < this.distance; ++i) {
            Location location;
            if (this.bloodPuppetThroughBlocks) {
                location = this.player.getTargetBlock((Set)null, i).getLocation();
            }
            else {
                location = VersionUtil.getTargetedLocationTransparent(this.player, i);
            }
            entities = GeneralMethods.getEntitiesAroundPoint(location, 1.7);
            entities.remove(this.player);
            if (!entities.isEmpty() && !entities.contains(this.player)) {
                break;
            }
        }
        if (entities.isEmpty()) {
            return false;
        }
        final Entity entity = entities.get(0);
        if (entity == null) {
            return false;
        }
        if (!(entity instanceof LivingEntity)) {
            return false;
        }
        final LivingEntity livingEntity = (LivingEntity)entity;
        if (!this.undeadMobs && Bloodbending.isUndead((Entity)livingEntity)) {
            return false;
        }
        if (livingEntity instanceof final Player targetPlayer) {
            final BendingPlayer bendingPlayer = BendingPlayer.getBendingPlayer(targetPlayer.getUniqueId());
            if (bendingPlayer != null && bendingPlayer.isUnderControlImmunity()) {
                return false;
            }
            if (!this.canBeBloodbent(targetPlayer)) {
                return false;
            }
        }
        if (GeneralMethods.isRegionProtectedFromBuild(this.player, "BloodPuppet", livingEntity.getLocation())) {
            return false;
        }
        for (final BloodPuppet bb : getAbilities((Class)BloodPuppet.class)) {
            if (bb.entityTarget == livingEntity) {
                return false;
            }
        }
        DamageHandler.damageEntity((Entity)(this.entityTarget = livingEntity), 0.0, (Ability)this);
        final LivingEntity entityTarget = this.entityTarget;
        if (entityTarget instanceof final Creature creature) {
            creature.setTarget((LivingEntity)null);
            creature.setMetadata("notarget", (MetadataValue)new FixedMetadataValue((Plugin)JedCore.plugin, (Object)true));
        }
        if (livingEntity instanceof final Player puppetPlayer) {
            final BendingPlayer bPlayer = BendingPlayer.getBendingPlayer(puppetPlayer);
            if (bPlayer != null) {
                if (bPlayer.isUnderControlImmunity()) {
                    return false;
                }
                bPlayer.blockChi();
            }
        }
        return true;
    }
    
    private boolean canBeBloodbent(final Player player) {
        return !Commands.invincible.contains(player.getName());
    }
    
    private void attack() {
        if (!this.canAttack()) {
            return;
        }
        if (System.currentTimeMillis() > this.lastDamageTime) {
            this.lastDamageTime = System.currentTimeMillis();
            final LivingEntity entityTarget = this.entityTarget;
            if (entityTarget instanceof final Skeleton skelly) {
                final List<Entity> nearby = GeneralMethods.getEntitiesAroundPoint(skelly.getLocation(), 5.0);
                nearby.remove(this.entityTarget);
                if (nearby.isEmpty()) {
                    return;
                }
                final int randy = BloodPuppet.RANDOM.nextInt(nearby.size());
                final Entity target = nearby.get(randy);
                if (target instanceof final LivingEntity e) {
                    final Location loc = this.entityTarget.getLocation().getBlock().getRelative(GeneralMethods.getCardinalDirection(GeneralMethods.getDirection(this.entityTarget.getEyeLocation(), e.getEyeLocation()))).getLocation();
                    final Arrow a = this.entityTarget.getWorld().spawnArrow(loc, GeneralMethods.getDirection(this.entityTarget.getEyeLocation(), e.getEyeLocation()), 0.6f, 12.0f);
                    a.setShooter((ProjectileSource)this.entityTarget);
                    if (e instanceof final Creature creature) {
                        creature.setTarget(this.entityTarget);
                    }
                }
            }
            else {
                final LivingEntity entityTarget2 = this.entityTarget;
                if (entityTarget2 instanceof final Creeper creep) {
                    creep.setPowered(true);
                    return;
                }
                final LivingEntity entityTarget3 = this.entityTarget;
                if (entityTarget3 instanceof final Ghast gaga) {
                    final List<Entity> nearby2 = GeneralMethods.getEntitiesAroundPoint(gaga.getLocation(), 5.0);
                    nearby2.remove(this.entityTarget);
                    if (nearby2.isEmpty()) {
                        return;
                    }
                    final int randy2 = BloodPuppet.RANDOM.nextInt(nearby2.size());
                    final Entity target2 = nearby2.get(randy2);
                    if (target2 instanceof final LivingEntity entity) {
                        final Location loc2 = this.entityTarget.getLocation().getBlock().getRelative(GeneralMethods.getCardinalDirection(GeneralMethods.getDirection(this.entityTarget.getEyeLocation(), entity.getEyeLocation()))).getLocation();
                        final Fireball fb = (Fireball)this.entityTarget.getWorld().spawn(loc2, (Class)Fireball.class);
                        fb.setVelocity(GeneralMethods.getDirection(this.entityTarget.getEyeLocation(), entity.getEyeLocation()).multiply(0.25));
                        fb.setIsIncendiary(true);
                        fb.setShooter((ProjectileSource)this.entityTarget);
                        if (entity instanceof final Creature creature2) {
                            creature2.setTarget(this.entityTarget);
                        }
                    }
                }
                else {
                    final LivingEntity entityTarget4 = this.entityTarget;
                    if (entityTarget4 instanceof final Blaze balawalaze) {
                        final List<Entity> nearby2 = GeneralMethods.getEntitiesAroundPoint(balawalaze.getLocation(), 5.0);
                        nearby2.remove(this.entityTarget);
                        if (nearby2.isEmpty()) {
                            return;
                        }
                        final int randy2 = BloodPuppet.RANDOM.nextInt(nearby2.size());
                        final Entity target2 = nearby2.get(randy2);
                        if (target2 instanceof final LivingEntity entity) {
                            final Location loc2 = this.entityTarget.getLocation().getBlock().getRelative(GeneralMethods.getCardinalDirection(GeneralMethods.getDirection(this.entityTarget.getEyeLocation(), entity.getEyeLocation()))).getLocation();
                            final Fireball fb = (Fireball)this.entityTarget.getWorld().spawn(loc2, (Class)Fireball.class);
                            fb.setVelocity(GeneralMethods.getDirection(this.entityTarget.getEyeLocation(), entity.getEyeLocation()).multiply(0.5));
                            fb.setShooter((ProjectileSource)this.entityTarget);
                            if (entity instanceof final Creature creature2) {
                                creature2.setTarget(this.entityTarget);
                            }
                        }
                    }
                    else {
                        final LivingEntity entityTarget5 = this.entityTarget;
                        if (entityTarget5 instanceof final Witch missmagus) {
                            final List<Entity> nearby2 = GeneralMethods.getEntitiesAroundPoint(missmagus.getLocation(), 5.0);
                            nearby2.remove(this.entityTarget);
                            if (nearby2.isEmpty()) {
                                return;
                            }
                            final int randy2 = BloodPuppet.RANDOM.nextInt(nearby2.size());
                            final Entity target2 = nearby2.get(randy2);
                            if (target2 instanceof final LivingEntity entity) {
                                final ThrownPotion tp = (ThrownPotion)missmagus.launchProjectile((Class)ThrownPotion.class, GeneralMethods.getDirection(this.entityTarget.getEyeLocation(), entity.getEyeLocation()));
                                final Potion potion = new Potion(PotionType.INSTANT_DAMAGE);
                                potion.setSplash(true);
                                tp.setItem(potion.toItemStack(1));
                                tp.setVelocity(GeneralMethods.getDirection(this.entityTarget.getEyeLocation(), entity.getEyeLocation()).multiply(0.125));
                                tp.setShooter((ProjectileSource)this.entityTarget);
                                if (entity instanceof final Creature creature2) {
                                    creature2.setTarget(this.entityTarget);
                                }
                            }
                        }
                        else {
                            for (final Entity entity2 : GeneralMethods.getEntitiesAroundPoint(this.entityTarget.getLocation(), 2.0)) {
                                if (entity2 instanceof final LivingEntity livingEntity) {
                                    if (livingEntity == this.entityTarget) {
                                        continue;
                                    }
                                    int damage = 2;
                                    final LivingEntity entityTarget6 = this.entityTarget;
                                    if (entityTarget6 instanceof final Player p) {
                                        switch (p.getInventory().getItemInMainHand().getType()) {
                                            case WOODEN_SWORD:
                                            case GOLDEN_SWORD: {
                                                damage = 5;
                                                break;
                                            }
                                            case STONE_SWORD: {
                                                damage = 6;
                                                break;
                                            }
                                            case IRON_SWORD: {
                                                damage = 7;
                                                break;
                                            }
                                            case DIAMOND_SWORD: {
                                                damage = 8;
                                                break;
                                            }
                                        }
                                    }
                                    livingEntity.damage((double)damage, (Entity)this.entityTarget);
                                    if (!(livingEntity instanceof Creature)) {
                                        continue;
                                    }
                                    final Creature creature3 = (Creature)livingEntity;
                                    creature3.setTarget(this.entityTarget);
                                }
                            }
                        }
                    }
                }
            }
        }
    }
    
    public void progress() {
        if (this.player == null || !this.player.isOnline() || this.player.isDead()) {
            this.remove();
            return;
        }
        if (!this.isEligible(this.player, false)) {
            this.remove();
            return;
        }
        if (!this.player.isSneaking()) {
            this.remove();
            return;
        }
        if (System.currentTimeMillis() > this.time) {
            this.remove();
            return;
        }
        if ((this.entityTarget instanceof Player && !((Player)this.entityTarget).isOnline()) || this.entityTarget.isDead()) {
            this.remove();
            return;
        }
        final Location newlocation = this.entityTarget.getLocation();
        final Location location = VersionUtil.getTargetedLocation(this.player, this.distance + 1, new Material[0]);
        final double distance = location.distance(newlocation);
        final double dx = location.getX() - newlocation.getX();
        final double dy = location.getY() - newlocation.getY();
        final double dz = location.getZ() - newlocation.getZ();
        final Vector vector = new Vector(dx, dy, dz);
        if (distance > 0.5) {
            this.entityTarget.setVelocity(vector.normalize().multiply(0.5));
        }
        else {
            this.entityTarget.setVelocity(new Vector(0, 0, 0));
        }
        this.entityTarget.setFallDistance(0.0f);
        final LivingEntity entityTarget = this.entityTarget;
        if (entityTarget instanceof final Creature creature) {
            creature.setTarget((LivingEntity)null);
        }
        AirAbility.breakBreathbendingHold((Entity)this.entityTarget);
    }
    
    public void remove() {
        if (this.player.isOnline()) {
            this.bPlayer.addCooldown((Ability)this);
        }
        final LivingEntity entityTarget = this.entityTarget;
        if (entityTarget instanceof final Player puppetPlayer) {
            if (puppetPlayer.isOnline()) {
                puppetPlayer.setSneaking(false);
                final BendingPlayer bendingPlayer = BendingPlayer.getBendingPlayer(puppetPlayer);
                if (bendingPlayer != null) {
                    bendingPlayer.unblockChi();
                }
            }
        }
        final LivingEntity entityTarget2 = this.entityTarget;
        if (entityTarget2 instanceof final Creature creature) {
            creature.removeMetadata("notarget", (Plugin)JedCore.plugin);
        }
        super.remove();
    }
    
    public long getCooldown() {
        return this.cooldown;
    }
    
    public Location getLocation() {
        return null;
    }
    
    public String getName() {
        return "BloodPuppet";
    }
    
    public boolean isHarmlessAbility() {
        return false;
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
        return "* JedCore Addon *\n" + config.getString("Abilities.Water.BloodPuppet.Description");
    }
    
    public void load() {
    }
    
    public void stop() {
    }
    
    public boolean isEnabled() {
        final ConfigurationSection config = JedCoreConfig.getConfig(this.player);
        return config.getBoolean("Abilities.Water.BloodPuppet.Enabled");
    }
    
    public Collection<LivingEntity> getTargetedEntities() {
        return List.of(this.entityTarget);
    }
    
    @Generated
    public LivingEntity getEntityTarget() {
        return this.entityTarget;
    }
    
    @Generated
    public boolean isNightOnly() {
        return this.nightOnly;
    }
    
    @Generated
    public boolean isFullMoonOnly() {
        return this.fullMoonOnly;
    }
    
    @Generated
    public boolean isUndeadMobs() {
        return this.undeadMobs;
    }
    
    @Generated
    public boolean isBloodPuppetThroughBlocks() {
        return this.bloodPuppetThroughBlocks;
    }
    
    @Generated
    public int getDistance() {
        return this.distance;
    }
    
    @Generated
    public long getHoldTime() {
        return this.holdTime;
    }
    
    @Generated
    public long getTime() {
        return this.time;
    }
    
    @Generated
    public long getLastDamageTime() {
        return this.lastDamageTime;
    }
    
    @Generated
    public void setEntityTarget(final LivingEntity entityTarget) {
        this.entityTarget = entityTarget;
    }
    
    @Generated
    public void setNightOnly(final boolean nightOnly) {
        this.nightOnly = nightOnly;
    }
    
    @Generated
    public void setFullMoonOnly(final boolean fullMoonOnly) {
        this.fullMoonOnly = fullMoonOnly;
    }
    
    @Generated
    public void setUndeadMobs(final boolean undeadMobs) {
        this.undeadMobs = undeadMobs;
    }
    
    @Generated
    public void setBloodPuppetThroughBlocks(final boolean bloodPuppetThroughBlocks) {
        this.bloodPuppetThroughBlocks = bloodPuppetThroughBlocks;
    }
    
    @Generated
    public void setDistance(final int distance) {
        this.distance = distance;
    }
    
    @Generated
    public void setHoldTime(final long holdTime) {
        this.holdTime = holdTime;
    }
    
    @Generated
    public void setCooldown(final long cooldown) {
        this.cooldown = cooldown;
    }
    
    @Generated
    public void setTime(final long time) {
        this.time = time;
    }
    
    @Generated
    public void setLastDamageTime(final long lastDamageTime) {
        this.lastDamageTime = lastDamageTime;
    }
    
    static {
        RANDOM = new Random();
    }
}
