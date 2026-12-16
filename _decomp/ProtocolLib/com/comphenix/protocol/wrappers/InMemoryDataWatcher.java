// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.protocol.wrappers;

import com.comphenix.protocol.utility.MinecraftVersion;
import org.jetbrains.annotations.NotNull;
import com.google.common.collect.Lists;
import java.util.Set;
import com.google.common.collect.ImmutableMap;
import org.jetbrains.annotations.Nullable;
import com.comphenix.protocol.reflect.FieldAccessException;
import java.lang.reflect.Field;
import com.comphenix.protocol.reflect.fuzzy.AbstractFuzzyMatcher;
import com.comphenix.protocol.reflect.fuzzy.FuzzyFieldContract;
import com.comphenix.protocol.reflect.FuzzyReflection;
import com.comphenix.protocol.reflect.accessors.Accessors;
import com.comphenix.protocol.utility.MinecraftReflection;
import java.util.Iterator;
import java.util.List;
import com.comphenix.protocol.injector.BukkitUnwrapper;
import org.bukkit.entity.Entity;
import java.util.HashMap;
import com.comphenix.protocol.reflect.accessors.ConstructorAccessor;
import com.comphenix.protocol.reflect.accessors.FieldAccessor;
import java.util.Map;

public final class InMemoryDataWatcher implements IDataWatcher
{
    private Object entityHandle;
    private Map<Integer, WrappedWatchableObject> entries;
    private static FieldAccessor ENTITY_WATCHER_FIELD;
    private static FieldAccessor WATCHER_ENTITY_FIELD;
    private static FieldAccessor ARRAY_FIELD;
    private static ConstructorAccessor CONSTRUCTOR;
    private static boolean ARRAY_BACKED;
    private static Class<?> SYNCED_DATA_HOLDER_CLASS;
    
    public InMemoryDataWatcher() {
        this.entries = new HashMap<Integer, WrappedWatchableObject>();
    }
    
    public InMemoryDataWatcher(final Object handle) {
        this.entries = new HashMap<Integer, WrappedWatchableObject>();
        this.entityHandle = entityFromWatcherHandle(handle);
        this.populateFromHandle(handle);
    }
    
    public InMemoryDataWatcher(final Entity entity) {
        this.entries = new HashMap<Integer, WrappedWatchableObject>();
        this.entityHandle = BukkitUnwrapper.getInstance().unwrapItem(entity);
        this.populateFromEntity(entity);
    }
    
    public InMemoryDataWatcher(final List<WrappedWatchableObject> objects) {
        this.entries = new HashMap<Integer, WrappedWatchableObject>();
        for (final WrappedWatchableObject obj : objects) {
            this.entries.put(obj.getIndex(), obj);
        }
    }
    
    public static WrappedDataWatcher getEntityWatcher(final Entity entity) {
        return new WrappedDataWatcher(entity);
    }
    
    private static Object entityFromWatcherHandle(final Object handle) {
        if (InMemoryDataWatcher.WATCHER_ENTITY_FIELD == null) {
            InMemoryDataWatcher.WATCHER_ENTITY_FIELD = Accessors.getFieldAccessor(MinecraftReflection.getDataWatcherClass(), InMemoryDataWatcher.SYNCED_DATA_HOLDER_CLASS, true);
        }
        return InMemoryDataWatcher.WATCHER_ENTITY_FIELD.get(handle);
    }
    
    public void populateFromEntity(final Entity entity) {
        this.populateFromEntity(BukkitUnwrapper.getInstance().unwrapItem(entity));
    }
    
    public void applyToEntity(final Entity entity) {
        this.applyToEntity(BukkitUnwrapper.getInstance().unwrapItem(entity));
    }
    
    private void applyToEntity(final Object entityHandle) {
        if (InMemoryDataWatcher.ENTITY_WATCHER_FIELD == null) {
            InMemoryDataWatcher.ENTITY_WATCHER_FIELD = Accessors.getFieldAccessor(MinecraftReflection.getEntityClass(), MinecraftReflection.getDataWatcherClass(), true);
        }
        final Object handle = this.getHandle(entityHandle);
        InMemoryDataWatcher.ENTITY_WATCHER_FIELD.set(entityHandle, handle);
    }
    
    private void populateFromHandle(final Object handle) {
        if (InMemoryDataWatcher.ARRAY_FIELD == null) {
            try {
                final FuzzyReflection fuzzy = FuzzyReflection.fromClass(handle.getClass(), true);
                InMemoryDataWatcher.ARRAY_FIELD = Accessors.getFieldAccessor(fuzzy.getField(FuzzyFieldContract.newBuilder().banModifier(8).typeDerivedOf(Object[].class).build()));
            }
            catch (final IllegalArgumentException ex) {
                throw new FieldAccessException("Failed to find watchable object array", ex);
            }
        }
        final Object[] array;
        final Object[] backing = array = (Object[])InMemoryDataWatcher.ARRAY_FIELD.get(handle);
        for (final Object itemHandle : array) {
            if (itemHandle != null) {
                final WrappedWatchableObject object = new WrappedWatchableObject(itemHandle);
                this.entries.put(object.getIndex(), object);
            }
        }
    }
    
    private void populateFromEntity(final Object entityHandle) {
        if (InMemoryDataWatcher.ENTITY_WATCHER_FIELD == null) {
            InMemoryDataWatcher.ENTITY_WATCHER_FIELD = Accessors.getFieldAccessor(MinecraftReflection.getEntityClass(), MinecraftReflection.getDataWatcherClass(), true);
        }
        final Object handle = InMemoryDataWatcher.ENTITY_WATCHER_FIELD.get(entityHandle);
        this.populateFromHandle(handle);
    }
    
    @Override
    public Object getHandle() {
        return this.getHandle(this.entityHandle);
    }
    
    public Object getHandle(final Object entityHandle) {
        if (InMemoryDataWatcher.CONSTRUCTOR == null) {
            InMemoryDataWatcher.CONSTRUCTOR = Accessors.getConstructorAccessor(MinecraftReflection.getDataWatcherClass(), InMemoryDataWatcher.SYNCED_DATA_HOLDER_CLASS, MinecraftReflection.getArrayClass(MinecraftReflection.getDataWatcherItemClass()));
        }
        if (InMemoryDataWatcher.CONSTRUCTOR == null) {
            throw new IllegalStateException("Cannot find constructor for DataWatcher.");
        }
        final Object[] items = new Object[this.entries.size()];
        for (int i = 0; i < items.length; ++i) {
            items[i] = this.entries.get(i).getHandle();
        }
        return InMemoryDataWatcher.CONSTRUCTOR.invoke(null, entityHandle, items);
    }
    
    @Override
    public IDataWatcher deepClone() {
        final InMemoryDataWatcher clone = new InMemoryDataWatcher();
        clone.entries = new HashMap<Integer, WrappedWatchableObject>(this.entries.size());
        clone.entityHandle = this.entityHandle;
        for (final WrappedWatchableObject object : this) {
            clone.setObject(object.getWatcherObject(), object.getValue(), false);
        }
        return clone;
    }
    
    @Deprecated
    @Nullable
    @Override
    public Entity getEntity() {
        return (this.entityHandle != null) ? ((Entity)MinecraftReflection.getBukkitEntity(this.entityHandle)) : null;
    }
    
    @Deprecated
    @Override
    public void setEntity(final Entity entity) {
        this.entityHandle = BukkitUnwrapper.getInstance().unwrapItem(entity);
    }
    
    @Override
    public Map<Integer, WrappedWatchableObject> asMap() {
        return (Map<Integer, WrappedWatchableObject>)ImmutableMap.copyOf((Map)this.entries);
    }
    
    @Override
    public Set<Integer> getIndexes() {
        return this.entries.keySet();
    }
    
    @Override
    public List<WrappedWatchableObject> getWatchableObjects() {
        return Lists.newArrayList((Iterable)this.entries.values());
    }
    
    @Override
    public int size() {
        return this.entries.size();
    }
    
    @Override
    public WrappedWatchableObject getWatchableObject(final int index) {
        return this.entries.get(index);
    }
    
    @Override
    public WrappedWatchableObject remove(final int index) {
        return this.entries.remove(index);
    }
    
    @Override
    public boolean hasIndex(final int index) {
        return this.entries.containsKey(index);
    }
    
    @Override
    public void clear() {
        this.entries.clear();
    }
    
    @Override
    public Object getObject(final int index) {
        final WrappedWatchableObject obj = this.getWatchableObject(index);
        return (obj != null) ? obj.getValue() : null;
    }
    
    @Override
    public Object getObject(final WrappedDataWatcher.WrappedDataWatcherObject object) {
        return this.getObject(object.getIndex());
    }
    
    @Override
    public void setObject(final WrappedDataWatcher.WrappedDataWatcherObject object, final WrappedWatchableObject value, final boolean update) {
        this.entries.put(object.getIndex(), value);
        if (update) {
            value.setDirtyState(true);
        }
    }
    
    @Override
    public void setObject(final WrappedDataWatcher.WrappedDataWatcherObject object, final Object value, final boolean update) {
        this.setObject(object, new WrappedWatchableObject(object, value), update);
    }
    
    @NotNull
    @Override
    public Iterator<WrappedWatchableObject> iterator() {
        return this.entries.values().iterator();
    }
    
    static {
        InMemoryDataWatcher.ARRAY_BACKED = MinecraftVersion.v1_20_5.atOrAbove();
        InMemoryDataWatcher.SYNCED_DATA_HOLDER_CLASS = (InMemoryDataWatcher.ARRAY_BACKED ? MinecraftReflection.getMinecraftClass("network.syncher.SyncedDataHolder") : MinecraftReflection.getEntityClass());
    }
}
