// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.waterbending;

import java.util.concurrent.ConcurrentHashMap;
import java.util.HashSet;
import lombok.Generated;
import com.projectkorra.projectkorra.firebending.FireBlast;
import java.util.Random;
import org.bukkit.Effect;
import com.projectkorra.projectkorra.waterbending.plant.PlantRegrowth;
import com.projectkorra.projectkorra.ability.Ability;
import com.projectkorra.projectkorra.GeneralMethods;
import java.util.Iterator;
import com.projectkorra.projectkorra.util.TempBlockManager;
import com.projectkorra.projectkorra.ability.ElementalAbility;
import com.projectkorra.projectkorra.waterbending.util.WaterReturn;
import com.projectkorra.projectkorra.util.BlockSource;
import com.projectkorra.projectkorra.util.ClickType;
import com.projectkorra.projectkorra.BendingPlayer;
import java.util.HashMap;
import java.util.ArrayList;
import com.projectkorra.projectkorra.ability.CoreAbility;
import org.bukkit.util.Vector;
import org.bukkit.Material;
import org.bukkit.Location;
import java.util.List;
import org.bukkit.entity.Player;
import org.bukkit.block.Block;
import java.util.Map;
import com.projectkorra.projectkorra.util.TempBlock;
import java.util.Set;
import com.projectkorra.projectkorra.ability.WaterAbility;

public class SurgeWall extends WaterAbility
{
    protected static final Set<TempBlock> SOURCE_BLOCKS;
    private static final Map<Block, Block> AFFECTED_BLOCKS;
    private static final Map<Block, Player> WALL_BLOCKS;
    private final long duration;
    private final List<Location> locations;
    private final Map<Block, Material> oldTemps;
    private boolean progressing;
    private boolean settingUp;
    private boolean forming;
    private boolean frozen;
    private long time;
    private long interval;
    private long cooldown;
    private double radius;
    private double range;
    private Block sourceBlock;
    private Location location;
    private Location firstDestination;
    private Location targetDestination;
    private Vector firstDirection;
    private Vector targetDirection;
    
    public SurgeWall(final Player player) {
        super(player);
        final String name = this.getName();
        this.interval = CoreAbility.getConfig().getLong("Abilities.Water." + name + ".Wall.Interval");
        this.cooldown = CoreAbility.getConfig().getLong("Abilities.Water." + name + ".Wall.Cooldown");
        this.duration = CoreAbility.getConfig().getLong("Abilities.Water." + name + ".Wall.Duration");
        this.range = CoreAbility.getConfig().getDouble("Abilities.Water." + name + ".Wall.Range");
        this.radius = CoreAbility.getConfig().getDouble("Abilities.Water." + name + ".Wall.Radius");
        this.locations = new ArrayList<Location>();
        this.oldTemps = new HashMap<Block, Material>();
        final SurgeWave wave = CoreAbility.getAbility(player, this.getSurgeWaveType());
        if (wave != null && !wave.isProgressing() && !this.bPlayer.isOnCooldown(this.getSurgeWaveName())) {
            wave.moveWater();
            return;
        }
        if (this.bPlayer.isAvatarState()) {
            this.radius = CoreAbility.getConfig().getDouble("Abilities.Avatar.AvatarState.Water." + name + ".Wall.Radius");
        }
    }
    
    protected String getSurgeWaveName() {
        return "SurgeWave";
    }
    
    protected Class<? extends SurgeWave> getSurgeWaveType() {
        return SurgeWave.class;
    }
    
    public static boolean isSourceBlock(final TempBlock tempBlock) {
        return SurgeWall.SOURCE_BLOCKS.contains(tempBlock);
    }
    
    public static void form(final Player player) {
        final BendingPlayer bPlayer = BendingPlayer.getBendingPlayer(player);
        if (bPlayer == null) {
            return;
        }
        final int range = CoreAbility.getConfig().getInt("Abilities.Water.Surge.Wall.Range");
        SurgeWall wall = CoreAbility.getAbility(player, SurgeWall.class);
        SurgeWave wave = CoreAbility.getAbility(player, SurgeWave.class);
        if (wave != null) {
            if (wave.isProgressing() && !wave.isFreezing()) {
                new SurgeWave(player);
            }
            else if (wave.isActivateFreeze()) {
                wave.remove();
                return;
            }
        }
        if (wall == null) {
            final Block source = BlockSource.getWaterSourceBlock(player, range, ClickType.SHIFT_DOWN, true, true, bPlayer.canPlantbend());
            if (wave == null && source == null && WaterReturn.hasWaterBottle(player)) {
                if (bPlayer.isOnCooldown("SurgeWall")) {
                    return;
                }
                final Location eyeLoc = player.getEyeLocation();
                final Block block = eyeLoc.add(eyeLoc.getDirection().normalize()).getBlock();
                if (ElementalAbility.isTransparent(player, block) && ElementalAbility.isTransparent(player, eyeLoc.getBlock())) {
                    final TempBlock tempBlock = TempBlockManager.createTempBlock(block, Material.WATER);
                    SurgeWall.SOURCE_BLOCKS.add(tempBlock);
                    wall = new SurgeWall(player);
                    wall.moveWater();
                    if (!wall.progressing) {
                        SurgeWall.SOURCE_BLOCKS.remove(tempBlock);
                        tempBlock.revertBlock();
                        wall.remove();
                    }
                    else {
                        WaterReturn.emptyWaterBottle(player);
                    }
                    SurgeWall.SOURCE_BLOCKS.remove(tempBlock);
                    tempBlock.revertBlock();
                    return;
                }
            }
            if (!bPlayer.isOnCooldown("SurgeWave")) {
                wave = new SurgeWave(player);
            }
            return;
        }
        if (WaterAbility.isWaterbendable(player, null, player.getTargetBlock((Set)null, range))) {
            wave = new SurgeWave(player);
            return;
        }
        if (wall != null) {
            wall.moveWater();
        }
    }
    
    public static void removeAllCleanup() {
        for (final Block block : SurgeWall.AFFECTED_BLOCKS.keySet()) {
            TempBlockManager.revertBlock(block, Material.AIR);
            SurgeWall.AFFECTED_BLOCKS.remove(block);
            SurgeWall.WALL_BLOCKS.remove(block);
        }
        for (final Block block : SurgeWall.WALL_BLOCKS.keySet()) {
            TempBlockManager.revertBlock(block, Material.AIR);
            SurgeWall.AFFECTED_BLOCKS.remove(block);
            SurgeWall.WALL_BLOCKS.remove(block);
        }
    }
    
    public static boolean wasBrokenFor(final Player player, final Block block) {
        final SurgeWall wall = CoreAbility.getAbilitySuper(player, SurgeWall.class, SurgeWallAdm.class);
        return wall != null && wall.sourceBlock != null && wall.sourceBlock.equals(block);
    }
    
    public static Map<Block, Block> getAffectedBlocks() {
        return SurgeWall.AFFECTED_BLOCKS;
    }
    
    public static Map<Block, Player> getWallBlocks() {
        return SurgeWall.WALL_BLOCKS;
    }
    
    private void freezeThaw() {
        if (!this.bPlayer.canIcebend()) {
            return;
        }
        if (this.frozen) {
            this.thaw();
        }
        else {
            this.freeze();
        }
    }
    
    private void freeze() {
        this.frozen = true;
        for (final Block block : SurgeWall.WALL_BLOCKS.keySet()) {
            if (SurgeWall.WALL_BLOCKS.get(block) == this.player) {
                TempBlockManager.createTempBlock(block, Material.ICE);
                WaterAbility.playIcebendingSound(block.getLocation());
            }
        }
    }
    
    private void thaw() {
        this.frozen = false;
        for (final Block block : SurgeWall.WALL_BLOCKS.keySet()) {
            if (SurgeWall.WALL_BLOCKS.get(block) == this.player) {
                TempBlockManager.createTempBlock(block, Material.WATER);
            }
        }
    }
    
    public boolean prepare() {
        this.cancelPrevious();
        final Block block = BlockSource.getWaterSourceBlock(this.player, this.range, ClickType.LEFT_CLICK, true, true, this.bPlayer.canPlantbend());
        if (block != null && !GeneralMethods.isRegionProtectedFromBuild(this, block.getLocation())) {
            this.sourceBlock = block;
            this.focusBlock();
            return true;
        }
        return false;
    }
    
    private void cancelPrevious() {
        final SurgeWall oldWave = CoreAbility.getAbility(this.player, this.getClass());
        if (oldWave != null) {
            if (oldWave.progressing) {
                oldWave.removeWater(oldWave.sourceBlock);
            }
            else {
                oldWave.remove();
            }
        }
    }
    
    private void focusBlock() {
        this.location = this.sourceBlock.getLocation();
    }
    
    public void moveWater() {
        if (this.sourceBlock != null) {
            this.targetDestination = this.player.getTargetBlock((Set)ElementalAbility.getTransparentMaterialSet(), (int)this.range).getLocation();
            if (this.targetDestination.distanceSquared(this.location) <= 1.0) {
                this.progressing = false;
                this.targetDestination = null;
            }
            else {
                this.bPlayer.addCooldown(this, this.cooldown);
                this.progressing = true;
                this.settingUp = true;
                this.firstDestination = this.getToEyeLevel();
                this.firstDirection = this.getDirection(this.sourceBlock.getLocation(), this.firstDestination);
                this.targetDirection = this.getDirection(this.firstDestination, this.targetDestination);
                if (ElementalAbility.isPlant(this.sourceBlock) || WaterAbility.isSnow(this.sourceBlock)) {
                    new PlantRegrowth(this.player, this.sourceBlock);
                    this.sourceBlock.setType(Material.AIR);
                }
                this.addWater(this.sourceBlock);
            }
        }
    }
    
    private Location getToEyeLevel() {
        final Location loc = this.sourceBlock.getLocation().clone();
        loc.setY(this.targetDestination.getY());
        return loc;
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
    
    @Override
    public void progress() {
        if (!this.bPlayer.canBendIgnoreBindsCooldowns(this)) {
            this.remove();
            return;
        }
        if (this.duration != 0L && System.currentTimeMillis() > this.getStartTime() + this.duration) {
            this.bPlayer.addCooldown(this);
            this.remove();
            return;
        }
        this.locations.clear();
        if (System.currentTimeMillis() - this.time >= this.interval) {
            this.time = System.currentTimeMillis();
            final boolean matchesName = this.bPlayer.getBoundAbilityName().equals(this.getName());
            if (!this.progressing && !matchesName) {
                this.remove();
                return;
            }
            if (this.progressing && (!this.player.isSneaking() || !matchesName)) {
                this.remove();
                return;
            }
            if (!this.progressing) {
                this.sourceBlock.getWorld().playEffect(this.location, Effect.SMOKE, 4, (int)this.range);
                return;
            }
            if (this.forming) {
                if (new Random().nextInt(7) == 0) {
                    WaterAbility.playWaterbendingSound(this.location);
                }
                final List<Block> blocks = new ArrayList<Block>();
                final Location targetLoc = GeneralMethods.getTargetedLocation(this.player, (int)this.range, Material.WATER, Material.WATER, Material.ICE);
                this.location = targetLoc.clone();
                final Vector eyeDir = this.player.getEyeLocation().getDirection();
                for (double i = 0.0; i <= this.getNightFactor(this.radius); i += 0.5) {
                    for (double angle = 0.0; angle < 360.0; angle += 10.0) {
                        final Vector vector = GeneralMethods.getOrthogonalVector(eyeDir.clone(), angle, i);
                        final Block block = targetLoc.clone().add(vector).getBlock();
                        if (!GeneralMethods.isRegionProtectedFromBuild(this, block.getLocation())) {
                            if (SurgeWall.WALL_BLOCKS.containsKey(block)) {
                                blocks.add(block);
                            }
                            else if (!blocks.contains(block) && (block.getType() == Material.AIR || block.getType() == Material.FIRE || this.isWaterbendable(block)) && this.isTransparent(block)) {
                                SurgeWall.WALL_BLOCKS.put(block, this.player);
                                this.addWallBlock(block);
                                blocks.add(block);
                                this.locations.add(block.getLocation());
                                FireBlast.removeFireBlastsAroundPoint(block.getLocation(), 2.0);
                            }
                        }
                    }
                }
                for (final Block blocki : SurgeWall.WALL_BLOCKS.keySet()) {
                    if (SurgeWall.WALL_BLOCKS.get(blocki) == this.player && !blocks.contains(blocki)) {
                        this.finalRemoveWater(blocki);
                    }
                }
                return;
            }
            if (this.sourceBlock.getLocation().distanceSquared(this.firstDestination) < 0.25 && this.settingUp) {
                this.settingUp = false;
            }
            Vector direction;
            if (this.settingUp) {
                direction = this.firstDirection;
            }
            else {
                direction = this.targetDirection;
            }
            this.location = this.location.clone().add(direction);
            Block block2 = this.location.getBlock();
            if (block2.getLocation().equals((Object)this.sourceBlock.getLocation())) {
                this.location = this.location.clone().add(direction);
                block2 = this.location.getBlock();
            }
            if (block2.getType() != Material.AIR) {
                this.remove();
                return;
            }
            if (!this.progressing) {
                this.remove();
                return;
            }
            this.addWater(block2);
            this.removeWater(this.sourceBlock);
            this.sourceBlock = block2;
            if (this.location.distanceSquared(this.targetDestination) < 1.0) {
                this.removeWater(this.sourceBlock);
                this.forming = true;
            }
        }
    }
    
    private void addWallBlock(final Block block) {
        if (TempBlockManager.isTempBlock(block)) {
            this.oldTemps.put(block, block.getType());
        }
        if (this.frozen) {
            TempBlockManager.createTempBlock(block, Material.ICE);
        }
        else {
            TempBlockManager.createTempBlock(block, Material.WATER);
        }
    }
    
    @Override
    public void remove() {
        super.remove();
        this.returnWater();
        this.finalRemoveWater(this.sourceBlock);
        for (final Block block : SurgeWall.WALL_BLOCKS.keySet()) {
            if (SurgeWall.WALL_BLOCKS.get(block) == this.player) {
                this.finalRemoveWater(block);
            }
        }
    }
    
    private void removeWater(final Block block) {
        if (block != null && SurgeWall.AFFECTED_BLOCKS.containsKey(block)) {
            if (!GeneralMethods.isAdjacentToThreeOrMoreSources(block)) {
                if (this.oldTemps.containsKey(block)) {
                    final TempBlock tb = TempBlockManager.getTempBlock(block);
                    tb.setType(this.oldTemps.get(block));
                }
                else {
                    TempBlockManager.revertBlock(block, Material.AIR);
                }
            }
            SurgeWall.AFFECTED_BLOCKS.remove(block);
        }
    }
    
    private void finalRemoveWater(final Block block) {
        if (block != null) {
            if (SurgeWall.AFFECTED_BLOCKS.containsKey(block)) {
                if (this.oldTemps.containsKey(block)) {
                    final TempBlock tb = TempBlockManager.getTempBlock(block);
                    tb.setType(this.oldTemps.get(block));
                }
                else {
                    TempBlockManager.revertBlock(block, Material.AIR);
                }
                SurgeWall.AFFECTED_BLOCKS.remove(block);
            }
            if (SurgeWall.WALL_BLOCKS.containsKey(block)) {
                if (this.oldTemps.containsKey(block)) {
                    final TempBlock tb = TempBlockManager.getTempBlock(block);
                    tb.setType(this.oldTemps.get(block));
                }
                else {
                    TempBlockManager.revertBlock(block, Material.AIR);
                }
                SurgeWall.WALL_BLOCKS.remove(block);
            }
        }
    }
    
    private void addWater(final Block block) {
        if (GeneralMethods.isRegionProtectedFromBuild(this, block.getLocation())) {
            return;
        }
        if (!TempBlockManager.isTempBlock(block)) {
            TempBlockManager.createTempBlock(block, Material.WATER);
            SurgeWall.AFFECTED_BLOCKS.put(block, block);
        }
    }
    
    @Override
    public boolean allowBreakPlants() {
        return false;
    }
    
    private void returnWater() {
        if (this.location != null) {
            if (this.frozen) {
                this.location.getBlock().setType(Material.WATER);
            }
            new WaterReturn(this.player, this.location.getBlock());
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
    public List<Location> getLocations() {
        return this.locations;
    }
    
    @Generated
    public long getDuration() {
        return this.duration;
    }
    
    @Generated
    public Map<Block, Material> getOldTemps() {
        return this.oldTemps;
    }
    
    @Generated
    public boolean isProgressing() {
        return this.progressing;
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
    public boolean isFrozen() {
        return this.frozen;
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
    public double getRadius() {
        return this.radius;
    }
    
    @Generated
    public double getRange() {
        return this.range;
    }
    
    @Generated
    public Block getSourceBlock() {
        return this.sourceBlock;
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
    public void setSettingUp(final boolean settingUp) {
        this.settingUp = settingUp;
    }
    
    @Generated
    public void setForming(final boolean forming) {
        this.forming = forming;
    }
    
    @Generated
    public void setFrozen(final boolean frozen) {
        this.frozen = frozen;
    }
    
    @Generated
    public void setTime(final long time) {
        this.time = time;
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
    public void setRadius(final double radius) {
        this.radius = radius;
    }
    
    @Generated
    public void setRange(final double range) {
        this.range = range;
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
        SOURCE_BLOCKS = new HashSet<TempBlock>();
        AFFECTED_BLOCKS = new ConcurrentHashMap<Block, Block>();
        WALL_BLOCKS = new ConcurrentHashMap<Block, Player>();
    }
}
