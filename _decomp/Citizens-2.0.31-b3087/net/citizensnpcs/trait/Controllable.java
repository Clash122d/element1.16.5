// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.trait;

import com.google.common.collect.Maps;
import net.citizensnpcs.api.npc.NPC;
import org.bukkit.util.Vector;
import org.bukkit.Location;
import net.citizensnpcs.Settings;
import org.bukkit.entity.EnderDragon;
import net.citizensnpcs.api.event.NPCRightClickEvent;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.PlayerInteractEvent;
import java.util.Iterator;
import org.bukkit.entity.Vehicle;
import org.bukkit.entity.LivingEntity;
import net.citizensnpcs.api.exception.NPCLoadException;
import net.citizensnpcs.api.util.DataKey;
import java.util.List;
import org.bukkit.command.CommandSender;
import net.citizensnpcs.api.trait.trait.Owner;
import org.bukkit.entity.Entity;
import net.citizensnpcs.util.NMS;
import org.bukkit.entity.Player;
import net.citizensnpcs.util.Util;
import net.citizensnpcs.api.command.CommandContext;
import java.lang.reflect.Constructor;
import java.util.Map;
import org.bukkit.entity.EntityType;
import net.citizensnpcs.api.persistence.Persist;
import net.citizensnpcs.api.trait.TraitName;
import net.citizensnpcs.api.command.CommandConfigurable;
import net.citizensnpcs.api.trait.Trait;

@TraitName("controllable")
public class Controllable extends Trait implements Toggleable, CommandConfigurable
{
    private MovementController controller;
    @Persist
    private boolean enabled;
    private EntityType explicitType;
    @Persist("owner_required")
    private boolean ownerRequired;
    private static final Map<EntityType, Constructor<? extends MovementController>> CONTROLLER_TYPES;
    
    public Controllable() {
        super("controllable");
        this.controller = new GroundController();
        this.enabled = true;
    }
    
    public Controllable(final boolean enabled) {
        this();
        this.enabled = enabled;
    }
    
    @Override
    public void configure(final CommandContext args) {
        if (args.hasFlag('f')) {
            this.explicitType = EntityType.BLAZE;
        }
        else if (args.hasFlag('g')) {
            this.explicitType = EntityType.OCELOT;
        }
        else if (args.hasFlag('o')) {
            this.explicitType = EntityType.UNKNOWN;
        }
        else if (args.hasFlag('r')) {
            this.explicitType = null;
        }
        else if (args.hasValueFlag("explicittype")) {
            this.explicitType = Util.matchEnum(EntityType.values(), args.getFlag("explicittype"));
        }
        if (this.npc.isSpawned()) {
            this.loadController();
        }
    }
    
    private void enterOrLeaveVehicle(final Player player) {
        final List<Entity> passengers = NMS.getPassengers((Entity)player);
        if (passengers.size() > 0) {
            if (passengers.contains(player)) {
                player.leaveVehicle();
            }
            return;
        }
        if (this.ownerRequired && !this.npc.getOrAddTrait(Owner.class).isOwnedBy((CommandSender)player)) {
            return;
        }
        NMS.mount(this.npc.getEntity(), (Entity)player);
    }
    
    public boolean isEnabled() {
        return this.enabled;
    }
    
    @Override
    public void load(final DataKey key) throws NPCLoadException {
        if (key.keyExists("explicittype")) {
            this.explicitType = Util.matchEnum(EntityType.values(), key.getString("explicittype"));
        }
    }
    
    private void loadController() {
        EntityType type = this.npc.getEntity().getType();
        if (this.explicitType != null) {
            type = this.explicitType;
        }
        if (!(this.npc.getEntity() instanceof LivingEntity) && !(this.npc.getEntity() instanceof Vehicle) && (this.explicitType == null || this.explicitType == EntityType.UNKNOWN || this.npc.getEntity().getType() == this.explicitType)) {
            this.controller = new LookAirController();
            return;
        }
        final Constructor<? extends MovementController> innerConstructor = Controllable.CONTROLLER_TYPES.get(type);
        if (innerConstructor == null) {
            this.controller = new GroundController();
            return;
        }
        try {
            if (innerConstructor.getParameterCount() == 0) {
                this.controller = (MovementController)innerConstructor.newInstance(new Object[0]);
            }
            else {
                this.controller = (MovementController)innerConstructor.newInstance(this);
            }
        }
        catch (final Exception e) {
            e.printStackTrace();
            this.controller = new GroundController();
        }
    }
    
    public boolean mount(final Player toMount) {
        final List<Entity> passengers = NMS.getPassengers(this.npc.getEntity());
        if (passengers.size() != 0) {
            return false;
        }
        boolean found = false;
        for (final Entity passenger : passengers) {
            if (passenger != null && passenger == toMount) {
                found = true;
                break;
            }
        }
        if (found) {
            return false;
        }
        this.enterOrLeaveVehicle(toMount);
        return true;
    }
    
    @EventHandler(priority = EventPriority.MONITOR)
    private void onPlayerInteract(final PlayerInteractEvent event) {
        if (!this.npc.isSpawned() || !this.enabled) {
            return;
        }
        final Action performed = event.getAction();
        if (!NMS.getPassengers(this.npc.getEntity()).contains(event.getPlayer())) {
            return;
        }
        switch (performed) {
            case RIGHT_CLICK_BLOCK: {
                if (event.isCancelled()) {
                    return;
                }
            }
            case RIGHT_CLICK_AIR: {
                this.controller.rightClick(event);
                break;
            }
            case LEFT_CLICK_BLOCK: {
                if (event.isCancelled()) {
                    return;
                }
            }
            case LEFT_CLICK_AIR: {
                this.controller.leftClick(event);
                break;
            }
        }
    }
    
    @EventHandler
    private void onRightClick(final NPCRightClickEvent event) {
        if (!this.enabled || !this.npc.isSpawned() || !event.getNPC().equals(this.npc)) {
            return;
        }
        this.controller.rightClickEntity(event);
        event.setDelayedCancellation(true);
    }
    
    @Override
    public void onSpawn() {
        this.loadController();
    }
    
    @Override
    public void run() {
        if (!this.enabled || !this.npc.isSpawned()) {
            return;
        }
        final List<Entity> passengers = NMS.getPassengers(this.npc.getEntity());
        if (passengers.size() == 0 || !(passengers.get(0) instanceof Player) || this.npc.getNavigator().isNavigating()) {
            return;
        }
        this.controller.run((Player)passengers.get(0));
    }
    
    @Override
    public void save(final DataKey key) {
        if (this.explicitType == null) {
            key.removeKey("explicittype");
        }
        else {
            key.setString("explicittype", this.explicitType.name());
        }
    }
    
    public boolean setEnabled(final boolean enabled) {
        return this.enabled = enabled;
    }
    
    public void setExplicitType(final EntityType type) {
        this.explicitType = type;
    }
    
    private void setMountedYaw(final Entity entity) {
        if (entity instanceof EnderDragon || !Settings.Setting.USE_BOAT_CONTROLS.asBoolean()) {
            return;
        }
        final Location loc = entity.getLocation();
        final Vector vel = entity.getVelocity();
        if (vel.lengthSquared() == 0.0) {
            return;
        }
        final double tX = loc.getX() + vel.getX();
        final double tZ = loc.getZ() + vel.getZ();
        if (loc.getZ() > tZ) {
            loc.setYaw((float)(-Math.toDegrees(Math.atan((loc.getX() - tX) / (loc.getZ() - tZ)))) + 180.0f);
        }
        else if (loc.getZ() < tZ) {
            loc.setYaw((float)(-Math.toDegrees(Math.atan((loc.getX() - tX) / (loc.getZ() - tZ)))));
        }
        NMS.look(entity, loc.getYaw(), loc.getPitch());
    }
    
    public void setOwnerRequired(final boolean ownerRequired) {
        this.ownerRequired = ownerRequired;
    }
    
    @Override
    public boolean toggle() {
        this.enabled = !this.enabled;
        if (!this.enabled && NMS.getPassengers(this.npc.getEntity()).size() > 0) {
            NMS.getPassengers(this.npc.getEntity()).get(0).leaveVehicle();
        }
        return this.enabled;
    }
    
    private double updateHorizontalSpeed(final Entity handle, final Entity passenger, final double speed, final float speedMod) {
        final double maxSpeed = Settings.Setting.MAX_CONTROLLABLE_GROUND_SPEED.asDouble();
        Vector vel = handle.getVelocity();
        final double oldSpeed = Math.sqrt(vel.getX() * vel.getX() + vel.getZ() * vel.getZ());
        final double horizontal = NMS.getHorizontalMovement(passenger);
        if (Math.abs(Math.abs(horizontal) - 0.98) > 0.02) {
            return speed;
        }
        final double yaw = passenger.getLocation().getYaw();
        if (horizontal > 0.0) {
            final double dXcos = -Math.sin(yaw * 3.141592653589793 / 180.0);
            final double dXsin = Math.cos(yaw * 3.141592653589793 / 180.0);
            vel = vel.setX(dXcos * speed * speedMod).setZ(dXsin * speed * speedMod);
        }
        vel = vel.add(new Vector(passenger.getVelocity().getX() * speedMod * Settings.Setting.CONTROLLABLE_GROUND_DIRECTION_MODIFIER.asDouble(), 0.0, passenger.getVelocity().getZ() * speedMod * Settings.Setting.CONTROLLABLE_GROUND_DIRECTION_MODIFIER.asDouble())).multiply(0.98);
        double newSpeed = Math.sqrt(vel.getX() * vel.getX() + vel.getZ() * vel.getZ());
        if (newSpeed > maxSpeed) {
            vel = vel.multiply(new Vector(maxSpeed / newSpeed, 1.0, maxSpeed / newSpeed));
            newSpeed = maxSpeed;
        }
        handle.setVelocity(vel);
        if (newSpeed > oldSpeed && speed < maxSpeed) {
            return (float)Math.min(maxSpeed, speed + (maxSpeed - speed) / 50.0);
        }
        return (float)Math.max(0.0, speed - speed / 50.0);
    }
    
    public static void registerControllerType(final EntityType type, final Class<? extends MovementController> clazz) {
        try {
            final Constructor<? extends MovementController> constructor = clazz.getConstructor(Controllable.class);
            constructor.setAccessible(true);
            Controllable.CONTROLLER_TYPES.put(type, constructor);
        }
        catch (final Exception e) {
            try {
                final Constructor<? extends MovementController> constructor2 = clazz.getConstructor((Class<?>[])new Class[0]);
                constructor2.setAccessible(true);
                Controllable.CONTROLLER_TYPES.put(type, constructor2);
            }
            catch (final Exception e2) {
                throw new RuntimeException(e2);
            }
        }
    }
    
    static {
        CONTROLLER_TYPES = Maps.newEnumMap((Class)EntityType.class);
        registerControllerType(EntityType.BAT, PlayerInputAirController.class);
        registerControllerType(EntityType.BLAZE, PlayerInputAirController.class);
        registerControllerType(EntityType.ENDER_DRAGON, PlayerInputAirController.class);
        registerControllerType(EntityType.GHAST, PlayerInputAirController.class);
        registerControllerType(EntityType.WITHER, PlayerInputAirController.class);
        try {
            registerControllerType(EntityType.valueOf("PARROT"), PlayerInputAirController.class);
        }
        catch (final IllegalArgumentException ex) {}
        try {
            registerControllerType(EntityType.valueOf("PHANTOM"), PlayerInputAirController.class);
        }
        catch (final IllegalArgumentException ex2) {}
        registerControllerType(EntityType.UNKNOWN, LookAirController.class);
    }
    
    public class GroundController implements MovementController
    {
        private int jumpTicks;
        private double speed;
        private static final float AIR_SPEED = 0.5f;
        private static final float GROUND_SPEED = 0.5f;
        private static final float JUMP_VELOCITY = 0.5f;
        
        public GroundController() {
            this.jumpTicks = 0;
            this.speed = 0.07;
        }
        
        @Override
        public void leftClick(final PlayerInteractEvent event) {
        }
        
        @Override
        public void rightClick(final PlayerInteractEvent event) {
        }
        
        @Override
        public void rightClickEntity(final NPCRightClickEvent event) {
            Controllable.this.enterOrLeaveVehicle(event.getClicker());
        }
        
        @Override
        public void run(final Player rider) {
            final boolean onGround = NMS.isOnGround(Controllable.this.npc.getEntity());
            final float speedMod = Controllable.this.npc.getNavigator().getDefaultParameters().modifiedSpeed(onGround ? 0.5f : 0.5f);
            if (!Util.isHorse(Controllable.this.npc.getEntity().getType())) {
                this.speed = Controllable.this.updateHorizontalSpeed(Controllable.this.npc.getEntity(), (Entity)rider, this.speed, speedMod);
            }
            final boolean shouldJump = NMS.shouldJump((Entity)rider);
            if (shouldJump) {
                if (onGround && this.jumpTicks == 0) {
                    Controllable.this.npc.getEntity().setVelocity(Controllable.this.npc.getEntity().getVelocity().setY(0.5f));
                    this.jumpTicks = 10;
                }
            }
            else {
                this.jumpTicks = 0;
            }
            this.jumpTicks = Math.max(0, this.jumpTicks - 1);
            Controllable.this.setMountedYaw(Controllable.this.npc.getEntity());
        }
    }
    
    public class LookAirController implements MovementController
    {
        private boolean paused;
        
        public LookAirController() {
            this.paused = false;
        }
        
        @Override
        public void leftClick(final PlayerInteractEvent event) {
            this.paused = !this.paused;
        }
        
        @Override
        public void rightClick(final PlayerInteractEvent event) {
            this.paused = !this.paused;
        }
        
        @Override
        public void rightClickEntity(final NPCRightClickEvent event) {
            Controllable.this.enterOrLeaveVehicle(event.getClicker());
        }
        
        @Override
        public void run(final Player rider) {
            if (this.paused) {
                Controllable.this.npc.getEntity().setVelocity(Controllable.this.npc.getEntity().getVelocity().setY(0.001));
                return;
            }
            final Vector dir = rider.getEyeLocation().getDirection();
            dir.multiply(Controllable.this.npc.getNavigator().getDefaultParameters().speedModifier());
            Controllable.this.npc.getEntity().setVelocity(dir);
            Controllable.this.setMountedYaw(Controllable.this.npc.getEntity());
        }
    }
    
    public class PlayerInputAirController implements MovementController
    {
        private boolean paused;
        private double speed;
        
        public PlayerInputAirController() {
            this.paused = false;
        }
        
        @Override
        public void leftClick(final PlayerInteractEvent event) {
            this.paused = !this.paused;
        }
        
        @Override
        public void rightClick(final PlayerInteractEvent event) {
            Controllable.this.npc.getEntity().setVelocity(Controllable.this.npc.getEntity().getVelocity().setY(-0.25f));
        }
        
        @Override
        public void rightClickEntity(final NPCRightClickEvent event) {
            Controllable.this.enterOrLeaveVehicle(event.getClicker());
        }
        
        @Override
        public void run(final Player rider) {
            if (this.paused) {
                Controllable.this.npc.getEntity().setVelocity(Controllable.this.npc.getEntity().getVelocity().setY(0.001f));
                return;
            }
            this.speed = Controllable.this.updateHorizontalSpeed(Controllable.this.npc.getEntity(), (Entity)rider, this.speed, 1.0f);
            final boolean shouldJump = NMS.shouldJump((Entity)rider);
            if (shouldJump) {
                Controllable.this.npc.getEntity().setVelocity(Controllable.this.npc.getEntity().getVelocity().setY(0.25f));
            }
            Controllable.this.npc.getEntity().setVelocity(Controllable.this.npc.getEntity().getVelocity().multiply(new Vector(1.0, 0.98, 1.0)));
            Controllable.this.setMountedYaw(Controllable.this.npc.getEntity());
        }
    }
    
    public interface MovementController
    {
        void leftClick(final PlayerInteractEvent p0);
        
        void rightClick(final PlayerInteractEvent p0);
        
        void rightClickEntity(final NPCRightClickEvent p0);
        
        void run(final Player p0);
    }
}
