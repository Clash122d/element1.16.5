// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.waterbending;

import java.util.HashMap;
import com.projectkorra.projectkorra.ability.AirAbility;
import com.projectkorra.projectkorra.util.DamageHandler;
import org.bukkit.entity.LivingEntity;
import com.projectkorra.projectkorra.avatar.AvatarState;
import java.util.Collection;
import java.util.Set;
import com.projectkorra.projectkorra.util.ParticleEffect;
import org.bukkit.util.Vector;
import com.projectkorra.projectkorra.waterbending.plant.PlantRegrowth;
import java.util.Random;
import com.projectkorra.projectkorra.util.TempBlockManager;
import java.util.Iterator;
import com.projectkorra.projectkorra.BendingPlayer;
import org.bukkit.Material;
import com.projectkorra.projectkorra.ability.ElementalAbility;
import com.projectkorra.projectkorra.waterbending.util.WaterReturn;
import com.projectkorra.projectkorra.ability.Ability;
import com.projectkorra.projectkorra.GeneralMethods;
import com.projectkorra.projectkorra.util.BlockSource;
import com.projectkorra.projectkorra.util.ClickType;
import java.util.ArrayList;
import com.projectkorra.projectkorra.ability.CoreAbility;
import org.bukkit.entity.Entity;
import java.util.List;
import org.bukkit.Location;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import com.projectkorra.projectkorra.util.TempBlock;
import java.util.Map;
import com.projectkorra.projectkorra.ability.WaterAbility;

public class Torrent extends WaterAbility
{
    private static final double CLEANUP_RANGE = 50.0;
    private static final Map<TempBlock, Player> FROZEN_BLOCKS;
    private boolean sourceSelected;
    private boolean settingUp;
    private boolean forming;
    private boolean formed;
    private boolean launch;
    private boolean launching;
    private boolean freeze;
    private final boolean revert;
    private int layer;
    private int maxLayer;
    private int maxHits;
    private int hits;
    private long time;
    private long interval;
    private long cooldown;
    private final long revertTime;
    private double startAngle;
    private double angle;
    private double radius;
    private double push;
    private double maxUpwardForce;
    private double damage;
    private double successiveDamage;
    private double deflectDamage;
    private double range;
    private double selectRange;
    private Block sourceBlock;
    private TempBlock source;
    private Location location;
    private List<TempBlock> blocks;
    private final List<TempBlock> launchedBlocks;
    private final List<Entity> hurtEntities;
    
    public Torrent(final Player player) {
        super(player);
        this.hits = 1;
        this.layer = 0;
        this.startAngle = 0.0;
        this.maxLayer = CoreAbility.getConfig().getInt("Abilities.Water.Torrent.MaxLayer");
        this.push = CoreAbility.getConfig().getDouble("Abilities.Water.Torrent.Push");
        this.angle = CoreAbility.getConfig().getDouble("Abilities.Water.Torrent.Angle");
        this.radius = CoreAbility.getConfig().getDouble("Abilities.Water.Torrent.Radius");
        this.maxUpwardForce = CoreAbility.getConfig().getDouble("Abilities.Water.Torrent.MaxUpwardForce");
        this.interval = CoreAbility.getConfig().getLong("Abilities.Water.Torrent.Interval");
        this.damage = CoreAbility.getConfig().getDouble("Abilities.Water.Torrent.InitialDamage");
        this.successiveDamage = CoreAbility.getConfig().getDouble("Abilities.Water.Torrent.SuccessiveDamage");
        this.maxHits = CoreAbility.getConfig().getInt("Abilities.Water.Torrent.MaxHits");
        this.deflectDamage = CoreAbility.getConfig().getDouble("Abilities.Water.Torrent.DeflectDamage");
        this.range = CoreAbility.getConfig().getDouble("Abilities.Water.Torrent.Range");
        this.selectRange = CoreAbility.getConfig().getDouble("Abilities.Water.Torrent.SelectRange");
        this.cooldown = CoreAbility.getConfig().getLong("Abilities.Water.Torrent.Cooldown");
        this.revert = CoreAbility.getConfig().getBoolean("Abilities.Water.Torrent.Revert");
        this.revertTime = CoreAbility.getConfig().getLong("Abilities.Water.Torrent.RevertTime");
        this.blocks = new ArrayList<TempBlock>();
        this.launchedBlocks = new ArrayList<TempBlock>();
        this.hurtEntities = new ArrayList<Entity>();
        final Torrent oldTorrent = CoreAbility.getAbility(player, Torrent.class);
        if (oldTorrent != null) {
            if (!oldTorrent.sourceSelected) {
                oldTorrent.use();
                this.bPlayer.addCooldown("Torrent", oldTorrent.cooldown);
                return;
            }
            oldTorrent.remove();
        }
        if (this.bPlayer.isOnCooldown("Torrent")) {
            return;
        }
        if (this.bPlayer.isAvatarState()) {
            this.push = CoreAbility.getConfig().getDouble("Abilities.Avatar.AvatarState.Water.Torrent.Push");
            this.damage = CoreAbility.getConfig().getDouble("Abilities.Avatar.AvatarState.Water.Torrent.InitialDamage");
            this.successiveDamage = CoreAbility.getConfig().getDouble("Abilities.Avatar.AvatarState.Water.Torrent.SuccessiveDamage");
            this.maxHits = CoreAbility.getConfig().getInt("Abilities.Avatar.AvatarState.Water.Torrent.MaxHits");
        }
        this.time = System.currentTimeMillis();
        this.sourceBlock = BlockSource.getWaterSourceBlock(player, this.selectRange, ClickType.LEFT_CLICK, true, true, this.bPlayer.canPlantbend());
        if (this.sourceBlock != null && !GeneralMethods.isRegionProtectedFromBuild(this, this.sourceBlock.getLocation())) {
            this.sourceSelected = true;
            this.start();
        }
    }
    
    public static void create(final Player player) {
        if (CoreAbility.hasAbility(player, Torrent.class)) {
            return;
        }
        if (WaterReturn.hasWaterBottle(player)) {
            final Location eyeLoc = player.getEyeLocation();
            final Block block = eyeLoc.add(eyeLoc.getDirection().normalize()).getBlock();
            if (ElementalAbility.isTransparent(player, block) && ElementalAbility.isTransparent(player, eyeLoc.getBlock())) {
                if (block.getType() != Material.WATER) {
                    block.setType(Material.WATER);
                    block.setBlockData(GeneralMethods.getWaterData(0));
                }
                final Torrent tor = new Torrent(player);
                if (tor.sourceSelected || tor.settingUp) {
                    WaterReturn.emptyWaterBottle(player);
                }
                else {
                    block.setType(Material.AIR);
                }
            }
        }
    }
    
    public static void progressAllCleanup() {
        final Iterator<Map.Entry<TempBlock, Player>> iterator = Torrent.FROZEN_BLOCKS.entrySet().iterator();
        while (iterator.hasNext()) {
            final Map.Entry<TempBlock, Player> entry = iterator.next();
            final TempBlock block = entry.getKey();
            final Player player = entry.getValue();
            final BendingPlayer bPlayer = BendingPlayer.getBendingPlayer(player);
            if (bPlayer == null) {
                iterator.remove();
            }
            else if (block.getBlock().getType() != Material.ICE) {
                iterator.remove();
            }
            else if (!player.isOnline()) {
                block.revertBlock();
                iterator.remove();
            }
            else if (block.getBlock().getWorld() != player.getWorld()) {
                block.revertBlock();
                iterator.remove();
            }
            else {
                if (block.getLocation().distanceSquared(player.getLocation()) <= 2500.0 || bPlayer.canBendIgnoreBindsCooldowns(CoreAbility.getAbility("Torrent"))) {
                    continue;
                }
                block.revertBlock();
                iterator.remove();
            }
        }
    }
    
    public static void thaw(final Block block) {
        if (TempBlockManager.isTempBlock(block)) {
            final TempBlock tBlock = TempBlockManager.getTempBlock(block);
            if (Torrent.FROZEN_BLOCKS.containsKey(tBlock)) {
                thaw(tBlock);
            }
        }
    }
    
    public static void thaw(final TempBlock block) {
        block.revertBlock();
        Torrent.FROZEN_BLOCKS.remove(block);
    }
    
    public static boolean canThaw(final Block block) {
        if (TempBlockManager.isTempBlock(block)) {
            final TempBlock tBlock = TempBlockManager.getTempBlock(block);
            return !Torrent.FROZEN_BLOCKS.containsKey(tBlock);
        }
        return true;
    }
    
    public static void removeCleanup() {
        for (final TempBlock block : Torrent.FROZEN_BLOCKS.keySet()) {
            thaw(block);
        }
    }
    
    public static boolean wasBrokenFor(final Player player, final Block block) {
        final Torrent torrent = CoreAbility.getAbility(player, Torrent.class);
        return torrent != null && torrent.sourceBlock != null && torrent.sourceBlock.equals(block);
    }
    
    public static double getCleanupRange() {
        return 50.0;
    }
    
    public static Map<TempBlock, Player> getFrozenBlocks() {
        return Torrent.FROZEN_BLOCKS;
    }
    
    private void freeze() {
        if (this.layer == 0) {
            return;
        }
        if (!this.bPlayer.canBendIgnoreBindsCooldowns(CoreAbility.getAbility("PhaseChange"))) {
            return;
        }
        final List<Block> ice = GeneralMethods.getBlocksAroundPoint(this.location, this.layer);
        for (final Block block : ice) {
            if (ElementalAbility.isTransparent(this.player, block) && block.getType() != Material.ICE && !GeneralMethods.isRegionProtectedFromBuild(this, block.getLocation()) && !TempBlockManager.isTempBlock(block)) {
                final TempBlock tBlock = TempBlockManager.createTempBlock(block, Material.ICE, true, false);
                Torrent.FROZEN_BLOCKS.put(tBlock, this.player);
                if (this.revert) {
                    tBlock.setRevertTime(this.revertTime + (new Random().nextInt(1001) - 500));
                }
                WaterAbility.playIcebendingSound(block.getLocation());
            }
        }
    }
    
    @Override
    public void progress() {
        if (!this.bPlayer.canBendIgnoreCooldowns(this)) {
            this.remove();
            return;
        }
        if (System.currentTimeMillis() > this.time + this.interval) {
            this.time = System.currentTimeMillis();
            if (this.sourceSelected) {
                if (this.sourceBlock.getLocation().getWorld() != this.player.getWorld()) {
                    this.remove();
                    return;
                }
                if (this.sourceBlock.getLocation().distanceSquared(this.player.getLocation()) > this.selectRange * this.selectRange) {
                    return;
                }
                if (!this.player.isSneaking()) {
                    WaterAbility.playFocusWaterEffect(this.sourceBlock);
                    return;
                }
                this.sourceSelected = false;
                this.settingUp = true;
                if (ElementalAbility.isPlant(this.sourceBlock) || WaterAbility.isSnow(this.sourceBlock)) {
                    new PlantRegrowth(this.player, this.sourceBlock);
                    this.sourceBlock.setType(Material.AIR);
                }
                else if (!GeneralMethods.isAdjacentToThreeOrMoreSources(this.sourceBlock)) {
                    this.sourceBlock.setType(Material.AIR);
                }
                this.source = GeneralMethods.createStaticLiquidBlock(this.sourceBlock, Material.WATER, 0, 0);
                this.location = this.sourceBlock.getLocation();
            }
            if (this.settingUp) {
                if (!this.player.isSneaking()) {
                    this.location = this.source.getLocation();
                    this.remove();
                    return;
                }
                final Location eyeLoc = this.player.getEyeLocation();
                final double startAngle = this.player.getEyeLocation().getDirection().angle(new Vector(1, 0, 0));
                final double dx = this.radius * Math.cos(startAngle);
                final double dy = 0.0;
                final double dz = this.radius * Math.sin(startAngle);
                final Location setup = eyeLoc.clone().add(dx, 0.0, dz);
                if (!this.location.getWorld().equals(this.player.getWorld())) {
                    this.remove();
                    return;
                }
                if (this.location.distanceSquared(setup) > this.range * this.range) {
                    this.remove();
                    return;
                }
                if (this.location.getBlockY() > setup.getBlockY()) {
                    final Vector direction = new Vector(0, -1, 0);
                    this.location = this.location.clone().add(direction);
                }
                else if (this.location.getBlockY() < setup.getBlockY()) {
                    final Vector direction = new Vector(0, 1, 0);
                    this.location = this.location.clone().add(direction);
                }
                else {
                    final Vector direction = GeneralMethods.getDirection(this.location, setup).normalize();
                    this.location = this.location.clone().add(direction);
                }
                if (this.location.distanceSquared(setup) <= 1.0) {
                    this.settingUp = false;
                    this.source.revertBlock();
                    this.source = null;
                    this.forming = true;
                }
                else if (!this.location.getBlock().equals(this.source.getLocation().getBlock())) {
                    this.source.revertBlock();
                    this.source = null;
                    final Block block = this.location.getBlock();
                    if (!ElementalAbility.isTransparent(this.player, block)) {
                        this.remove();
                        return;
                    }
                    this.source = GeneralMethods.createStaticLiquidBlock(this.location.getBlock(), Material.WATER, 0, 0);
                }
            }
            if (this.forming && !this.player.isSneaking()) {
                this.location = this.player.getEyeLocation().add(this.radius, 0.0, 0.0);
                this.remove();
                return;
            }
            if (this.forming || this.formed) {
                if (new Random().nextInt(4) == 0) {
                    WaterAbility.playWaterbendingSound(this.location);
                }
                for (double theta = this.startAngle; theta < this.angle + this.startAngle; theta += 20.0) {
                    final Location loc = this.player.getEyeLocation();
                    final double phi = Math.toRadians(theta);
                    final double dx2 = Math.cos(phi) * this.radius;
                    final double dy2 = 0.0;
                    final double dz2 = Math.sin(phi) * this.radius;
                    loc.add(dx2, 0.0, dz2);
                    if (ElementalAbility.isWater(loc.getBlock()) && GeneralMethods.isAdjacentToThreeOrMoreSources(loc.getBlock())) {
                        ParticleEffect.WATER_BUBBLE.display((float)Math.random(), (float)Math.random(), (float)Math.random(), 0.0f, 5, loc.getBlock().getLocation().clone().add(0.5, 0.5, 0.5), 255.0);
                    }
                    loc.subtract(dx2, 0.0, dz2);
                }
                if (this.angle < 220.0) {
                    this.angle += 20.0;
                }
                else {
                    this.forming = false;
                    this.formed = true;
                }
                this.formRing();
                if (this.blocks.isEmpty()) {
                    this.remove();
                    return;
                }
            }
            if (this.formed && !this.player.isSneaking() && !this.launch) {
                new TorrentWave(this.player, this.radius);
                this.remove();
                return;
            }
            if (this.launch && this.formed) {
                this.launching = true;
                this.launch = false;
                this.formed = false;
                if (!this.launch()) {
                    this.returnWater(this.location);
                    this.remove();
                    return;
                }
            }
            if (this.launching) {
                if (!this.player.isSneaking()) {
                    this.remove();
                    return;
                }
                if (!this.launch()) {
                    this.remove();
                }
            }
        }
    }
    
    private boolean launch() {
        if (this.launchedBlocks.isEmpty() && this.blocks.isEmpty()) {
            return false;
        }
        if (this.launchedBlocks.isEmpty()) {
            this.clearRing();
            final Location loc = this.player.getEyeLocation();
            final List<Block> doneBlocks = new ArrayList<Block>();
            for (double theta = this.startAngle; theta < this.angle + this.startAngle; theta += 20.0) {
                final double phi = Math.toRadians(theta);
                final double dx = Math.cos(phi) * this.radius;
                final double dy = 0.0;
                final double dz = Math.sin(phi) * this.radius;
                final Location blockloc = loc.clone().add(dx, 0.0, dz);
                if (Math.abs(theta - this.startAngle) < 10.0) {
                    this.location = blockloc.clone();
                }
                final Block block = blockloc.getBlock();
                if (!doneBlocks.contains(block) && !GeneralMethods.isRegionProtectedFromBuild(this, blockloc)) {
                    if (ElementalAbility.isTransparent(this.player, block)) {
                        this.launchedBlocks.add(GeneralMethods.createStaticLiquidBlock(block, Material.WATER, 0, 0));
                        doneBlocks.add(block);
                    }
                    else if (!ElementalAbility.isTransparent(this.player, block)) {
                        break;
                    }
                }
            }
            return !this.launchedBlocks.isEmpty();
        }
        final Entity target = GeneralMethods.getTargetedEntity(this.player, this.range, this.hurtEntities);
        Location targetLoc = this.player.getTargetBlock((Set)ElementalAbility.getTransparentMaterialSet(), (int)this.range).getLocation();
        if (target != null) {
            targetLoc = target.getLocation();
        }
        final List<TempBlock> newBlocks = new ArrayList<TempBlock>();
        final List<Entity> entities = GeneralMethods.getEntitiesAroundPoint(this.player.getLocation(), this.range + 5.0);
        final List<Entity> affectedEntities = new ArrayList<Entity>();
        final Block realBlock = this.launchedBlocks.get(0).getBlock();
        final Vector dir = GeneralMethods.getDirection(this.location, targetLoc).normalize();
        if (target != null) {
            targetLoc = this.location.clone().add(dir.clone().multiply(10));
        }
        if (this.layer == 0) {
            this.location = this.location.clone().add(dir);
        }
        final Block locBlock = this.location.getBlock();
        if (this.location.distanceSquared(this.player.getLocation()) > this.range * this.range || GeneralMethods.isRegionProtectedFromBuild(this, this.location)) {
            if (this.layer < this.maxLayer && (this.freeze || this.layer < 1)) {
                ++this.layer;
            }
            if (this.launchedBlocks.size() == 1) {
                this.remove();
                return false;
            }
        }
        else if (!ElementalAbility.isTransparent(this.player, locBlock)) {
            if (this.layer < this.maxLayer) {
                if (this.layer == 0) {
                    this.hurtEntities.clear();
                }
                if (this.freeze || this.layer < 1) {
                    ++this.layer;
                }
            }
            if (this.freeze) {
                this.freeze();
            }
            else if (this.launchedBlocks.size() == 1) {
                this.location = realBlock.getLocation();
                this.remove();
                return false;
            }
        }
        else {
            if (locBlock.equals(realBlock) && this.layer == 0) {
                return true;
            }
            if (locBlock.getLocation().distanceSquared(targetLoc) > 1.0) {
                if (ElementalAbility.isWater(locBlock)) {
                    ParticleEffect.WATER_BUBBLE.display((float)Math.random(), (float)Math.random(), (float)Math.random(), 0.0f, 5, locBlock.getLocation().clone().add(0.5, 0.5, 0.5), 255.0);
                }
                newBlocks.add(GeneralMethods.createStaticLiquidBlock(locBlock, Material.WATER, 0, 0));
            }
            else {
                if (this.layer < this.maxLayer) {
                    if (this.layer == 0) {
                        this.hurtEntities.clear();
                    }
                    if (this.freeze || this.layer < 1) {
                        ++this.layer;
                    }
                }
                if (this.freeze) {
                    this.freeze();
                }
            }
        }
        for (int i = 0; i < this.launchedBlocks.size(); ++i) {
            final TempBlock block2 = this.launchedBlocks.get(i);
            if (i == this.launchedBlocks.size() - 1) {
                block2.revertBlock();
            }
            else {
                newBlocks.add(block2);
                for (final Entity entity : entities) {
                    if (entity.getWorld() != block2.getBlock().getWorld()) {
                        continue;
                    }
                    if (entity.getLocation().distanceSquared(block2.getLocation()) > 2.25 || affectedEntities.contains(entity)) {
                        continue;
                    }
                    if (i == 0) {
                        this.affect(entity, dir);
                    }
                    else {
                        this.affect(entity, GeneralMethods.getDirection(block2.getLocation(), this.launchedBlocks.get(i - 1).getLocation()).normalize());
                    }
                    affectedEntities.add(entity);
                }
            }
        }
        this.launchedBlocks.clear();
        this.launchedBlocks.addAll(newBlocks);
        return !this.launchedBlocks.isEmpty();
    }
    
    private void formRing() {
        this.clearRing();
        this.startAngle += 30.0;
        final Location loc = this.player.getEyeLocation();
        final List<Block> doneBlocks = new ArrayList<Block>();
        final List<Entity> entities = GeneralMethods.getEntitiesAroundPoint(loc, this.radius + 2.0);
        for (double theta = this.startAngle; theta < this.angle + this.startAngle; theta += 20.0) {
            final double phi = Math.toRadians(theta);
            final double dx = Math.cos(phi) * this.radius;
            final double dy = 0.0;
            final double dz = Math.sin(phi) * this.radius;
            final Location blockLoc = loc.clone().add(dx, 0.0, dz);
            final Block block = blockLoc.getBlock();
            if (!doneBlocks.contains(block) && ElementalAbility.isTransparent(this.player, block)) {
                this.blocks.add(GeneralMethods.createStaticLiquidBlock(block, Material.WATER, 0, 0));
                doneBlocks.add(block);
                for (final Entity entity : entities) {
                    if (entity.getWorld() != blockLoc.getWorld()) {
                        continue;
                    }
                    if (entity.getLocation().distanceSquared(blockLoc) > 2.25) {
                        continue;
                    }
                    this.deflect(entity);
                }
            }
        }
    }
    
    private void clearRing() {
        for (final TempBlock block : this.blocks) {
            block.revertBlock();
        }
        this.blocks.clear();
    }
    
    @Override
    public void remove() {
        super.remove();
        this.clearRing();
        for (final TempBlock block : this.launchedBlocks) {
            block.revertBlock();
        }
        this.launchedBlocks.clear();
        if (this.source != null) {
            this.source.revertBlock();
        }
        if (this.location != null) {
            this.returnWater(this.location);
        }
    }
    
    private void returnWater(final Location location) {
        new WaterReturn(this.player, location.getBlock());
    }
    
    private void use() {
        this.launch = true;
        if (this.launching) {
            this.freeze = true;
        }
    }
    
    private void deflect(final Entity entity) {
        if (entity.getEntityId() == this.player.getEntityId()) {
            return;
        }
        double angle = 50.0;
        angle = Math.toRadians(angle);
        final double x = entity.getLocation().getX() - this.player.getLocation().getX();
        final double z = entity.getLocation().getZ() - this.player.getLocation().getZ();
        final double mag = Math.sqrt(x * x + z * z);
        final double vx = (x * Math.cos(angle) - z * Math.sin(angle)) / mag;
        final double vz = (x * Math.sin(angle) + z * Math.cos(angle)) / mag;
        final Vector vec = new Vector(vx, 0.0, vz).normalize().multiply(this.push);
        final Vector velocity = entity.getVelocity();
        if (this.bPlayer.isAvatarState()) {
            velocity.setX(AvatarState.getValue(vec.getX()));
            velocity.setZ(AvatarState.getValue(vec.getZ()));
        }
        else {
            velocity.setX(vec.getX());
            velocity.setZ(vec.getY());
        }
        GeneralMethods.setVelocity(entity, velocity);
        entity.setFallDistance(0.0f);
        if (entity instanceof LivingEntity) {
            final double damageDealt = this.getNightFactor(this.deflectDamage);
            DamageHandler.damageEntity(entity, damageDealt, this);
            AirAbility.breakBreathbendingHold(entity);
        }
    }
    
    private void affect(final Entity entity, final Vector direction) {
        if (entity.getEntityId() == this.player.getEntityId()) {
            return;
        }
        if (direction.getY() > this.maxUpwardForce) {
            direction.setY(this.maxUpwardForce);
        }
        if (!this.freeze) {
            entity.setVelocity(direction.multiply(this.push));
        }
        if (entity instanceof final LivingEntity livingEntity) {
            if (!this.hurtEntities.contains(livingEntity)) {
                double damageDealt = this.getNightFactor(this.damage);
                if (this.hits > 1 && this.hits <= this.maxHits) {
                    damageDealt = this.getNightFactor(this.successiveDamage);
                }
                if (this.hits == this.maxHits) {
                    this.hits = this.maxHits + 1;
                }
                else {
                    ++this.hits;
                }
                DamageHandler.damageEntity((Entity)livingEntity, damageDealt, this);
                AirAbility.breakBreathbendingHold((Entity)livingEntity);
                this.hurtEntities.add((Entity)livingEntity);
                livingEntity.setNoDamageTicks(0);
            }
        }
    }
    
    @Override
    public String getName() {
        return "Torrent";
    }
    
    @Override
    public Location getLocation() {
        return this.location;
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
    public boolean isCollidable() {
        return this.forming || this.formed || this.launch || this.launching;
    }
    
    @Override
    public boolean allowBreakPlants() {
        return false;
    }
    
    @Override
    public List<Location> getLocations() {
        final List<Location> locations = new ArrayList<Location>();
        for (final TempBlock tBlock : this.blocks) {
            locations.add(tBlock.getLocation());
        }
        for (final TempBlock tBlock : this.launchedBlocks) {
            locations.add(tBlock.getLocation());
        }
        return locations;
    }
    
    public boolean isSourceSelected() {
        return this.sourceSelected;
    }
    
    public void setSourceSelected(final boolean sourceSelected) {
        this.sourceSelected = sourceSelected;
    }
    
    public boolean isSettingUp() {
        return this.settingUp;
    }
    
    public void setSettingUp(final boolean settingUp) {
        this.settingUp = settingUp;
    }
    
    public boolean isForming() {
        return this.forming;
    }
    
    public void setForming(final boolean forming) {
        this.forming = forming;
    }
    
    public boolean isFormed() {
        return this.formed;
    }
    
    public void setFormed(final boolean formed) {
        this.formed = formed;
    }
    
    public boolean isLaunch() {
        return this.launch;
    }
    
    public void setLaunch(final boolean launch) {
        this.launch = launch;
    }
    
    public boolean isLaunching() {
        return this.launching;
    }
    
    public void setLaunching(final boolean launching) {
        this.launching = launching;
    }
    
    public boolean isFreeze() {
        return this.freeze;
    }
    
    public void setFreeze(final boolean freeze) {
        this.freeze = freeze;
    }
    
    public int getLayer() {
        return this.layer;
    }
    
    public void setLayer(final int layer) {
        this.layer = layer;
    }
    
    public int getMaxLayer() {
        return this.maxLayer;
    }
    
    public void setMaxLayer(final int maxLayer) {
        this.maxLayer = maxLayer;
    }
    
    public long getTime() {
        return this.time;
    }
    
    public void setTime(final long time) {
        this.time = time;
    }
    
    public long getInterval() {
        return this.interval;
    }
    
    public void setInterval(final long interval) {
        this.interval = interval;
    }
    
    public double getStartAngle() {
        return this.startAngle;
    }
    
    public void setStartAngle(final double startAngle) {
        this.startAngle = startAngle;
    }
    
    public double getAngle() {
        return this.angle;
    }
    
    public void setAngle(final double angle) {
        this.angle = angle;
    }
    
    public double getRadius() {
        return this.radius;
    }
    
    public void setRadius(final double radius) {
        this.radius = radius;
    }
    
    public double getPush() {
        return this.push;
    }
    
    public void setPush(final double push) {
        this.push = push;
    }
    
    public double getMaxUpwardForce() {
        return this.maxUpwardForce;
    }
    
    public void setMaxUpwardForce(final double maxUpwardForce) {
        this.maxUpwardForce = maxUpwardForce;
    }
    
    public double getDamage() {
        return this.damage;
    }
    
    public void setDamage(final double damage) {
        this.damage = damage;
    }
    
    public double getDeflectDamage() {
        return this.deflectDamage;
    }
    
    public void setDeflectDamage(final double deflectDamage) {
        this.deflectDamage = deflectDamage;
    }
    
    public double getRange() {
        return this.range;
    }
    
    public void setRange(final double range) {
        this.range = range;
    }
    
    public double getSelectRange() {
        return this.selectRange;
    }
    
    public void setSelectRange(final double selectRange) {
        this.selectRange = selectRange;
    }
    
    public Block getSourceBlock() {
        return this.sourceBlock;
    }
    
    public void setSourceBlock(final Block sourceBlock) {
        this.sourceBlock = sourceBlock;
    }
    
    public TempBlock getSource() {
        return this.source;
    }
    
    public void setSource(final TempBlock source) {
        this.source = source;
    }
    
    public List<TempBlock> getBlocks() {
        return this.blocks;
    }
    
    public void setBlocks(final List<TempBlock> blocks) {
        this.blocks = blocks;
    }
    
    public List<TempBlock> getLaunchedBlocks() {
        return this.launchedBlocks;
    }
    
    public List<Entity> getHurtEntities() {
        return this.hurtEntities;
    }
    
    static {
        FROZEN_BLOCKS = new HashMap<TempBlock, Player>();
    }
}
