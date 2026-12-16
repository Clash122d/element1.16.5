// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.waterbending;

import java.util.concurrent.ConcurrentHashMap;
import lombok.Generated;
import com.projectkorra.projectkorra.ability.util.Collision;
import com.projectkorra.projectkorra.ability.AirAbility;
import com.projectkorra.projectkorra.util.DamageHandler;
import org.bukkit.entity.LivingEntity;
import java.util.Random;
import org.bukkit.Effect;
import com.projectkorra.projectkorra.waterbending.plant.PlantRegrowth;
import com.projectkorra.projectkorra.waterbending.util.WaterReturn;
import org.bukkit.entity.Entity;
import com.projectkorra.projectkorra.ability.Ability;
import com.projectkorra.projectkorra.GeneralMethods;
import com.projectkorra.projectkorra.util.ParticleEffect;
import com.projectkorra.projectkorra.util.TempBlockManager;
import org.bukkit.Material;
import com.projectkorra.projectkorra.ability.ElementalAbility;
import com.projectkorra.projectkorra.util.BlockSource;
import com.projectkorra.projectkorra.util.ClickType;
import com.projectkorra.projectkorra.BendingPlayer;
import java.util.Iterator;
import java.util.Collection;
import java.util.HashSet;
import com.projectkorra.projectkorra.ability.CoreAbility;
import org.bukkit.entity.Player;
import org.bukkit.util.Vector;
import com.projectkorra.projectkorra.util.TempBlock;
import org.bukkit.Location;
import java.util.Set;
import org.bukkit.block.Block;
import java.util.Map;
import com.projectkorra.projectkorra.ability.WaterAbility;

public class WaterManipulation extends WaterAbility
{
    private static final Map<Block, Block> AFFECTED_BLOCKS;
    private final Set<Byte> waterTypes;
    private boolean progressing;
    private boolean falling;
    private boolean settingUp;
    private boolean displacing;
    private boolean prepared;
    private int dispelRange;
    private long time;
    private long cooldown;
    private long interval;
    private double selectRange;
    private double range;
    private double pushFactor;
    private double damage;
    private double speed;
    private double deflectRange;
    private double collisionRadius;
    private Block sourceBlock;
    private Location location;
    private TempBlock trail;
    private TempBlock trail2;
    private Location firstDestination;
    private Location targetDestination;
    private Vector firstDirection;
    private Vector targetDirection;
    
    public WaterManipulation(final Player player) {
        this(player, prepare(player, CoreAbility.getConfig().getDouble("Abilities.Water.WaterManipulation.SelectRange")));
    }
    
    public WaterManipulation(final Player player, final Block source) {
        super(player);
        this.progressing = false;
        this.falling = false;
        this.settingUp = false;
        this.displacing = false;
        this.collisionRadius = CoreAbility.getConfig().getDouble("Abilities.Water.WaterManipulation.CollisionRadius");
        this.cooldown = CoreAbility.getConfig().getLong("Abilities.Water.WaterManipulation.Cooldown");
        this.selectRange = CoreAbility.getConfig().getDouble("Abilities.Water.WaterManipulation.SelectRange");
        this.range = CoreAbility.getConfig().getDouble("Abilities.Water.WaterManipulation.Range");
        this.pushFactor = CoreAbility.getConfig().getDouble("Abilities.Water.WaterManipulation.Push");
        this.damage = CoreAbility.getConfig().getDouble("Abilities.Water.WaterManipulation.Damage");
        this.speed = CoreAbility.getConfig().getDouble("Abilities.Water.WaterManipulation.Speed");
        this.deflectRange = CoreAbility.getConfig().getDouble("Abilities.Water.WaterManipulation.DeflectRange");
        this.waterTypes = new HashSet<Byte>();
        this.interval = (long)(1000.0 / this.speed);
        this.waterTypes.add((Byte)0);
        this.waterTypes.add((Byte)8);
        this.waterTypes.add((Byte)9);
        if (source != null) {
            this.sourceBlock = source;
            this.focusBlock();
            this.prepared = true;
            this.start();
            this.time = System.currentTimeMillis();
        }
    }
    
    private static void cancelPrevious(final Player player) {
        final Collection<WaterManipulation> manips = CoreAbility.getAbilities(player, WaterManipulation.class);
        for (final WaterManipulation oldmanip : manips) {
            if (oldmanip != null && !oldmanip.progressing) {
                oldmanip.remove();
            }
        }
    }
    
    private static Block prepare(final Player player, final double selectRange) {
        final BendingPlayer bPlayer = BendingPlayer.getBendingPlayer(player);
        final Block block = BlockSource.getWaterSourceBlock(player, selectRange, ClickType.SHIFT_DOWN, true, true, bPlayer.canPlantbend());
        cancelPrevious(player);
        return block;
    }
    
    private static void addWater(final Block block) {
        if (!ElementalAbility.isWater(block)) {
            if (!WaterManipulation.AFFECTED_BLOCKS.containsKey(block)) {
                WaterManipulation.AFFECTED_BLOCKS.put(block, block);
            }
            TempBlockManager.createTempBlock(block, Material.WATER);
        }
        else if (ElementalAbility.isWater(block) && !WaterManipulation.AFFECTED_BLOCKS.containsKey(block)) {
            ParticleEffect.WATER_BUBBLE.display((float)Math.random(), (float)Math.random(), (float)Math.random(), 0.0f, 5, block.getLocation().clone().add(0.5, 0.5, 0.5), 255.0);
        }
    }
    
    @Deprecated
    public static boolean annihilateBlasts(final Location location, final double radius, final Player player) {
        boolean broke = false;
        for (final WaterManipulation manip : CoreAbility.getAbilities(WaterManipulation.class)) {
            if (manip.location.getWorld().equals(location.getWorld()) && !player.equals(manip.player) && manip.progressing && manip.location.distanceSquared(location) <= radius * radius) {
                manip.remove();
                broke = true;
            }
        }
        return broke;
    }
    
    public static void block(final Player player) {
        for (final WaterManipulation manip : CoreAbility.getAbilities(WaterManipulation.class)) {
            if (!manip.location.getWorld().equals(player.getWorld())) {
                continue;
            }
            if (!manip.progressing) {
                continue;
            }
            if (manip.getPlayer().equals(player)) {
                continue;
            }
            if (GeneralMethods.isRegionProtectedFromBuild(manip, manip.location)) {
                continue;
            }
            final Location location = player.getEyeLocation();
            final Vector vector = location.getDirection();
            final Location mloc = manip.location;
            if (mloc.distanceSquared(location) > manip.selectRange * manip.selectRange || GeneralMethods.getDistanceFromLine(vector, location, manip.location) >= manip.deflectRange || mloc.distanceSquared(location.clone().add(vector)) >= mloc.distanceSquared(location.clone().add(vector.clone().multiply(-1)))) {
                continue;
            }
            manip.remove();
        }
    }
    
    public static boolean canBubbleWater(final Block block) {
        return canPhysicsChange(block);
    }
    
    public static boolean canFlowFromTo(final Block from, final Block to) {
        return !WaterManipulation.AFFECTED_BLOCKS.containsKey(to) && !WaterManipulation.AFFECTED_BLOCKS.containsKey(from) && !WaterSpout.getAffectedBlocks().containsKey(to) && !WaterSpout.getAffectedBlocks().containsKey(from) && !SurgeWall.getAffectedBlocks().containsKey(to) && !SurgeWall.getAffectedBlocks().containsKey(from) && !SurgeWall.getWallBlocks().containsKey(to) && !SurgeWall.getWallBlocks().containsKey(from) && !SurgeWave.isBlockWave(to) && !SurgeWave.isBlockWave(from) && !WaterAbility.isAdjacentToFrozenBlock(to) && !WaterAbility.isAdjacentToFrozenBlock(from);
    }
    
    public static boolean canPhysicsChange(final Block block) {
        return !WaterManipulation.AFFECTED_BLOCKS.containsKey(block) && !WaterSpout.getAffectedBlocks().containsKey(block) && !SurgeWall.getAffectedBlocks().containsKey(block) && !SurgeWall.getWallBlocks().containsKey(block) && !SurgeWave.isBlockWave(block) && (!TempBlockManager.isTempBlock(block) || WaterAbility.isBendableWaterTempBlock(block));
    }
    
    private static Location getTargetLocation(final Player player, final double range) {
        final Entity target = GeneralMethods.getTargetedEntity(player, range);
        Location location;
        if (target == null) {
            location = GeneralMethods.getTargetedLocation(player, range, ElementalAbility.getTransparentMaterials());
        }
        else {
            location = target.getLocation();
        }
        return location;
    }
    
    public static void moveWater(final Player player) {
        final BendingPlayer bPlayer = BendingPlayer.getBendingPlayer(player);
        if (bPlayer == null) {
            return;
        }
        if (bPlayer.isOnCooldown("WaterManipulation")) {
            redirectTargettedBlasts(player);
            return;
        }
        boolean handledPrepare = false;
        double range = 25.0;
        for (final WaterManipulation waterManip : CoreAbility.getAbilities(player, WaterManipulation.class)) {
            range = waterManip.range;
            if (waterManip.prepared) {
                waterManip.prepared = false;
                handledPrepare = true;
                waterManip.moveWater();
            }
        }
        if (redirectTargettedBlasts(player)) {
            return;
        }
        if (!handledPrepare && WaterReturn.hasWaterBottle(player)) {
            final Location eyeLoc = player.getEyeLocation();
            final Block block = eyeLoc.add(eyeLoc.getDirection().normalize()).getBlock();
            if (!WaterManipulation.AFFECTED_BLOCKS.containsKey(block)) {
                WaterManipulation.AFFECTED_BLOCKS.put(block, block);
            }
            if (ElementalAbility.isTransparent(player, block) && ElementalAbility.isTransparent(player, eyeLoc.getBlock()) && getTargetLocation(player, range).distanceSquared(block.getLocation()) > 1.0) {
                final TempBlock tb = TempBlockManager.createTempBlock(block, Material.WATER);
                final WaterManipulation waterManip2 = new WaterManipulation(player, block);
                waterManip2.moveWater();
                if (!waterManip2.progressing) {
                    block.setType(Material.AIR);
                    tb.revertBlock();
                }
                else {
                    WaterReturn.emptyWaterBottle(player);
                    tb.revertBlock();
                }
            }
        }
    }
    
    private static boolean redirectTargettedBlasts(final Player player) {
        boolean redirected = false;
        for (final WaterManipulation manip : CoreAbility.getAbilities(WaterManipulation.class)) {
            if (!manip.progressing) {
                continue;
            }
            if (!manip.location.getWorld().equals(player.getWorld())) {
                continue;
            }
            if (GeneralMethods.isRegionProtectedFromBuild(player, "WaterManipulation", manip.location)) {
                continue;
            }
            if (manip.player.equals(player)) {
                manip.redirect(player, getTargetLocation(player, manip.range));
                redirected = true;
            }
            final Location location = player.getEyeLocation();
            final Vector vector = location.getDirection();
            final Location mloc = manip.location;
            if (mloc.distanceSquared(location) > manip.selectRange * manip.selectRange || GeneralMethods.getDistanceFromLine(vector, location, manip.location) >= manip.deflectRange || mloc.distanceSquared(location.clone().add(vector)) >= mloc.distanceSquared(location.clone().add(vector.clone().multiply(-1)))) {
                continue;
            }
            manip.redirect(player, getTargetLocation(player, manip.range));
            redirected = true;
        }
        return redirected;
    }
    
    public static void removeAroundPoint(final Location location, final double radius) {
        for (final WaterManipulation manip : CoreAbility.getAbilities(WaterManipulation.class)) {
            if (manip.location.getWorld().equals(location.getWorld()) && manip.location.distanceSquared(location) <= radius * radius) {
                manip.remove();
            }
        }
    }
    
    public static Map<Block, Block> getAffectedBlocks() {
        return WaterManipulation.AFFECTED_BLOCKS;
    }
    
    private void finalRemoveWater(final Block block) {
        if (this.trail != null) {
            this.trail.revertBlock();
            this.trail = null;
        }
        if (this.trail2 != null) {
            this.trail2.revertBlock();
            this.trail = null;
        }
        if (this.displacing) {
            this.removeWater(block);
            return;
        }
        if (WaterManipulation.AFFECTED_BLOCKS.containsKey(block)) {
            if (!GeneralMethods.isAdjacentToThreeOrMoreSources(block)) {
                block.setType(Material.AIR);
            }
            WaterManipulation.AFFECTED_BLOCKS.remove(block);
        }
    }
    
    private void focusBlock() {
        this.location = this.sourceBlock.getLocation();
    }
    
    private Location getToEyeLevel() {
        final Location loc = this.sourceBlock.getLocation().clone();
        final double dy = this.targetDestination.getY() - this.sourceBlock.getY();
        if (dy <= 2.0) {
            loc.setY((double)(this.sourceBlock.getY() + 2));
        }
        else {
            loc.setY(this.targetDestination.getY() - 1.0);
        }
        return loc;
    }
    
    public void moveWater() {
        if (this.sourceBlock != null) {
            if (this.sourceBlock.getWorld().equals(this.player.getWorld())) {
                this.targetDestination = getTargetLocation(this.player, this.range);
                if (this.targetDestination.distanceSquared(this.location) <= 1.0) {
                    this.progressing = false;
                    this.targetDestination = null;
                    this.remove();
                    return;
                }
                this.progressing = true;
                this.settingUp = true;
                this.firstDestination = this.getToEyeLevel();
                this.firstDirection = GeneralMethods.getDirection(this.sourceBlock.getLocation(), this.firstDestination).normalize();
                this.targetDestination = GeneralMethods.getPointOnLine(this.firstDestination, this.targetDestination, this.range);
                this.targetDirection = GeneralMethods.getDirection(this.firstDestination, this.targetDestination).normalize();
                if (ElementalAbility.isPlant(this.sourceBlock) || WaterAbility.isSnow(this.sourceBlock)) {
                    new PlantRegrowth(this.player, this.sourceBlock);
                    this.sourceBlock.setType(Material.AIR);
                }
                else if (!ElementalAbility.isIce(this.sourceBlock)) {
                    addWater(this.sourceBlock);
                }
            }
            this.bPlayer.addCooldown(this);
        }
    }
    
    @Override
    public void progress() {
        if (!this.bPlayer.canBendIgnoreBindsCooldowns(this)) {
            this.remove();
            return;
        }
        if (System.currentTimeMillis() - this.time >= this.interval) {
            if (!this.progressing && !this.falling && !this.bPlayer.getBoundAbilityName().equalsIgnoreCase(this.getName())) {
                this.remove();
                return;
            }
            if (this.falling) {
                this.remove();
                new WaterReturn(this.player, this.sourceBlock);
                return;
            }
            if (!this.progressing) {
                if (!ElementalAbility.isWater(this.sourceBlock.getType()) && (!ElementalAbility.isIce(this.sourceBlock) || !this.bPlayer.canIcebend()) && (!WaterAbility.isSnow(this.sourceBlock) || !this.bPlayer.canIcebend()) && (!ElementalAbility.isPlant(this.sourceBlock) || !this.bPlayer.canPlantbend())) {
                    this.remove();
                    return;
                }
                this.sourceBlock.getWorld().playEffect(this.location, Effect.SMOKE, 4, (int)this.selectRange);
            }
            else {
                if (this.sourceBlock.getLocation().distanceSquared(this.firstDestination) < 0.25) {
                    this.settingUp = false;
                }
                Vector direction;
                if (this.settingUp) {
                    direction = this.firstDirection;
                }
                else {
                    direction = this.targetDirection;
                }
                Block block = this.location.getBlock();
                if (this.displacing) {
                    final Block targetBlock = this.player.getTargetBlock((Set)null, this.dispelRange);
                    direction = GeneralMethods.getDirection(this.location, targetBlock.getLocation()).normalize();
                    if (!this.location.getBlock().equals(targetBlock)) {
                        this.location = this.location.clone().add(direction);
                        block = this.location.getBlock();
                        if (block.getLocation().equals((Object)this.sourceBlock.getLocation())) {
                            this.location = this.location.clone().add(direction);
                            block = this.location.getBlock();
                        }
                    }
                }
                else {
                    if (new Random().nextInt(4) == 0) {
                        WaterAbility.playWaterbendingSound(this.location);
                    }
                    this.location = this.location.clone().add(direction);
                    block = this.location.getBlock();
                    if (block.getLocation().equals((Object)this.sourceBlock.getLocation())) {
                        this.location = this.location.clone().add(direction);
                        block = this.location.getBlock();
                    }
                }
                if (this.trail2 != null && !TempBlockManager.isTempBlock(block) && this.trail2.getBlock().equals(block)) {
                    this.trail2.revertBlock();
                    this.trail2 = null;
                }
                if (this.trail != null && !TempBlockManager.isTempBlock(block) && this.trail.getBlock().equals(block)) {
                    this.trail.revertBlock();
                    this.trail = null;
                    if (this.trail2 != null) {
                        this.trail2.revertBlock();
                        this.trail2 = null;
                    }
                }
                if (ElementalAbility.isTransparent(this.player, block) && !block.isLiquid()) {
                    GeneralMethods.breakBlock(block);
                }
                else if (block.getType() != Material.AIR && !ElementalAbility.isWater(block)) {
                    this.remove();
                    new WaterReturn(this.player, this.sourceBlock);
                    return;
                }
                if (!this.displacing) {
                    for (final Entity entity : GeneralMethods.getEntitiesAroundPoint(this.location, this.collisionRadius)) {
                        if (entity instanceof LivingEntity && entity.getEntityId() != this.player.getEntityId()) {
                            final Location location = this.player.getEyeLocation();
                            final Vector vector = location.getDirection();
                            entity.setVelocity(vector.normalize().multiply(this.pushFactor));
                            if (this.bPlayer.isAvatarState()) {
                                this.damage = CoreAbility.getConfig().getDouble("Abilities.Avatar.AvatarState.Water.WaterManipulation.Damage");
                            }
                            DamageHandler.damageEntity(entity, this.damage = this.getNightFactor(this.damage), this);
                            AirAbility.breakBreathbendingHold(entity);
                            this.progressing = false;
                        }
                    }
                }
                if (!this.progressing) {
                    this.remove();
                    new WaterReturn(this.player, this.sourceBlock);
                    return;
                }
                addWater(block);
                this.reduceWater(this.sourceBlock);
                if (this.trail2 != null) {
                    this.trail2.revertBlock();
                    this.trail2 = null;
                }
                if (this.trail != null) {
                    (this.trail2 = this.trail).setType(Material.WATER);
                }
                this.trail = TempBlockManager.createTempBlock(this.sourceBlock, Material.WATER);
                this.sourceBlock = block;
                if (this.location.distanceSquared(this.targetDestination) <= 1.0 || this.location.distanceSquared(this.firstDestination) > this.range * this.range) {
                    this.falling = true;
                    this.progressing = false;
                }
            }
        }
    }
    
    private void redirect(final Player player, final Location targetlocation) {
        if (this.progressing && !this.settingUp) {
            if (this.location.distanceSquared(player.getLocation()) <= this.range * this.range) {
                this.targetDirection = GeneralMethods.getDirection(this.location, targetlocation).normalize();
            }
            this.targetDestination = targetlocation;
            this.setPlayer(player);
        }
    }
    
    private void reduceWater(final Block block) {
        if (this.displacing) {
            this.removeWater(block);
            return;
        }
        if (WaterManipulation.AFFECTED_BLOCKS.containsKey(block)) {
            if (!GeneralMethods.isAdjacentToThreeOrMoreSources(block)) {
                block.setType(Material.AIR);
            }
            WaterManipulation.AFFECTED_BLOCKS.remove(block);
        }
    }
    
    private void removeWater(final Block block) {
        if (block != null && WaterManipulation.AFFECTED_BLOCKS.containsKey(block)) {
            if (!GeneralMethods.isAdjacentToThreeOrMoreSources(block)) {
                block.setType(Material.AIR);
            }
            WaterManipulation.AFFECTED_BLOCKS.remove(block);
        }
    }
    
    @Override
    public void remove() {
        super.remove();
        this.finalRemoveWater(this.sourceBlock);
    }
    
    @Override
    public String getName() {
        return "WaterManipulation";
    }
    
    @Override
    public Location getLocation() {
        if (this.location != null) {
            return this.location;
        }
        if (this.sourceBlock != null) {
            return this.sourceBlock.getLocation();
        }
        return null;
    }
    
    @Override
    public long getCooldown() {
        return this.cooldown;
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
    public boolean isCollidable() {
        return this.progressing;
    }
    
    @Override
    public double getCollisionRadius() {
        return this.collisionRadius;
    }
    
    @Override
    public void handleCollision(final Collision collision) {
        super.handleCollision(collision);
        if (collision.isRemovingFirst()) {
            new WaterReturn(this.player, this.sourceBlock);
        }
    }
    
    @Generated
    public Set<Byte> getWaterTypes() {
        return this.waterTypes;
    }
    
    @Generated
    public boolean isProgressing() {
        return this.progressing;
    }
    
    @Generated
    public boolean isFalling() {
        return this.falling;
    }
    
    @Generated
    public boolean isSettingUp() {
        return this.settingUp;
    }
    
    @Generated
    public boolean isDisplacing() {
        return this.displacing;
    }
    
    @Generated
    public boolean isPrepared() {
        return this.prepared;
    }
    
    @Generated
    public int getDispelRange() {
        return this.dispelRange;
    }
    
    @Generated
    public long getTime() {
        return this.time;
    }
    
    @Generated
    public long getInterval() {
        return this.interval;
    }
    
    @Generated
    public double getSelectRange() {
        return this.selectRange;
    }
    
    @Generated
    public double getRange() {
        return this.range;
    }
    
    @Generated
    public double getPushFactor() {
        return this.pushFactor;
    }
    
    @Generated
    public double getDamage() {
        return this.damage;
    }
    
    @Generated
    public double getSpeed() {
        return this.speed;
    }
    
    @Generated
    public double getDeflectRange() {
        return this.deflectRange;
    }
    
    @Generated
    public Block getSourceBlock() {
        return this.sourceBlock;
    }
    
    @Generated
    public TempBlock getTrail() {
        return this.trail;
    }
    
    @Generated
    public TempBlock getTrail2() {
        return this.trail2;
    }
    
    @Generated
    public Location getFirstDestination() {
        return this.firstDestination;
    }
    
    @Generated
    public Location getTargetDestination() {
        return this.targetDestination;
    }
    
    @Generated
    public Vector getFirstDirection() {
        return this.firstDirection;
    }
    
    @Generated
    public Vector getTargetDirection() {
        return this.targetDirection;
    }
    
    @Generated
    public void setProgressing(final boolean progressing) {
        this.progressing = progressing;
    }
    
    @Generated
    public void setFalling(final boolean falling) {
        this.falling = falling;
    }
    
    @Generated
    public void setSettingUp(final boolean settingUp) {
        this.settingUp = settingUp;
    }
    
    @Generated
    public void setDisplacing(final boolean displacing) {
        this.displacing = displacing;
    }
    
    @Generated
    public void setPrepared(final boolean prepared) {
        this.prepared = prepared;
    }
    
    @Generated
    public void setDispelRange(final int dispelRange) {
        this.dispelRange = dispelRange;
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
    public void setInterval(final long interval) {
        this.interval = interval;
    }
    
    @Generated
    public void setSelectRange(final double selectRange) {
        this.selectRange = selectRange;
    }
    
    @Generated
    public void setRange(final double range) {
        this.range = range;
    }
    
    @Generated
    public void setPushFactor(final double pushFactor) {
        this.pushFactor = pushFactor;
    }
    
    @Generated
    public void setDamage(final double damage) {
        this.damage = damage;
    }
    
    @Generated
    public void setSpeed(final double speed) {
        this.speed = speed;
    }
    
    @Generated
    public void setDeflectRange(final double deflectRange) {
        this.deflectRange = deflectRange;
    }
    
    @Generated
    public void setCollisionRadius(final double collisionRadius) {
        this.collisionRadius = collisionRadius;
    }
    
    @Generated
    public void setSourceBlock(final Block sourceBlock) {
        this.sourceBlock = sourceBlock;
    }
    
    @Generated
    public void setLocation(final Location location) {
        this.location = location;
    }
    
    @Generated
    public void setTrail(final TempBlock trail) {
        this.trail = trail;
    }
    
    @Generated
    public void setTrail2(final TempBlock trail2) {
        this.trail2 = trail2;
    }
    
    @Generated
    public void setFirstDestination(final Location firstDestination) {
        this.firstDestination = firstDestination;
    }
    
    @Generated
    public void setTargetDestination(final Location targetDestination) {
        this.targetDestination = targetDestination;
    }
    
    @Generated
    public void setFirstDirection(final Vector firstDirection) {
        this.firstDirection = firstDirection;
    }
    
    @Generated
    public void setTargetDirection(final Vector targetDirection) {
        this.targetDirection = targetDirection;
    }
    
    static {
        AFFECTED_BLOCKS = new ConcurrentHashMap<Block, Block>();
    }
}
