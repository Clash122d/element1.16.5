// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.earthbending;

import com.projectkorra.projectkorra.util.DamageHandler;
import org.bukkit.entity.LivingEntity;
import com.projectkorra.projectkorra.ability.ElementalAbility;
import java.util.Random;
import com.projectkorra.projectkorra.patch.MaterialData;
import com.projectkorra.projectkorra.util.TempBlockManager;
import java.util.List;
import org.bukkit.util.Vector;
import com.projectkorra.projectkorra.GeneralMethods;
import com.projectkorra.projectkorra.util.ParticleEffect;
import com.projectkorra.projectkorra.BendingPlayer;
import org.bukkit.Material;
import java.util.Iterator;
import org.bukkit.Effect;
import com.projectkorra.projectkorra.ability.Ability;
import com.projectkorra.projectkorra.ability.CoreAbility;
import com.projectkorra.projectkorra.util.ClickType;
import org.bukkit.entity.Player;
import org.bukkit.Location;
import org.bukkit.block.Block;
import com.projectkorra.projectkorra.util.TempBlock;
import org.bukkit.entity.Entity;
import java.util.ArrayList;
import com.projectkorra.projectkorra.ability.EarthAbility;

public class EarthSmash extends EarthAbility
{
    private final ArrayList<Entity> affectedEntities;
    private final ArrayList<BlockRepresenter> currentBlocks;
    private final ArrayList<TempBlock> affectedBlocks;
    private boolean allowGrab;
    private boolean allowFlight;
    private int animationCounter;
    private int progressCounter;
    private int requiredBendableBlocks;
    private int maxBlocksToPassThrough;
    private long delay;
    private long cooldown;
    private long chargeTime;
    private long removeTimer;
    private long flightRemoveTimer;
    private long flightStartTime;
    private long shootAnimationInterval;
    private long flightAnimationInterval;
    private long liftAnimationInterval;
    private double selectRange;
    private double grabRange;
    private double shootRange;
    private double damage;
    private double knockback;
    private double knockup;
    private double flightSpeed;
    private double grabbedDistance;
    private double grabDetectionRadius;
    private double flightDetectionRadius;
    private State state;
    private Block origin;
    private Location location;
    private Location destination;
    
    public EarthSmash(final Player player, final ClickType type) {
        super(player);
        this.state = State.START;
        this.requiredBendableBlocks = CoreAbility.getConfig().getInt("Abilities.Earth.EarthSmash.RequiredBendableBlocks");
        this.maxBlocksToPassThrough = CoreAbility.getConfig().getInt("Abilities.Earth.EarthSmash.MaxBlocksToPassThrough");
        this.setFields();
        this.affectedEntities = new ArrayList<Entity>();
        this.currentBlocks = new ArrayList<BlockRepresenter>();
        this.affectedBlocks = new ArrayList<TempBlock>();
        if (type == ClickType.SHIFT_DOWN || (type == ClickType.SHIFT_UP && !player.isSneaking())) {
            final EarthSmash flySmash = flyingInSmashCheck(player);
            if (flySmash != null) {
                flySmash.state = State.FLYING;
                flySmash.player = player;
                flySmash.setFields();
                flySmash.flightStartTime = System.currentTimeMillis();
                return;
            }
            EarthSmash grabbedSmash = this.aimingAtSmashCheck(player, State.LIFTED);
            if (grabbedSmash == null) {
                if (this.bPlayer.isOnCooldown(this)) {
                    return;
                }
                grabbedSmash = this.aimingAtSmashCheck(player, State.SHOT);
            }
            if (grabbedSmash != null) {
                grabbedSmash.state = State.GRABBED;
                grabbedSmash.grabbedDistance = 0.0;
                if (grabbedSmash.location.getWorld().equals(player.getWorld())) {
                    grabbedSmash.grabbedDistance = grabbedSmash.location.distance(player.getEyeLocation());
                }
                grabbedSmash.player = player;
                grabbedSmash.setFields();
                return;
            }
            this.start();
        }
        else {
            if (type == ClickType.LEFT_CLICK && player.isSneaking()) {
                for (final EarthSmash smash : CoreAbility.getAbilities(EarthSmash.class)) {
                    if (smash.state == State.GRABBED && smash.player == player) {
                        smash.state = State.SHOT;
                        smash.destination = player.getEyeLocation().clone().add(player.getEyeLocation().getDirection().normalize().multiply(smash.shootRange));
                        smash.location.getWorld().playEffect(smash.location, Effect.GHAST_SHOOT, 0, 10);
                    }
                }
                return;
            }
            if (type == ClickType.RIGHT_CLICK && player.isSneaking()) {
                final EarthSmash grabbedSmash2 = this.aimingAtSmashCheck(player, State.GRABBED);
                if (grabbedSmash2 != null) {
                    player.teleport(grabbedSmash2.location.clone().add(0.0, 2.0, 0.0));
                    grabbedSmash2.state = State.FLYING;
                    grabbedSmash2.player = player;
                    grabbedSmash2.setFields();
                    grabbedSmash2.flightStartTime = System.currentTimeMillis();
                }
            }
        }
    }
    
    public static Material selectMaterial(final Material mat) {
        if (mat == Material.SAND) {
            return Material.SANDSTONE;
        }
        if (mat == Material.GRAVEL) {
            return Material.STONE;
        }
        return mat;
    }
    
    private static EarthSmash flyingInSmashCheck(final Player player) {
        for (final EarthSmash smash : CoreAbility.getAbilities(EarthSmash.class)) {
            if (!smash.allowFlight) {
                continue;
            }
            if (smash.state == State.LIFTED && smash.location.getWorld().equals(player.getWorld()) && smash.location.clone().add(0.0, 2.0, 0.0).distanceSquared(player.getLocation()) <= Math.pow(smash.flightDetectionRadius, 2.0)) {
                return smash;
            }
        }
        return null;
    }
    
    public void setFields() {
        final BendingPlayer bPlayer = BendingPlayer.getBendingPlayer(this.player);
        this.shootAnimationInterval = CoreAbility.getConfig().getLong("Abilities.Earth.EarthSmash.ShootAnimationInterval");
        this.flightAnimationInterval = CoreAbility.getConfig().getLong("Abilities.Earth.EarthSmash.FlightAnimationInterval");
        this.liftAnimationInterval = CoreAbility.getConfig().getLong("Abilities.Earth.EarthSmash.LiftAnimationInterval");
        this.grabDetectionRadius = CoreAbility.getConfig().getDouble("Abilities.Earth.EarthSmash.GrabDetectionRadius");
        this.flightDetectionRadius = CoreAbility.getConfig().getDouble("Abilities.Earth.EarthSmash.FlightDetectionRadius");
        this.allowGrab = CoreAbility.getConfig().getBoolean("Abilities.Earth.EarthSmash.AllowGrab");
        this.allowFlight = CoreAbility.getConfig().getBoolean("Abilities.Earth.EarthSmash.AllowFlight");
        this.selectRange = CoreAbility.getConfig().getDouble("Abilities.Earth.EarthSmash.SelectRange");
        this.grabRange = CoreAbility.getConfig().getDouble("Abilities.Earth.EarthSmash.GrabRange");
        this.shootRange = CoreAbility.getConfig().getDouble("Abilities.Earth.EarthSmash.ShootRange");
        this.damage = CoreAbility.getConfig().getDouble("Abilities.Earth.EarthSmash.Damage");
        this.knockback = CoreAbility.getConfig().getDouble("Abilities.Earth.EarthSmash.Knockback");
        this.knockup = CoreAbility.getConfig().getDouble("Abilities.Earth.EarthSmash.Knockup");
        this.flightSpeed = CoreAbility.getConfig().getDouble("Abilities.Earth.EarthSmash.FlightSpeed");
        this.chargeTime = CoreAbility.getConfig().getLong("Abilities.Earth.EarthSmash.ChargeTime");
        this.cooldown = CoreAbility.getConfig().getLong("Abilities.Earth.EarthSmash.Cooldown");
        this.flightRemoveTimer = CoreAbility.getConfig().getLong("Abilities.Earth.EarthSmash.FlightTimer");
        this.removeTimer = CoreAbility.getConfig().getLong("Abilities.Earth.EarthSmash.RemoveTimer");
        if (bPlayer.isAvatarState()) {
            this.selectRange = CoreAbility.getConfig().getDouble("Abilities.Avatar.AvatarState.Earth.EarthSmash.SelectRange");
            this.grabRange = CoreAbility.getConfig().getDouble("Abilities.Avatar.AvatarState.Earth.EarthSmash.GrabRange");
            this.chargeTime = CoreAbility.getConfig().getLong("Abilities.Avatar.AvatarState.Earth.EarthSmash.ChargeTime");
            this.cooldown = CoreAbility.getConfig().getLong("Abilities.Avatar.AvatarState.Earth.EarthSmash.Cooldown");
            this.damage = CoreAbility.getConfig().getDouble("Abilities.Avatar.AvatarState.Earth.EarthSmash.Damage");
            this.knockback = CoreAbility.getConfig().getDouble("Abilities.Avatar.AvatarState.Earth.EarthSmash.Knockback");
            this.flightSpeed = CoreAbility.getConfig().getDouble("Abilities.Avatar.AvatarState.Earth.EarthSmash.FlightSpeed");
            this.flightRemoveTimer = CoreAbility.getConfig().getLong("Abilities.Avatar.AvatarState.Earth.EarthSmash.FlightTimer");
            this.shootRange = CoreAbility.getConfig().getDouble("Abilities.Avatar.AvatarState.Earth.EarthSmash.ShootRange");
        }
    }
    
    @Override
    public void progress() {
        ++this.progressCounter;
        if (this.state == State.LIFTED && this.removeTimer > 0L && System.currentTimeMillis() - this.getStartTime() > this.removeTimer) {
            this.remove();
            return;
        }
        if (this.state == State.START) {
            if (!this.bPlayer.canBend(this)) {
                this.remove();
                return;
            }
        }
        else if ((this.state == State.START || this.state == State.FLYING || this.state == State.GRABBED) && !this.bPlayer.canBendIgnoreCooldowns(this)) {
            this.remove();
            return;
        }
        if (this.state == State.START && this.progressCounter > 1) {
            if (!this.player.isSneaking()) {
                if (System.currentTimeMillis() - this.getStartTime() < this.chargeTime) {
                    this.remove();
                    return;
                }
                this.origin = this.getEarthSourceBlock(this.selectRange);
                if (this.origin == null) {
                    this.remove();
                    return;
                }
                this.bPlayer.addCooldown(this);
                this.location = this.origin.getLocation();
                this.state = State.LIFTING;
            }
            else if (System.currentTimeMillis() - this.getStartTime() > this.chargeTime) {
                final Location tempLoc = this.player.getEyeLocation().add(this.player.getEyeLocation().getDirection().normalize().multiply(1.2));
                tempLoc.add(0.0, 0.3, 0.0);
                ParticleEffect.SMOKE.display(tempLoc, 0.3f, 0.1f, 0.3f, 0.0f, 4);
            }
        }
        else if (this.state == State.LIFTING) {
            if (System.currentTimeMillis() - this.delay >= this.liftAnimationInterval) {
                this.delay = System.currentTimeMillis();
                this.animateLift();
            }
        }
        else if (this.state == State.GRABBED) {
            if (this.player.isSneaking()) {
                this.revert();
                final Location oldLoc = this.location.clone();
                this.location = this.player.getEyeLocation().add(this.player.getEyeLocation().getDirection().normalize().multiply(this.grabbedDistance));
                for (final Block block : this.getBlocks()) {
                    if (block.getType() != Material.AIR && !this.isTransparent(block)) {
                        this.location = oldLoc;
                        break;
                    }
                }
                this.draw();
                return;
            }
            this.state = State.LIFTED;
        }
        else {
            if (this.state == State.SHOT) {
                if (System.currentTimeMillis() - this.delay >= this.shootAnimationInterval) {
                    this.delay = System.currentTimeMillis();
                    if (GeneralMethods.isRegionProtectedFromBuild(this, this.location)) {
                        this.remove();
                        return;
                    }
                    this.revert();
                    this.location.add(GeneralMethods.getDirection(this.location, this.destination).normalize().multiply(1));
                    if (this.location.distanceSquared(this.destination) < 4.0) {
                        this.remove();
                        return;
                    }
                    int badBlocksFound = 0;
                    for (final Block block : this.getBlocks()) {
                        if (block.getType() != Material.AIR && (!this.isTransparent(block) || block.getType() == Material.WATER)) {
                            ++badBlocksFound;
                        }
                    }
                    if (badBlocksFound > this.maxBlocksToPassThrough) {
                        this.remove();
                        return;
                    }
                    this.shootingCollisionDetection();
                    this.draw();
                    this.smashToSmashCollisionDetection();
                }
                return;
            }
            if (this.state == State.FLYING) {
                if (!this.player.isSneaking()) {
                    this.remove();
                    return;
                }
                if (System.currentTimeMillis() - this.delay >= this.flightAnimationInterval) {
                    this.delay = System.currentTimeMillis();
                    if (GeneralMethods.isRegionProtectedFromBuild(this, this.location)) {
                        this.remove();
                        return;
                    }
                    this.revert();
                    this.destination = this.player.getEyeLocation().clone().add(this.player.getEyeLocation().getDirection().normalize().multiply(this.shootRange));
                    final Vector direction = GeneralMethods.getDirection(this.location, this.destination).normalize();
                    final List<Entity> entities = GeneralMethods.getEntitiesAroundPoint(this.location.clone().add(0.0, 2.0, 0.0), this.flightDetectionRadius);
                    if (entities.size() == 0) {
                        this.remove();
                        return;
                    }
                    for (final Entity entity : entities) {
                        entity.setVelocity(direction.clone().multiply(this.flightSpeed));
                    }
                    if (direction.getY() < -0.35) {
                        this.location = this.player.getLocation().clone().add(0.0, -3.2, 0.0);
                    }
                    else if (direction.getY() > 0.35) {
                        this.location = this.player.getLocation().clone().add(0.0, -1.7, 0.0);
                    }
                    else {
                        this.location = this.player.getLocation().clone().add(0.0, -2.2, 0.0);
                    }
                    this.draw();
                }
                if (System.currentTimeMillis() - this.flightStartTime > this.flightRemoveTimer) {
                    this.remove();
                }
            }
        }
    }
    
    public void animateLift() {
        if (this.animationCounter < 4) {
            this.revert();
            this.location.add(0.0, 1.0, 0.0);
            if (this.animationCounter == 0) {
                int totalBendableBlocks = 0;
                for (int x = -1; x <= 1; ++x) {
                    for (int y = -2; y <= -1; ++y) {
                        for (int z = -1; z <= 1; ++z) {
                            final Block block = this.location.clone().add((double)x, (double)y, (double)z).getBlock();
                            if (GeneralMethods.isRegionProtectedFromBuild(this, block.getLocation())) {
                                this.remove();
                                return;
                            }
                            if (this.isEarthbendable(block)) {
                                ++totalBendableBlocks;
                            }
                        }
                    }
                }
                if (totalBendableBlocks < this.requiredBendableBlocks) {
                    this.remove();
                    return;
                }
                for (int y2 = 0; y2 <= 3; ++y2) {
                    final Block tempBlock = this.location.clone().add(0.0, (double)y2, 0.0).getBlock();
                    if (!this.isTransparent(tempBlock) && tempBlock.getType() != Material.AIR) {
                        this.remove();
                        return;
                    }
                }
                final Location tempLoc = this.location.clone().add(0.0, -2.0, 0.0);
                for (int x2 = -1; x2 <= 1; ++x2) {
                    for (int y3 = -1; y3 <= 1; ++y3) {
                        for (int z2 = -1; z2 <= 1; ++z2) {
                            if ((Math.abs(x2) + Math.abs(y3) + Math.abs(z2)) % 2 == 0) {
                                final Block block2 = tempLoc.clone().add((double)x2, (double)y3, (double)z2).getBlock();
                                this.currentBlocks.add(new BlockRepresenter(x2, y3, z2, this.selectMaterialForRepresenter(block2.getType()), block2.getData()));
                            }
                        }
                    }
                }
                for (int x2 = -1; x2 <= 1; ++x2) {
                    for (int z = -1; z <= 1; ++z) {
                        if ((Math.abs(x2) + Math.abs(z)) % 2 == 1) {
                            final Block block = this.location.clone().add((double)x2, -2.0, (double)z).getBlock();
                            if (this.isEarthbendable(block)) {
                                EarthAbility.addTempAirBlock(block);
                            }
                        }
                        final Block block = this.location.clone().add((double)x2, -1.0, (double)z).getBlock();
                        if (this.isEarthbendable(block)) {
                            EarthAbility.addTempAirBlock(block);
                        }
                    }
                }
                this.location.add(0.0, -1.0, 0.0);
            }
            final List<Entity> entities = GeneralMethods.getEntitiesAroundPoint(this.location, 2.5);
            for (final Entity entity : entities) {
                final Vector velocity = entity.getVelocity();
                entity.setVelocity(velocity.add(new Vector(0.0, 0.36, 0.0)));
            }
            this.location.getWorld().playEffect(this.location, Effect.GHAST_SHOOT, 0, 7);
            this.draw();
        }
        else {
            this.state = State.LIFTED;
        }
        ++this.animationCounter;
    }
    
    public void draw() {
        if (this.currentBlocks.size() == 0) {
            this.remove();
            return;
        }
        for (final BlockRepresenter blockRep : this.currentBlocks) {
            final Block block = this.location.clone().add((double)blockRep.getX(), (double)blockRep.getY(), (double)blockRep.getZ()).getBlock();
            if (block.getType().equals((Object)Material.SAND) || block.getType().equals((Object)Material.GRAVEL)) {}
            if (this.player != null && this.isTransparent(block)) {
                this.affectedBlocks.add(TempBlockManager.createTempBlock(block, blockRep.getType()));
                EarthAbility.getPreventEarthbendingBlocks().add(block);
            }
        }
    }
    
    public void revert() {
        this.checkRemainingBlocks();
        for (int i = 0; i < this.affectedBlocks.size(); --i, ++i) {
            final TempBlock tblock = this.affectedBlocks.get(i);
            EarthAbility.getPreventEarthbendingBlocks().remove(tblock.getBlock());
            tblock.revertBlock();
            this.affectedBlocks.remove(i);
        }
    }
    
    public void checkRemainingBlocks() {
        for (int i = 0; i < this.currentBlocks.size(); ++i) {
            final BlockRepresenter brep = this.currentBlocks.get(i);
            final Block block = this.location.clone().add((double)brep.getX(), (double)brep.getY(), (double)brep.getZ()).getBlock();
            if (block.getType() != brep.getType() && block.getType() != Material.GRASS && block.getType() != Material.COBBLESTONE) {
                this.currentBlocks.remove(i);
                --i;
            }
        }
    }
    
    @Override
    public void remove() {
        super.remove();
        this.state = State.REMOVED;
        this.revert();
    }
    
    public List<Block> getBlocks() {
        final List<Block> blocks = new ArrayList<Block>();
        for (int x = -1; x <= 1; ++x) {
            for (int y = -1; y <= 1; ++y) {
                for (int z = -1; z <= 1; ++z) {
                    if ((Math.abs(x) + Math.abs(y) + Math.abs(z)) % 2 == 0 && this.location != null) {
                        blocks.add(this.location.getWorld().getBlockAt(this.location.clone().add((double)x, (double)y, (double)z)));
                    }
                }
            }
        }
        return blocks;
    }
    
    public List<Block> getBlocksIncludingInner() {
        final List<Block> blocks = new ArrayList<Block>();
        for (int x = -1; x <= 1; ++x) {
            for (int y = -1; y <= 1; ++y) {
                for (int z = -1; z <= 1; ++z) {
                    if (this.location != null) {
                        blocks.add(this.location.getWorld().getBlockAt(this.location.clone().add((double)x, (double)y, (double)z)));
                    }
                }
            }
        }
        return blocks;
    }
    
    public Material selectMaterialForRepresenter(final Material mat) {
        final Material tempMat = selectMaterial(mat);
        final MaterialData materialData = new MaterialData(tempMat);
        final Random rand = new Random();
        if (EarthAbility.isEarthbendable(materialData, true, true, true) || this.isMetalbendable(materialData)) {
            return tempMat;
        }
        if (this.currentBlocks.size() < 1) {
            return Material.DIRT;
        }
        return this.currentBlocks.get(rand.nextInt(this.currentBlocks.size())).getType();
    }
    
    private EarthSmash aimingAtSmashCheck(final Player player, final State reqState) {
        if (!this.allowGrab) {
            return null;
        }
        final List<Block> blocks = GeneralMethods.getBlocksAroundPoint(GeneralMethods.getTargetedLocation(player, this.grabRange, ElementalAbility.getTransparentMaterials()), 1.0);
        for (final EarthSmash smash : CoreAbility.getAbilities(EarthSmash.class)) {
            if (reqState == null || smash.state == reqState) {
                for (final Block block : blocks) {
                    if (block != null) {
                        if (smash.getLocation() == null) {
                            continue;
                        }
                        if (block.getLocation().getWorld() == smash.location.getWorld() && block.getLocation().distanceSquared(smash.location) <= Math.pow(this.grabDetectionRadius, 2.0)) {
                            return smash;
                        }
                        continue;
                    }
                }
            }
        }
        return null;
    }
    
    public void shootingCollisionDetection() {
        final List<Entity> entities = GeneralMethods.getEntitiesAroundPoint(this.location, this.flightDetectionRadius);
        for (final Entity entity : entities) {
            if (entity instanceof LivingEntity && entity != this.player && !this.affectedEntities.contains(entity)) {
                this.affectedEntities.add(entity);
                final double damage = this.currentBlocks.size() / 13.0 * this.damage;
                DamageHandler.damageEntity(entity, damage, this);
                final Vector travelVec = GeneralMethods.getDirection(this.location, entity.getLocation());
                entity.setVelocity(travelVec.setY(this.knockup).normalize().multiply(this.knockback));
            }
        }
    }
    
    public void smashToSmashCollisionDetection() {
        for (final EarthSmash smash : CoreAbility.getAbilities(EarthSmash.class)) {
            if (smash.location != null && smash != this && smash.location.getWorld() == this.location.getWorld() && smash.location.distanceSquared(this.location) < Math.pow(this.flightDetectionRadius, 2.0)) {
                smash.remove();
                this.remove();
            }
        }
    }
    
    @Override
    public String getName() {
        return "EarthSmash";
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
    public List<Location> getLocations() {
        final ArrayList<Location> locations = new ArrayList<Location>();
        for (final TempBlock tblock : this.affectedBlocks) {
            locations.add(tblock.getLocation());
        }
        return locations;
    }
    
    public boolean isAllowGrab() {
        return this.allowGrab;
    }
    
    public void setAllowGrab(final boolean allowGrab) {
        this.allowGrab = allowGrab;
    }
    
    public boolean isAllowFlight() {
        return this.allowFlight;
    }
    
    public void setAllowFlight(final boolean allowFlight) {
        this.allowFlight = allowFlight;
    }
    
    public int getAnimationCounter() {
        return this.animationCounter;
    }
    
    public void setAnimationCounter(final int animationCounter) {
        this.animationCounter = animationCounter;
    }
    
    public int getProgressCounter() {
        return this.progressCounter;
    }
    
    public void setProgressCounter(final int progressCounter) {
        this.progressCounter = progressCounter;
    }
    
    public int getRequiredBendableBlocks() {
        return this.requiredBendableBlocks;
    }
    
    public void setRequiredBendableBlocks(final int requiredBendableBlocks) {
        this.requiredBendableBlocks = requiredBendableBlocks;
    }
    
    public int getMaxBlocksToPassThrough() {
        return this.maxBlocksToPassThrough;
    }
    
    public void setMaxBlocksToPassThrough(final int maxBlocksToPassThrough) {
        this.maxBlocksToPassThrough = maxBlocksToPassThrough;
    }
    
    public long getDelay() {
        return this.delay;
    }
    
    public void setDelay(final long delay) {
        this.delay = delay;
    }
    
    public long getChargeTime() {
        return this.chargeTime;
    }
    
    public void setChargeTime(final long chargeTime) {
        this.chargeTime = chargeTime;
    }
    
    public long getRemoveTimer() {
        return this.removeTimer;
    }
    
    public void setRemoveTimer(final long removeTimer) {
        this.removeTimer = removeTimer;
    }
    
    public long getFlightRemoveTimer() {
        return this.flightRemoveTimer;
    }
    
    public void setFlightRemoveTimer(final long flightRemoveTimer) {
        this.flightRemoveTimer = flightRemoveTimer;
    }
    
    public long getFlightStartTime() {
        return this.flightStartTime;
    }
    
    public void setFlightStartTime(final long flightStartTime) {
        this.flightStartTime = flightStartTime;
    }
    
    public long getShootAnimationInterval() {
        return this.shootAnimationInterval;
    }
    
    public void setShootAnimationInterval(final long shootAnimationInterval) {
        this.shootAnimationInterval = shootAnimationInterval;
    }
    
    public long getFlightAnimationInterval() {
        return this.flightAnimationInterval;
    }
    
    public void setFlightAnimationInterval(final long flightAnimationInterval) {
        this.flightAnimationInterval = flightAnimationInterval;
    }
    
    public long getLiftAnimationInterval() {
        return this.liftAnimationInterval;
    }
    
    public void setLiftAnimationInterval(final long liftAnimationInterval) {
        this.liftAnimationInterval = liftAnimationInterval;
    }
    
    public double getGrabRange() {
        return this.grabRange;
    }
    
    public void setGrabRange(final double grabRange) {
        this.grabRange = grabRange;
    }
    
    public double getSelectRange() {
        return this.selectRange;
    }
    
    public void setSelectRange(final double selectRange) {
        this.selectRange = selectRange;
    }
    
    public double getShootRange() {
        return this.shootRange;
    }
    
    public void setShootRange(final double shootRange) {
        this.shootRange = shootRange;
    }
    
    public double getDamage() {
        return this.damage;
    }
    
    public void setDamage(final double damage) {
        this.damage = damage;
    }
    
    public double getKnockback() {
        return this.knockback;
    }
    
    public void setKnockback(final double knockback) {
        this.knockback = knockback;
    }
    
    public double getKnockup() {
        return this.knockup;
    }
    
    public void setKnockup(final double knockup) {
        this.knockup = knockup;
    }
    
    public double getFlightSpeed() {
        return this.flightSpeed;
    }
    
    public void setFlightSpeed(final double flightSpeed) {
        this.flightSpeed = flightSpeed;
    }
    
    public double getGrabbedDistance() {
        return this.grabbedDistance;
    }
    
    public void setGrabbedDistance(final double grabbedDistance) {
        this.grabbedDistance = grabbedDistance;
    }
    
    public double getGrabDetectionRadius() {
        return this.grabDetectionRadius;
    }
    
    public void setGrabDetectionRadius(final double grabDetectionRadius) {
        this.grabDetectionRadius = grabDetectionRadius;
    }
    
    public double getFlightDetectionRadius() {
        return this.flightDetectionRadius;
    }
    
    public void setFlightDetectionRadius(final double flightDetectionRadius) {
        this.flightDetectionRadius = flightDetectionRadius;
    }
    
    public State getState() {
        return this.state;
    }
    
    public void setState(final State state) {
        this.state = state;
    }
    
    public Block getOrigin() {
        return this.origin;
    }
    
    public void setOrigin(final Block origin) {
        this.origin = origin;
    }
    
    public Location getDestination() {
        return this.destination;
    }
    
    public void setDestination(final Location destination) {
        this.destination = destination;
    }
    
    public ArrayList<Entity> getAffectedEntities() {
        return this.affectedEntities;
    }
    
    public ArrayList<BlockRepresenter> getCurrentBlocks() {
        return this.currentBlocks;
    }
    
    public ArrayList<TempBlock> getAffectedBlocks() {
        return this.affectedBlocks;
    }
    
    public enum State
    {
        START, 
        LIFTING, 
        LIFTED, 
        GRABBED, 
        SHOT, 
        FLYING, 
        REMOVED;
    }
    
    public class BlockRepresenter
    {
        private int x;
        private int y;
        private int z;
        private Material type;
        private byte data;
        
        public BlockRepresenter(final int x, final int y, final int z, final Material type, final byte data) {
            this.x = x;
            this.y = y;
            this.z = z;
            this.type = type;
            this.data = data;
        }
        
        public int getX() {
            return this.x;
        }
        
        public void setX(final int x) {
            this.x = x;
        }
        
        public int getY() {
            return this.y;
        }
        
        public void setY(final int y) {
            this.y = y;
        }
        
        public int getZ() {
            return this.z;
        }
        
        public void setZ(final int z) {
            this.z = z;
        }
        
        public Material getType() {
            return this.type;
        }
        
        public void setType(final Material type) {
            this.type = type;
        }
        
        public byte getData() {
            return this.data;
        }
        
        public void setData(final byte data) {
            this.data = data;
        }
        
        @Override
        public String toString() {
            return this.x + ", " + this.y + ", " + this.z + ", " + this.type.toString();
        }
    }
    
    public class Pair<F, S>
    {
        private F first;
        private S second;
        
        public Pair(final F first, final S second) {
            this.first = first;
            this.second = second;
        }
        
        public F getFirst() {
            return this.first;
        }
        
        public void setFirst(final F first) {
            this.first = first;
        }
        
        public S getSecond() {
            return this.second;
        }
        
        public void setSecond(final S second) {
            this.second = second;
        }
    }
}
