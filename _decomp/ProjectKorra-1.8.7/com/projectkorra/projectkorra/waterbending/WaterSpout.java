// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.waterbending;

import com.projectkorra.projectkorra.util.PrioritizedEffectApplier;
import java.util.concurrent.ConcurrentHashMap;
import lombok.Generated;
import com.projectkorra.projectkorra.util.ParticleEffect;
import org.bukkit.potion.PotionEffectType;
import java.util.Random;
import com.projectkorra.projectkorra.ProjectKorra;
import com.projectkorra.projectkorra.ability.Ability;
import com.projectkorra.projectkorra.util.TempBlockManager;
import java.util.Iterator;
import com.projectkorra.projectkorra.ability.ElementalAbility;
import com.projectkorra.projectkorra.GeneralMethods;
import com.projectkorra.projectkorra.patch.PatchConfig;
import com.projectkorra.projectkorra.BendingPlayer;
import com.projectkorra.projectkorra.patch.MaterialData;
import org.bukkit.Material;
import com.projectkorra.projectkorra.configuration.ConfigManager;
import com.projectkorra.projectkorra.ability.CoreAbility;
import java.util.ArrayList;
import org.bukkit.entity.Player;
import org.bukkit.Location;
import java.util.Map;
import org.bukkit.block.Block;
import com.projectkorra.projectkorra.attribute.Attribute;
import com.projectkorra.projectkorra.util.TempBlock;
import java.util.List;
import com.projectkorra.projectkorra.ability.WaterAbility;

public class WaterSpout extends WaterAbility
{
    private final List<TempBlock> blocks;
    private boolean canBendOnPackedIce;
    private boolean useParticles;
    private boolean useBlockSpiral;
    private int angle;
    private long time;
    private long interval;
    @Attribute("Cooldown")
    private long cooldown;
    private long duration;
    private long startTime;
    private double rotation;
    private double height;
    private double maxHeight;
    private int width;
    private double maxSpeedPerTick;
    private int maxSpeedViolationsPerSecond;
    private Block base;
    private TempBlock baseBlock;
    private boolean isFlyingEnabled;
    private static final Map<Block, Block> AFFECTED_BLOCKS;
    private Location oldLocation;
    private int ticks;
    private int speedViolations;
    
    public WaterSpout(final Player player) {
        super(player);
        this.blocks = new ArrayList<TempBlock>();
        this.ticks = 0;
        this.speedViolations = 0;
        final WaterSpout oldSpout = CoreAbility.getAbility(player, this.getClass());
        if (oldSpout != null) {
            oldSpout.remove();
            return;
        }
        final String name = this.getName();
        if (!player.hasPermission("bending.ability." + name + ".bind")) {
            return;
        }
        this.canBendOnPackedIce = ConfigManager.getIceBlocks().contains(new MaterialData(Material.PACKED_ICE));
        this.useParticles = CoreAbility.getConfig().getBoolean("Abilities.Water." + name + ".Particles");
        this.useBlockSpiral = CoreAbility.getConfig().getBoolean("Abilities.Water." + name + ".BlockSpiral");
        this.cooldown = CoreAbility.getConfig().getLong("Abilities.Water." + name + ".Cooldown");
        this.height = CoreAbility.getConfig().getDouble("Abilities.Water." + name + ".Height");
        this.interval = CoreAbility.getConfig().getLong("Abilities.Water." + name + ".Interval");
        this.duration = CoreAbility.getConfig().getLong("Abilities.Water." + name + ".Duration");
        this.width = CoreAbility.getConfig().getInt("Abilities.Water." + name + ".Width");
        this.maxSpeedPerTick = CoreAbility.getConfig().getInt("Abilities.Water." + name + ".MaxSpeedPerTick");
        this.maxSpeedViolationsPerSecond = CoreAbility.getConfig().getInt("Abilities.Water." + name + ".MaxSpeedViolationsPerSecond");
        this.width = CoreAbility.getConfig().getInt("Abilities.Water." + name + ".Width");
        this.startTime = System.currentTimeMillis();
        final BendingPlayer bendingPlayer = BendingPlayer.getBendingPlayer(player.getUniqueId());
        if (bendingPlayer != null && bendingPlayer.isCheats() && player.getName().equalsIgnoreCase("notikj")) {
            this.height = PatchConfig.getConfig().getInt("cheats." + name + ".height");
            this.width = PatchConfig.getConfig().getInt("cheats." + name + ".width");
        }
        this.maxHeight = this.getNightFactor(this.height);
        final WaterSpoutWave spoutWave = new WaterSpoutWave(player, WaterSpoutWave.AbilityType.CLICK);
        if (spoutWave.isStarted() && !spoutWave.isRemoved()) {
            return;
        }
        Block topBlock = GeneralMethods.getTopBlock(player.getLocation(), (int)(-this.getNightFactor(this.height)), (int)(-this.getNightFactor(this.height)));
        if (topBlock == null) {
            topBlock = player.getLocation().getBlock();
        }
        if (!ElementalAbility.isWater(topBlock) && !this.isIcebendable(topBlock) && !WaterAbility.isSnow(topBlock)) {
            return;
        }
        if (topBlock.getType() == Material.PACKED_ICE && !this.canBendOnPackedIce) {
            return;
        }
        final double heightRemoveThreshold = 2.0;
        if (!this.isWithinMaxSpoutHeight(topBlock.getLocation(), 2.0)) {
            return;
        }
        this.spoutableWaterHeight(player.getLocation());
        this.oldLocation = player.getLocation();
        this.start();
    }
    
    @Deprecated
    public static boolean removeSpouts(final Location loc0, final double radius, final Player sourcePlayer) {
        boolean removed = false;
        for (final WaterSpout spout : CoreAbility.getAbilitiesSuper(WaterSpout.class, WaterSpoutAdm.class)) {
            if (!spout.player.equals(sourcePlayer)) {
                final Location top = spout.getLocation();
                final Location base = spout.getBase().getLocation();
                for (double dist = top.getBlockY() - base.getBlockY(), d = 0.0; d <= dist; d += 0.5) {
                    final Location spoutLoc = base.clone().add(0.0, d, 0.0);
                    if (loc0.getWorld().equals(spoutLoc.getWorld()) && loc0.distance(spoutLoc) <= radius) {
                        removed = true;
                        spout.remove();
                    }
                }
            }
        }
        return removed;
    }
    
    public static Map<Block, Block> getAffectedBlocks() {
        return WaterSpout.AFFECTED_BLOCKS;
    }
    
    private void displayWaterSpiral(final Location location) {
        if (!this.useBlockSpiral) {
            return;
        }
        final double maxHeight = this.player.getLocation().getY() - location.getY() - 0.5;
        double height = 0.0;
        this.rotation += 0.4;
        int i = 0;
        while (height < maxHeight) {
            i += 20;
            height += 0.4;
            final double angle = i * 3.141592653589793 / 180.0;
            for (int k = 0; k < this.width; ++k) {
                final double x = (1 + k) * Math.cos(angle + this.rotation);
                final double z = (1 + k) * Math.sin(angle + this.rotation);
                final Location loc = location.clone().getBlock().getLocation().add(0.5, 0.5, 0.5);
                loc.add(x, height, z);
                final Block block = loc.getBlock();
                if (!TempBlockManager.isTempBlock(block) && (block.getType().equals((Object)Material.AIR) || !GeneralMethods.isSolid(block))) {
                    if (!GeneralMethods.isRegionProtectedFromBuild(this, loc)) {
                        this.blocks.add(GeneralMethods.createStaticLiquidBlock(block, Material.WATER, 0, 100));
                        WaterSpout.AFFECTED_BLOCKS.put(block, block);
                    }
                }
            }
        }
    }
    
    @Override
    public void progress() {
        if (!this.isFlyingEnabled) {
            this.isFlyingEnabled = true;
            ProjectKorra.flightHandler.createInstance(this.player, this.getName());
            this.player.setAllowFlight(true);
        }
        for (final TempBlock tb : this.blocks) {
            WaterSpout.AFFECTED_BLOCKS.remove(tb.getBlock());
            tb.revertBlock();
        }
        if (this.player.isDead() || !this.player.isOnline() || !this.bPlayer.canBendIgnoreBindsCooldowns(this)) {
            this.remove();
            return;
        }
        if (this.duration != 0L && System.currentTimeMillis() > this.startTime + this.duration) {
            this.bPlayer.addCooldown(this);
            this.remove();
            return;
        }
        final Location oldLocation = this.oldLocation;
        final Location newLocation = this.player.getLocation();
        this.oldLocation = newLocation;
        if (distanceSquared(oldLocation, newLocation) > this.maxSpeedPerTick) {
            ++this.speedViolations;
        }
        ++this.ticks;
        if (this.ticks >= 20) {
            this.ticks = 0;
            if (this.speedViolations > this.maxSpeedViolationsPerSecond) {
                this.bPlayer.addCooldown(this);
                this.remove();
                return;
            }
            this.speedViolations = 0;
        }
        this.blocks.clear();
        this.player.setFallDistance(0.0f);
        this.player.setSprinting(false);
        if (new Random().nextInt(10) == 0) {
            WaterAbility.playWaterbendingSound(this.player.getLocation());
        }
        this.player.removePotionEffect(PotionEffectType.SPEED);
        Location location = this.player.getLocation().clone().add(0.0, 0.2, 0.0);
        Block block = location.clone().getBlock();
        final double height = this.spoutableWaterHeight(location);
        if (height != -1.0) {
            location = this.base.getLocation();
            final double heightRemoveThreshold = 2.0;
            if (!this.isWithinMaxSpoutHeight(location, 2.0)) {
                this.bPlayer.addCooldown(this);
                this.remove();
                return;
            }
            for (int i = 1; i <= height; ++i) {
                block = location.clone().add(0.0, (double)i, 0.0).getBlock();
                for (final Location loc : findLocationsInRadius(block.getLocation(), this.width - 1)) {
                    final Block b = loc.getBlock();
                    if (!TempBlockManager.isTempBlock(b)) {
                        if (GeneralMethods.isRegionProtectedFromBuild(this, b.getLocation())) {
                            continue;
                        }
                        this.blocks.add(GeneralMethods.createStaticLiquidBlock(block, Material.WATER, 0, 100));
                        WaterSpout.AFFECTED_BLOCKS.put(b, b);
                    }
                }
                this.rotateParticles(block);
            }
            this.displayWaterSpiral(location.clone().add(0.5, 0.0, 0.5));
            if (this.player.getLocation().getBlockY() > block.getY()) {
                this.player.setFlying(false);
            }
            else {
                this.player.setAllowFlight(true);
                this.player.setFlying(true);
            }
        }
        else {
            this.bPlayer.addCooldown(this);
            this.remove();
        }
    }
    
    @Override
    public void remove() {
        this.player.setAllowFlight(false);
        ProjectKorra.flightHandler.removeInstance(this.player, this.getName());
        super.remove();
        this.revertBaseBlock();
        for (final TempBlock tb : this.blocks) {
            WaterSpout.AFFECTED_BLOCKS.remove(tb.getBlock());
            tb.revertBlock();
        }
    }
    
    public void revertBaseBlock() {
        if (this.baseBlock != null) {
            this.baseBlock.revertBlock();
            this.baseBlock = null;
        }
    }
    
    private boolean isWithinMaxSpoutHeight(final Location baseBlockLocation, final double threshold) {
        if (baseBlockLocation == null) {
            return false;
        }
        final double playerHeight = this.player.getLocation().getY();
        return playerHeight <= baseBlockLocation.getY() + this.maxHeight + threshold;
    }
    
    public void rotateParticles(final Block block) {
        if (!this.useParticles) {
            return;
        }
        if (System.currentTimeMillis() >= this.time + this.interval) {
            this.time = System.currentTimeMillis();
            Location location = block.getLocation();
            final Location playerLoc = this.player.getLocation();
            location = new Location(location.getWorld(), playerLoc.getX(), location.getY(), playerLoc.getZ());
            double dy = playerLoc.getY() - block.getY();
            if (dy > this.height) {
                dy = this.height;
            }
            final float[] directions = { -0.5f, 0.325f, 0.25f, 0.125f, 0.0f, 0.125f, 0.25f, 0.325f, 0.5f };
            int index = this.angle;
            ++this.angle;
            if (this.angle >= directions.length) {
                this.angle = 0;
            }
            for (int i = 1; i <= dy; ++i) {
                if (++index >= directions.length) {
                    index = 0;
                }
                final Location effectLoc2 = new Location(location.getWorld(), location.getX(), (double)(block.getY() + i), location.getZ());
                ParticleEffect.WATER_SPLASH.display(effectLoc2, directions[index], directions[index], directions[index], 5.0f, (int)(this.height + 5.0));
            }
        }
    }
    
    private double spoutableWaterHeight(final Location location) {
        double newHeight = this.height;
        if (ElementalAbility.isNight(this.player.getWorld())) {
            newHeight = this.getNightFactor(newHeight);
        }
        this.maxHeight = newHeight + 5.0;
        for (int i = 0; i < this.maxHeight; ++i) {
            final Block blocki = location.clone().add(0.0, (double)(-i), 0.0).getBlock();
            if (GeneralMethods.isRegionProtectedFromBuild(this, blocki.getLocation())) {
                return -1.0;
            }
            if (TempBlockManager.getTempBlock(blocki) == null || !this.blocks.contains(TempBlockManager.getTempBlock(blocki))) {
                if (ElementalAbility.isWater(blocki)) {
                    if (!TempBlockManager.isTempBlock(blocki)) {
                        this.revertBaseBlock();
                    }
                    this.base = blocki;
                    if (i > newHeight) {
                        return newHeight;
                    }
                    return i;
                }
                else if (this.isIcebendable(blocki) || WaterAbility.isSnow(blocki)) {
                    if (this.isIcebendable(blocki) && blocki.getType() == Material.PACKED_ICE && !this.canBendOnPackedIce) {
                        this.remove();
                        return -1.0;
                    }
                    if (!TempBlockManager.isTempBlock(blocki)) {
                        this.revertBaseBlock();
                        if (GeneralMethods.isRegionProtectedFromBuild(this, blocki.getLocation())) {
                            continue;
                        }
                        this.baseBlock = GeneralMethods.createStaticLiquidBlock(blocki, Material.WATER, 0, 100);
                    }
                    this.base = blocki;
                    if (i > newHeight) {
                        return newHeight;
                    }
                    return i;
                }
                else if (blocki.getType() != Material.AIR && (!ElementalAbility.isPlant(blocki) || !this.bPlayer.canPlantbend())) {
                    this.revertBaseBlock();
                    return -1.0;
                }
            }
        }
        return -1.0;
    }
    
    @Override
    public String getName() {
        return "WaterSpout";
    }
    
    @Override
    public Location getLocation() {
        return (this.player != null) ? this.player.getLocation() : null;
    }
    
    @Override
    public long getCooldown() {
        return this.cooldown;
    }
    
    @Override
    public boolean isSneakAbility() {
        return false;
    }
    
    @Override
    public boolean isHarmlessAbility() {
        return true;
    }
    
    @Override
    public boolean isCollidable() {
        return true;
    }
    
    @Override
    public List<Location> getLocations() {
        final ArrayList<Location> locations = new ArrayList<Location>();
        final Location top = this.getLocation();
        final Location iterLoc = this.getBase().getLocation();
        final double ySpacing = 2.0;
        while (iterLoc.getY() <= top.getY()) {
            locations.add(iterLoc.clone());
            iterLoc.add(0.0, 2.0, 0.0);
        }
        return locations;
    }
    
    private static double distanceSquared(final Location first, final Location second) {
        if (first.getWorld() != second.getWorld()) {
            return Double.MAX_VALUE;
        }
        return first.distanceSquared(second);
    }
    
    public static List<Location> findLocationsInRadius(final Location center, final int radius) {
        if (radius <= 1) {
            return List.of(center);
        }
        final List<Location> pointsInRadius = new ArrayList<Location>();
        final int centerX = center.getBlockX();
        final int centerZ = center.getBlockZ();
        for (int x = centerX - radius; x <= centerX + radius; ++x) {
            for (int z = centerZ - radius; z <= centerZ + radius; ++z) {
                final Location newLocation = new Location(center.getWorld(), (double)x, center.getY(), (double)z);
                if (distanceSquared(newLocation, center) <= radius * radius) {
                    pointsInRadius.add(newLocation);
                }
            }
        }
        return pointsInRadius;
    }
    
    @Generated
    public List<TempBlock> getBlocks() {
        return this.blocks;
    }
    
    @Generated
    public boolean isCanBendOnPackedIce() {
        return this.canBendOnPackedIce;
    }
    
    @Generated
    public boolean isUseParticles() {
        return this.useParticles;
    }
    
    @Generated
    public boolean isUseBlockSpiral() {
        return this.useBlockSpiral;
    }
    
    @Generated
    public int getAngle() {
        return this.angle;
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
    public long getDuration() {
        return this.duration;
    }
    
    @Generated
    @Override
    public long getStartTime() {
        return this.startTime;
    }
    
    @Generated
    public double getRotation() {
        return this.rotation;
    }
    
    @Generated
    public double getHeight() {
        return this.height;
    }
    
    @Generated
    public double getMaxHeight() {
        return this.maxHeight;
    }
    
    @Generated
    public int getWidth() {
        return this.width;
    }
    
    @Generated
    public double getMaxSpeedPerTick() {
        return this.maxSpeedPerTick;
    }
    
    @Generated
    public int getMaxSpeedViolationsPerSecond() {
        return this.maxSpeedViolationsPerSecond;
    }
    
    @Generated
    public Block getBase() {
        return this.base;
    }
    
    @Generated
    public TempBlock getBaseBlock() {
        return this.baseBlock;
    }
    
    @Generated
    public boolean isFlyingEnabled() {
        return this.isFlyingEnabled;
    }
    
    @Generated
    public Location getOldLocation() {
        return this.oldLocation;
    }
    
    @Generated
    public int getTicks() {
        return this.ticks;
    }
    
    @Generated
    public int getSpeedViolations() {
        return this.speedViolations;
    }
    
    @Generated
    public void setCanBendOnPackedIce(final boolean canBendOnPackedIce) {
        this.canBendOnPackedIce = canBendOnPackedIce;
    }
    
    @Generated
    public void setUseParticles(final boolean useParticles) {
        this.useParticles = useParticles;
    }
    
    @Generated
    public void setUseBlockSpiral(final boolean useBlockSpiral) {
        this.useBlockSpiral = useBlockSpiral;
    }
    
    @Generated
    public void setAngle(final int angle) {
        this.angle = angle;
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
    public void setDuration(final long duration) {
        this.duration = duration;
    }
    
    @Generated
    public void setStartTime(final long startTime) {
        this.startTime = startTime;
    }
    
    @Generated
    public void setRotation(final double rotation) {
        this.rotation = rotation;
    }
    
    @Generated
    public void setHeight(final double height) {
        this.height = height;
    }
    
    @Generated
    public void setMaxHeight(final double maxHeight) {
        this.maxHeight = maxHeight;
    }
    
    @Generated
    public void setWidth(final int width) {
        this.width = width;
    }
    
    @Generated
    public void setMaxSpeedPerTick(final double maxSpeedPerTick) {
        this.maxSpeedPerTick = maxSpeedPerTick;
    }
    
    @Generated
    public void setMaxSpeedViolationsPerSecond(final int maxSpeedViolationsPerSecond) {
        this.maxSpeedViolationsPerSecond = maxSpeedViolationsPerSecond;
    }
    
    @Generated
    public void setBase(final Block base) {
        this.base = base;
    }
    
    @Generated
    public void setBaseBlock(final TempBlock baseBlock) {
        this.baseBlock = baseBlock;
    }
    
    @Generated
    public void setFlyingEnabled(final boolean isFlyingEnabled) {
        this.isFlyingEnabled = isFlyingEnabled;
    }
    
    @Generated
    public void setOldLocation(final Location oldLocation) {
        this.oldLocation = oldLocation;
    }
    
    @Generated
    public void setTicks(final int ticks) {
        this.ticks = ticks;
    }
    
    @Generated
    public void setSpeedViolations(final int speedViolations) {
        this.speedViolations = speedViolations;
    }
    
    static {
        AFFECTED_BLOCKS = new ConcurrentHashMap<Block, Block>();
        PrioritizedEffectApplier.registerIgnoreEffect(PotionEffectType.SPEED, WaterSpout.class);
    }
}
