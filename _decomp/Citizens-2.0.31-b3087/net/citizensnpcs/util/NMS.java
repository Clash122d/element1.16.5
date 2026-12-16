// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.util;

import org.bukkit.World;
import net.citizensnpcs.api.astar.pathfinder.SwimmingExaminer;
import org.bukkit.entity.Wither;
import net.citizensnpcs.trait.versioned.SnifferTrait;
import org.bukkit.entity.Ocelot;
import org.bukkit.entity.Enderman;
import net.citizensnpcs.api.util.EntityDim;
import net.citizensnpcs.trait.versioned.CamelTrait;
import org.bukkit.scoreboard.Team;
import net.citizensnpcs.npc.skin.SkinnableEntity;
import java.util.Collection;
import org.bukkit.entity.FishHook;
import net.citizensnpcs.api.npc.NPCRegistry;
import org.bukkit.entity.Tameable;
import org.bukkit.inventory.InventoryView;
import org.bukkit.inventory.Inventory;
import net.citizensnpcs.api.command.CommandManager;
import java.util.function.Supplier;
import net.citizensnpcs.npc.ai.MCTargetStrategy;
import net.citizensnpcs.npc.ai.MCNavigationStrategy;
import net.citizensnpcs.api.ai.NavigatorParameters;
import org.bukkit.util.Vector;
import org.bukkit.command.BlockCommandSender;
import net.citizensnpcs.api.command.exception.CommandException;
import org.bukkit.inventory.meta.SkullMeta;
import org.bukkit.entity.Player;
import net.citizensnpcs.api.trait.Trait;
import net.citizensnpcs.trait.PacketNPC;
import net.citizensnpcs.npc.ai.NPCHolder;
import net.citizensnpcs.api.jnbt.CompoundTag;
import org.bukkit.inventory.ItemStack;
import com.mojang.authlib.GameProfileRepository;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.lang.reflect.Modifier;
import com.google.common.collect.Lists;
import net.citizensnpcs.api.util.Messaging;
import net.citizensnpcs.Settings;
import org.bukkit.Location;
import org.bukkit.Material;
import net.citizensnpcs.api.util.BoundingBox;
import net.citizensnpcs.api.npc.BlockBreaker;
import org.bukkit.block.Block;
import com.mojang.authlib.GameProfile;
import java.util.List;
import org.bukkit.event.Event;
import org.bukkit.Bukkit;
import net.citizensnpcs.api.event.NPCKnockbackEvent;
import java.util.function.Consumer;
import net.citizensnpcs.api.npc.NPC;
import org.bukkit.entity.LivingEntity;
import org.bukkit.event.entity.CreatureSpawnEvent;
import org.bukkit.entity.Entity;
import java.lang.invoke.MethodHandle;
import java.lang.reflect.Field;
import java.lang.invoke.MethodHandles;
import java.lang.reflect.Method;

public class NMS
{
    private static Method ADD_OPENS;
    private static NMSBridge BRIDGE;
    private static Method GET_MODULE;
    private static MethodHandles.Lookup LOOKUP;
    private static Field MODIFIERS_FIELD;
    private static Object UNSAFE;
    private static MethodHandle UNSAFE_FIELD_OFFSET;
    private static MethodHandle UNSAFE_PUT_BOOLEAN;
    private static MethodHandle UNSAFE_PUT_DOUBLE;
    private static MethodHandle UNSAFE_PUT_FLOAT;
    private static MethodHandle UNSAFE_PUT_INT;
    private static MethodHandle UNSAFE_PUT_LONG;
    private static MethodHandle UNSAFE_PUT_OBJECT;
    private static MethodHandle UNSAFE_STATIC_FIELD_OFFSET;
    
    private NMS() {
    }
    
    public static void activate(final Entity entity) {
        NMS.BRIDGE.activate(entity);
    }
    
    public static boolean addEntityToWorld(final Entity entity, final CreatureSpawnEvent.SpawnReason custom) {
        return NMS.BRIDGE.addEntityToWorld(entity, custom);
    }
    
    public static void addOrRemoveFromPlayerList(final Entity entity, final boolean remove) {
        NMS.BRIDGE.addOrRemoveFromPlayerList(entity, remove);
    }
    
    public static void attack(final LivingEntity attacker, final LivingEntity bukkitTarget) {
        NMS.BRIDGE.attack(attacker, bukkitTarget);
    }
    
    public static float[][] calculateDragonPositions(final float yrot, final double[][] latency) {
        final float[][] positions = new float[8][];
        final float f7 = (float)(latency[1][1] - latency[2][1]) * 10.0f * 0.017453292f;
        final float f8 = (float)Math.cos(f7);
        final float f9 = (float)Math.sin(f7);
        final float f10 = yrot * 0.017453292f;
        final float f11 = (float)Math.sin(f10);
        final float f12 = (float)Math.cos(f10);
        positions[2] = new float[] { f11 * 0.5f, 0.0f, -f12 * 0.5f };
        positions[6] = new float[] { f12 * 4.5f, 2.0f, f11 * 4.5f };
        positions[7] = new float[] { f12 * -4.5f, 2.0f, f11 * -4.5f };
        final float f13 = (float)(latency[1][1] - latency[0][1]);
        positions[0] = new float[] { f11 * 6.5f * f8, f13 + f9 * 6.5f, -f12 * 6.5f * f8 };
        positions[1] = new float[] { f11 * 5.5f * f8, f13 + f9 * 5.5f, -f12 * 5.5f * f8 };
        for (int k = 3; k < 6; ++k) {
            final float f14 = f10 + Util.clamp((float)(latency[k][0] - latency[1][0])) * 0.017453292f;
            final float f15 = (float)Math.sin(f14);
            final float f16 = (float)Math.cos(f14);
            final float f17 = (k - 2) * 2.0f;
            positions[k] = new float[] { -(f11 * 1.5f + f15 * f17) * f8, (float)(latency[k][1] - latency[1][1] - (f17 + 1.5f) * f9 + 1.5), (f12 * 1.5f + f16 * f17) * f8 };
        }
        return positions;
    }
    
    public static void callKnockbackEvent(final NPC npc, final float strength, final double dx, final double dz, final Consumer<NPCKnockbackEvent> cb) {
        final NPCKnockbackEvent event = new NPCKnockbackEvent(npc, strength, dx, dz);
        Bukkit.getPluginManager().callEvent((Event)event);
        if (!event.isCancelled()) {
            cb.accept(event);
        }
    }
    
    public static void cancelMoveDestination(final Entity entity) {
        NMS.BRIDGE.cancelMoveDestination(entity);
    }
    
    public static Iterable<Object> createBundlePacket(final List<Object> packets) {
        return NMS.BRIDGE.createBundlePacket(packets);
    }
    
    public static EntityPacketTracker createPacketTracker(final Entity entity) {
        return createPacketTracker(entity, new EntityPacketTracker.PacketAggregator());
    }
    
    public static EntityPacketTracker createPacketTracker(final Entity entity, final EntityPacketTracker.PacketAggregator agg) {
        return NMS.BRIDGE.createPacketTracker(entity, agg);
    }
    
    public static GameProfile fillProfileProperties(final GameProfile profile, final boolean requireSecure) throws Throwable {
        return NMS.BRIDGE.fillProfileProperties(profile, requireSecure);
    }
    
    public static BlockBreaker getBlockBreaker(final Entity entity, final Block targetBlock, final BlockBreaker.BlockBreakerConfiguration config) {
        return NMS.BRIDGE.getBlockBreaker(entity, targetBlock, config);
    }
    
    public static Object getBossBar(final Entity entity) {
        return NMS.BRIDGE.getBossBar(entity);
    }
    
    public static BoundingBox getBoundingBox(final Entity handle) {
        return NMS.BRIDGE.getBoundingBox(handle);
    }
    
    public static BoundingBox getCollisionBox(final Block block) {
        if (block.getType() == Material.AIR) {
            return BoundingBox.EMPTY;
        }
        return NMS.BRIDGE.getCollisionBox(block).add(block.getX(), block.getY(), block.getZ());
    }
    
    public static Location getDestination(final Entity entity) {
        return NMS.BRIDGE.getDestination(entity);
    }
    
    public static int getFallDistance(final NPC npc, final int def) {
        return (npc == null) ? def : npc.data().get(NPC.Metadata.PATHFINDER_FALL_DISTANCE, (Settings.Setting.PATHFINDER_FALL_DISTANCE.asInt() != -1) ? Settings.Setting.PATHFINDER_FALL_DISTANCE.asInt() : def);
    }
    
    public static Field getField(final Class<?> clazz, final String field) {
        return getField(clazz, field, true);
    }
    
    public static Field getField(final Class<?> clazz, final String field, final boolean log) {
        if (clazz == null) {
            return null;
        }
        Field f = null;
        try {
            f = clazz.getDeclaredField(field);
            f.setAccessible(true);
            return f;
        }
        catch (final Exception e) {
            if (log) {
                Messaging.logTr("citizens.nms-errors.getting-field", field, e.getLocalizedMessage());
                if (Messaging.isDebugging()) {
                    e.printStackTrace();
                }
            }
            return null;
        }
    }
    
    private static List<Field> getFieldsMatchingType(final Class<?> clazz, final Class<?> type, final boolean allowStatic) {
        final List<Field> found = Lists.newArrayList();
        for (final Field field : clazz.getDeclaredFields()) {
            if (!(allowStatic ^ Modifier.isStatic(field.getModifiers()))) {
                if (field.getType() == type) {
                    found.add(field);
                    field.setAccessible(true);
                }
            }
        }
        return found;
    }
    
    public static List<MethodHandle> getFieldsOfType(final Class<?> clazz, final Class<?> type) {
        final List<Field> found = getFieldsMatchingType(clazz, type, false);
        if (found.isEmpty()) {
            return null;
        }
        return found.stream().map(f -> {
            try {
                return NMS.LOOKUP.unreflectGetter(f);
            }
            catch (final Throwable e) {
                e.printStackTrace();
                return null;
            }
        }).filter(f -> f != null).collect((Collector<? super Object, ?, List<MethodHandle>>)Collectors.toList());
    }
    
    public static MethodHandle getFinalSetter(final Class<?> clazz, final String field) {
        return getFinalSetter(clazz, field, true);
    }
    
    public static MethodHandle getFinalSetter(final Class<?> clazz, final String field, final boolean log) {
        return getFinalSetter(getField(clazz, field, log), log);
    }
    
    public static MethodHandle getFinalSetter(final Field field, final boolean log) {
        if (field == null) {
            return null;
        }
        if (NMS.MODIFIERS_FIELD == null) {
            if (NMS.UNSAFE == null) {
                try {
                    NMS.UNSAFE = getField(Class.forName("sun.misc.Unsafe"), "theUnsafe").get(null);
                }
                catch (final Exception e) {
                    e.printStackTrace();
                    if (log) {
                        Messaging.logTr("citizens.nms-errors.getting-field", field.getName(), e.getLocalizedMessage());
                    }
                    return null;
                }
                NMS.UNSAFE_STATIC_FIELD_OFFSET = getMethodHandle(NMS.UNSAFE.getClass(), "staticFieldOffset", true, Field.class).bindTo(NMS.UNSAFE);
                NMS.UNSAFE_FIELD_OFFSET = getMethodHandle(NMS.UNSAFE.getClass(), "objectFieldOffset", true, Field.class).bindTo(NMS.UNSAFE);
                NMS.UNSAFE_PUT_OBJECT = getMethodHandle(NMS.UNSAFE.getClass(), "putObject", true, Object.class, Long.TYPE, Object.class).bindTo(NMS.UNSAFE);
                NMS.UNSAFE_PUT_INT = getMethodHandle(NMS.UNSAFE.getClass(), "putInt", true, Object.class, Long.TYPE, Integer.TYPE).bindTo(NMS.UNSAFE);
                NMS.UNSAFE_PUT_FLOAT = getMethodHandle(NMS.UNSAFE.getClass(), "putFloat", true, Object.class, Long.TYPE, Float.TYPE).bindTo(NMS.UNSAFE);
                NMS.UNSAFE_PUT_DOUBLE = getMethodHandle(NMS.UNSAFE.getClass(), "putDouble", true, Object.class, Long.TYPE, Double.TYPE).bindTo(NMS.UNSAFE);
                NMS.UNSAFE_PUT_BOOLEAN = getMethodHandle(NMS.UNSAFE.getClass(), "putBoolean", true, Object.class, Long.TYPE, Boolean.TYPE).bindTo(NMS.UNSAFE);
                NMS.UNSAFE_PUT_LONG = getMethodHandle(NMS.UNSAFE.getClass(), "putLong", true, Object.class, Long.TYPE, Long.TYPE).bindTo(NMS.UNSAFE);
            }
            try {
                final boolean isStatic = Modifier.isStatic(field.getModifiers());
                final long offset = (long)(isStatic ? NMS.UNSAFE_STATIC_FIELD_OFFSET.invoke(field) : NMS.UNSAFE_FIELD_OFFSET.invoke(field));
                final MethodHandle mh = (field.getType() == Integer.TYPE) ? NMS.UNSAFE_PUT_INT : ((field.getType() == Boolean.TYPE) ? NMS.UNSAFE_PUT_BOOLEAN : ((field.getType() == Double.TYPE) ? NMS.UNSAFE_PUT_DOUBLE : ((field.getType() == Float.TYPE) ? NMS.UNSAFE_PUT_FLOAT : ((field.getType() == Long.TYPE) ? NMS.UNSAFE_PUT_LONG : NMS.UNSAFE_PUT_OBJECT))));
                return isStatic ? MethodHandles.insertArguments(mh, 0, field.getDeclaringClass(), offset) : MethodHandles.insertArguments(mh, 1, offset);
            }
            catch (final Throwable t) {
                t.printStackTrace();
                if (log) {
                    Messaging.logTr("citizens.nms-errors.getting-field", field.getName(), t.getLocalizedMessage());
                }
                return null;
            }
        }
        try {
            NMS.MODIFIERS_FIELD.setInt(field, field.getModifiers() & 0xFFFFFFEF);
        }
        catch (final Exception e) {
            if (log) {
                Messaging.logTr("citizens.nms-errors.getting-field", field.getName(), e.getLocalizedMessage());
                if (Messaging.isDebugging()) {
                    e.printStackTrace();
                }
            }
            return null;
        }
        try {
            return NMS.LOOKUP.unreflectSetter(field);
        }
        catch (final Exception e) {
            if (log) {
                Messaging.logTr("citizens.nms-errors.getting-field", field.getName(), e.getLocalizedMessage());
                if (Messaging.isDebugging()) {
                    e.printStackTrace();
                }
            }
            return null;
        }
    }
    
    public static MethodHandle getFirstFinalSetter(final Class<?> clazz, final Class<?> type) {
        try {
            final List<Field> found = getFieldsMatchingType(clazz, type, false);
            if (found.isEmpty()) {
                return null;
            }
            return getFinalSetter(found.get(0), true);
        }
        catch (final Exception e) {
            Messaging.logTr("citizens.nms-errors.getting-field", type, e.getLocalizedMessage());
            return null;
        }
    }
    
    public static MethodHandle getFirstGetter(final Class<?> clazz, final Class<?> type) {
        try {
            final List<Field> found = getFieldsMatchingType(clazz, type, false);
            if (found.isEmpty()) {
                return null;
            }
            return NMS.LOOKUP.unreflectGetter(found.get(0));
        }
        catch (final Exception e) {
            Messaging.logTr("citizens.nms-errors.getting-field", type, e.getLocalizedMessage());
            return null;
        }
    }
    
    public static MethodHandle getFirstMethodHandle(final Class<?> clazz, final boolean log, final Class<?>... params) {
        return getFirstMethodHandleWithReturnType(clazz, log, null, params);
    }
    
    public static MethodHandle getFirstMethodHandleWithReturnType(final Class<?> clazz, final boolean log, final Class<?> returnType, final Class<?>... params) {
        if (clazz == null) {
            return null;
        }
        try {
            Method first = null;
            for (final Method method : clazz.getDeclaredMethods()) {
                if (returnType == null || returnType.equals(method.getReturnType())) {
                    final Class<?>[] paramTypes = method.getParameterTypes();
                    if (paramTypes.length == params.length) {
                        first = method;
                        for (int i = 0; i < paramTypes.length; ++i) {
                            if (paramTypes[i] != params[i]) {
                                first = null;
                            }
                        }
                        if (first != null) {
                            break;
                        }
                    }
                }
            }
            if (first == null) {
                return null;
            }
            first.setAccessible(true);
            return NMS.LOOKUP.unreflect(first);
        }
        catch (final Exception e) {
            if (log) {
                Messaging.logTr("citizens.nms-errors.getting-method", e.getLocalizedMessage());
                if (Messaging.isDebugging()) {
                    e.printStackTrace();
                }
            }
            return null;
        }
    }
    
    public static MethodHandle getFirstSetter(final Class<?> clazz, final Class<?> type) {
        try {
            final List<Field> found = getFieldsMatchingType(clazz, type, false);
            if (found.isEmpty()) {
                return null;
            }
            return NMS.LOOKUP.unreflectSetter(found.get(0));
        }
        catch (final Exception e) {
            Messaging.logTr("citizens.nms-errors.getting-field", type, e.getLocalizedMessage());
            return null;
        }
    }
    
    public static MethodHandle getFirstStaticGetter(final Class<?> clazz, final Class<?> type) {
        try {
            final List<Field> found = getFieldsMatchingType(clazz, type, true);
            if (found.isEmpty()) {
                return null;
            }
            return NMS.LOOKUP.unreflectGetter(found.get(0));
        }
        catch (final Exception e) {
            Messaging.logTr("citizens.nms-errors.getting-field", type, e.getLocalizedMessage());
            return null;
        }
    }
    
    public static GameProfileRepository getGameProfileRepository() {
        return NMS.BRIDGE.getGameProfileRepository();
    }
    
    public static MethodHandle getGetter(final Class<?> clazz, final String name) {
        return getGetter(clazz, name, true);
    }
    
    public static MethodHandle getGetter(final Class<?> clazz, final String name, final boolean log) {
        try {
            return NMS.LOOKUP.unreflectGetter(getField(clazz, name, log));
        }
        catch (final Exception e) {
            if (log) {
                Messaging.logTr("citizens.nms-errors.getting-field", name, e.getLocalizedMessage());
                if (Messaging.isDebugging()) {
                    e.printStackTrace();
                }
            }
            return null;
        }
    }
    
    public static float getHeadYaw(final Entity entity) {
        return NMS.BRIDGE.getHeadYaw(entity);
    }
    
    public static double getHeight(final Entity entity) {
        return NMS.BRIDGE.getHeight(entity);
    }
    
    public static float getHorizontalMovement(final Entity bukkitEntity) {
        return NMS.BRIDGE.getHorizontalMovement(bukkitEntity);
    }
    
    public static Method getMethod(final Class<?> clazz, final String method, final boolean log, final Class<?>... params) {
        if (clazz == null) {
            return null;
        }
        Method f = null;
        try {
            f = clazz.getDeclaredMethod(method, params);
            f.setAccessible(true);
        }
        catch (final Exception e) {
            if (log) {
                Messaging.logTr("citizens.nms-errors.getting-method", method, e.getLocalizedMessage());
                if (Messaging.isDebugging()) {
                    e.printStackTrace();
                }
            }
        }
        return f;
    }
    
    public static MethodHandle getMethodHandle(final Class<?> clazz, final String method, final boolean log, final Class<?>... params) {
        if (clazz == null) {
            return null;
        }
        try {
            return NMS.LOOKUP.unreflect(getMethod(clazz, method, log, params));
        }
        catch (final Exception e) {
            if (log) {
                Messaging.logTr("citizens.nms-errors.getting-method", method, e.getLocalizedMessage());
                if (Messaging.isDebugging()) {
                    e.printStackTrace();
                }
            }
            return null;
        }
    }
    
    public static CompoundTag getNBT(final ItemStack item) {
        return NMS.BRIDGE.getNBT(item);
    }
    
    public static NPC getNPC(final Entity entity) {
        return NMS.BRIDGE.getNPC(entity);
    }
    
    public static EntityPacketTracker getPacketTracker(final Entity entity) {
        if (entity == null) {
            return null;
        }
        if (entity instanceof NPCHolder) {
            final NPC npc = ((NPCHolder)entity).getNPC();
            if (npc.hasTrait(PacketNPC.class)) {
                return npc.getOrAddTrait(PacketNPC.class).getPacketTracker();
            }
        }
        if (!entity.isValid()) {
            return null;
        }
        return NMS.BRIDGE.getPacketTracker(entity);
    }
    
    public static List<Entity> getPassengers(final Entity entity) {
        return NMS.BRIDGE.getPassengers(entity);
    }
    
    public static GameProfile getProfile(final Player player) {
        return NMS.BRIDGE.getProfile(player);
    }
    
    public static GameProfile getProfile(final SkullMeta meta) {
        return NMS.BRIDGE.getProfile(meta);
    }
    
    public static MethodHandle getSetter(final Class<?> clazz, final String name) {
        return getSetter(clazz, name, true);
    }
    
    public static MethodHandle getSetter(final Class<?> clazz, final String name, final boolean log) {
        try {
            return NMS.LOOKUP.unreflectSetter(getField(clazz, name, log));
        }
        catch (final Exception e) {
            if (log) {
                Messaging.logTr("citizens.nms-errors.getting-field", name, e.getLocalizedMessage());
                if (Messaging.isDebugging()) {
                    e.printStackTrace();
                }
            }
            return null;
        }
    }
    
    public static String getSound(final String flag) throws CommandException {
        return NMS.BRIDGE.getSound(flag);
    }
    
    public static Entity getSource(final BlockCommandSender sender) {
        return NMS.BRIDGE.getSource(sender);
    }
    
    public static float getSpeedFor(final NPC npc) {
        return NMS.BRIDGE.getSpeedFor(npc);
    }
    
    public static float getStepHeight(final Entity entity) {
        return NMS.BRIDGE.getStepHeight(entity);
    }
    
    public static MCNavigationStrategy.MCNavigator getTargetNavigator(final Entity entity, final Iterable<Vector> dest, final NavigatorParameters params) {
        return NMS.BRIDGE.getTargetNavigator(entity, dest, params);
    }
    
    public static MCNavigationStrategy.MCNavigator getTargetNavigator(final Entity entity, final Location dest, final NavigatorParameters params) {
        return NMS.BRIDGE.getTargetNavigator(entity, dest, params);
    }
    
    public static MCTargetStrategy.TargetNavigator getTargetNavigator(final Entity entity, final Entity target, final NavigatorParameters parameters) {
        return NMS.BRIDGE.getTargetNavigator(entity, target, parameters);
    }
    
    public static Entity getVehicle(final Entity entity) {
        return NMS.BRIDGE.getVehicle(entity);
    }
    
    public static float getVerticalMovement(final Entity bukkitEntity) {
        return NMS.BRIDGE.getVerticalMovement(bukkitEntity);
    }
    
    public static double getWidth(final Entity entity) {
        return NMS.BRIDGE.getWidth(entity);
    }
    
    public static float getYaw(final Entity entity) {
        return NMS.BRIDGE.getYaw(entity);
    }
    
    public static void giveReflectiveAccess(final Class<?> from, final Class<?> to) {
        try {
            if (NMS.GET_MODULE == null) {
                final Class<?> module = Class.forName("java.lang.Module");
                NMS.GET_MODULE = Class.class.getMethod("getModule", (Class<?>[])new Class[0]);
                NMS.ADD_OPENS = module.getMethod("addOpens", String.class, module);
            }
            NMS.ADD_OPENS.invoke(NMS.GET_MODULE.invoke(from, new Object[0]), from.getPackage().getName(), NMS.GET_MODULE.invoke(to, new Object[0]));
        }
        catch (final Exception ex) {}
    }
    
    public static boolean isLeashed(final NPC npc, final Supplier<Boolean> isLeashed, final Runnable unleash) {
        if (npc == null) {
            return isLeashed.get();
        }
        final boolean protectedDefault = npc.isProtected();
        if (!protectedDefault || !npc.data().get(NPC.Metadata.LEASH_PROTECTED, protectedDefault)) {
            return isLeashed.get();
        }
        if (isLeashed.get()) {
            unleash.run();
        }
        return false;
    }
    
    public static boolean isOnGround(final Entity entity) {
        return NMS.BRIDGE.isOnGround(entity);
    }
    
    public static boolean isSolid(final Block in) {
        return NMS.BRIDGE.isSolid(in);
    }
    
    public static boolean isValid(final Entity entity) {
        return NMS.BRIDGE.isValid(entity);
    }
    
    public static void load(final CommandManager commands) {
        NMS.BRIDGE.load(commands);
    }
    
    public static void loadBridge(final String rev) throws Exception {
        Class<?> entity = null;
        try {
            entity = Class.forName("net.minecraft.server.v" + rev + ".Entity");
        }
        catch (final ClassNotFoundException ex) {
            entity = Class.forName("net.minecraft.world.entity.Entity");
        }
        giveReflectiveAccess(entity, NMS.class);
        NMS.BRIDGE = (NMSBridge)Class.forName("net.citizensnpcs.nms.v" + rev + ".util.NMSImpl").getConstructor((Class<?>[])new Class[0]).newInstance(new Object[0]);
    }
    
    public static void look(final Entity entity, final float yaw, final float pitch) {
        NMS.BRIDGE.look(entity, yaw, pitch);
    }
    
    public static void look(final Entity entity, final Location to, final boolean headOnly, final boolean immediate) {
        NMS.BRIDGE.look(entity, to, headOnly, immediate);
    }
    
    public static void look(final Entity bhandle, final Entity btarget) {
        NMS.BRIDGE.look(bhandle, btarget);
    }
    
    public static void mount(final Entity entity, final Entity passenger) {
        NMS.BRIDGE.mount(entity, passenger);
    }
    
    public static void onPlayerInfoAdd(final Player player, final Object source) {
        NMS.BRIDGE.onPlayerInfoAdd(player, source);
    }
    
    public static InventoryView openAnvilInventory(final Player player, final Inventory inventory, final String title) {
        return NMS.BRIDGE.openAnvilInventory(player, inventory, title);
    }
    
    public static void openHorseScreen(final Tameable horse, final Player equipper) {
        NMS.BRIDGE.openHorseScreen(horse, equipper);
    }
    
    public static void playAnimation(final PlayerAnimation animation, final Player player, final int radius) {
        NMS.BRIDGE.playAnimation(animation, player, radius);
    }
    
    public static Runnable playerTicker(final Player entity) {
        final Runnable tick = NMS.BRIDGE.playerTicker(entity);
        return () -> {
            if (entity.isValid()) {
                tick.run();
            }
        };
    }
    
    public static void registerEntityClass(final Class<?> clazz) {
        NMS.BRIDGE.registerEntityClass(clazz);
    }
    
    public static void remove(final Entity entity) {
        NMS.BRIDGE.remove(entity);
    }
    
    public static void removeFromServerPlayerList(final Player player) {
        NMS.BRIDGE.removeFromServerPlayerList(player);
    }
    
    public static void removeFromWorld(final Entity entity) {
        NMS.BRIDGE.removeFromWorld(entity);
    }
    
    public static void removeHookIfNecessary(final NPCRegistry npcRegistry, final FishHook entity) {
        NMS.BRIDGE.removeHookIfNecessary(npcRegistry, entity);
    }
    
    public static void replaceTracker(final Entity entity) {
        NMS.BRIDGE.replaceTrackerEntry(entity);
    }
    
    public static void sendPositionUpdate(final Entity from, final boolean position, final Float bodyYaw, final Float pitch, final Float headYaw) {
        NMS.BRIDGE.sendPositionUpdate(from, position, bodyYaw, pitch, headYaw);
    }
    
    public static boolean sendTabListAdd(final Player recipient, final Player listPlayer) {
        return NMS.BRIDGE.sendTabListAdd(recipient, listPlayer);
    }
    
    public static void sendTabListRemove(final Player recipient, final Collection<? extends SkinnableEntity> skinnableNPCs) {
        NMS.BRIDGE.sendTabListRemove(recipient, skinnableNPCs);
    }
    
    public static void sendTabListRemove(final Player recipient, final Player listPlayer) {
        NMS.BRIDGE.sendTabListRemove(recipient, listPlayer);
    }
    
    public static void sendTeamPacket(final Player recipient, final Team team, final int mode) {
        NMS.BRIDGE.sendTeamPacket(recipient, team, mode);
    }
    
    public static void setAggressive(final Entity entity, final boolean aggro) {
        NMS.BRIDGE.setAggressive(entity, aggro);
    }
    
    public static void setAllayDancing(final Entity entity, final boolean dancing) {
        NMS.BRIDGE.setAllayDancing(entity, dancing);
    }
    
    public static void setBodyYaw(final Entity entity, final float yaw) {
        NMS.BRIDGE.setBodyYaw(entity, yaw);
    }
    
    public static void setBoundingBox(final Entity entity, final BoundingBox box) {
        NMS.BRIDGE.setBoundingBox(entity, box);
    }
    
    public static void setCamelPose(final Entity entity, final CamelTrait.CamelPose pose) {
        NMS.BRIDGE.setCamelPose(entity, pose);
    }
    
    public static void setCustomName(final Entity entity, final Object component, final String string) {
        NMS.BRIDGE.setCustomName(entity, component, string);
    }
    
    public static void setDestination(final Entity entity, final double x, final double y, final double z, final float speed) {
        NMS.BRIDGE.setDestination(entity, x, y, z, speed);
    }
    
    public static void setDimensions(final Entity entity, final EntityDim desired) {
        NMS.BRIDGE.setDimensions(entity, desired);
    }
    
    public static void setEndermanAngry(final Enderman enderman, final boolean angry) {
        NMS.BRIDGE.setEndermanAngry(enderman, angry);
    }
    
    public static void setHeadYaw(final Entity entity, final float yaw) {
        NMS.BRIDGE.setHeadYaw(entity, yaw);
    }
    
    public static void setKnockbackResistance(final LivingEntity entity, final double d) {
        NMS.BRIDGE.setKnockbackResistance(entity, d);
    }
    
    public static void setLocationDirectly(final Entity entity, final Location location) {
        NMS.BRIDGE.setLocationDirectly(entity, location);
    }
    
    public static void setLyingDown(final Entity cat, final boolean lying) {
        NMS.BRIDGE.setLyingDown(cat, lying);
    }
    
    public static void setNavigationTarget(final Entity handle, final Entity target, final float speed) {
        NMS.BRIDGE.setNavigationTarget(handle, target, speed);
    }
    
    public static void setNoGravity(final Entity entity, final boolean nogravity) {
        NMS.BRIDGE.setNoGravity(entity, nogravity);
    }
    
    public static void setPandaSitting(final Entity entity, final boolean sitting) {
        NMS.BRIDGE.setPandaSitting(entity, sitting);
    }
    
    public static void setPeekShulker(final Entity entity, final int peek) {
        if (!entity.getType().name().equals("SHULKER")) {
            throw new IllegalArgumentException("entity must be a shulker");
        }
        NMS.BRIDGE.setPeekShulker(entity, peek);
    }
    
    public static void setPiglinDancing(final Entity entity, final boolean dancing) {
        NMS.BRIDGE.setPiglinDancing(entity, dancing);
    }
    
    public static void setPitch(final Entity entity, final float pitch) {
        NMS.BRIDGE.setPitch(entity, pitch);
    }
    
    public static void setPolarBearRearing(final Entity entity, final boolean rearing) {
        NMS.BRIDGE.setPolarBearRearing(entity, rearing);
    }
    
    public static void setProfile(final SkullMeta meta, final GameProfile profile) {
        NMS.BRIDGE.setProfile(meta, profile);
    }
    
    public static void setShouldJump(final Entity entity) {
        NMS.BRIDGE.setShouldJump(entity);
    }
    
    public static void setSitting(final Ocelot ocelot, final boolean sitting) {
        NMS.BRIDGE.setSitting(ocelot, sitting);
    }
    
    public static void setSitting(final Tameable tameable, final boolean sitting) {
        NMS.BRIDGE.setSitting(tameable, sitting);
    }
    
    public static void setSneaking(final Entity entity, final boolean sneaking) {
        NMS.BRIDGE.setSneaking(entity, sneaking);
    }
    
    public static void setSnifferState(final Entity entity, final SnifferTrait.SnifferState state) {
        NMS.BRIDGE.setSnifferState(entity, state);
    }
    
    public static void setStepHeight(final Entity entity, final float height) {
        NMS.BRIDGE.setStepHeight(entity, height);
    }
    
    public static void setTeamNameTagVisible(final Team team, final boolean visible) {
        NMS.BRIDGE.setTeamNameTagVisible(team, visible);
    }
    
    public static void setVerticalMovement(final Entity bukkitEntity, final double d) {
        NMS.BRIDGE.setVerticalMovement(bukkitEntity, d);
    }
    
    public static void setWitherInvulnerable(final Wither wither, final boolean charged) {
        NMS.BRIDGE.setWitherCharged(wither, charged);
    }
    
    public static boolean shouldJump(final Entity entity) {
        return NMS.BRIDGE.shouldJump(entity);
    }
    
    public static void shutdown() {
        if (NMS.BRIDGE != null) {
            NMS.BRIDGE.shutdown();
            NMS.BRIDGE = null;
        }
    }
    
    public static void sleep(final Player entity, final boolean sleep) {
        NMS.BRIDGE.sleep(entity, sleep);
    }
    
    public static void trySwim(final Entity entity) {
        trySwim(entity, SwimmingExaminer.isWaterMob(entity) ? 0.02f : 0.04f);
    }
    
    public static void trySwim(final Entity entity, final float power) {
        NMS.BRIDGE.trySwim(entity, power);
    }
    
    public static void updateInventoryTitle(final Player player, final InventoryView view, final String newTitle) {
        NMS.BRIDGE.updateInventoryTitle(player, view, newTitle);
    }
    
    public static void updateNavigationWorld(final Entity entity, final World world) {
        NMS.BRIDGE.updateNavigationWorld(entity, world);
    }
    
    public static void updatePathfindingRange(final NPC npc, final float pathfindingRange) {
        NMS.BRIDGE.updatePathfindingRange(npc, pathfindingRange);
    }
    
    static {
        NMS.LOOKUP = MethodHandles.lookup();
        giveReflectiveAccess(Field.class, NMS.class);
        NMS.MODIFIERS_FIELD = getField(Field.class, "modifiers", false);
    }
}
