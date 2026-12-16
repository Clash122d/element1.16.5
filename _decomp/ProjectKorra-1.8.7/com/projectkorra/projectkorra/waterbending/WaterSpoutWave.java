// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.waterbending;

import java.util.HashMap;
import lombok.Generated;
import com.projectkorra.projectkorra.Element;
import java.util.Random;
import java.util.Enumeration;
import org.bukkit.plugin.Plugin;
import com.projectkorra.projectkorra.ProjectKorra;
import com.projectkorra.projectkorra.util.DamageHandler;
import com.projectkorra.projectkorra.waterbending.combo.IceWave;
import org.bukkit.entity.LivingEntity;
import java.util.Set;
import com.projectkorra.projectkorra.waterbending.plant.PlantRegrowth;
import com.projectkorra.projectkorra.ability.ElementalAbility;
import com.projectkorra.projectkorra.ability.Ability;
import com.projectkorra.projectkorra.GeneralMethods;
import org.bukkit.block.BlockFace;
import com.projectkorra.projectkorra.util.TempBlockManager;
import org.bukkit.Material;
import java.util.Iterator;
import com.projectkorra.projectkorra.ability.CoreAbility;
import org.bukkit.entity.Player;
import org.bukkit.Location;
import org.bukkit.util.Vector;
import java.util.concurrent.ConcurrentHashMap;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.entity.Entity;
import java.util.ArrayList;
import com.projectkorra.projectkorra.util.TempBlock;
import org.bukkit.block.Block;
import java.util.Map;
import com.projectkorra.projectkorra.ability.WaterAbility;

public class WaterSpoutWave extends WaterAbility
{
    private static final Map<Block, TempBlock> FROZEN_BLOCKS;
    private final boolean plant;
    private final boolean revertIceSphere;
    private final long revertSphereTime;
    private final double thawRadius;
    private final ArrayList<Entity> affectedEntities;
    private final ArrayList<BukkitRunnable> tasks;
    private final ConcurrentHashMap<Block, TempBlock> affectedBlocks;
    private double radius;
    private boolean charging;
    private boolean iceWave;
    private boolean iceOnly;
    private boolean moving;
    private boolean collidable;
    private int progressCounter;
    private long time;
    private long cooldown;
    private double selectRange;
    private double speed;
    private double chargeTime;
    private double flightTime;
    private double waveRadius;
    private double damage;
    private double animationSpeed;
    private AbilityType type;
    private AnimateState animation;
    private Vector direction;
    private Location origin;
    private Location location;
    
    public WaterSpoutWave(final Player player, final AbilityType type) {
        super(player);
        this.charging = false;
        this.iceWave = false;
        this.iceOnly = false;
        this.collidable = false;
        this.plant = CoreAbility.getConfig().getBoolean("Abilities.Water.WaterSpout.Wave.AllowPlantSource");
        this.radius = CoreAbility.getConfig().getDouble("Abilities.Water.WaterSpout.Wave.Radius");
        this.waveRadius = CoreAbility.getConfig().getDouble("Abilities.Water.WaterSpout.Wave.WaveRadius");
        this.thawRadius = CoreAbility.getConfig().getDouble("Abilities.Water.IceWave.ThawRadius");
        this.animationSpeed = CoreAbility.getConfig().getDouble("Abilities.Water.WaterSpout.Wave.AnimationSpeed");
        this.selectRange = CoreAbility.getConfig().getDouble("Abilities.Water.WaterSpout.Wave.SelectRange");
        this.speed = CoreAbility.getConfig().getDouble("Abilities.Water.WaterSpout.Wave.Speed");
        this.damage = CoreAbility.getConfig().getDouble("Abilities.Water.IceWave.Damage");
        this.chargeTime = (double)CoreAbility.getConfig().getLong("Abilities.Water.WaterSpout.Wave.ChargeTime");
        this.flightTime = (double)CoreAbility.getConfig().getLong("Abilities.Water.WaterSpout.Wave.FlightTime");
        this.cooldown = CoreAbility.getConfig().getLong("Abilities.Water.WaterSpout.Wave.Cooldown");
        this.revertSphereTime = CoreAbility.getConfig().getLong("Abilities.Water.IceWave.RevertSphereTime");
        this.revertIceSphere = CoreAbility.getConfig().getBoolean("Abilities.Water.IceWave.RevertSphere");
        this.affectedBlocks = new ConcurrentHashMap<Block, TempBlock>();
        this.affectedEntities = new ArrayList<Entity>();
        this.tasks = new ArrayList<BukkitRunnable>();
        this.damage = this.getNightFactor(this.damage);
        if (!this.bPlayer.canBend(this)) {
            return;
        }
        if (this.bPlayer.isAvatarState()) {
            this.chargeTime = 0.0;
            this.flightTime = CoreAbility.getConfig().getDouble("Abilities.Avatar.AvatarState.Water.WaterWave.FlightTime");
            this.damage = CoreAbility.getConfig().getDouble("Abilities.Avatar.AvatarState.Water.IceWave.Damage");
            this.cooldown = 0L;
        }
        this.time = System.currentTimeMillis();
        this.type = type;
        if (type == AbilityType.CLICK && CoreAbility.getAbility(player, WaterSpoutWave.class) != null) {
            final WaterSpoutWave wave = CoreAbility.getAbility(player, WaterSpoutWave.class);
            if (wave.charging || wave.moving) {
                this.remove();
                return;
            }
        }
        this.start();
        if (type == AbilityType.CLICK) {
            this.progress();
        }
    }
    
    public static boolean containsType(final Player player, final AbilityType type) {
        for (final WaterSpoutWave wave : CoreAbility.getAbilities(player, WaterSpoutWave.class)) {
            if (wave.type.equals(type)) {
                return true;
            }
        }
        return false;
    }
    
    public static ArrayList<WaterSpoutWave> getType(final Player player, final AbilityType type) {
        final ArrayList<WaterSpoutWave> list = new ArrayList<WaterSpoutWave>();
        for (final WaterSpoutWave wave : CoreAbility.getAbilities(player, WaterSpoutWave.class)) {
            if (wave.type.equals(type)) {
                list.add(wave);
            }
        }
        return list;
    }
    
    public static boolean wasBrokenFor(final Player player, final Block block) {
        final ArrayList<WaterSpoutWave> waves = getType(player, AbilityType.CLICK);
        if (!waves.isEmpty()) {
            final WaterSpoutWave wave = waves.get(0);
            return wave.origin != null && wave.origin.getBlock().equals(block);
        }
        return false;
    }
    
    public static void progressAllCleanup() {
        final Iterator<Map.Entry<Block, TempBlock>> iterator = WaterSpoutWave.FROZEN_BLOCKS.entrySet().iterator();
        while (iterator.hasNext()) {
            final Map.Entry<Block, TempBlock> entry = iterator.next();
            final Block block = entry.getKey();
            final TempBlock tb = entry.getValue();
            if (block.getType() != Material.ICE) {
                iterator.remove();
            }
            else {
                if (tb != null && TempBlockManager.isTempBlock(block)) {
                    continue;
                }
                iterator.remove();
            }
        }
    }
    
    public static boolean canThaw(final Block block) {
        return WaterSpoutWave.FROZEN_BLOCKS.containsKey(block);
    }
    
    public static void thaw(final Block block) {
        final TempBlock tempBlock = WaterSpoutWave.FROZEN_BLOCKS.get(block);
        if (tempBlock != null) {
            tempBlock.revertBlock();
            WaterSpoutWave.FROZEN_BLOCKS.remove(block);
        }
    }
    
    public static Map<Block, TempBlock> getFrozenBlocks() {
        return WaterSpoutWave.FROZEN_BLOCKS;
    }
    
    @Override
    public void progress() {
        ++this.progressCounter;
        if (!this.bPlayer.canBendIgnoreBindsCooldowns(this)) {
            this.remove();
            return;
        }
        final WaterSpout waterSpout = CoreAbility.getAbilitySuper(this.player, WaterSpout.class, WaterSpoutAdm.class);
        if (waterSpout != null) {
            waterSpout.remove();
        }
        if (this.type != AbilityType.RELEASE) {
            if (!this.player.hasPermission("bending.ability.WaterSpout.Wave")) {
                this.remove();
                return;
            }
            if (!this.bPlayer.getBoundAbilityName().equals(this.getName())) {
                this.remove();
                return;
            }
        }
        if (this.type == AbilityType.CLICK) {
            if (this.origin == null) {
                this.removeOldType(this.player, AbilityType.CLICK);
                final Block block = WaterAbility.getWaterSourceBlock(this.player, this.selectRange, this.plant);
                if (block == null) {
                    this.remove();
                    return;
                }
                final Block blockAbove = block.getRelative(BlockFace.UP);
                if (blockAbove.getType() != Material.AIR && !this.isWaterbendable(blockAbove)) {
                    this.remove();
                    return;
                }
                this.origin = block.getLocation();
                if (!this.isWaterbendable(block) || GeneralMethods.isRegionProtectedFromBuild(this, this.origin)) {
                    this.remove();
                    return;
                }
                if (this.iceOnly && !this.isIcebendable(block) && !WaterAbility.isSnow(block)) {
                    this.remove();
                    return;
                }
            }
            if (this.player.getLocation().distanceSquared(this.origin) > this.selectRange * this.selectRange) {
                this.remove();
                return;
            }
            if (this.player.isSneaking()) {
                this.setType(AbilityType.SHIFT);
                return;
            }
            WaterAbility.playFocusWaterEffect(this.origin.getBlock());
        }
        else if (this.type == AbilityType.SHIFT) {
            if (this.direction == null) {
                this.direction = this.player.getEyeLocation().getDirection();
            }
            if (!this.charging) {
                if (!containsType(this.player, AbilityType.SHIFT)) {
                    this.removeOldType(this.player, AbilityType.CLICK);
                    this.remove();
                    return;
                }
                this.charging = true;
                this.animation = AnimateState.RISE;
                this.location = this.origin.clone();
                if (ElementalAbility.isPlant(this.origin.getBlock()) || WaterAbility.isSnow(this.origin.getBlock())) {
                    new PlantRegrowth(this.player, this.origin.getBlock());
                    this.origin.getBlock().setType(Material.AIR);
                }
            }
            this.removeOldType(this.player, AbilityType.CLICK);
            if (!this.player.isSneaking()) {
                if (System.currentTimeMillis() - this.time > this.chargeTime) {
                    this.setType(AbilityType.RELEASE);
                    this.setAnimation(AnimateState.SHRINK);
                }
                else {
                    this.remove();
                }
                return;
            }
            if (this.animation == AnimateState.RISE && this.location != null) {
                this.revertBlocks();
                this.location.add(0.0, this.animationSpeed, 0.0);
                final Block block = this.location.getBlock();
                if ((!this.isWaterbendable(block) && block.getType() != Material.AIR) || GeneralMethods.isRegionProtectedFromBuild(this, block.getLocation())) {
                    this.remove();
                    return;
                }
                this.createBlock(block, Material.WATER);
                if (this.location.distanceSquared(this.origin) > 4.0) {
                    this.animation = AnimateState.TOWARD_PLAYER;
                }
            }
            else if (this.animation == AnimateState.TOWARD_PLAYER) {
                this.revertBlocks();
                final Location eyeLoc = this.player.getTargetBlock((Set)null, 2).getLocation();
                eyeLoc.setY(this.player.getEyeLocation().getY());
                final Vector vec = GeneralMethods.getDirection(this.location, eyeLoc);
                this.location.add(vec.normalize().multiply(this.animationSpeed));
                final Block block2 = this.location.getBlock();
                if ((!this.isWaterbendable(block2) && block2.getType() != Material.AIR) || GeneralMethods.isRegionProtectedFromBuild(this, block2.getLocation())) {
                    this.remove();
                    return;
                }
                this.createBlock(block2, Material.WATER);
                if (this.location.distanceSquared(eyeLoc) < 1.7) {
                    this.animation = AnimateState.CIRCLE;
                    final Vector tempDir = this.player.getLocation().getDirection();
                    tempDir.setY(0);
                    this.direction = tempDir.normalize();
                    this.revertBlocks();
                }
            }
            else if (this.animation == AnimateState.CIRCLE) {
                this.drawCircle(120.0, 5.0);
            }
        }
        else if (this.type == AbilityType.RELEASE) {
            if (this.animation == AnimateState.SHRINK) {
                this.radius -= 0.2;
                this.drawCircle(360.0, 15.0);
                if (this.radius < 1.0) {
                    this.revertBlocks();
                    this.time = System.currentTimeMillis();
                    this.animation = null;
                }
            }
            else {
                this.moving = true;
                this.collidable = true;
                if ((System.currentTimeMillis() - this.time > this.flightTime && !this.bPlayer.isAvatarState()) || this.player.isSneaking()) {
                    this.remove();
                    return;
                }
                this.player.setFallDistance(0.0f);
                double currentSpeed = this.speed - this.speed * (System.currentTimeMillis() - this.time) / this.flightTime;
                final double nightSpeed = this.getNightFactor(currentSpeed * 0.9);
                currentSpeed = ((nightSpeed > currentSpeed) ? nightSpeed : currentSpeed);
                if (this.bPlayer.isAvatarState()) {
                    currentSpeed = this.getNightFactor(this.speed);
                }
                this.player.setVelocity(this.player.getEyeLocation().getDirection().normalize().multiply(currentSpeed));
                for (final Block block3 : GeneralMethods.getBlocksAroundPoint(this.player.getLocation().add(0.0, -1.0, 0.0), this.waveRadius)) {
                    if (block3.getType() == Material.AIR && !GeneralMethods.isRegionProtectedFromBuild(this, block3.getLocation())) {
                        if (this.iceWave) {
                            this.createBlockDelay(block3, Material.ICE, (byte)0, 2L);
                        }
                        else {
                            this.createBlock(block3, Material.WATER, (byte)0);
                        }
                    }
                }
                this.revertBlocksDelay(20L);
                if (this.iceWave && this.progressCounter % 3 == 0) {
                    for (final Entity entity : GeneralMethods.getEntitiesAroundPoint(this.player.getLocation().add(0.0, -1.0, 0.0), this.waveRadius * 1.5)) {
                        if (entity != this.player && entity instanceof LivingEntity && !this.affectedEntities.contains(entity)) {
                            this.affectedEntities.add(entity);
                            final double augment = WaterAbility.getNightFactor(this.player.getWorld());
                            DamageHandler.damageEntity(entity, this.damage, CoreAbility.getAbility(this.player, IceWave.class));
                            final Player fplayer = this.player;
                            final Entity fent = entity;
                            new BukkitRunnable() {
                                public void run() {
                                    WaterSpoutWave.this.createIceSphere(fplayer, fent, augment * 2.5);
                                }
                            }.runTaskLater((Plugin)ProjectKorra.plugin, 6L);
                        }
                    }
                    final Iterator<TempBlock> iterator = WaterSpoutWave.FROZEN_BLOCKS.values().iterator();
                    while (iterator.hasNext()) {
                        final TempBlock tBlock = iterator.next();
                        if (tBlock.getBlock().getWorld().equals(this.player.getWorld()) && tBlock.getLocation().distance(this.player.getLocation()) >= this.thawRadius) {
                            tBlock.revertBlock();
                            iterator.remove();
                        }
                    }
                }
            }
        }
    }
    
    public void drawCircle(final double theta, final double increment) {
        final double rotateSpeed = 45.0;
        this.revertBlocks();
        this.direction = GeneralMethods.rotateXZ(this.direction, 45.0);
        for (double i = 0.0; i < theta; i += increment) {
            final Vector dir = GeneralMethods.rotateXZ(this.direction, i - theta / 2.0).normalize().multiply(this.radius);
            dir.setY(0);
            final Block block = this.player.getEyeLocation().add(dir).getBlock();
            this.location = block.getLocation();
            if (block.getType() == Material.AIR && !GeneralMethods.isRegionProtectedFromBuild(this, block.getLocation())) {
                this.createBlock(block, Material.WATER, (byte)8);
            }
        }
    }
    
    @Override
    public void remove() {
        super.remove();
        if (this.moving) {
            this.bPlayer.addCooldown(this);
        }
        this.revertBlocks();
        for (final BukkitRunnable task : this.tasks) {
            task.cancel();
        }
    }
    
    public void createBlockDelay(final Block block, final Material mat, final byte data, final long delay) {
        final BukkitRunnable br = new BukkitRunnable() {
            public void run() {
                WaterSpoutWave.this.createBlock(block, mat, data);
            }
        };
        br.runTaskLater((Plugin)ProjectKorra.plugin, delay);
        this.tasks.add(br);
    }
    
    public void createBlock(final Block block, final Material mat) {
        this.createBlock(block, mat, (byte)0);
    }
    
    public void createBlock(final Block block, final Material mat, final byte data) {
        this.affectedBlocks.put(block, TempBlockManager.createTempBlock(block, mat));
    }
    
    public void revertBlocks() {
        final Enumeration<Block> keys = this.affectedBlocks.keys();
        while (keys.hasMoreElements()) {
            final Block block = keys.nextElement();
            this.affectedBlocks.get(block).revertBlock();
            this.affectedBlocks.remove(block);
        }
    }
    
    public void revertBlocksDelay(final long delay) {
        final Enumeration<Block> keys = this.affectedBlocks.keys();
        while (keys.hasMoreElements()) {
            final Block block = keys.nextElement();
            final TempBlock tblock = this.affectedBlocks.get(block);
            this.affectedBlocks.remove(block);
            new BukkitRunnable() {
                public void run() {
                    if (!WaterSpoutWave.FROZEN_BLOCKS.containsKey(block)) {
                        tblock.revertBlock();
                    }
                }
            }.runTaskLater((Plugin)ProjectKorra.plugin, delay);
        }
    }
    
    public void createIceSphere(final Player player, final Entity entity, final double radius) {
        for (double x = -radius; x <= radius; x += 0.5) {
            for (double y = -radius; y <= radius; y += 0.5) {
                for (double z = -radius; z <= radius; z += 0.5) {
                    final Block block = entity.getLocation().getBlock().getLocation().add(x, y, z).getBlock();
                    if (block.getLocation().distanceSquared(entity.getLocation().getBlock().getLocation()) <= radius * radius) {
                        if ((block.getType() == Material.AIR || block.getType() == Material.ICE || this.isWaterbendable(block)) && !WaterSpoutWave.FROZEN_BLOCKS.containsKey(block)) {
                            final TempBlock tblock = TempBlockManager.createTempBlock(block, Material.ICE);
                            WaterSpoutWave.FROZEN_BLOCKS.put(block, tblock);
                            if (this.revertIceSphere) {
                                tblock.setRevertTime(this.revertSphereTime + (new Random().nextInt(1000) - 500));
                            }
                        }
                    }
                }
            }
        }
    }
    
    public void removeOldType(final Player player, final AbilityType type) {
        for (final WaterSpoutWave wave : CoreAbility.getAbilities(player, WaterSpoutWave.class)) {
            if (wave.type.equals(type) && !wave.equals(this)) {
                wave.remove();
            }
        }
    }
    
    @Override
    public Location getLocation() {
        if (this.location != null) {
            return this.location;
        }
        return this.origin;
    }
    
    @Override
    public String getName() {
        return "WaterSpout";
    }
    
    @Override
    public Element getElement() {
        return this.isIceWave() ? Element.ICE : Element.WATER;
    }
    
    @Override
    public long getCooldown() {
        return this.cooldown;
    }
    
    @Override
    public boolean isSneakAbility() {
        return this.isIceWave();
    }
    
    @Override
    public boolean isHarmlessAbility() {
        return false;
    }
    
    @Override
    public boolean isCollidable() {
        return this.collidable;
    }
    
    @Override
    public double getCollisionRadius() {
        return this.getRadius();
    }
    
    @Override
    public boolean isEnabled() {
        return CoreAbility.getConfig().getBoolean("Abilities.Water.WaterSpout.Wave.Enabled");
    }
    
    @Override
    public boolean allowBreakPlants() {
        return false;
    }
    
    @Generated
    public ArrayList<Entity> getAffectedEntities() {
        return this.affectedEntities;
    }
    
    @Generated
    public ArrayList<BukkitRunnable> getTasks() {
        return this.tasks;
    }
    
    @Generated
    public ConcurrentHashMap<Block, TempBlock> getAffectedBlocks() {
        return this.affectedBlocks;
    }
    
    @Generated
    public double getRadius() {
        return this.radius;
    }
    
    @Generated
    public void setRadius(final double radius) {
        this.radius = radius;
    }
    
    @Generated
    public boolean isCharging() {
        return this.charging;
    }
    
    @Generated
    public void setCharging(final boolean charging) {
        this.charging = charging;
    }
    
    @Generated
    public boolean isIceWave() {
        return this.iceWave;
    }
    
    @Generated
    public void setIceWave(final boolean iceWave) {
        this.iceWave = iceWave;
    }
    
    @Generated
    public boolean isIceOnly() {
        return this.iceOnly;
    }
    
    @Generated
    public void setIceOnly(final boolean iceOnly) {
        this.iceOnly = iceOnly;
    }
    
    @Generated
    public boolean isMoving() {
        return this.moving;
    }
    
    @Generated
    public void setMoving(final boolean moving) {
        this.moving = moving;
    }
    
    @Generated
    public int getProgressCounter() {
        return this.progressCounter;
    }
    
    @Generated
    public void setProgressCounter(final int progressCounter) {
        this.progressCounter = progressCounter;
    }
    
    @Generated
    public long getTime() {
        return this.time;
    }
    
    @Generated
    public void setTime(final long time) {
        this.time = time;
    }
    
    @Generated
    public void setCooldown(final long cooldown) {
        this.cooldown = cooldown;
    }
    
    @Generated
    public double getSelectRange() {
        return this.selectRange;
    }
    
    @Generated
    public void setSelectRange(final double selectRange) {
        this.selectRange = selectRange;
    }
    
    @Generated
    public double getSpeed() {
        return this.speed;
    }
    
    @Generated
    public void setSpeed(final double speed) {
        this.speed = speed;
    }
    
    @Generated
    public double getChargeTime() {
        return this.chargeTime;
    }
    
    @Generated
    public void setChargeTime(final double chargeTime) {
        this.chargeTime = chargeTime;
    }
    
    @Generated
    public double getFlightTime() {
        return this.flightTime;
    }
    
    @Generated
    public void setFlightTime(final double flightTime) {
        this.flightTime = flightTime;
    }
    
    @Generated
    public double getWaveRadius() {
        return this.waveRadius;
    }
    
    @Generated
    public void setWaveRadius(final double waveRadius) {
        this.waveRadius = waveRadius;
    }
    
    @Generated
    public double getDamage() {
        return this.damage;
    }
    
    @Generated
    public void setDamage(final double damage) {
        this.damage = damage;
    }
    
    @Generated
    public double getAnimationSpeed() {
        return this.animationSpeed;
    }
    
    @Generated
    public void setAnimationSpeed(final double animationSpeed) {
        this.animationSpeed = animationSpeed;
    }
    
    @Generated
    public AbilityType getType() {
        return this.type;
    }
    
    @Generated
    public void setType(final AbilityType type) {
        this.type = type;
    }
    
    @Generated
    public AnimateState getAnimation() {
        return this.animation;
    }
    
    @Generated
    public void setAnimation(final AnimateState animation) {
        this.animation = animation;
    }
    
    @Generated
    public Vector getDirection() {
        return this.direction;
    }
    
    @Generated
    public void setDirection(final Vector direction) {
        this.direction = direction;
    }
    
    @Generated
    public Location getOrigin() {
        return this.origin;
    }
    
    @Generated
    public void setOrigin(final Location origin) {
        this.origin = origin;
    }
    
    @Generated
    public void setLocation(final Location location) {
        this.location = location;
    }
    
    static {
        FROZEN_BLOCKS = new HashMap<Block, TempBlock>();
    }
    
    public enum AbilityType
    {
        CLICK, 
        SHIFT, 
        RELEASE;
    }
    
    public enum AnimateState
    {
        RISE, 
        TOWARD_PLAYER, 
        CIRCLE, 
        SHRINK;
    }
}
