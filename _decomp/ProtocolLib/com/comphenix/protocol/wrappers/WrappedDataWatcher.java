// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.protocol.wrappers;

import java.lang.reflect.Type;
import com.google.common.collect.ImmutableMap;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Field;
import java.util.HashMap;
import com.comphenix.protocol.reflect.FuzzyReflection;
import com.comphenix.protocol.reflect.accessors.Accessors;
import org.apache.commons.lang.Validate;
import com.comphenix.protocol.reflect.StructureModifier;
import com.comphenix.protocol.reflect.accessors.MethodAccessor;
import com.comphenix.protocol.reflect.accessors.ConstructorAccessor;
import com.comphenix.protocol.utility.MinecraftVersion;
import java.util.ArrayList;
import com.comphenix.protocol.utility.MinecraftReflection;
import com.comphenix.protocol.wrappers.nbt.NbtCompound;
import java.util.UUID;
import org.bukkit.inventory.ItemStack;
import java.util.Optional;
import java.util.Iterator;
import java.util.Set;
import java.util.Map;
import java.util.List;
import org.bukkit.entity.Entity;
import com.google.common.collect.ImmutableBiMap;
import org.jetbrains.annotations.NotNull;

public class WrappedDataWatcher implements IDataWatcher
{
    private static final boolean IN_MEMORY;
    @NotNull
    private final IDataWatcher impl;
    private static final ImmutableBiMap<Class<?>, Integer> CLASS_TO_ID;
    
    private WrappedDataWatcher(final IDataWatcher impl) {
        this.impl = impl;
    }
    
    public WrappedDataWatcher(final Object handle) {
        this.impl = (WrappedDataWatcher.IN_MEMORY ? new InMemoryDataWatcher(handle) : new LegacyDataWatcher(handle));
    }
    
    public WrappedDataWatcher() {
        this.impl = (WrappedDataWatcher.IN_MEMORY ? new InMemoryDataWatcher() : new LegacyDataWatcher());
    }
    
    public WrappedDataWatcher(final Entity entity) {
        this.impl = (WrappedDataWatcher.IN_MEMORY ? new InMemoryDataWatcher(entity) : new LegacyDataWatcher(entity));
    }
    
    public WrappedDataWatcher(final List<WrappedWatchableObject> objects) {
        this.impl = (WrappedDataWatcher.IN_MEMORY ? new InMemoryDataWatcher(objects) : new LegacyDataWatcher(objects));
    }
    
    @Override
    public Map<Integer, WrappedWatchableObject> asMap() {
        return this.impl.asMap();
    }
    
    @Deprecated
    @Override
    public Set<Integer> getIndexes() {
        return this.impl.getIndexes();
    }
    
    @Override
    public List<WrappedWatchableObject> getWatchableObjects() {
        return this.impl.getWatchableObjects();
    }
    
    @Override
    public Iterator<WrappedWatchableObject> iterator() {
        return this.impl.iterator();
    }
    
    @Override
    public int size() {
        return this.impl.size();
    }
    
    @Override
    public WrappedWatchableObject getWatchableObject(final int index) {
        return this.impl.getWatchableObject(index);
    }
    
    @Deprecated
    public WrappedWatchableObject removeObject(final int index) {
        return this.remove(index);
    }
    
    @Override
    public WrappedWatchableObject remove(final int index) {
        return this.impl.remove(index);
    }
    
    @Override
    public boolean hasIndex(final int index) {
        return this.impl.hasIndex(index);
    }
    
    @Deprecated
    public Set<Integer> indexSet() {
        return this.getIndexes();
    }
    
    @Override
    public void clear() {
        this.impl.clear();
    }
    
    public Byte getByte(final int index) {
        return (Byte)this.getObject(index);
    }
    
    public void setByte(final int index, final byte value, final boolean update) {
        this.setObject(new WrappedDataWatcherObject(index, Registry.get(Byte.class)), value, update);
    }
    
    public Short getShort(final int index) {
        return (Short)this.getObject(index);
    }
    
    public Integer getInteger(final int index) {
        return (Integer)this.getObject(index);
    }
    
    public void setInteger(final int index, final Integer value, final boolean update) {
        this.setObject(new WrappedDataWatcherObject(index, Registry.get(Integer.class)), value, update);
    }
    
    public Long getLong(final int index) {
        return (Long)this.getObject(index);
    }
    
    public void setLong(final int index, final Long value, final boolean update) {
        this.setObject(new WrappedDataWatcherObject(index, Registry.get(Long.class)), value, update);
    }
    
    public Float getFloat(final int index) {
        return (Float)this.getObject(index);
    }
    
    public void setFloat(final int index, final Float value, final boolean update) {
        this.setObject(new WrappedDataWatcherObject(index, Registry.get(Float.class)), value, update);
    }
    
    public String getString(final int index) {
        return (String)this.getObject(index);
    }
    
    public void setString(final int index, final String value, final boolean update) {
        this.setObject(new WrappedDataWatcherObject(index, Registry.get(String.class)), value, update);
    }
    
    public WrappedChatComponent getChatComponent(final int index) {
        return (WrappedChatComponent)this.getObject(index);
    }
    
    public void setChatComponent(final int index, final WrappedChatComponent value, final boolean update) {
        this.setObject(new WrappedDataWatcherObject(index, Registry.getChatComponentSerializer()), value, update);
    }
    
    public Optional<WrappedChatComponent> getOptionalChatComponent(final int index) {
        return (Optional)this.getObject(index);
    }
    
    public void setOptionalChatComponent(final int index, final Optional<WrappedChatComponent> value, final boolean update) {
        this.setObject(new WrappedDataWatcherObject(index, Registry.getChatComponentSerializer(true)), value, update);
    }
    
    public ItemStack getItemStack(final int index) {
        return (ItemStack)this.getObject(index);
    }
    
    public void setItemStack(final int index, final ItemStack itemStack, final boolean update) {
        this.setObject(new WrappedDataWatcherObject(index, Registry.getItemStackSerializer(false)), itemStack, update);
    }
    
    public Boolean getBoolean(final int index) {
        return (Boolean)this.getObject(index);
    }
    
    public void setBoolean(final int index, final Boolean value, final boolean update) {
        this.setObject(new WrappedDataWatcherObject(index, Registry.get(Boolean.class)), value, update);
    }
    
    public BlockPosition getPosition(final int index) {
        return (BlockPosition)this.getObject(index);
    }
    
    public void setPosition(final int index, final BlockPosition position, final boolean update) {
        this.setObject(new WrappedDataWatcherObject(index, Registry.getBlockPositionSerializer(false)), position, update);
    }
    
    public Optional<BlockPosition> getOptionalPosition(final int index) {
        return (Optional)this.getObject(index);
    }
    
    public void setOptionalPosition(final int index, final Optional<BlockPosition> position, final boolean update) {
        this.setObject(new WrappedDataWatcherObject(index, Registry.getBlockPositionSerializer(true)), position, update);
    }
    
    public EnumWrappers.Direction getDirection(final int index) {
        return (EnumWrappers.Direction)this.getObject(index);
    }
    
    public void setDirection(final int index, final EnumWrappers.Direction direction, final boolean update) {
        this.setObject(new WrappedDataWatcherObject(index, Registry.getDirectionSerializer()), direction, update);
    }
    
    public Optional<UUID> getOptionalUUID(final int index) {
        return (Optional)this.getObject(index);
    }
    
    public void setOptionalUUID(final int index, final Optional<UUID> uuid, final boolean update) {
        this.setObject(new WrappedDataWatcherObject(index, Registry.getUUIDSerializer(true)), uuid, update);
    }
    
    public WrappedBlockData getBlockState(final int index) {
        return (WrappedBlockData)this.getObject(index);
    }
    
    public void setBlockState(final int index, final WrappedBlockData blockData, final boolean update) {
        this.setObject(new WrappedDataWatcherObject(index, Registry.getBlockDataSerializer(false)), blockData, update);
    }
    
    public Optional<WrappedBlockData> getOptionalBlockState(final int index) {
        return (Optional)this.getObject(index);
    }
    
    public void setOptionalBlockState(final int index, final Optional<WrappedBlockData> value, final boolean update) {
        this.setObject(new WrappedDataWatcherObject(index, Registry.getBlockDataSerializer(true)), value, update);
    }
    
    public NbtCompound getNBTCompound(final int index) {
        return (NbtCompound)this.getObject(index);
    }
    
    public void setNBTCompound(final int index, final NbtCompound nbt, final boolean update) {
        this.setObject(new WrappedDataWatcherObject(index, Registry.getNBTCompoundSerializer()), nbt, update);
    }
    
    public WrappedParticle<?> getParticle(final int index) {
        return (WrappedParticle)this.getObject(index);
    }
    
    public void setParticle(final int index, final WrappedParticle<?> particle, final boolean update) {
        this.setObject(new WrappedDataWatcherObject(index, Registry.get(MinecraftReflection.getParticleParam(), false)), particle, update);
    }
    
    public WrappedVillagerData getVillagerData(final int index) {
        return (WrappedVillagerData)this.getObject(index);
    }
    
    public void setVillagerData(final int index, final WrappedVillagerData data, final boolean update) {
        this.setObject(new WrappedDataWatcherObject(index, Registry.get(WrappedVillagerData.getNmsClass(), false)), data, update);
    }
    
    public Optional<Integer> getOptionalInteger(final int index) {
        return (Optional)this.getObject(index);
    }
    
    public void setOptionalInteger(final int index, final Optional<Integer> value, final boolean update) {
        this.setObject(new WrappedDataWatcherObject(index, Registry.get(Integer.class, true)), value, update);
    }
    
    public EnumWrappers.EntityPose getPose(final int index) {
        return (EnumWrappers.EntityPose)this.getObject(index);
    }
    
    public void setPose(final int index, final EnumWrappers.EntityPose pose, final boolean update) {
        this.setObject(new WrappedDataWatcherObject(index, Registry.get(EnumWrappers.getEntityPoseClass(), false)), pose, update);
    }
    
    public Vector3F getVector3F(final int index) {
        return (Vector3F)this.getObject(index);
    }
    
    public void setVector3F(final int index, final Vector3F vector, final boolean update) {
        this.setObject(new WrappedDataWatcherObject(index, Registry.get(Vector3F.getMinecraftClass(), false)), vector, update);
    }
    
    @Override
    public Object getObject(final int index) {
        return this.getObject(WrappedDataWatcherObject.fromIndex(index));
    }
    
    @Override
    public Object getObject(final WrappedDataWatcherObject object) {
        return this.impl.getObject(object);
    }
    
    public void setObject(final int index, final Object value, final boolean update) {
        if (MinecraftReflection.watcherObjectExists() && !this.hasIndex(index)) {
            throw new IllegalArgumentException("You cannot register objects without a watcher object!");
        }
        this.setObject(WrappedDataWatcherObject.fromIndex(index), value, update);
    }
    
    public void setObject(final int index, final Object value) {
        this.setObject(index, value, false);
    }
    
    public void setObject(final int index, final Serializer serializer, final Object value, final boolean update) {
        this.setObject(new WrappedDataWatcherObject(index, serializer), value, update);
    }
    
    public void setObject(final int index, final Serializer serializer, final Object value) {
        this.setObject(new WrappedDataWatcherObject(index, serializer), value, false);
    }
    
    public void setObject(final int index, final WrappedWatchableObject value, final boolean update) {
        this.setObject(index, value.getRawValue(), update);
    }
    
    public void setObject(final int index, final WrappedWatchableObject value) {
        this.setObject(index, value.getRawValue(), false);
    }
    
    @Override
    public void setObject(final WrappedDataWatcherObject object, final WrappedWatchableObject value, final boolean update) {
        this.setObject(object, value.getRawValue(), update);
    }
    
    public void setObject(final WrappedDataWatcherObject object, final WrappedWatchableObject value) {
        this.setObject(object, value.getRawValue(), false);
    }
    
    @Override
    public void setObject(final WrappedDataWatcherObject object, final Object value, final boolean update) {
        this.impl.setObject(object, value, update);
    }
    
    public void setObject(final WrappedDataWatcherObject object, final Object value) {
        this.setObject(object, value, false);
    }
    
    @Override
    public WrappedDataWatcher deepClone() {
        return new WrappedDataWatcher(this.impl.deepClone());
    }
    
    @Override
    public Object getHandle() {
        return this.impl.getHandle();
    }
    
    public static WrappedDataWatcher getEntityWatcher(final Entity entity) {
        return new WrappedDataWatcher(entity);
    }
    
    @Override
    public Entity getEntity() {
        return this.impl.getEntity();
    }
    
    @Override
    public void setEntity(final Entity entity) {
        this.impl.setEntity(entity);
    }
    
    public List<WrappedDataValue> toDataValueCollection() {
        final List<WrappedWatchableObject> objects = this.impl.getWatchableObjects();
        final List<WrappedDataValue> values = new ArrayList<WrappedDataValue>(objects.size());
        for (final WrappedWatchableObject object : objects) {
            final WrappedDataWatcherObject watcherObj = object.getWatcherObject();
            final Object value = WrappedWatchableObject.getUnwrapped(object.getRawValue());
            values.add(new WrappedDataValue(watcherObj.getIndex(), watcherObj.getSerializer(), value));
        }
        return values;
    }
    
    public static Integer getTypeID(final Class<?> clazz) {
        return (Integer)WrappedDataWatcher.CLASS_TO_ID.get((Object)clazz);
    }
    
    public static Class<?> getTypeClass(final int typeID) {
        return (Class)WrappedDataWatcher.CLASS_TO_ID.inverse().get((Object)typeID);
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (obj instanceof WrappedDataWatcher) {
            final WrappedDataWatcher other = (WrappedDataWatcher)obj;
            return this.impl.equals(other.impl);
        }
        return false;
    }
    
    @Override
    public int hashCode() {
        return this.impl.hashCode();
    }
    
    @Override
    public String toString() {
        return this.impl.toString();
    }
    
    static {
        IN_MEMORY = MinecraftVersion.v1_20_4.atOrAbove();
        CLASS_TO_ID = new ImmutableBiMap.Builder().put((Object)Byte.class, (Object)0).put((Object)Short.class, (Object)1).put((Object)Integer.class, (Object)2).put((Object)Float.class, (Object)3).put((Object)String.class, (Object)4).put((Object)MinecraftReflection.getItemStackClass(), (Object)5).put((Object)MinecraftReflection.getBlockPositionClass(), (Object)6).put((Object)Vector3F.getMinecraftClass(), (Object)7).build();
    }
    
    public static class WrappedDataWatcherObject
    {
        private static final Class<?> HANDLE_TYPE;
        private static ConstructorAccessor constructor;
        private static MethodAccessor getSerializer;
        private StructureModifier<Object> modifier;
        private Object handle;
        
        protected WrappedDataWatcherObject() {
        }
        
        public WrappedDataWatcherObject(final Object handle) {
            this.handle = handle;
            this.modifier = new StructureModifier<Object>(WrappedDataWatcherObject.HANDLE_TYPE).withTarget(handle);
        }
        
        public WrappedDataWatcherObject(final int index, final Serializer serializer) {
            this(newHandle(index, serializer));
        }
        
        static WrappedDataWatcherObject fromIndex(final int index) {
            if (MinecraftReflection.watcherObjectExists()) {
                return new WrappedDataWatcherObject(newHandle(index));
            }
            return new DummyWatcherObject(index);
        }
        
        private static Object newHandle(final int index) {
            Validate.isTrue(index >= 0, "index cannot be negative!");
            if (WrappedDataWatcherObject.constructor == null) {
                WrappedDataWatcherObject.constructor = Accessors.getConstructorAccessor(WrappedDataWatcherObject.HANDLE_TYPE.getConstructors()[0]);
            }
            return WrappedDataWatcherObject.constructor.invoke(index, null);
        }
        
        private static Object newHandle(final int index, final Serializer serializer) {
            Validate.isTrue(index >= 0, "index cannot be negative!");
            Validate.notNull((Object)serializer, "serializer cannot be null!");
            if (WrappedDataWatcherObject.constructor == null) {
                WrappedDataWatcherObject.constructor = Accessors.getConstructorAccessor(WrappedDataWatcherObject.HANDLE_TYPE.getConstructors()[0]);
            }
            final Object handle = serializer.getHandle();
            return WrappedDataWatcherObject.constructor.invoke(index, handle);
        }
        
        public int getIndex() {
            return this.modifier.read(0);
        }
        
        public Serializer getSerializer() {
            if (WrappedDataWatcherObject.getSerializer == null) {
                WrappedDataWatcherObject.getSerializer = Accessors.getMethodAccessor(FuzzyReflection.fromClass(WrappedDataWatcherObject.HANDLE_TYPE, true).getMethodByReturnTypeAndParameters("getSerializer", MinecraftReflection.getDataWatcherSerializerClass(), (Class<?>[])new Class[0]));
            }
            final Object serializer = WrappedDataWatcherObject.getSerializer.invoke(this.handle, new Object[0]);
            if (serializer == null) {
                return null;
            }
            final Serializer wrapper = Registry.fromHandle(serializer);
            if (wrapper != null) {
                return wrapper;
            }
            return new Serializer(null, serializer, false);
        }
        
        public void checkSerializer() {
            Validate.notNull((Object)this.getSerializer(), "You must specify a serializer to register an object!");
        }
        
        public Object getHandle() {
            return this.handle;
        }
        
        public Class<?> getHandleType() {
            return WrappedDataWatcherObject.HANDLE_TYPE;
        }
        
        @Override
        public String toString() {
            return "DataWatcherObject[index=" + this.getIndex() + ", serializer=" + this.getSerializer() + "]";
        }
        
        @Override
        public boolean equals(final Object obj) {
            if (obj == this) {
                return true;
            }
            if (obj instanceof WrappedDataWatcherObject) {
                final WrappedDataWatcherObject other = (WrappedDataWatcherObject)obj;
                return this.handle.equals(other.handle);
            }
            return false;
        }
        
        @Override
        public int hashCode() {
            return this.handle.hashCode();
        }
        
        static {
            HANDLE_TYPE = MinecraftReflection.getDataWatcherObjectClass();
            WrappedDataWatcherObject.constructor = null;
            WrappedDataWatcherObject.getSerializer = null;
        }
    }
    
    private static class DummyWatcherObject extends WrappedDataWatcherObject
    {
        private final int index;
        
        public DummyWatcherObject(final int index) {
            this.index = index;
        }
        
        @Override
        public int getIndex() {
            return this.index;
        }
        
        @Override
        public Serializer getSerializer() {
            return null;
        }
        
        @Override
        public Object getHandle() {
            return this.getIndex();
        }
        
        @Override
        public Class<?> getHandleType() {
            return Integer.TYPE;
        }
        
        @Override
        public void checkSerializer() {
        }
        
        @Override
        public boolean equals(final Object obj) {
            if (obj == this) {
                return true;
            }
            if (obj == null) {
                return false;
            }
            if (obj instanceof DummyWatcherObject) {
                final DummyWatcherObject that = (DummyWatcherObject)obj;
                return this.index == that.index;
            }
            return false;
        }
    }
    
    public static class Serializer extends AbstractWrapper
    {
        private static final Class<?> HANDLE_TYPE;
        private final Class<?> type;
        private final boolean optional;
        
        public Serializer(final Class<?> type, final Object handle, final boolean optional) {
            super(Serializer.HANDLE_TYPE);
            this.type = type;
            this.optional = optional;
            this.setHandle(handle);
        }
        
        public Class<?> getType() {
            return this.type;
        }
        
        public boolean isOptional() {
            return this.optional;
        }
        
        @Override
        public String toString() {
            return "Serializer[type=" + this.type + ", handle=" + this.handle + ", optional=" + this.optional + "]";
        }
        
        static {
            HANDLE_TYPE = MinecraftReflection.getDataWatcherSerializerClass();
        }
    }
    
    public static class Registry
    {
        private static boolean INITIALIZED;
        private static Map<Class<?>, Serializer> RAW_REGISTRY;
        private static Map<Class<?>, Serializer> OPTIONAL_REGISTRY;
        
        public static Serializer get(final Class<?> clazz) {
            Validate.notNull((Object)clazz, "Class cannot be null!");
            initialize();
            final Serializer serializer = Registry.RAW_REGISTRY.getOrDefault(clazz, Registry.OPTIONAL_REGISTRY.getOrDefault(clazz, null));
            if (serializer == null) {
                throw new IllegalArgumentException("No serializer found for " + clazz);
            }
            return serializer;
        }
        
        public static Serializer get(final Class<?> clazz, final boolean optional) {
            Validate.notNull((Object)clazz, "Class cannot be null!");
            initialize();
            final Serializer serializer = optional ? Registry.OPTIONAL_REGISTRY.get(clazz) : Registry.RAW_REGISTRY.get(clazz);
            if (serializer == null) {
                throw new IllegalArgumentException("No serializer found for " + (optional ? ("Optional<" + clazz + ">") : clazz));
            }
            return serializer;
        }
        
        public static Serializer fromHandle(final Object handle) {
            Validate.notNull(handle, "handle cannot be null!");
            initialize();
            for (final Serializer serializer : Registry.RAW_REGISTRY.values()) {
                if (serializer.getHandle().equals(handle)) {
                    return serializer;
                }
            }
            for (final Serializer serializer : Registry.OPTIONAL_REGISTRY.values()) {
                if (serializer.getHandle().equals(handle)) {
                    return serializer;
                }
            }
            return null;
        }
        
        private static void initialize() {
            if (!Registry.INITIALIZED) {
                Registry.INITIALIZED = true;
                final Map<Class<?>, Serializer> rawRegistry = new HashMap<Class<?>, Serializer>();
                final Map<Class<?>, Serializer> optionalRegistry = new HashMap<Class<?>, Serializer>();
                final List<Field> candidates = FuzzyReflection.fromClass(MinecraftReflection.getDataWatcherRegistryClass(), true).getFieldListByType(MinecraftReflection.getDataWatcherSerializerClass());
                for (final Field candidate : candidates) {
                    final Type generic = candidate.getGenericType();
                    if (generic instanceof ParameterizedType) {
                        final ParameterizedType type = (ParameterizedType)generic;
                        final Type[] args = type.getActualTypeArguments();
                        final Type arg = args[0];
                        boolean optional = false;
                        Class<?> innerClass;
                        if (arg instanceof Class) {
                            innerClass = (Class)arg;
                        }
                        else {
                            if (!(arg instanceof ParameterizedType)) {
                                throw new IllegalStateException("Failed to find inner class of field " + candidate);
                            }
                            innerClass = (Class)((ParameterizedType)arg).getActualTypeArguments()[0];
                            optional = true;
                        }
                        Object serializer;
                        try {
                            serializer = candidate.get(null);
                        }
                        catch (final ReflectiveOperationException e) {
                            throw new IllegalStateException("Failed to read field " + candidate);
                        }
                        if (serializer == null) {
                            throw new RuntimeException("Failed to read serializer: " + candidate.getName());
                        }
                        if (optional) {
                            optionalRegistry.put(innerClass, new Serializer(innerClass, serializer, true));
                        }
                        else {
                            rawRegistry.put(innerClass, new Serializer(innerClass, serializer, false));
                        }
                    }
                }
                Registry.RAW_REGISTRY = (Map<Class<?>, Serializer>)ImmutableMap.copyOf((Map)rawRegistry);
                Registry.OPTIONAL_REGISTRY = (Map<Class<?>, Serializer>)ImmutableMap.copyOf((Map)optionalRegistry);
            }
        }
        
        public static Serializer getChatComponentSerializer() {
            return getChatComponentSerializer(false);
        }
        
        public static Serializer getChatComponentSerializer(final boolean optional) {
            return get(MinecraftReflection.getIChatBaseComponentClass(), optional);
        }
        
        public static Serializer getItemStackSerializer(final boolean optional) {
            return get(MinecraftReflection.getItemStackClass(), optional);
        }
        
        public static Serializer getBlockDataSerializer(final boolean optional) {
            return get(MinecraftReflection.getIBlockDataClass(), optional);
        }
        
        public static Serializer getVectorSerializer() {
            return get(Vector3F.getMinecraftClass());
        }
        
        public static Serializer getBlockPositionSerializer(final boolean optional) {
            return get(MinecraftReflection.getBlockPositionClass(), optional);
        }
        
        public static Serializer getDirectionSerializer() {
            return get(EnumWrappers.getDirectionClass());
        }
        
        public static Serializer getUUIDSerializer(final boolean optional) {
            return get(UUID.class, optional);
        }
        
        public static Serializer getNBTCompoundSerializer() {
            return get(MinecraftReflection.getNBTCompoundClass(), false);
        }
        
        static {
            Registry.INITIALIZED = false;
            Registry.RAW_REGISTRY = null;
            Registry.OPTIONAL_REGISTRY = null;
        }
    }
}
