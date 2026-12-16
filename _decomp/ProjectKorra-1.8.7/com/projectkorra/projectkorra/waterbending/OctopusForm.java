// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.waterbending;

import lombok.Generated;
import org.bukkit.plugin.Plugin;
import com.projectkorra.projectkorra.ProjectKorra;
import org.bukkit.scheduler.BukkitRunnable;
import com.projectkorra.projectkorra.util.ParticleEffect;
import com.projectkorra.projectkorra.util.TempBlockManager;
import java.util.Collection;
import org.bukkit.block.BlockFace;
import java.awt.Color;
import java.util.Random;
import java.util.Iterator;
import com.projectkorra.projectkorra.ability.AirAbility;
import com.projectkorra.projectkorra.util.DamageHandler;
import org.bukkit.entity.LivingEntity;
import com.projectkorra.projectkorra.avatar.AvatarState;
import com.projectkorra.projectkorra.ability.Ability;
import org.bukkit.entity.Entity;
import org.bukkit.util.Vector;
import com.projectkorra.projectkorra.waterbending.plant.PlantRegrowth;
import com.projectkorra.projectkorra.GeneralMethods;
import org.bukkit.Material;
import com.projectkorra.projectkorra.ability.ElementalAbility;
import com.projectkorra.projectkorra.waterbending.util.WaterReturn;
import com.projectkorra.projectkorra.util.BlockSource;
import com.projectkorra.projectkorra.util.ClickType;
import com.projectkorra.projectkorra.waterbending.ice.PhaseChangeAdm;
import java.util.ArrayList;
import com.projectkorra.projectkorra.ability.CoreAbility;
import org.bukkit.entity.Player;
import com.projectkorra.projectkorra.waterbending.ice.PhaseChange;
import java.util.List;
import org.bukkit.Location;
import com.projectkorra.projectkorra.util.TempBlock;
import org.bukkit.block.Block;
import com.projectkorra.projectkorra.ability.WaterAbility;

public class OctopusForm extends WaterAbility
{
    protected static final byte FULL = 8;
    private boolean sourceSelected;
    private boolean settingUp;
    private boolean forming;
    private boolean formed;
    private int range;
    private int damage;
    private int currentAnimationStep;
    private int stepCounter;
    private int totalStepCount;
    private long time;
    private long startTime;
    private long interval;
    private long cooldown;
    private long duration;
    private double attackRange;
    private long usageCooldown;
    private double knockback;
    private double radius;
    private double startAngle;
    private double angle;
    private double currentFormHeight;
    private double angleIncrement;
    private boolean shiftActivation;
    private int redParticlesChance;
    private Block sourceBlock;
    private TempBlock source;
    private Location sourceLocation;
    private List<TempBlock> blocks;
    private List<TempBlock> newBlocks;
    private PhaseChange pc;
    private Runnable scheduleLater;
    
    public OctopusForm(final Player player) {
        super(player);
        this.scheduleLater = null;
        final OctopusForm oldOctopus = CoreAbility.getAbility(player, this.getClass());
        if (oldOctopus != null) {
            if (oldOctopus.isFormed()) {
                oldOctopus.attack();
                return;
            }
            if (oldOctopus.isSourceSelected()) {
                oldOctopus.remove();
            }
        }
        if (!this.bPlayer.canBend(this)) {
            if (oldOctopus != null) {
                oldOctopus.remove();
            }
            return;
        }
        this.sourceSelected = false;
        this.settingUp = false;
        this.forming = false;
        this.formed = false;
        this.currentAnimationStep = 1;
        this.stepCounter = 1;
        this.totalStepCount = 3;
        final String name = this.getName();
        this.range = CoreAbility.getConfig().getInt("Abilities.Water." + name + ".Range");
        this.damage = CoreAbility.getConfig().getInt("Abilities.Water." + name + ".Damage");
        this.interval = CoreAbility.getConfig().getLong("Abilities.Water." + name + ".FormDelay");
        this.attackRange = CoreAbility.getConfig().getInt("Abilities.Water." + name + ".AttackRange");
        this.usageCooldown = CoreAbility.getConfig().getInt("Abilities.Water." + name + ".UsageCooldown");
        this.knockback = CoreAbility.getConfig().getDouble("Abilities.Water." + name + ".Knockback");
        this.radius = CoreAbility.getConfig().getDouble("Abilities.Water." + name + ".Radius");
        this.cooldown = CoreAbility.getConfig().getLong("Abilities.Water." + name + ".Cooldown");
        this.duration = CoreAbility.getConfig().getLong("Abilities.Water." + name + ".Duration");
        this.angleIncrement = CoreAbility.getConfig().getDouble("Abilities.Water." + name + ".AngleIncrement");
        this.shiftActivation = CoreAbility.getConfig().getBoolean("Abilities.Water." + name + ".ShiftActivation");
        this.redParticlesChance = CoreAbility.getConfig().getInt("Abilities.Water." + name + ".RedParticlesChance");
        this.currentFormHeight = 0.0;
        this.blocks = new ArrayList<TempBlock>();
        this.newBlocks = new ArrayList<TempBlock>();
        this.pc = CoreAbility.getAbilitySuper(player, PhaseChange.class, PhaseChangeAdm.class);
        if (this.pc == null) {
            this.pc = new PhaseChange(player, PhaseChange.PhaseChangeType.CUSTOM);
        }
        if (this.bPlayer.isAvatarState()) {
            this.damage = CoreAbility.getConfig().getInt("Abilities.Avatar.AvatarState.Water." + name + ".Damage");
            this.attackRange = CoreAbility.getConfig().getInt("Abilities.Avatar.AvatarState.Water." + name + ".AttackRange");
            this.knockback = CoreAbility.getConfig().getDouble("Abilities.Avatar.AvatarState.Water." + name + ".Knockback");
            this.radius = CoreAbility.getConfig().getDouble("Abilities.Avatar.AvatarState.Water." + name + ".Radius");
        }
        this.time = System.currentTimeMillis();
        this.startTime = System.currentTimeMillis();
        if (!player.isSneaking() || this.shiftActivation) {
            this.sourceBlock = BlockSource.getWaterSourceBlock(player, this.range, this.shiftActivation ? ClickType.SHIFT_DOWN : ClickType.LEFT_CLICK, true, true, this.bPlayer.canPlantbend());
        }
        if (this.sourceBlock != null) {
            this.sourceLocation = this.sourceBlock.getLocation();
            this.sourceSelected = true;
            this.start();
            if (this.shiftActivation) {
                this.scheduleLater = this::form;
            }
        }
    }
    
    public static void form(final Player player) {
        final OctopusForm oldForm = CoreAbility.getAbility(player, OctopusForm.class);
        if (oldForm != null) {
            oldForm.form();
        }
        else if (WaterReturn.hasWaterBottle(player)) {
            final Location eyeLoc = player.getEyeLocation();
            final Block block = eyeLoc.add(eyeLoc.getDirection().normalize()).getBlock();
            if (ElementalAbility.isTransparent(player, block) && ElementalAbility.isTransparent(player, eyeLoc.getBlock())) {
                block.setType(Material.WATER);
                block.setBlockData(GeneralMethods.getWaterData(0));
                final OctopusForm form = new OctopusForm(player);
                form.setSourceBlock(block);
                form.form();
                if (form.formed || form.forming || form.settingUp) {
                    WaterReturn.emptyWaterBottle(player);
                }
                else {
                    block.setType(Material.AIR);
                }
            }
        }
    }
    
    public static boolean wasBrokenFor(final Player player, final Block block) {
        final OctopusForm form = CoreAbility.getAbilitySuper(player, OctopusForm.class, OctopusFormAdm.class);
        return form != null && form.sourceBlock != null && form.sourceBlock.equals(block);
    }
    
    private void incrementStep() {
        if (this.sourceSelected) {
            this.sourceSelected = false;
            this.settingUp = true;
        }
        else if (this.settingUp) {
            this.settingUp = false;
            this.forming = true;
        }
        else if (this.forming) {
            this.forming = false;
            this.formed = true;
        }
    }
    
    public void form() {
        this.incrementStep();
        if (ElementalAbility.isPlant(this.sourceBlock) || WaterAbility.isSnow(this.sourceBlock)) {
            new PlantRegrowth(this.player, this.sourceBlock);
            this.sourceBlock.setType(Material.AIR);
        }
        else if (!GeneralMethods.isAdjacentToThreeOrMoreSources(this.sourceBlock) && this.sourceBlock != null) {
            this.sourceBlock.setType(Material.AIR);
        }
        this.source = GeneralMethods.createStaticLiquidBlock(this.sourceBlock, Material.WATER, 0, 100);
    }
    
    public void attack() {
        if (!this.formed || this.bPlayer.isOnCooldown("OctopusAttack")) {
            return;
        }
        this.bPlayer.addCooldown("OctopusAttack", this.usageCooldown);
        double tangle;
        for (double tentacleAngle = tangle = new Vector(1, 0, 0).angle(this.player.getEyeLocation().getDirection()) + this.angleIncrement / 2.0; tangle < tentacleAngle + 360.0; tangle += this.angleIncrement) {
            final double phi = Math.toRadians(tangle);
            this.affect(this.player.getLocation().clone().add(new Vector(this.radius * Math.cos(phi), 1.0, this.radius * Math.sin(phi))));
        }
    }
    
    private void affect(final Location location) {
        for (final Entity entity : GeneralMethods.getEntitiesAroundPoint(location, this.attackRange)) {
            if (entity.getEntityId() == this.player.getEntityId()) {
                continue;
            }
            if (GeneralMethods.isRegionProtectedFromBuild(this, entity.getLocation())) {
                continue;
            }
            if (GeneralMethods.isObstructed(location, entity.getLocation())) {
                continue;
            }
            final double knock = this.bPlayer.isAvatarState() ? AvatarState.getValue(this.knockback) : this.knockback;
            entity.setVelocity(GeneralMethods.getDirection(this.player.getLocation(), location).normalize().multiply(knock));
            if (entity instanceof LivingEntity) {
                DamageHandler.damageEntity(entity, this.damage, this);
            }
            AirAbility.breakBreathbendingHold(entity);
        }
    }
    
    @Override
    public boolean allowBreakPlants() {
        return false;
    }
    
    private boolean canProgressOctopus() {
        return this.shiftActivation || this.player.isSneaking();
    }
    
    @Override
    public void progress() {
        if (!this.bPlayer.canBendIgnoreCooldowns(this)) {
            this.remove();
            return;
        }
        if (!this.canProgressOctopus() && !this.sourceSelected) {
            this.remove();
            return;
        }
        if (this.sourceBlock.getLocation().distanceSquared(this.player.getLocation()) > this.range * this.range && this.sourceSelected) {
            this.remove();
            return;
        }
        if (this.duration != 0L && System.currentTimeMillis() > this.startTime + this.duration) {
            this.remove();
            return;
        }
        if (!this.isWaterbendable(this.sourceBlock) && !this.settingUp && !this.forming && !this.formed) {
            this.remove();
            return;
        }
        if (this.scheduleLater != null) {
            this.scheduleLater.run();
            this.scheduleLater = null;
        }
        final Random random = new Random();
        for (final TempBlock tempBlock : this.blocks) {
            if (random.nextInt(100) < this.redParticlesChance) {
                GeneralMethods.displayColoredParticle(tempBlock.getLocation().clone(), Color.RED, 0.3f, 0.3f, 0.3f);
            }
        }
        if (System.currentTimeMillis() > this.time + this.interval) {
            this.time = System.currentTimeMillis();
            final Location location = this.player.getLocation();
            if (this.sourceSelected) {
                WaterAbility.playFocusWaterEffect(this.sourceBlock);
            }
            else if (this.settingUp) {
                if (this.sourceBlock.getY() < location.getBlockY()) {
                    this.source.revertBlock();
                    this.source = null;
                    final Block newBlock = this.sourceBlock.getRelative(BlockFace.UP);
                    this.sourceLocation = newBlock.getLocation();
                    if (GeneralMethods.isSolid(newBlock)) {
                        this.remove();
                        return;
                    }
                    this.source = GeneralMethods.createStaticLiquidBlock(newBlock, Material.WATER, 0, 0);
                    this.sourceBlock = newBlock;
                }
                else if (this.sourceBlock.getY() > location.getBlockY()) {
                    this.source.revertBlock();
                    this.source = null;
                    final Block newBlock = this.sourceBlock.getRelative(BlockFace.DOWN);
                    this.sourceLocation = newBlock.getLocation();
                    if (GeneralMethods.isSolid(newBlock)) {
                        this.remove();
                        return;
                    }
                    this.source = GeneralMethods.createStaticLiquidBlock(newBlock, Material.WATER, 0, 0);
                    this.sourceBlock = newBlock;
                }
                else if (this.sourceLocation.distanceSquared(location) > this.radius * this.radius) {
                    final Vector vector = GeneralMethods.getDirection(this.sourceLocation, location.getBlock().getLocation()).normalize();
                    this.sourceLocation.add(vector);
                    final Block newBlock2 = this.sourceLocation.getBlock();
                    if (!newBlock2.equals(this.sourceBlock)) {
                        if (this.source != null) {
                            this.source.revertBlock();
                        }
                        if (!GeneralMethods.isSolid(newBlock2)) {
                            this.source = GeneralMethods.createStaticLiquidBlock(newBlock2, Material.WATER, 0, 0);
                            this.sourceBlock = newBlock2;
                        }
                    }
                }
                else {
                    this.incrementStep();
                    if (this.source != null) {
                        this.source.revertBlock();
                    }
                    this.source = null;
                    final Vector vector = new Vector(1, 0, 0);
                    this.startAngle = vector.angle(GeneralMethods.getDirection(this.sourceBlock.getLocation(), location));
                    this.angle = this.startAngle;
                }
            }
            else if (this.forming) {
                if (this.angle - this.startAngle >= 360.0) {
                    ++this.currentFormHeight;
                }
                else {
                    this.angle += 20.0;
                }
                if (random.nextInt(4) == 0) {
                    WaterAbility.playWaterbendingSound(this.player.getLocation());
                }
                this.formOctopus();
                if (this.currentFormHeight == 2.0) {
                    this.incrementStep();
                }
            }
            else {
                if (!this.formed) {
                    this.remove();
                    return;
                }
                if (random.nextInt(7) == 0) {
                    WaterAbility.playWaterbendingSound(this.player.getLocation());
                }
                ++this.stepCounter;
                if (this.stepCounter % this.totalStepCount == 0) {
                    ++this.currentAnimationStep;
                }
                if (this.currentAnimationStep > 8) {
                    this.currentAnimationStep = 1;
                }
                this.formOctopus();
            }
        }
    }
    
    private void formOctopus() {
        final Location location = this.player.getLocation();
        this.newBlocks.clear();
        final List<Block> doneBlocks = new ArrayList<Block>();
        for (double theta = this.startAngle; theta < this.startAngle + this.angle; theta += 10.0) {
            final double radians = Math.toRadians(theta);
            final Block block = location.clone().add(new Vector(this.radius * Math.cos(radians), 0.0, this.radius * Math.sin(radians))).getBlock();
            if (!doneBlocks.contains(block)) {
                this.addBaseWater(block);
                doneBlocks.add(block);
            }
        }
        for (int i = 0; i < 9; ++i) {
            this.freezeBelow(this.player.getLocation().add(i / 3.0 - 1.0, 0.0, i / 3.0 - 1.0).getBlock());
        }
        final Vector eyeDir = this.player.getEyeLocation().getDirection();
        eyeDir.setY(0);
        final double tentacleAngle = Math.toDegrees(new Vector(1, 0, 0).angle(eyeDir)) + this.angleIncrement / 2.0;
        int astep = this.currentAnimationStep;
        for (double tangle = tentacleAngle; tangle < tentacleAngle + 360.0; tangle += this.angleIncrement) {
            ++astep;
            final double phi = Math.toRadians(tangle);
            this.tentacle(location.clone().add(new Vector(this.radius * Math.cos(phi), 0.0, this.radius * Math.sin(phi))), astep);
        }
        for (final TempBlock block2 : this.blocks) {
            if (!this.newBlocks.contains(block2)) {
                block2.revertBlock();
            }
        }
        this.blocks.clear();
        this.blocks.addAll(this.newBlocks);
        if (this.blocks.isEmpty()) {
            this.remove();
        }
    }
    
    private void tentacle(final Location base, int animationstep) {
        if (!TempBlockManager.isTempBlock(base.getBlock())) {
            return;
        }
        if (!this.blocks.contains(TempBlockManager.getTempBlock(base.getBlock()))) {
            return;
        }
        final Vector direction = GeneralMethods.getDirection(this.player.getLocation(), base);
        direction.setY(0);
        direction.normalize();
        if (animationstep > 8) {
            animationstep %= 8;
        }
        if (this.currentFormHeight >= 1.0) {
            final Block baseBlock = base.clone().add(0.0, 1.0, 0.0).getBlock();
            if (animationstep == 1) {
                this.addWater(baseBlock);
            }
            else if (animationstep == 2 || animationstep == 8) {
                this.addWater(baseBlock);
            }
            else {
                this.addWater(base.clone().add(direction.getX(), 1.0, direction.getZ()).getBlock());
            }
        }
        if (this.currentFormHeight == 2.0) {
            final Block baseBlock = base.clone().add(0.0, 2.0, 0.0).getBlock();
            if (animationstep == 1) {
                this.addWater(base.clone().add(-direction.getX(), 2.0, -direction.getZ()).getBlock());
            }
            else if (animationstep == 3 || animationstep == 7 || animationstep == 2 || animationstep == 8) {
                this.addWater(baseBlock);
            }
            else if (animationstep == 4 || animationstep == 6) {
                this.addWater(base.clone().add(direction.getX(), 2.0, direction.getZ()).getBlock());
            }
            else {
                this.addWater(base.clone().add(2.0 * direction.getX(), 2.0, 2.0 * direction.getZ()).getBlock());
            }
        }
    }
    
    private void addWater(final Block block) {
        if (GeneralMethods.isRegionProtectedFromBuild(this, block.getLocation())) {
            return;
        }
        if (TempBlockManager.isTempBlock(block)) {
            final TempBlock tempBlock = TempBlockManager.getTempBlock(block);
            if (!this.newBlocks.contains(tempBlock) && !this.blocks.contains(tempBlock) && WaterAbility.isBendableWaterTempBlock(tempBlock)) {
                if (!SurgeWave.canThaw(block)) {
                    SurgeWave.thaw(block);
                }
                tempBlock.setType(GeneralMethods.getWaterData(0));
                this.newBlocks.add(tempBlock);
            }
            else if (this.blocks.contains(tempBlock)) {
                this.newBlocks.add(tempBlock);
            }
        }
        else if (this.isWaterbendable(this.player, block) || block.getType() == Material.FIRE || block.getType() == Material.AIR) {
            if (ElementalAbility.isWater(block) && !TempBlockManager.isTempBlock(block)) {
                ParticleEffect.WATER_BUBBLE.display((float)Math.random(), (float)Math.random(), (float)Math.random(), 0.0f, 5, block.getLocation().clone().add(0.5, 0.5, 0.5), 255.0);
            }
            this.newBlocks.add(GeneralMethods.createStaticLiquidBlock(block, Material.WATER, 0, 0));
        }
    }
    
    private void addBaseWater(final Block block) {
        this.freezeBelow(block);
        this.addWater(block);
    }
    
    private void freezeBelow(final Block block) {
        final Block toFreeze = block.getRelative(BlockFace.DOWN);
        if (ElementalAbility.isWater(toFreeze) && !TempBlockManager.isTempBlock(toFreeze)) {
            this.pc.freeze(toFreeze);
        }
    }
    
    @Override
    public void remove() {
        super.remove();
        this.returnWater();
        if (this.source != null) {
            this.source.revertBlock();
        }
        for (final TempBlock block : this.blocks) {
            block.revertBlock();
        }
        this.bPlayer.addCooldown(this);
        new BukkitRunnable() {
            public void run() {
                OctopusForm.this.pc.remove();
            }
        }.runTaskLater((Plugin)ProjectKorra.plugin, 1000L);
    }
    
    private void returnWater() {
        if (this.source != null) {
            this.source.revertBlock();
            new WaterReturn(this.player, this.source.getLocation().getBlock());
            this.source = null;
        }
        else {
            final Location location = this.player.getLocation();
            final double rtheta = Math.toRadians(this.startAngle);
            final Block block = location.clone().add(new Vector(this.radius * Math.cos(rtheta), 0.0, this.radius * Math.sin(rtheta))).getBlock();
            new WaterReturn(this.player, block);
        }
    }
    
    @Override
    public Location getLocation() {
        if (this.sourceBlock != null) {
            return this.sourceBlock.getLocation();
        }
        if (this.sourceLocation != null) {
            return this.sourceLocation;
        }
        return (this.player != null) ? this.player.getLocation() : null;
    }
    
    @Override
    public String getName() {
        return "OctopusForm";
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
    public double getCollisionRadius() {
        return this.getRadius();
    }
    
    @Generated
    public void setSourceSelected(final boolean sourceSelected) {
        this.sourceSelected = sourceSelected;
    }
    
    @Generated
    public void setSettingUp(final boolean settingUp) {
        this.settingUp = settingUp;
    }
    
    @Generated
    public void setForming(final boolean forming) {
        this.forming = forming;
    }
    
    @Generated
    public void setFormed(final boolean formed) {
        this.formed = formed;
    }
    
    @Generated
    public void setRange(final int range) {
        this.range = range;
    }
    
    @Generated
    public void setDamage(final int damage) {
        this.damage = damage;
    }
    
    @Generated
    public void setCurrentAnimationStep(final int currentAnimationStep) {
        this.currentAnimationStep = currentAnimationStep;
    }
    
    @Generated
    public void setStepCounter(final int stepCounter) {
        this.stepCounter = stepCounter;
    }
    
    @Generated
    public void setTotalStepCount(final int totalStepCount) {
        this.totalStepCount = totalStepCount;
    }
    
    @Generated
    public void setTime(final long time) {
        this.time = time;
    }
    
    @Generated
    public void setStartTime(final long startTime) {
        this.startTime = startTime;
    }
    
    @Generated
    public void setInterval(final long interval) {
        this.interval = interval;
    }
    
    @Generated
    public void setCooldown(final long cooldown) {
        this.cooldown = cooldown;
    }
    
    @Generated
    public void setDuration(final long duration) {
        this.duration = duration;
    }
    
    @Generated
    public void setAttackRange(final double attackRange) {
        this.attackRange = attackRange;
    }
    
    @Generated
    public void setUsageCooldown(final long usageCooldown) {
        this.usageCooldown = usageCooldown;
    }
    
    @Generated
    public void setKnockback(final double knockback) {
        this.knockback = knockback;
    }
    
    @Generated
    public void setRadius(final double radius) {
        this.radius = radius;
    }
    
    @Generated
    public void setStartAngle(final double startAngle) {
        this.startAngle = startAngle;
    }
    
    @Generated
    public void setAngle(final double angle) {
        this.angle = angle;
    }
    
    @Generated
    public void setCurrentFormHeight(final double currentFormHeight) {
        this.currentFormHeight = currentFormHeight;
    }
    
    @Generated
    public void setAngleIncrement(final double angleIncrement) {
        this.angleIncrement = angleIncrement;
    }
    
    @Generated
    public void setShiftActivation(final boolean shiftActivation) {
        this.shiftActivation = shiftActivation;
    }
    
    @Generated
    public void setRedParticlesChance(final int redParticlesChance) {
        this.redParticlesChance = redParticlesChance;
    }
    
    @Generated
    public void setSourceBlock(final Block sourceBlock) {
        this.sourceBlock = sourceBlock;
    }
    
    @Generated
    public void setSource(final TempBlock source) {
        this.source = source;
    }
    
    @Generated
    public void setSourceLocation(final Location sourceLocation) {
        this.sourceLocation = sourceLocation;
    }
    
    @Generated
    public void setBlocks(final List<TempBlock> blocks) {
        this.blocks = blocks;
    }
    
    @Generated
    public void setNewBlocks(final List<TempBlock> newBlocks) {
        this.newBlocks = newBlocks;
    }
    
    @Generated
    public void setPc(final PhaseChange pc) {
        this.pc = pc;
    }
    
    @Generated
    public void setScheduleLater(final Runnable scheduleLater) {
        this.scheduleLater = scheduleLater;
    }
    
    @Generated
    public boolean isSourceSelected() {
        return this.sourceSelected;
    }
    
    @Generated
    public boolean isSettingUp() {
        return this.settingUp;
    }
    
    @Generated
    public boolean isForming() {
        return this.forming;
    }
    
    @Generated
    public boolean isFormed() {
        return this.formed;
    }
    
    @Generated
    public int getRange() {
        return this.range;
    }
    
    @Generated
    public int getDamage() {
        return this.damage;
    }
    
    @Generated
    public int getCurrentAnimationStep() {
        return this.currentAnimationStep;
    }
    
    @Generated
    public int getStepCounter() {
        return this.stepCounter;
    }
    
    @Generated
    public int getTotalStepCount() {
        return this.totalStepCount;
    }
    
    @Generated
    public long getTime() {
        return this.time;
    }
    
    @Generated
    @Override
    public long getStartTime() {
        return this.startTime;
    }
    
    @Generated
    public long getInterval() {
        return this.interval;
    }
    
    @Generated
    public long getDuration() {
        return this.duration;
    }
    
    @Generated
    public double getAttackRange() {
        return this.attackRange;
    }
    
    @Generated
    public long getUsageCooldown() {
        return this.usageCooldown;
    }
    
    @Generated
    public double getKnockback() {
        return this.knockback;
    }
    
    @Generated
    public double getRadius() {
        return this.radius;
    }
    
    @Generated
    public double getStartAngle() {
        return this.startAngle;
    }
    
    @Generated
    public double getAngle() {
        return this.angle;
    }
    
    @Generated
    public double getCurrentFormHeight() {
        return this.currentFormHeight;
    }
    
    @Generated
    public double getAngleIncrement() {
        return this.angleIncrement;
    }
    
    @Generated
    public boolean isShiftActivation() {
        return this.shiftActivation;
    }
    
    @Generated
    public int getRedParticlesChance() {
        return this.redParticlesChance;
    }
    
    @Generated
    public Block getSourceBlock() {
        return this.sourceBlock;
    }
    
    @Generated
    public TempBlock getSource() {
        return this.source;
    }
    
    @Generated
    public Location getSourceLocation() {
        return this.sourceLocation;
    }
    
    @Generated
    public List<TempBlock> getBlocks() {
        return this.blocks;
    }
    
    @Generated
    public List<TempBlock> getNewBlocks() {
        return this.newBlocks;
    }
    
    @Generated
    public PhaseChange getPc() {
        return this.pc;
    }
    
    @Generated
    public Runnable getScheduleLater() {
        return this.scheduleLater;
    }
}
