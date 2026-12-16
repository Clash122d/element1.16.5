// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.protocol.injector;

import com.comphenix.protocol.utility.MinecraftFields;
import com.comphenix.protocol.wrappers.WrappedIntHashMap;
import com.comphenix.protocol.utility.Util;
import org.apache.commons.lang.Validate;
import java.util.Iterator;
import java.util.ArrayList;
import com.comphenix.protocol.reflect.MethodInfo;
import com.comphenix.protocol.reflect.fuzzy.FuzzyMethodContract;
import java.lang.reflect.Method;
import java.lang.reflect.Field;
import com.comphenix.protocol.reflect.fuzzy.AbstractFuzzyMatcher;
import com.comphenix.protocol.reflect.fuzzy.FuzzyFieldContract;
import com.comphenix.protocol.reflect.accessors.Accessors;
import com.comphenix.protocol.utility.MinecraftReflection;
import com.comphenix.protocol.reflect.FuzzyReflection;
import org.bukkit.World;
import java.util.function.Function;
import java.util.Collection;
import com.comphenix.protocol.utility.MinecraftVersion;
import org.bukkit.entity.Player;
import java.util.List;
import org.bukkit.entity.Entity;
import java.util.concurrent.ConcurrentHashMap;
import com.comphenix.protocol.reflect.accessors.FieldAccessor;
import com.comphenix.protocol.reflect.accessors.MethodAccessor;
import java.util.Map;

class EntityUtilities
{
    private static final EntityUtilities INSTANCE;
    private static final boolean NEW_TRACKER;
    private final Map<Class<?>, MethodAccessor> scanPlayersMethods;
    private final Map<Class<?>, FieldAccessor> trackedEntityFields;
    private FieldAccessor chunkMapField;
    private FieldAccessor entityTrackerField;
    private FieldAccessor trackedPlayersField;
    private FieldAccessor trackedEntitiesField;
    private FieldAccessor foliaTrackerField;
    private MethodAccessor getEntity;
    private MethodAccessor getChunkProvider;
    
    private EntityUtilities() {
        this.scanPlayersMethods = new ConcurrentHashMap<Class<?>, MethodAccessor>();
        this.trackedEntityFields = new ConcurrentHashMap<Class<?>, FieldAccessor>();
    }
    
    public static EntityUtilities getInstance() {
        return EntityUtilities.INSTANCE;
    }
    
    public void updateEntity(final Entity entity, final List<Player> observers) {
        if (entity == null || !entity.isValid()) {
            return;
        }
        final Collection<?> trackedPlayers = this.getTrackedPlayers(entity);
        final List<Object> nmsPlayers = this.unwrapBukkit(observers);
        final List<Object> removingEntries = MinecraftVersion.CAVES_CLIFFS_1.atOrAbove() ? this.getPlayerConnections(nmsPlayers) : nmsPlayers;
        trackedPlayers.removeAll(removingEntries);
        final Object trackerEntry = this.getEntityTrackerEntry(entity.getWorld(), entity.getEntityId());
        this.scanPlayersMethods.computeIfAbsent(trackerEntry.getClass(), this::findScanPlayers).invoke(trackerEntry, nmsPlayers);
    }
    
    public Entity getEntity(final World world, final int id) {
        if (EntityUtilities.NEW_TRACKER) {
            final Object level = BukkitUnwrapper.getInstance().unwrapItem(world);
            if (this.getEntity == null) {
                final Method entityGetter = FuzzyReflection.fromObject(level).getMethodByReturnTypeAndParameters("getEntity", MinecraftReflection.getEntityClass(), Integer.TYPE);
                this.getEntity = Accessors.getMethodAccessor(entityGetter);
            }
            final Object entity = this.getEntity.invoke(level, id);
            return (Entity)MinecraftReflection.getBukkitEntity(entity);
        }
        final Object trackerEntry = this.getEntityTrackerEntry(world, id);
        if (trackerEntry == null) {
            return null;
        }
        final FieldAccessor trackedEntityAccessor = this.trackedEntityFields.computeIfAbsent(trackerEntry.getClass(), clz -> {
            try {
                final Field entityField = FuzzyReflection.fromClass(clz, true).getField(FuzzyFieldContract.newBuilder().typeExact(MinecraftReflection.getEntityClass()).build());
                return Accessors.getFieldAccessor(entityField);
            }
            catch (final IllegalArgumentException exception) {
                final Class<?> trackerClass = MinecraftReflection.getEntityTrackerClass();
                final Field entityField2 = FuzzyReflection.fromClass(trackerClass, true).getField(FuzzyFieldContract.newBuilder().typeExact(MinecraftReflection.getEntityClass()).build());
                return Accessors.getFieldAccessor(entityField2);
            }
        });
        final Object entity2 = trackedEntityAccessor.get(trackerEntry);
        return (Entity)MinecraftReflection.getBukkitEntity(entity2);
    }
    
    private MethodAccessor findScanPlayers(final Class<?> trackerClass) {
        final MethodAccessor candidate = Accessors.getMethodAccessorOrNull(trackerClass, "scanPlayers", (Class<?>[])new Class[0]);
        if (candidate != null) {
            return candidate;
        }
        final FuzzyReflection fuzzy = FuzzyReflection.fromClass(trackerClass, true);
        return Accessors.getMethodAccessor(fuzzy.getMethod(FuzzyMethodContract.newBuilder().returnTypeVoid().parameterExactArray(List.class).build()));
    }
    
    public List<Player> getEntityTrackers(final Entity entity) {
        if (entity == null || !entity.isValid()) {
            return new ArrayList<Player>();
        }
        final List<Player> result = new ArrayList<Player>();
        final Collection<?> trackedPlayers = this.getTrackedPlayers(entity);
        for (final Object tracker : trackedPlayers) {
            if (MinecraftVersion.CAVES_CLIFFS_1.atOrAbove() && MinecraftReflection.isServerHandler(tracker)) {
                result.add(MinecraftReflection.getBukkitPlayerFromConnection(tracker));
            }
            else {
                if (!MinecraftReflection.isMinecraftPlayer(tracker)) {
                    continue;
                }
                result.add((Player)MinecraftReflection.getBukkitEntity(tracker));
            }
        }
        return result;
    }
    
    private Collection<?> getTrackedPlayers(final Entity entity) {
        Validate.notNull((Object)entity, "entity cannot be null");
        final Object trackerEntry = this.getEntityTrackerEntry(entity.getWorld(), entity.getEntityId());
        if (trackerEntry == null) {
            throw new IllegalArgumentException("Could not find entity trackers for " + entity);
        }
        if (this.trackedPlayersField == null) {
            this.trackedPlayersField = Accessors.getFieldAccessor(FuzzyReflection.fromObject(trackerEntry).getFieldByType("java\\.util\\..*"));
        }
        Validate.notNull((Object)this.trackedPlayersField, "Could not find trackedPlayers field");
        final Object value = this.trackedPlayersField.get(trackerEntry);
        if (value instanceof Collection) {
            return (Collection)value;
        }
        if (value instanceof Map) {
            return ((Map)value).keySet();
        }
        throw new IllegalStateException("trackedPlayers field was an unknown type: expected Collection or Map, but got " + value.getClass());
    }
    
    private Object getNewEntityTracker(final Object worldServer, final int entityId) {
        if (Util.isUsingFolia()) {
            if (this.getEntity == null) {
                final Method entityGetter = FuzzyReflection.fromObject(worldServer).getMethodByReturnTypeAndParameters("getEntity", MinecraftReflection.getEntityClass(), Integer.TYPE);
                this.getEntity = Accessors.getMethodAccessor(entityGetter);
            }
            final Object entity = this.getEntity.invoke(worldServer, entityId);
            if (this.foliaTrackerField == null) {
                this.foliaTrackerField = Accessors.getFieldAccessor(FuzzyReflection.fromClass(entity.getClass(), false).getField(FuzzyFieldContract.newBuilder().typeExact(MinecraftReflection.getEntityTrackerClass()).build()));
            }
            return this.foliaTrackerField.get(entity);
        }
        if (this.getChunkProvider == null) {
            final Class<?> chunkProviderClass = MinecraftReflection.getChunkProviderServer();
            this.getChunkProvider = Accessors.getMethodAccessor(FuzzyReflection.fromClass(worldServer.getClass(), false).getMethod(FuzzyMethodContract.newBuilder().parameterCount(0).returnTypeExact(chunkProviderClass).build()));
        }
        final Object chunkProvider = this.getChunkProvider.invoke(worldServer, new Object[0]);
        if (this.chunkMapField == null) {
            final Class<?> chunkMapClass = MinecraftReflection.getPlayerChunkMap();
            this.chunkMapField = Accessors.getFieldAccessor(FuzzyReflection.fromClass(chunkProvider.getClass(), false).getField(FuzzyFieldContract.newBuilder().typeExact(chunkMapClass).build()));
        }
        final Object playerChunkMap = this.chunkMapField.get(chunkProvider);
        if (this.trackedEntitiesField == null) {
            if (MinecraftVersion.CAVES_CLIFFS_1.atOrAbove()) {
                this.trackedEntitiesField = Accessors.getFieldAccessor(FuzzyReflection.fromClass(playerChunkMap.getClass(), true).getField(FuzzyFieldContract.newBuilder().banModifier(8).requirePublic().typeExact(MinecraftReflection.getInt2ObjectMapClass()).build()));
            }
            else {
                this.trackedEntitiesField = Accessors.getFieldAccessor(FuzzyReflection.fromClass(playerChunkMap.getClass(), false).getField(FuzzyFieldContract.newBuilder().typeDerivedOf(Map.class).nameExact("trackedEntities").build()));
            }
        }
        final Map<Integer, Object> trackedEntities = (Map<Integer, Object>)this.trackedEntitiesField.get(playerChunkMap);
        return trackedEntities.get(entityId);
    }
    
    private Object getEntityTrackerEntry(final World world, final int entityID) {
        final BukkitUnwrapper unwrapper = new BukkitUnwrapper();
        final Object worldServer = unwrapper.unwrapItem(world);
        if (EntityUtilities.NEW_TRACKER) {
            return this.getNewEntityTracker(worldServer, entityID);
        }
        if (this.entityTrackerField == null) {
            this.entityTrackerField = Accessors.getFieldAccessor(FuzzyReflection.fromObject(worldServer).getFieldByType("tracker", MinecraftReflection.getEntityTrackerClass()));
        }
        final Object tracker = this.entityTrackerField.get(worldServer);
        if (this.trackedEntitiesField == null) {
            this.trackedEntitiesField = Accessors.getFieldAccessor(FuzzyReflection.fromObject(tracker, false).getFieldByType("trackedEntities", MinecraftReflection.getIntHashMapClass()));
        }
        final Object trackedEntities = this.trackedEntitiesField.get(tracker);
        return WrappedIntHashMap.fromHandle(trackedEntities).get(entityID);
    }
    
    private List<Object> getPlayerConnections(final List<Object> nmsPlayers) {
        final List<Object> connections = new ArrayList<Object>(nmsPlayers.size());
        nmsPlayers.forEach(nmsPlayer -> connections.add(MinecraftFields.getPlayerConnection(nmsPlayer)));
        return connections;
    }
    
    private List<Object> unwrapBukkit(final List<Player> players) {
        final List<Object> output = new ArrayList<Object>();
        final BukkitUnwrapper unwrapper = new BukkitUnwrapper();
        for (final Player player : players) {
            final Object result = unwrapper.unwrapItem(player);
            if (result == null) {
                throw new IllegalArgumentException("Cannot unwrap item " + player);
            }
            output.add(result);
        }
        return output;
    }
    
    static {
        INSTANCE = new EntityUtilities();
        NEW_TRACKER = MinecraftVersion.VILLAGE_UPDATE.atOrAbove();
    }
}
