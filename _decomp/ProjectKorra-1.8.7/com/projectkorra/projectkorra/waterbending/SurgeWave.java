// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.waterbending;

import lombok.Generated;
import com.projectkorra.projectkorra.waterbending.util.WaterReturn;
import java.util.List;
import com.projectkorra.projectkorra.ability.AirAbility;
import com.projectkorra.projectkorra.firebending.FireBlast;
import java.util.ArrayList;
import org.bukkit.Effect;
import com.projectkorra.projectkorra.util.BlockSource;
import com.projectkorra.projectkorra.util.ClickType;
import com.projectkorra.projectkorra.waterbending.plant.PlantRegrowth;
import java.util.Set;
import com.projectkorra.projectkorra.avatar.AvatarState;
import java.util.Random;
import com.projectkorra.projectkorra.ability.ElementalAbility;
import com.projectkorra.projectkorra.util.DamageHandler;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Entity;
import com.projectkorra.projectkorra.ability.Ability;
import com.projectkorra.projectkorra.GeneralMethods;
import com.projectkorra.projectkorra.util.TempBlock;
import com.projectkorra.projectkorra.util.TempBlockManager;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import com.projectkorra.projectkorra.ability.CoreAbility;
import org.bukkit.entity.Player;
import org.bukkit.Material;
import java.util.Map;
import org.bukkit.util.Vector;
import org.bukkit.Location;
import org.bukkit.block.Block;
import com.projectkorra.projectkorra.ability.WaterAbility;

public class SurgeWave extends WaterAbility
{
    private boolean freezing;
    private boolean activateFreeze;
    private boolean progressing;
    private boolean canHitSelf;
    private long time;
    private long cooldown;
    private long interval;
    private long iceRevertTime;
    private double currentRadius;
    private double maxRadius;
    private double range;
    private double selectRange;
    private double hitbox;
    private double damage;
    private double pushFactor;
    private double verticalFactor;
    private double maxFreezeRadius;
    private Block sourceBlock;
    private Location location;
    private Location targetDestination;
    private Location frozenLocation;
    private Vector targetDirection;
    private Map<Block, Block> waveBlocks;
    private Map<Block, Material> frozenBlocks;
    
    public SurgeWave(final Player player) {
        super(player);
        final String name = this.getName();
        this.freezing = CoreAbility.getConfig().getBoolean("Abilities.Water." + name + ".Wave.Freezing", true);
        this.canHitSelf = true;
        this.currentRadius = 1.0;
        this.cooldown = CoreAbility.getConfig().getLong("Abilities.Water." + name + ".Wave.Cooldown");
        this.interval = CoreAbility.getConfig().getLong("Abilities.Water." + name + ".Wave.Interval");
        this.maxRadius = CoreAbility.getConfig().getDouble("Abilities.Water." + name + ".Wave.Radius");
        this.pushFactor = CoreAbility.getConfig().getDouble("Abilities.Water." + name + ".Wave.HorizontalPush");
        this.verticalFactor = CoreAbility.getConfig().getDouble("Abilities.Water." + name + ".Wave.VerticalPush");
        this.maxFreezeRadius = CoreAbility.getConfig().getDouble("Abilities.Water." + name + ".Wave.MaxFreezeRadius");
        this.iceRevertTime = CoreAbility.getConfig().getLong("Abilities.Water." + name + ".Wave.IceRevertTime");
        this.range = CoreAbility.getConfig().getDouble("Abilities.Water." + name + ".Wave.Range");
        this.selectRange = CoreAbility.getConfig().getDouble("Abilities.Water." + name + ".Wave.SelectRange");
        this.hitbox = CoreAbility.getConfig().getDouble("Abilities.Water." + name + ".Wave.HitBox");
        this.damage = CoreAbility.getConfig().getDouble("Abilities.Water." + name + ".Wave.Damage");
        this.waveBlocks = new ConcurrentHashMap<Block, Block>();
        this.frozenBlocks = new ConcurrentHashMap<Block, Material>();
        if (this.bPlayer.isAvatarState()) {
            this.maxRadius = CoreAbility.getConfig().getDouble("Abilities.Avatar.AvatarState.Water." + name + ".Wave.Radius");
        }
        this.maxRadius = this.getNightFactor(this.maxRadius);
        if (this.prepare()) {
            final SurgeWave wave = CoreAbility.getAbility(player, this.getClass());
            if (wave != null) {
                wave.remove();
            }
            this.start();
            this.time = System.currentTimeMillis();
        }
    }
    
    public static boolean canThaw(final Block block) {
        for (final SurgeWave surgeWave : CoreAbility.getAbilities(SurgeWave.class)) {
            if (surgeWave.frozenBlocks.containsKey(block)) {
                return false;
            }
        }
        return true;
    }
    
    public static void removeAllCleanup() {
        for (final SurgeWave surgeWave : CoreAbility.getAbilities(SurgeWave.class)) {
            for (final Block block : surgeWave.waveBlocks.keySet()) {
                block.setType(Material.AIR);
                surgeWave.waveBlocks.remove(block);
            }
            for (final Block block : surgeWave.frozenBlocks.keySet()) {
                if (TempBlockManager.isTempBlock(block)) {
                    TempBlockManager.getTempBlock(block).revertBlock();
                }
            }
        }
    }
    
    public static boolean isBlockWave(final Block block) {
        for (final SurgeWave surgeWave : CoreAbility.getAbilities(SurgeWave.class)) {
            if (surgeWave.waveBlocks.containsKey(block)) {
                return true;
            }
        }
        return false;
    }
    
    public static void thaw(final Block block) {
        for (final SurgeWave surgeWave : CoreAbility.getAbilities(SurgeWave.class)) {
            if (surgeWave.frozenBlocks.containsKey(block) && TempBlockManager.isTempBlock(block)) {
                final TempBlock tb = TempBlockManager.getTempBlock(block);
                tb.revertBlock();
            }
        }
    }
    
    private void addWater(final Block block) {
        if (GeneralMethods.isRegionProtectedFromBuild(this, block.getLocation())) {
            return;
        }
        if (this.damage > 0.0 && this.hitbox > 0.0) {
            for (final Entity entity : GeneralMethods.getEntitiesAroundPoint(block.getLocation(), this.hitbox, true)) {
                if (entity == this.player) {
                    continue;
                }
                if (!(entity instanceof LivingEntity)) {
                    continue;
                }
                final LivingEntity livingEntity = (LivingEntity)entity;
                DamageHandler.damageEntity((Entity)livingEntity, this.damage, this);
            }
        }
        if (!TempBlockManager.isTempBlock(block)) {
            TempBlockManager.createTempBlock(block, Material.WATER);
            this.waveBlocks.put(block, block);
        }
    }
    
    private void cancelPrevious() {
        final SurgeWave oldWave = CoreAbility.getAbility(this.player, this.getClass());
        if (oldWave != null) {
            oldWave.remove();
        }
    }
    
    private void clearWave() {
        for (final Block block : this.waveBlocks.keySet()) {
            TempBlockManager.revertBlock(block, Material.AIR);
        }
        this.waveBlocks.clear();
    }
    
    private void finalRemoveWater(final Block block) {
        if (this.waveBlocks.containsKey(block)) {
            TempBlockManager.revertBlock(block, Material.AIR);
            this.waveBlocks.remove(block);
        }
    }
    
    private void focusBlock() {
        this.location = this.sourceBlock.getLocation();
    }
    
    private void freeze() {
        this.clearWave();
        if (!this.bPlayer.canIcebend()) {
            return;
        }
        double freezeradius = this.currentRadius;
        if (freezeradius > this.maxFreezeRadius) {
            freezeradius = this.maxFreezeRadius;
        }
        for (final Block block : GeneralMethods.getBlocksAroundPoint(this.frozenLocation, freezeradius)) {
            if (!GeneralMethods.isRegionProtectedFromBuild(this, block.getLocation())) {
                if (GeneralMethods.isRegionProtectedFromBuild(this.player, "PhaseChange", block.getLocation())) {
                    continue;
                }
                if (TempBlockManager.isTempBlock(block)) {
                    continue;
                }
                final TempBlock tempBlock = TempBlockManager.createTempBlock(block, block.getType());
                if (block.getType() == Material.AIR || block.getType() == Material.SNOW || ElementalAbility.isWater(block)) {
                    tempBlock.setType(Material.ICE);
                }
                else {
                    if (!ElementalAbility.isPlant(block) || block.getType() == Material.OAK_LEAVES) {
                        tempBlock.revertBlock();
                        continue;
                    }
                    block.breakNaturally();
                    tempBlock.setType(Material.ICE);
                }
                tempBlock.setRevertTask(block1 -> this.frozenBlocks.remove(block1));
                tempBlock.setRevertTime(this.iceRevertTime + new Random().nextInt(1000));
                this.frozenBlocks.put(block, block.getType());
                for (final Block sound : this.frozenBlocks.keySet()) {
                    if (new Random().nextInt(4) == 0) {
                        WaterAbility.playWaterbendingSound(sound.getLocation());
                    }
                }
            }
        }
    }
    
    private Vector getDirection(final Location location, final Location destination) {
        final double x1 = destination.getX();
        final double y1 = destination.getY();
        final double z1 = destination.getZ();
        final double x2 = location.getX();
        final double y2 = location.getY();
        final double z2 = location.getZ();
        return new Vector(x1 - x2, y1 - y2, z1 - z2);
    }
    
    public void moveWater() {
        if (this.bPlayer.isOnCooldown(this)) {
            return;
        }
        this.bPlayer.addCooldown(this, this.cooldown);
        if (this.sourceBlock != null) {
            if (!this.sourceBlock.getWorld().equals(this.player.getWorld())) {
                return;
            }
            this.range = this.getNightFactor(this.range);
            if (this.bPlayer.isAvatarState()) {
                this.pushFactor = AvatarState.getValue(this.pushFactor);
            }
            final Entity target = GeneralMethods.getTargetedEntity(this.player, this.range);
            if (target == null) {
                this.targetDestination = this.player.getTargetBlock((Set)ElementalAbility.getTransparentMaterialSet(), (int)this.range).getLocation();
            }
            else {
                this.targetDestination = ((LivingEntity)target).getEyeLocation();
            }
            if (this.targetDestination.distanceSquared(this.location) <= 1.0) {
                this.progressing = false;
                this.targetDestination = null;
            }
            else {
                this.progressing = true;
                this.targetDirection = this.getDirection(this.sourceBlock.getLocation(), this.targetDestination).normalize();
                this.targetDestination = this.location.clone().add(this.targetDirection.clone().multiply(this.range));
                if (ElementalAbility.isPlant(this.sourceBlock) || WaterAbility.isSnow(this.sourceBlock)) {
                    new PlantRegrowth(this.player, this.sourceBlock);
                    this.sourceBlock.setType(Material.AIR);
                }
                this.addWater(this.sourceBlock);
            }
        }
    }
    
    public boolean prepare() {
        this.cancelPrevious();
        final Block block = BlockSource.getWaterSourceBlock(this.player, this.selectRange, ClickType.SHIFT_DOWN, true, true, this.bPlayer.canPlantbend());
        if (block != null && !GeneralMethods.isRegionProtectedFromBuild(this, block.getLocation())) {
            this.sourceBlock = block;
            this.focusBlock();
            return true;
        }
        return false;
    }
    
    @Override
    public void progress() {
        if (!this.bPlayer.canBendIgnoreBindsCooldowns(this)) {
            this.remove();
            return;
        }
        if (System.currentTimeMillis() - this.time >= this.interval) {
            this.time = System.currentTimeMillis();
            if (!this.progressing && !this.bPlayer.getBoundAbilityName().equals(this.getName())) {
                this.remove();
                return;
            }
            if (!this.progressing) {
                this.sourceBlock.getWorld().playEffect(this.location, Effect.SMOKE, 4, (int)this.range);
                return;
            }
            if (this.activateFreeze) {
                if (this.location.distanceSquared(this.player.getLocation()) > this.range * this.range) {
                    this.progressing = false;
                    this.remove();
                }
            }
            else {
                final Vector direction = this.targetDirection;
                this.location = this.location.clone().add(direction);
                final Block block1 = this.location.getBlock();
                final List<Block> blocks = new ArrayList<Block>();
                if (!GeneralMethods.isRegionProtectedFromBuild(this, this.location) && (block1.getType() == Material.AIR || block1.getType() == Material.FIRE || ElementalAbility.isPlant(block1) || ElementalAbility.isWater(block1) || this.isWaterbendable(this.player, block1)) && block1.getType() != Material.OAK_LEAVES) {
                    for (double i = 0.0; i <= this.currentRadius; i += 0.5) {
                        for (double angle = 0.0; angle < 360.0; angle += 10.0) {
                            final Vector vec = GeneralMethods.getOrthogonalVector(this.targetDirection, angle, i);
                            final Block block2 = this.location.clone().add(vec).getBlock();
                            if ((!blocks.contains(block2) && (block2.getType() == Material.AIR || block2.getType() == Material.FIRE)) || this.isWaterbendable(block2)) {
                                blocks.add(block2);
                                FireBlast.removeFireBlastsAroundPoint(block2.getLocation(), 2.0);
                            }
                            if (new Random().nextInt(15) == 0) {
                                WaterAbility.playWaterbendingSound(this.location);
                            }
                        }
                    }
                }
                for (final Block block3 : this.waveBlocks.keySet()) {
                    if (!blocks.contains(block3)) {
                        this.finalRemoveWater(block3);
                    }
                }
                for (final Block block3 : blocks) {
                    if (!this.waveBlocks.containsKey(block3)) {
                        this.addWater(block3);
                    }
                }
                if (this.waveBlocks.isEmpty()) {
                    this.location = this.location.subtract(direction);
                    this.remove();
                    this.progressing = false;
                    return;
                }
                for (final Entity entity : GeneralMethods.getEntitiesAroundPoint(this.location, 2.0 * this.currentRadius)) {
                    boolean knockback = false;
                    for (final Block block4 : this.waveBlocks.keySet()) {
                        if (entity.getLocation().distanceSquared(block4.getLocation()) <= 4.0) {
                            if (entity instanceof LivingEntity && this.freezing && entity.getEntityId() != this.player.getEntityId()) {
                                this.activateFreeze = true;
                                this.frozenLocation = entity.getLocation();
                                this.freeze();
                                break;
                            }
                            if (entity.getEntityId() == this.player.getEntityId() && !this.canHitSelf) {
                                continue;
                            }
                            knockback = true;
                        }
                    }
                    if (knockback) {
                        final Vector dir = direction.clone();
                        dir.setY(dir.getY() * this.verticalFactor);
                        GeneralMethods.setVelocity(entity, entity.getVelocity().clone().add(dir.clone().multiply(this.getNightFactor(this.pushFactor))));
                        entity.setFallDistance(0.0f);
                        if (entity.getFireTicks() > 0) {
                            entity.getWorld().playEffect(entity.getLocation(), Effect.EXTINGUISH, 0);
                        }
                        entity.setFireTicks(0);
                        AirAbility.breakBreathbendingHold(entity);
                    }
                }
                if (!this.progressing) {
                    this.remove();
                    return;
                }
                if (this.location.distanceSquared(this.targetDestination) < 1.0) {
                    this.progressing = false;
                    this.remove();
                    this.returnWater();
                    return;
                }
                if (this.currentRadius < this.maxRadius) {
                    this.currentRadius += 0.5;
                }
            }
        }
    }
    
    @Override
    public void remove() {
        super.remove();
        this.thaw();
        this.returnWater();
        if (this.waveBlocks != null) {
            for (final Block block : this.waveBlocks.keySet()) {
                this.finalRemoveWater(block);
            }
        }
    }
    
    public void returnWater() {
        if (this.location != null && this.player.isOnline()) {
            new WaterReturn(this.player, this.location.getBlock());
        }
    }
    
    private void thaw() {
        if (this.frozenBlocks != null) {
            for (final Block block : this.frozenBlocks.keySet()) {
                if (TempBlockManager.isTempBlock(block)) {
                    TempBlockManager.getTempBlock(block).revertBlock();
                }
            }
        }
    }
    
    @Override
    public String getName() {
        return "Surge";
    }
    
    @Override
    public Location getLocation() {
        if (this.location != null) {
            return this.location;
        }
        if (this.sourceBlock != null) {
            return this.sourceBlock.getLocation();
        }
        return (this.player != null) ? this.player.getLocation() : null;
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
        return this.progressing || this.activateFreeze;
    }
    
    @Override
    public List<Location> getLocations() {
        final ArrayList<Location> locations = new ArrayList<Location>();
        for (final Block block : this.waveBlocks.keySet()) {
            locations.add(block.getLocation());
        }
        for (final Block block : this.frozenBlocks.keySet()) {
            locations.add(block.getLocation());
        }
        return locations;
    }
    
    @Generated
    public boolean isFreezing() {
        return this.freezing;
    }
    
    @Generated
    public boolean isActivateFreeze() {
        return this.activateFreeze;
    }
    
    @Generated
    public boolean isProgressing() {
        return this.progressing;
    }
    
    @Generated
    public boolean isCanHitSelf() {
        return this.canHitSelf;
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
    public long getIceRevertTime() {
        return this.iceRevertTime;
    }
    
    @Generated
    public double getCurrentRadius() {
        return this.currentRadius;
    }
    
    @Generated
    public double getMaxRadius() {
        return this.maxRadius;
    }
    
    @Generated
    public double getRange() {
        return this.range;
    }
    
    @Generated
    public double getSelectRange() {
        return this.selectRange;
    }
    
    @Generated
    public double getHitbox() {
        return this.hitbox;
    }
    
    @Generated
    public double getDamage() {
        return this.damage;
    }
    
    @Generated
    public double getPushFactor() {
        return this.pushFactor;
    }
    
    @Generated
    public double getVerticalFactor() {
        return this.verticalFactor;
    }
    
    @Generated
    public double getMaxFreezeRadius() {
        return this.maxFreezeRadius;
    }
    
    @Generated
    public Block getSourceBlock() {
        return this.sourceBlock;
    }
    
    @Generated
    public Location getTargetDestination() {
        return this.targetDestination;
    }
    
    @Generated
    public Location getFrozenLocation() {
        return this.frozenLocation;
    }
    
    @Generated
    public Vector getTargetDirection() {
        return this.targetDirection;
    }
    
    @Generated
    public Map<Block, Block> getWaveBlocks() {
        return this.waveBlocks;
    }
    
    @Generated
    public Map<Block, Material> getFrozenBlocks() {
        return this.frozenBlocks;
    }
    
    @Generated
    public void setFreezing(final boolean freezing) {
        this.freezing = freezing;
    }
    
    @Generated
    public void setActivateFreeze(final boolean activateFreeze) {
        this.activateFreeze = activateFreeze;
    }
    
    @Generated
    public void setProgressing(final boolean progressing) {
        this.progressing = progressing;
    }
    
    @Generated
    public void setCanHitSelf(final boolean canHitSelf) {
        this.canHitSelf = canHitSelf;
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
    public void setIceRevertTime(final long iceRevertTime) {
        this.iceRevertTime = iceRevertTime;
    }
    
    @Generated
    public void setCurrentRadius(final double currentRadius) {
        this.currentRadius = currentRadius;
    }
    
    @Generated
    public void setMaxRadius(final double maxRadius) {
        this.maxRadius = maxRadius;
    }
    
    @Generated
    public void setRange(final double range) {
        this.range = range;
    }
    
    @Generated
    public void setSelectRange(final double selectRange) {
        this.selectRange = selectRange;
    }
    
    @Generated
    public void setHitbox(final double hitbox) {
        this.hitbox = hitbox;
    }
    
    @Generated
    public void setDamage(final double damage) {
        this.damage = damage;
    }
    
    @Generated
    public void setPushFactor(final double pushFactor) {
        this.pushFactor = pushFactor;
    }
    
    @Generated
    public void setVerticalFactor(final double verticalFactor) {
        this.verticalFactor = verticalFactor;
    }
    
    @Generated
    public void setMaxFreezeRadius(final double maxFreezeRadius) {
        this.maxFreezeRadius = maxFreezeRadius;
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
    public void setTargetDestination(final Location targetDestination) {
        this.targetDestination = targetDestination;
    }
    
    @Generated
    public void setFrozenLocation(final Location frozenLocation) {
        this.frozenLocation = frozenLocation;
    }
    
    @Generated
    public void setTargetDirection(final Vector targetDirection) {
        this.targetDirection = targetDirection;
    }
    
    @Generated
    public void setWaveBlocks(final Map<Block, Block> waveBlocks) {
        this.waveBlocks = waveBlocks;
    }
    
    @Generated
    public void setFrozenBlocks(final Map<Block, Material> frozenBlocks) {
        this.frozenBlocks = frozenBlocks;
    }
}
