// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.protocol.wrappers;

import java.lang.reflect.Method;
import com.comphenix.protocol.reflect.MethodInfo;
import com.comphenix.protocol.reflect.fuzzy.FuzzyMethodContract;
import org.apache.commons.lang.Validate;
import java.util.Iterator;
import java.util.Collection;
import java.util.Set;
import com.comphenix.protocol.wrappers.collection.ConvertedMap;
import com.comphenix.protocol.reflect.FieldAccessException;
import java.lang.reflect.Field;
import com.comphenix.protocol.reflect.fuzzy.AbstractFuzzyMatcher;
import com.comphenix.protocol.reflect.fuzzy.FuzzyFieldContract;
import com.comphenix.protocol.reflect.FuzzyReflection;
import java.util.Map;
import org.bukkit.Bukkit;
import com.comphenix.protocol.injector.BukkitUnwrapper;
import com.comphenix.protocol.reflect.accessors.Accessors;
import com.comphenix.protocol.utility.MinecraftReflection;
import org.bukkit.entity.Entity;
import java.util.List;
import java.util.ArrayList;
import com.comphenix.protocol.reflect.accessors.ConstructorAccessor;
import com.comphenix.protocol.reflect.accessors.FieldAccessor;
import com.comphenix.protocol.reflect.accessors.MethodAccessor;

public class LegacyDataWatcher extends AbstractWrapper implements IDataWatcher
{
    private static final Class<?> HANDLE_TYPE;
    private static MethodAccessor GETTER;
    private static MethodAccessor SETTER;
    private static MethodAccessor REGISTER;
    private static FieldAccessor ENTITY_DATA_FIELD;
    private static FieldAccessor ENTITY_FIELD;
    private static FieldAccessor MAP_FIELD;
    private static ConstructorAccessor constructor;
    private static ConstructorAccessor eggConstructor;
    private static Object fakeEntity;
    
    public LegacyDataWatcher(final Object handle) {
        super(LegacyDataWatcher.HANDLE_TYPE);
        this.setHandle(handle);
    }
    
    @Deprecated
    public LegacyDataWatcher() {
        this(new ArrayList<WrappedWatchableObject>());
    }
    
    @Deprecated
    public LegacyDataWatcher(final Entity entity) {
        this(getHandleFromEntity(entity));
    }
    
    @Deprecated
    public LegacyDataWatcher(final List<WrappedWatchableObject> objects) {
        this(newHandle(fakeEntity(), objects));
    }
    
    private static Object newHandle(final Object entity, final List<WrappedWatchableObject> objects) {
        if (LegacyDataWatcher.constructor == null) {
            LegacyDataWatcher.constructor = Accessors.getConstructorAccessor(LegacyDataWatcher.HANDLE_TYPE, MinecraftReflection.getEntityClass(), MinecraftReflection.getArrayClass(MinecraftReflection.getDataWatcherItemClass()));
        }
        final Object[] genericItems = new Object[0];
        return LegacyDataWatcher.constructor.invoke(entity, genericItems);
    }
    
    private static Object fakeEntity() {
        if (LegacyDataWatcher.fakeEntity != null) {
            return LegacyDataWatcher.fakeEntity;
        }
        if (LegacyDataWatcher.eggConstructor == null) {
            LegacyDataWatcher.eggConstructor = Accessors.getConstructorAccessor(MinecraftReflection.getMinecraftClass("world.entity.projectile.EntityEgg", "world.entity.projectile.ThrownEgg", "EntityEgg"), MinecraftReflection.getNmsWorldClass(), Double.TYPE, Double.TYPE, Double.TYPE);
        }
        final Object world = BukkitUnwrapper.getInstance().unwrapItem(Bukkit.getWorlds().get(0));
        return LegacyDataWatcher.fakeEntity = LegacyDataWatcher.eggConstructor.invoke(world, 0, 0, 0);
    }
    
    @Deprecated
    private Map<Integer, Object> getMap() {
        if (LegacyDataWatcher.MAP_FIELD == null) {
            try {
                final FuzzyReflection fuzzy = FuzzyReflection.fromClass(this.handleType, true);
                LegacyDataWatcher.MAP_FIELD = Accessors.getFieldAccessor(fuzzy.getField(FuzzyFieldContract.newBuilder().banModifier(8).typeDerivedOf(Map.class).build()));
            }
            catch (final IllegalArgumentException ex) {
                throw new FieldAccessException("Failed to find watchable object map", ex);
            }
        }
        return (Map)LegacyDataWatcher.MAP_FIELD.get(this.handle);
    }
    
    @Deprecated
    @Override
    public Map<Integer, WrappedWatchableObject> asMap() {
        final Map<Integer, Object> backingMap = this.getMap();
        return new ConvertedMap<Integer, Object, WrappedWatchableObject>(backingMap) {
            @Override
            protected WrappedWatchableObject toOuter(final Object inner) {
                return (inner != null) ? new WrappedWatchableObject(inner) : null;
            }
            
            protected Object toInner(final WrappedWatchableObject outer) {
                return (outer != null) ? outer.getHandle() : null;
            }
        };
    }
    
    @Deprecated
    @Override
    public Set<Integer> getIndexes() {
        return this.getMap().keySet();
    }
    
    @Override
    public List<WrappedWatchableObject> getWatchableObjects() {
        return new ArrayList<WrappedWatchableObject>(this.asMap().values());
    }
    
    @Override
    public Iterator<WrappedWatchableObject> iterator() {
        return this.getWatchableObjects().iterator();
    }
    
    @Override
    public int size() {
        return this.getMap().size();
    }
    
    @Override
    public WrappedWatchableObject getWatchableObject(final int index) {
        final Object handle = this.getMap().get(index);
        if (handle != null) {
            return new WrappedWatchableObject(handle);
        }
        return null;
    }
    
    @Deprecated
    public WrappedWatchableObject removeObject(final int index) {
        return this.remove(index);
    }
    
    @Override
    public WrappedWatchableObject remove(final int index) {
        final Object removed = this.getMap().remove(index);
        return (removed != null) ? new WrappedWatchableObject(removed) : null;
    }
    
    @Override
    public boolean hasIndex(final int index) {
        return this.getMap().containsKey(index);
    }
    
    @Deprecated
    public Set<Integer> indexSet() {
        return this.getIndexes();
    }
    
    @Deprecated
    @Override
    public void clear() {
        this.getMap().clear();
    }
    
    @Override
    public Object getObject(final int index) {
        return this.getObject(WrappedDataWatcher.WrappedDataWatcherObject.fromIndex(index));
    }
    
    @Override
    public Object getObject(final WrappedDataWatcher.WrappedDataWatcherObject object) {
        Validate.notNull((Object)object, "Watcher object cannot be null!");
        if (LegacyDataWatcher.GETTER == null) {
            final FuzzyReflection fuzzy = FuzzyReflection.fromClass(this.handleType, true);
            if (MinecraftReflection.watcherObjectExists()) {
                LegacyDataWatcher.GETTER = Accessors.getMethodAccessor(fuzzy.getMethod(FuzzyMethodContract.newBuilder().parameterExactType(object.getHandleType()).returnTypeExact(Object.class).build(), "get"));
            }
            else {
                LegacyDataWatcher.GETTER = Accessors.getMethodAccessor(fuzzy.getMethod(FuzzyMethodContract.newBuilder().parameterExactType(Integer.TYPE).returnTypeExact(MinecraftReflection.getDataWatcherItemClass()).build()));
            }
        }
        try {
            final Object value = LegacyDataWatcher.GETTER.invoke(this.handle, object.getHandle());
            return WrappedWatchableObject.getWrapped(value);
        }
        catch (final Exception ex) {
            return null;
        }
    }
    
    @Override
    public void setObject(final WrappedDataWatcher.WrappedDataWatcherObject object, final WrappedWatchableObject value, final boolean update) {
        this.setObject(object, value.getRawValue(), update);
    }
    
    @Override
    public void setObject(final WrappedDataWatcher.WrappedDataWatcherObject object, Object value, final boolean update) {
        Validate.notNull((Object)object, "Watcher object cannot be null!");
        if (LegacyDataWatcher.SETTER == null && LegacyDataWatcher.REGISTER == null) {
            final FuzzyReflection fuzzy = FuzzyReflection.fromClass(this.handleType, true);
            final FuzzyMethodContract contract = FuzzyMethodContract.newBuilder().banModifier(8).requireModifier(1).parameterExactArray(object.getHandleType(), Object.class).build();
            final List<Method> methods = fuzzy.getMethodList(contract);
            for (final Method method : methods) {
                if (method.getName().equals("set") || method.getName().equals("watch") || method.getName().equals("b")) {
                    LegacyDataWatcher.SETTER = Accessors.getMethodAccessor(method);
                }
                else {
                    LegacyDataWatcher.REGISTER = Accessors.getMethodAccessor(method);
                }
            }
        }
        value = WrappedWatchableObject.getUnwrapped(value);
        if (this.hasIndex(object.getIndex())) {
            LegacyDataWatcher.SETTER.invoke(this.handle, object.getHandle(), value);
        }
        else {
            object.checkSerializer();
            LegacyDataWatcher.REGISTER.invoke(this.handle, object.getHandle(), value);
        }
        if (update) {
            this.getWatchableObject(object.getIndex()).setDirtyState(update);
        }
    }
    
    @Override
    public IDataWatcher deepClone() {
        final LegacyDataWatcher clone = new LegacyDataWatcher(this.getEntity());
        for (final WrappedWatchableObject wrapper : this) {
            clone.setObject(wrapper.getWatcherObject(), wrapper, false);
        }
        return clone;
    }
    
    private static Object getHandleFromEntity(final Entity entity) {
        if (LegacyDataWatcher.ENTITY_DATA_FIELD == null) {
            LegacyDataWatcher.ENTITY_DATA_FIELD = Accessors.getFieldAccessor(MinecraftReflection.getEntityClass(), MinecraftReflection.getDataWatcherClass(), true);
        }
        final BukkitUnwrapper unwrapper = new BukkitUnwrapper();
        final Object handle = LegacyDataWatcher.ENTITY_DATA_FIELD.get(unwrapper.unwrapItem(entity));
        return handle;
    }
    
    private Object getEntityHandle() {
        if (LegacyDataWatcher.ENTITY_FIELD == null) {
            LegacyDataWatcher.ENTITY_FIELD = Accessors.getFieldAccessor(LegacyDataWatcher.HANDLE_TYPE, MinecraftReflection.getEntityClass(), true);
        }
        final Object entity = LegacyDataWatcher.ENTITY_FIELD.get(this.handle);
        if (entity == null) {
            throw new NullPointerException(this.handle + "." + LegacyDataWatcher.ENTITY_FIELD);
        }
        return entity;
    }
    
    @Override
    public Entity getEntity() {
        final Object entity = this.getEntityHandle();
        return (Entity)MinecraftReflection.getBukkitEntity(entity);
    }
    
    @Override
    public void setEntity(final Entity entity) {
        if (LegacyDataWatcher.ENTITY_FIELD == null) {
            LegacyDataWatcher.ENTITY_FIELD = Accessors.getFieldAccessor(LegacyDataWatcher.HANDLE_TYPE, MinecraftReflection.getEntityClass(), true);
        }
        LegacyDataWatcher.ENTITY_FIELD.set(this.handle, BukkitUnwrapper.getInstance().unwrapItem(entity));
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (!(obj instanceof LegacyDataWatcher)) {
            return false;
        }
        final LegacyDataWatcher other = (LegacyDataWatcher)obj;
        final Iterator<WrappedWatchableObject> first = this.iterator();
        final Iterator<WrappedWatchableObject> second = other.iterator();
        if (this.size() != other.size()) {
            return false;
        }
        while (first.hasNext() && second.hasNext()) {
            if (!first.next().equals(second.next())) {
                return false;
            }
        }
        return true;
    }
    
    @Override
    public int hashCode() {
        return this.getWatchableObjects().hashCode();
    }
    
    @Override
    public String toString() {
        return "LegacyDataWatcher[handle=" + this.handle + "]";
    }
    
    static {
        HANDLE_TYPE = MinecraftReflection.getDataWatcherClass();
        LegacyDataWatcher.GETTER = null;
        LegacyDataWatcher.SETTER = null;
        LegacyDataWatcher.REGISTER = null;
        LegacyDataWatcher.ENTITY_DATA_FIELD = null;
        LegacyDataWatcher.ENTITY_FIELD = null;
        LegacyDataWatcher.MAP_FIELD = null;
        LegacyDataWatcher.constructor = null;
        LegacyDataWatcher.eggConstructor = null;
        LegacyDataWatcher.fakeEntity = null;
    }
}
