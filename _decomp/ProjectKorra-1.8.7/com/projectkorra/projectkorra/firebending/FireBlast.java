// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.firebending;

import org.bukkit.block.BlockFace;
import org.bukkit.block.Furnace;
import com.projectkorra.projectkorra.ProjectKorra;
import org.bukkit.Material;
import com.projectkorra.projectkorra.waterbending.plant.PlantRegrowth;
import com.projectkorra.projectkorra.ability.ElementalAbility;
import com.projectkorra.projectkorra.firebending.util.FireDamageTimer;
import com.projectkorra.projectkorra.ability.AirAbility;
import com.projectkorra.projectkorra.ability.Ability;
import com.projectkorra.projectkorra.util.DamageHandler;
import org.bukkit.entity.LivingEntity;
import com.projectkorra.projectkorra.avatar.AvatarState;
import org.bukkit.entity.Entity;
import com.projectkorra.projectkorra.GeneralMethods;
import com.projectkorra.projectkorra.util.ParticleEffect;
import java.util.Iterator;
import java.util.ArrayList;
import com.projectkorra.projectkorra.ability.CoreAbility;
import org.bukkit.entity.Player;
import org.bukkit.block.Block;
import java.util.List;
import org.bukkit.util.Vector;
import org.bukkit.Location;
import java.util.Random;
import com.projectkorra.projectkorra.ability.FireAbility;

public class FireBlast extends FireAbility
{
    private static final int MAX_TICKS = 10000;
    private boolean powerFurnace;
    private boolean showParticles;
    private boolean dissipate;
    private boolean isFireBurst;
    private boolean fireBurstIgnite;
    private int ticks;
    private long cooldown;
    private double speedFactor;
    private double range;
    private double damage;
    private double speed;
    private double collisionRadius;
    private double fireTicks;
    private double pushFactor;
    private Random random;
    private Location location;
    private Location origin;
    private Vector direction;
    private List<Block> safeBlocks;
    
    public FireBlast(final Location location, final Vector direction, final Player player, final int damage, final List<Block> safeBlocks) {
        super(player);
        this.isFireBurst = false;
        if (location.getBlock().isLiquid()) {
            return;
        }
        this.setFields();
        this.safeBlocks = safeBlocks;
        this.damage = damage;
        this.location = location.clone();
        this.origin = location.clone();
        this.direction = direction.clone().normalize();
        this.range = this.getDayFactor(this.range);
        this.damage = this.getDayFactor(damage);
        this.start();
    }
    
    public FireBlast(final Player player) {
        super(player);
        this.isFireBurst = false;
        if (this.bPlayer.isOnCooldown("FireBlast")) {
            return;
        }
        if (player.getEyeLocation().getBlock().isLiquid() || FireBlastCharged.isCharging(player)) {
            return;
        }
        this.setFields();
        this.isFireBurst = false;
        this.damage = this.getDayFactor(CoreAbility.getConfig().getDouble("Abilities.Fire.FireBlast.Damage"));
        this.safeBlocks = new ArrayList<Block>();
        this.range = this.getDayFactor(this.range);
        this.location = player.getEyeLocation();
        this.origin = player.getEyeLocation();
        this.direction = player.getEyeLocation().getDirection().normalize();
        this.location = this.location.add(this.direction.clone());
        this.start();
        this.bPlayer.addCooldown("FireBlast", this.cooldown);
    }
    
    @Deprecated
    public static boolean annihilateBlasts(final Location location, final double radius, final Player source) {
        boolean broke = false;
        for (final FireBlast blast : CoreAbility.getAbilities(FireBlast.class)) {
            final Location fireBlastLocation = blast.location;
            if (location.getWorld().equals(fireBlastLocation.getWorld()) && !blast.player.equals(source) && location.distanceSquared(fireBlastLocation) <= radius * radius) {
                blast.remove();
                broke = true;
            }
        }
        if (FireBlastCharged.annihilateBlasts(location, radius, source)) {
            broke = true;
        }
        return broke;
    }
    
    public static ArrayList<FireBlast> getAroundPoint(final Location location, final double radius) {
        final ArrayList<FireBlast> list = new ArrayList<FireBlast>();
        for (final FireBlast fireBlast : CoreAbility.getAbilities(FireBlast.class)) {
            final Location fireblastlocation = fireBlast.location;
            if (location.getWorld().equals(fireblastlocation.getWorld()) && location.distanceSquared(fireblastlocation) <= radius * radius) {
                list.add(fireBlast);
            }
        }
        return list;
    }
    
    public static void removeFireBlastsAroundPoint(final Location location, final double radius) {
        for (final FireBlast fireBlast : CoreAbility.getAbilities(FireBlast.class)) {
            final Location fireBlastLocation = fireBlast.location;
            if (location.getWorld().equals(fireBlastLocation.getWorld()) && location.distanceSquared(fireBlastLocation) <= radius * radius) {
                fireBlast.remove();
            }
        }
        FireBlastCharged.removeFireballsAroundPoint(location, radius);
    }
    
    public static int getMaxTicks() {
        return 10000;
    }
    
    private void setFields() {
        this.isFireBurst = true;
        this.powerFurnace = true;
        this.showParticles = true;
        this.fireBurstIgnite = CoreAbility.getConfig().getBoolean("Abilities.Fire.FireBurst.Ignite");
        this.dissipate = CoreAbility.getConfig().getBoolean("Abilities.Fire.FireBlast.Dissipate");
        this.cooldown = CoreAbility.getConfig().getLong("Abilities.Fire.FireBlast.Cooldown");
        this.range = CoreAbility.getConfig().getDouble("Abilities.Fire.FireBlast.Range");
        this.speed = CoreAbility.getConfig().getDouble("Abilities.Fire.FireBlast.Speed");
        this.collisionRadius = CoreAbility.getConfig().getDouble("Abilities.Fire.FireBlast.CollisionRadius");
        this.fireTicks = CoreAbility.getConfig().getDouble("Abilities.Fire.FireBlast.FireTicks");
        this.pushFactor = CoreAbility.getConfig().getDouble("Abilities.Fire.FireBlast.Push");
        this.random = new Random();
    }
    
    private void advanceLocation() {
        if (this.showParticles) {
            ParticleEffect.FLAME.display(this.location, 0.275f, 0.275f, 0.275f, 0.0f, 6);
            ParticleEffect.SMOKE.display(this.location, 0.3f, 0.3f, 0.3f, 0.0f, 3);
        }
        if (GeneralMethods.checkDiagonalWall(this.location, this.direction)) {
            this.remove();
            return;
        }
        this.location = this.location.add(this.direction.clone().multiply(this.speedFactor));
        if (this.random.nextInt(4) == 0) {
            FireAbility.playFirebendingSound(this.location);
        }
    }
    
    private void affect(final Entity entity) {
        if (entity.getUniqueId() != this.player.getUniqueId()) {
            if (this.bPlayer.isAvatarState()) {
                GeneralMethods.setVelocity(entity, this.direction.clone().multiply(AvatarState.getValue(this.pushFactor)));
            }
            else {
                GeneralMethods.setVelocity(entity, this.direction.clone().multiply(this.pushFactor));
            }
            if (entity instanceof LivingEntity) {
                entity.setFireTicks((int)(this.fireTicks * 20.0));
                DamageHandler.damageEntity(entity, this.damage, this);
                AirAbility.breakBreathbendingHold(entity);
                new FireDamageTimer(entity, this.player);
                this.remove();
            }
        }
    }
    
    private void ignite(final Location location) {
        for (final Block block : GeneralMethods.getBlocksAroundPoint(location, this.collisionRadius)) {
            if (BlazeArc.isIgnitable(this.player, block) && !this.safeBlocks.contains(block) && !GeneralMethods.isRegionProtectedFromBuild(this, block.getLocation())) {
                if (canFireGrief()) {
                    if (ElementalAbility.isPlant(block) || ElementalAbility.isSnow(block)) {
                        new PlantRegrowth(this.player, block);
                    }
                    block.setType(Material.FIRE);
                }
                else {
                    this.createTempFire(block.getLocation());
                }
                if (!this.dissipate) {
                    continue;
                }
                BlazeArc.getIgnitedBlocks().put(block, this.player);
                BlazeArc.getIgnitedTimes().put(block, System.currentTimeMillis());
            }
        }
    }
    
    @Override
    public void progress() {
        if (!this.bPlayer.canBendIgnoreBindsCooldowns(this) || GeneralMethods.isRegionProtectedFromBuild(this, this.location)) {
            this.remove();
            return;
        }
        this.speedFactor = this.speed * (ProjectKorra.time_step / 1000.0);
        ++this.ticks;
        if (this.ticks > 10000) {
            this.remove();
            return;
        }
        final Block block = this.location.getBlock();
        if (GeneralMethods.isSolid(block) || block.isLiquid()) {
            if (block.getType() == Material.FURNACE && this.powerFurnace) {
                final Furnace furnace = (Furnace)block.getState();
                furnace.setBurnTime((short)800);
                furnace.setCookTime((short)800);
                furnace.update();
            }
            else if (BlazeArc.isIgnitable(this.player, block.getRelative(BlockFace.UP)) && (!this.isFireBurst || this.fireBurstIgnite)) {
                this.ignite(this.location);
            }
            this.remove();
            return;
        }
        if (this.location.distanceSquared(this.origin) > this.range * this.range) {
            this.remove();
            return;
        }
        for (final Entity entity : GeneralMethods.getEntitiesAroundPoint(this.location, this.collisionRadius)) {
            this.affect(entity);
            if (entity instanceof LivingEntity) {
                break;
            }
        }
        this.advanceLocation();
    }
    
    @Override
    public String getName() {
        return this.isFireBurst ? "FireBurst" : "FireBlast";
    }
    
    @Override
    public Location getLocation() {
        return (this.location != null) ? this.location : this.origin;
    }
    
    public void setLocation(final Location location) {
        this.location = location;
    }
    
    @Override
    public long getCooldown() {
        return this.cooldown;
    }
    
    public void setCooldown(final long cooldown) {
        this.cooldown = cooldown;
    }
    
    @Override
    public boolean isSneakAbility() {
        return true;
    }
    
    @Override
    public boolean isHarmlessAbility() {
        return false;
    }
    
    @Override
    public double getCollisionRadius() {
        return this.collisionRadius;
    }
    
    public void setCollisionRadius(final double collisionRadius) {
        this.collisionRadius = collisionRadius;
    }
    
    public boolean isPowerFurnace() {
        return this.powerFurnace;
    }
    
    public void setPowerFurnace(final boolean powerFurnace) {
        this.powerFurnace = powerFurnace;
    }
    
    public boolean isShowParticles() {
        return this.showParticles;
    }
    
    public void setShowParticles(final boolean showParticles) {
        this.showParticles = showParticles;
    }
    
    public boolean isDissipate() {
        return this.dissipate;
    }
    
    public void setDissipate(final boolean dissipate) {
        this.dissipate = dissipate;
    }
    
    public int getTicks() {
        return this.ticks;
    }
    
    public void setTicks(final int ticks) {
        this.ticks = ticks;
    }
    
    public double getSpeedFactor() {
        return this.speedFactor;
    }
    
    public void setSpeedFactor(final double speedFactor) {
        this.speedFactor = speedFactor;
    }
    
    public double getRange() {
        return this.range;
    }
    
    public void setRange(final double range) {
        this.range = range;
    }
    
    public double getDamage() {
        return this.damage;
    }
    
    public void setDamage(final double damage) {
        this.damage = damage;
    }
    
    public double getSpeed() {
        return this.speed;
    }
    
    public void setSpeed(final double speed) {
        this.speed = speed;
    }
    
    public double getFireTicks() {
        return this.fireTicks;
    }
    
    public void setFireTicks(final double fireTicks) {
        this.fireTicks = fireTicks;
    }
    
    public double getPushFactor() {
        return this.pushFactor;
    }
    
    public void setPushFactor(final double pushFactor) {
        this.pushFactor = pushFactor;
    }
    
    public Random getRandom() {
        return this.random;
    }
    
    public void setRandom(final Random random) {
        this.random = random;
    }
    
    public Location getOrigin() {
        return this.origin;
    }
    
    public void setOrigin(final Location origin) {
        this.origin = origin;
    }
    
    public Vector getDirection() {
        return this.direction;
    }
    
    public void setDirection(final Vector direction) {
        this.direction = direction;
    }
    
    public List<Block> getSafeBlocks() {
        return this.safeBlocks;
    }
    
    public boolean isFireBurst() {
        return this.isFireBurst;
    }
    
    public void setFireBurst(final boolean isFireBurst) {
        this.isFireBurst = isFireBurst;
    }
}
