// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.airbending;

import java.util.concurrent.ConcurrentHashMap;
import ru.elementcraft.commons.__libraries__.nbtapi.iface.ReadWriteNBT;
import lombok.Generated;
import com.projectkorra.projectkorra.ability.ElementalAbility;
import org.bukkit.material.Door;
import java.util.Collection;
import com.projectkorra.projectkorra.util.TempBlockManager;
import com.projectkorra.projectkorra.earthbending.lava.LavaFlow;
import org.bukkit.plugin.Plugin;
import org.bukkit.block.BlockState;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.material.Button;
import org.bukkit.material.Lever;
import org.bukkit.block.BlockFace;
import java.util.Arrays;
import com.projectkorra.projectkorra.util.DamageHandler;
import org.bukkit.entity.LivingEntity;
import org.bukkit.Effect;
import com.projectkorra.projectkorra.ProjectKorra;
import com.projectkorra.projectkorra.object.HorizontalVelocityTracker;
import com.projectkorra.projectkorra.command.Commands;
import ru.elementcraft.commons.__libraries__.nbtapi.NBT;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.EntityDamageEvent;
import java.util.Iterator;
import com.projectkorra.projectkorra.BendingPlayer;
import com.projectkorra.projectkorra.ability.CoreAbility;
import org.bukkit.Material;
import com.projectkorra.projectkorra.GeneralMethods;
import com.projectkorra.projectkorra.ability.Ability;
import java.util.HashSet;
import java.util.Set;
import org.bukkit.entity.Entity;
import org.bukkit.block.Block;
import java.util.ArrayList;
import java.util.Random;
import org.bukkit.util.Vector;
import com.projectkorra.projectkorra.attribute.Attribute;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import java.util.Map;
import com.projectkorra.projectkorra.ability.AirAbility;

public class AirBlast extends AirAbility
{
    private static final int MAX_TICKS = 10000;
    private static final Map<Player, Location> ORIGINS;
    private boolean canFlickLevers;
    private boolean canOpenDoors;
    private boolean canPressButtons;
    private boolean canCoolLava;
    private boolean isFromOtherOrigin;
    private boolean showParticles;
    private int ticks;
    private int particles;
    @Attribute("Cooldown")
    private long cooldown;
    private double speedFactor;
    @Attribute("Range")
    private double range;
    @Attribute("Power")
    private double pushFactor;
    @Attribute("Power")
    private double pushFactorForOthers;
    @Attribute("Damage")
    private double damage;
    @Attribute("Speed")
    private double speed;
    @Attribute("Radius")
    private double radius;
    private Location location;
    private Location origin;
    private Vector direction;
    private AirBurst source;
    private Random random;
    private ArrayList<Block> affectedLevers;
    private ArrayList<Entity> affectedEntities;
    Set<Player> flying;
    
    public AirBlast(final Player player) {
        super(player);
        this.flying = new HashSet<Player>();
        if (this.bPlayer.isOnCooldown(this)) {
            return;
        }
        if (player.getEyeLocation().getBlock().isLiquid()) {
            return;
        }
        this.setFields();
        if (AirBlast.ORIGINS.containsKey(player)) {
            final Entity entity = GeneralMethods.getTargetedEntity(player, this.range);
            this.isFromOtherOrigin = true;
            this.origin = AirBlast.ORIGINS.get(player);
            AirBlast.ORIGINS.remove(player);
            if (entity != null) {
                this.direction = GeneralMethods.getDirection(this.origin, entity.getLocation()).normalize();
            }
            else {
                this.direction = GeneralMethods.getDirection(this.origin, GeneralMethods.getTargetedLocation(player, this.range, new Material[0])).normalize();
            }
        }
        else {
            this.origin = player.getEyeLocation();
            this.direction = player.getEyeLocation().getDirection().normalize();
        }
        this.location = this.origin.clone();
        this.bPlayer.addCooldown(this);
        this.start();
    }
    
    public AirBlast(final Player player, final Location location, final Vector direction, final double modifiedPushFactor, final AirBurst burst) {
        super(player);
        this.flying = new HashSet<Player>();
        if (location.getBlock().isLiquid()) {
            return;
        }
        this.source = burst;
        this.origin = location.clone();
        this.direction = direction.clone();
        this.location = location.clone();
        this.setFields();
        this.affectedLevers = new ArrayList<Block>();
        this.affectedEntities = new ArrayList<Entity>();
        this.canOpenDoors = false;
        this.canPressButtons = false;
        this.canFlickLevers = false;
        if (this.bPlayer.isAvatarState()) {
            this.pushFactor = CoreAbility.getConfig().getDouble("Abilities.Avatar.AvatarState.Air.AirBlast.Push.Self");
            this.pushFactorForOthers = CoreAbility.getConfig().getDouble("Abilities.Avatar.AvatarState.Air.AirBlast.Push.Entities");
        }
        this.pushFactor *= modifiedPushFactor;
        this.start();
    }
    
    private static void playOriginEffect(final Player player) {
        if (!AirBlast.ORIGINS.containsKey(player)) {
            return;
        }
        final Location origin = AirBlast.ORIGINS.get(player);
        final BendingPlayer bPlayer = BendingPlayer.getBendingPlayer(player);
        if (bPlayer == null || player.isDead() || !player.isOnline()) {
            return;
        }
        if (!origin.getWorld().equals(player.getWorld())) {
            AirBlast.ORIGINS.remove(player);
            return;
        }
        if (!bPlayer.canBendIgnoreCooldowns(CoreAbility.getAbility("AirBlast"))) {
            AirBlast.ORIGINS.remove(player);
            return;
        }
        if (origin.distanceSquared(player.getEyeLocation()) > getSelectRange() * getSelectRange()) {
            AirBlast.ORIGINS.remove(player);
            return;
        }
        AirAbility.playAirbendingParticles(origin, getSelectParticles());
    }
    
    public static void progressOrigins() {
        for (final Player player : AirBlast.ORIGINS.keySet()) {
            playOriginEffect(player);
        }
    }
    
    @Deprecated
    public static boolean removeAirBlastsAroundPoint(final Location location, final double radius) {
        boolean removed = false;
        for (final AirBlast airBlast : CoreAbility.getAbilities(AirBlast.class)) {
            final Location airBlastlocation = airBlast.location;
            if (location.getWorld() == airBlastlocation.getWorld()) {
                if (location.distanceSquared(airBlastlocation) <= radius * radius) {
                    airBlast.remove();
                }
                removed = true;
            }
        }
        return removed;
    }
    
    public static int getSelectParticles() {
        return CoreAbility.getConfig().getInt("Abilities.Air.AirBlast.SelectParticles");
    }
    
    public static double getSelectRange() {
        return CoreAbility.getConfig().getInt("Abilities.Air.AirBlast.SelectRange");
    }
    
    private void setFields() {
        this.particles = CoreAbility.getConfig().getInt("Abilities.Air.AirBlast.Particles");
        this.cooldown = CoreAbility.getConfig().getLong("Abilities.Air.AirBlast.Cooldown");
        this.range = CoreAbility.getConfig().getDouble("Abilities.Air.AirBlast.Range");
        this.speed = CoreAbility.getConfig().getDouble("Abilities.Air.AirBlast.Speed");
        this.range = CoreAbility.getConfig().getDouble("Abilities.Air.AirBlast.Range");
        this.radius = CoreAbility.getConfig().getDouble("Abilities.Air.AirBlast.Radius");
        this.pushFactor = CoreAbility.getConfig().getDouble("Abilities.Air.AirBlast.Push.Entities");
        this.pushFactorForOthers = CoreAbility.getConfig().getDouble("Abilities.Air.AirBlast.Push.Self");
        this.canFlickLevers = CoreAbility.getConfig().getBoolean("Abilities.Air.AirBlast.CanFlickLevers");
        this.canOpenDoors = CoreAbility.getConfig().getBoolean("Abilities.Air.AirBlast.CanOpenDoors");
        this.canPressButtons = CoreAbility.getConfig().getBoolean("Abilities.Air.AirBlast.CanPressButtons");
        this.canCoolLava = CoreAbility.getConfig().getBoolean("Abilities.Air.AirBlast.CanCoolLava");
        this.isFromOtherOrigin = false;
        this.showParticles = true;
        this.random = new Random();
        this.affectedLevers = new ArrayList<Block>();
        this.affectedEntities = new ArrayList<Entity>();
    }
    
    private void advanceLocation() {
        if (this.showParticles) {
            AirAbility.playAirbendingParticles(this.location, this.particles, 0.275f, 0.275f, 0.275f);
        }
        if (this.random.nextInt(4) == 0) {
            AirAbility.playAirbendingSound(this.location);
        }
        if (GeneralMethods.checkDiagonalWall(this.location, this.direction)) {
            this.remove();
            return;
        }
        this.location = this.location.add(this.direction.clone().multiply(this.speedFactor));
    }
    
    private void affect(final Entity entity) {
        if (entity != this.player && !new EntityDamageByEntityEvent((Entity)this.player, entity, EntityDamageEvent.DamageCause.CUSTOM, 1.0).callEvent()) {
            return;
        }
        final boolean isUser = entity.getUniqueId() == this.player.getUniqueId();
        if (entity instanceof final Player player) {
            NBT.modifyPersistentData((Entity)player, readWriteNBT -> {
                final Long isFlyingAllowedByAirBlast = (Long)readWriteNBT.getOrDefault("isFlyingAllowedByAirBlast", (Object)0L);
                if (isFlyingAllowedByAirBlast + 500L < System.currentTimeMillis()) {
                    readWriteNBT.setLong("isFlyingAllowedByAirBlast", Long.valueOf(System.currentTimeMillis()));
                    this.flying.add(player);
                    player.setAllowFlight(true);
                    player.setFlying(false);
                }
                return;
            });
        }
        if (!isUser || this.isFromOtherOrigin) {
            this.pushFactor = this.pushFactorForOthers;
            final Vector velocity = entity.getVelocity();
            final double max = this.speed / this.speedFactor;
            double factor = this.pushFactor;
            final Vector push = this.direction.clone();
            if (Math.abs(push.getY()) > max && !isUser) {
                if (push.getY() < 0.0) {
                    push.setY(-max);
                }
                else {
                    push.setY(max);
                }
            }
            if (this.location.getWorld().equals(this.origin.getWorld())) {
                factor *= 1.0 - this.location.distance(this.origin) / (2.0 * this.range);
            }
            if (isUser && GeneralMethods.isSolid(this.player.getLocation().add(0.0, -0.5, 0.0).getBlock())) {
                factor *= 0.5;
            }
            final double comp = velocity.dot(push.clone().normalize());
            if (comp > factor) {
                velocity.multiply(0.5);
                velocity.add(push.clone().normalize().multiply(velocity.clone().dot(push.clone().normalize())));
            }
            else if (comp + factor * 0.5 > factor) {
                velocity.add(push.clone().multiply(factor - comp));
            }
            else {
                velocity.add(push.clone().multiply(factor * 0.5));
            }
            if (entity instanceof Player && Commands.invincible.contains(entity.getName())) {
                return;
            }
            if (Double.isNaN(velocity.length())) {
                return;
            }
            GeneralMethods.setVelocity(entity, velocity);
            if (this.source != null) {
                new HorizontalVelocityTracker(entity, this.player, 200L, this.source);
            }
            else {
                new HorizontalVelocityTracker(entity, this.player, 200L, this);
            }
            if (!isUser && entity instanceof Player) {
                ProjectKorra.flightHandler.createInstance((Player)entity, this.player, 1000L, this.getName());
            }
            if (entity.getFireTicks() > 0) {
                entity.getWorld().playEffect(entity.getLocation(), Effect.EXTINGUISH, 0);
            }
            entity.setFireTicks(0);
            AirAbility.breakBreathbendingHold(entity);
            if (this.source != null && this.damage > 0.0 && entity instanceof LivingEntity && !entity.equals(this.player) && !this.affectedEntities.contains(entity)) {
                DamageHandler.damageEntity(entity, this.damage, this.source);
                this.affectedEntities.add(entity);
            }
            else if (this.source == null && this.damage > 0.0 && entity instanceof LivingEntity && !entity.equals(this.player) && !this.affectedEntities.contains(entity)) {
                DamageHandler.damageEntity(entity, this.damage, this);
                this.affectedEntities.add(entity);
            }
        }
    }
    
    @Override
    public void progress() {
        if (this.player.isDead() || !this.player.isOnline()) {
            this.remove();
            return;
        }
        if (GeneralMethods.isRegionProtectedFromBuild(this, this.location)) {
            this.remove();
            return;
        }
        this.speedFactor = this.speed * (ProjectKorra.time_step / 1000.0);
        ++this.ticks;
        if (this.ticks > 10000) {
            this.remove();
            return;
        }
        Block block = this.location.getBlock();
        for (final Block testblock : GeneralMethods.getBlocksAroundPoint(this.location, this.radius)) {
            if (testblock.getType() == Material.FIRE) {
                testblock.setType(Material.AIR);
                testblock.getWorld().playEffect(testblock.getLocation(), Effect.EXTINGUISH, 0);
            }
            if (GeneralMethods.isRegionProtectedFromBuild(this, block.getLocation())) {
                continue;
            }
            final Material[] doorTypes = { Material.OAK_DOOR, Material.SPRUCE_DOOR, Material.BIRCH_DOOR, Material.JUNGLE_DOOR, Material.ACACIA_DOOR, Material.DARK_OAK_DOOR, Material.OAK_TRAPDOOR };
            if (Arrays.asList(doorTypes).contains(block.getType()) && !this.affectedLevers.contains(block) && this.canOpenDoors) {
                if (block.getData() >= 8 && block.getType() != Material.OAK_TRAPDOOR) {
                    block = block.getRelative(BlockFace.DOWN);
                }
                this.handleDoorMechanics(block);
            }
            if (block.getType() == Material.LEVER && !this.affectedLevers.contains(block) && this.canFlickLevers) {
                final Lever lever = new Lever(Material.LEVER, block.getData());
                lever.setPowered(!lever.isPowered());
                final Block supportBlock = block.getRelative(lever.getAttachedFace());
                if (supportBlock != null && supportBlock.getType() != Material.AIR) {
                    final BlockState initialSupportState = supportBlock.getState();
                    final BlockState supportState = supportBlock.getState();
                    supportState.setType(Material.AIR);
                    supportState.update(true, false);
                    initialSupportState.update(true);
                }
                this.affectedLevers.add(block);
            }
            else if (block.getType() == Material.STONE_BUTTON && !this.affectedLevers.contains(block) && this.canPressButtons) {
                final Button button = new Button(Material.STONE_BUTTON, block.getData());
                if (button.isPowered()) {
                    continue;
                }
                button.setPowered(!button.isPowered());
                final Block supportBlock = block.getRelative(button.getAttachedFace());
                if (supportBlock != null && supportBlock.getType() != Material.AIR) {
                    final BlockState initialSupportState = supportBlock.getState();
                    final BlockState supportState = supportBlock.getState();
                    supportState.setType(Material.AIR);
                    supportState.update(true, false);
                    initialSupportState.update(true);
                }
                final Block btBlock = block;
                new BukkitRunnable() {
                    public void run() {
                        button.setPowered(!button.isPowered());
                        final Block supportBlock = btBlock.getRelative(button.getAttachedFace());
                        if (supportBlock != null && supportBlock.getType() != Material.AIR) {
                            final BlockState initialSupportState = supportBlock.getState();
                            final BlockState supportState = supportBlock.getState();
                            supportState.setType(Material.AIR);
                            supportState.update(true, false);
                            initialSupportState.update(true);
                        }
                    }
                }.runTaskLater((Plugin)ProjectKorra.plugin, 10L);
                this.affectedLevers.add(block);
            }
            else {
                if (block.getType() != Material.OAK_BUTTON || this.affectedLevers.contains(block) || !this.canPressButtons) {
                    continue;
                }
                final Button button = new Button(Material.OAK_BUTTON, block.getData());
                if (button.isPowered()) {
                    continue;
                }
                button.setPowered(!button.isPowered());
                final Block supportBlock = block.getRelative(button.getAttachedFace());
                if (supportBlock != null && supportBlock.getType() != Material.AIR) {
                    final BlockState initialSupportState = supportBlock.getState();
                    final BlockState supportState = supportBlock.getState();
                    supportState.setType(Material.AIR);
                    supportState.update(true, false);
                    initialSupportState.update(true);
                }
                final Block btBlock = block;
                new BukkitRunnable() {
                    public void run() {
                        button.setPowered(!button.isPowered());
                        final Block supportBlock = btBlock.getRelative(button.getAttachedFace());
                        if (supportBlock != null && supportBlock.getType() != Material.AIR) {
                            final BlockState initialSupportState = supportBlock.getState();
                            final BlockState supportState = supportBlock.getState();
                            supportState.setType(Material.AIR);
                            supportState.update(true, false);
                            initialSupportState.update(true);
                        }
                    }
                }.runTaskLater((Plugin)ProjectKorra.plugin, 15L);
                this.affectedLevers.add(block);
            }
        }
        if ((GeneralMethods.isSolid(block) || block.isLiquid()) && !this.affectedLevers.contains(block) && this.canCoolLava) {
            if (block.getType() == Material.LAVA) {
                if (LavaFlow.isLavaFlowBlock(block)) {
                    LavaFlow.removeBlock(block);
                }
                else if (block.getData() == 0) {
                    TempBlockManager.createTempBlock(block, Material.OBSIDIAN);
                }
                else {
                    TempBlockManager.createTempBlock(block, Material.COBBLESTONE);
                }
            }
            this.remove();
            return;
        }
        double dist = 0.0;
        if (this.location.getWorld().equals(this.origin.getWorld())) {
            dist = this.location.distance(this.origin);
        }
        if (Double.isNaN(dist) || dist > this.range) {
            this.remove();
            return;
        }
        final HashSet<Player> oldFlying = new HashSet<Player>(this.flying);
        this.flying.clear();
        for (final Entity entity : GeneralMethods.getEntitiesAroundPoint(this.location, this.radius)) {
            this.affect(entity);
        }
        oldFlying.removeAll(this.flying);
        for (final Player oldFlyingPlayer : oldFlying) {
            oldFlyingPlayer.setAllowFlight(false);
        }
        this.advanceLocation();
    }
    
    private void handleDoorMechanics(final Block block) {
        boolean tDoor = false;
        final boolean open = (block.getData() & 0x4) == 0x4;
        if (block.getType() != Material.OAK_TRAPDOOR) {
            final Door door = (Door)block.getState().getData();
            final BlockFace face = door.getFacing();
            final Vector toPlayer = GeneralMethods.getDirection(block.getLocation(), this.player.getLocation().getBlock().getLocation());
            final double[] dims = { toPlayer.getX(), toPlayer.getY(), toPlayer.getZ() };
            for (int i = 0; i < 3; ++i) {
                if (i != 1) {
                    final BlockFace bf = GeneralMethods.getBlockFaceFromValue(i, dims[i]);
                    if (bf == face) {
                        if (open) {
                            return;
                        }
                    }
                    else if (bf.getOppositeFace() == face && !open) {
                        return;
                    }
                }
            }
        }
        else {
            tDoor = true;
            if (this.origin.getY() < block.getY()) {
                if (!open) {
                    return;
                }
            }
            else if (open) {
                return;
            }
        }
        final String sound = "BLOCK_WOODEN_" + (tDoor ? "TRAP" : "") + "DOOR_" + (open ? "CLOSE" : "OPEN");
        block.getWorld().playSound(block.getLocation(), sound, 0.5f, 0.0f);
        this.affectedLevers.add(block);
    }
    
    @Override
    public String getName() {
        return "AirBlast";
    }
    
    @Override
    public Location getLocation() {
        return this.location;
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
    
    public static void setOrigin(final Player player) {
        final Location location = GeneralMethods.getTargetedLocation(player, getSelectRange(), ElementalAbility.getTransparentMaterials());
        if (location.getBlock().isLiquid() || GeneralMethods.isSolid(location.getBlock())) {
            return;
        }
        if (GeneralMethods.isRegionProtectedFromBuild(player, "AirBlast", location)) {
            return;
        }
        AirBlast.ORIGINS.put(player, location);
    }
    
    public void setOrigin(final Location origin) {
        this.origin = origin;
    }
    
    @Override
    public void remove() {
        for (final Player flying : this.flying) {
            if (flying.getAllowFlight()) {
                flying.setAllowFlight(false);
            }
        }
        super.remove();
    }
    
    @Generated
    public void setCanFlickLevers(final boolean canFlickLevers) {
        this.canFlickLevers = canFlickLevers;
    }
    
    @Generated
    public boolean isCanFlickLevers() {
        return this.canFlickLevers;
    }
    
    @Generated
    public void setCanOpenDoors(final boolean canOpenDoors) {
        this.canOpenDoors = canOpenDoors;
    }
    
    @Generated
    public boolean isCanOpenDoors() {
        return this.canOpenDoors;
    }
    
    @Generated
    public void setCanPressButtons(final boolean canPressButtons) {
        this.canPressButtons = canPressButtons;
    }
    
    @Generated
    public boolean isCanPressButtons() {
        return this.canPressButtons;
    }
    
    @Generated
    public void setCanCoolLava(final boolean canCoolLava) {
        this.canCoolLava = canCoolLava;
    }
    
    @Generated
    public boolean isCanCoolLava() {
        return this.canCoolLava;
    }
    
    @Generated
    public void setFromOtherOrigin(final boolean isFromOtherOrigin) {
        this.isFromOtherOrigin = isFromOtherOrigin;
    }
    
    @Generated
    public boolean isFromOtherOrigin() {
        return this.isFromOtherOrigin;
    }
    
    @Generated
    public void setShowParticles(final boolean showParticles) {
        this.showParticles = showParticles;
    }
    
    @Generated
    public boolean isShowParticles() {
        return this.showParticles;
    }
    
    @Generated
    public void setTicks(final int ticks) {
        this.ticks = ticks;
    }
    
    @Generated
    public int getTicks() {
        return this.ticks;
    }
    
    @Generated
    public void setParticles(final int particles) {
        this.particles = particles;
    }
    
    @Generated
    public int getParticles() {
        return this.particles;
    }
    
    @Generated
    public void setCooldown(final long cooldown) {
        this.cooldown = cooldown;
    }
    
    @Generated
    public void setSpeedFactor(final double speedFactor) {
        this.speedFactor = speedFactor;
    }
    
    @Generated
    public double getSpeedFactor() {
        return this.speedFactor;
    }
    
    @Generated
    public void setRange(final double range) {
        this.range = range;
    }
    
    @Generated
    public double getRange() {
        return this.range;
    }
    
    @Generated
    public void setPushFactor(final double pushFactor) {
        this.pushFactor = pushFactor;
    }
    
    @Generated
    public double getPushFactor() {
        return this.pushFactor;
    }
    
    @Generated
    public void setPushFactorForOthers(final double pushFactorForOthers) {
        this.pushFactorForOthers = pushFactorForOthers;
    }
    
    @Generated
    public double getPushFactorForOthers() {
        return this.pushFactorForOthers;
    }
    
    @Generated
    public void setDamage(final double damage) {
        this.damage = damage;
    }
    
    @Generated
    public double getDamage() {
        return this.damage;
    }
    
    @Generated
    public void setSpeed(final double speed) {
        this.speed = speed;
    }
    
    @Generated
    public double getSpeed() {
        return this.speed;
    }
    
    @Generated
    public void setRadius(final double radius) {
        this.radius = radius;
    }
    
    @Generated
    public double getRadius() {
        return this.radius;
    }
    
    @Generated
    public void setLocation(final Location location) {
        this.location = location;
    }
    
    @Generated
    public Location getOrigin() {
        return this.origin;
    }
    
    @Generated
    public void setDirection(final Vector direction) {
        this.direction = direction;
    }
    
    @Generated
    public Vector getDirection() {
        return this.direction;
    }
    
    @Generated
    public void setSource(final AirBurst source) {
        this.source = source;
    }
    
    @Generated
    public AirBurst getSource() {
        return this.source;
    }
    
    @Generated
    public ArrayList<Block> getAffectedLevers() {
        return this.affectedLevers;
    }
    
    @Generated
    public ArrayList<Entity> getAffectedEntities() {
        return this.affectedEntities;
    }
    
    static {
        ORIGINS = new ConcurrentHashMap<Player, Location>();
    }
}
