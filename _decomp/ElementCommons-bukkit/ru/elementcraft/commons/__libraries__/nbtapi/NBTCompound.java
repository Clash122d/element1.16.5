// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.nbtapi;

import ru.elementcraft.commons.__libraries__.nbtapi.iface.ReadableNBTList;
import ru.elementcraft.commons.__libraries__.nbtapi.iface.ReadWriteNBTList;
import ru.elementcraft.commons.__libraries__.nbtapi.iface.ReadWriteNBTCompoundList;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.nbtapi.utils.nmsmappings.Forge1710Mappings;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.nbtapi.iface.NBTHandler;
import java.io.OutputStream;
import java.util.List;
import ru.elementcraft.commons.__libraries__.nbtapi.utils.PathUtil;
import java.util.Collection;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;
import org.bukkit.inventory.ItemStack;
import ru.elementcraft.commons.__libraries__.nbtapi.utils.CheckUtil;
import ru.elementcraft.commons.__libraries__.nbtapi.utils.MinecraftVersion;
import ru.elementcraft.commons.__libraries__.nbtapi.utils.nmsmappings.ReflectionMethod;
import ru.elementcraft.commons.__libraries__.nbtapi.iface.ReadableNBT;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReadWriteLock;
import ru.elementcraft.commons.__libraries__.nbtapi.iface.ReadWriteNBT;

public class NBTCompound implements ReadWriteNBT
{
    private final ReadWriteLock readWriteLock;
    private final Lock readLock;
    private final Lock writeLock;
    private String compundName;
    private NBTCompound parent;
    private final boolean readOnly;
    private Object readOnlyCache;
    
    protected NBTCompound(final NBTCompound owner, final String name) {
        this(owner, name, false);
    }
    
    protected NBTCompound(final NBTCompound owner, final String name, final boolean readOnly) {
        this.readWriteLock = new ReentrantReadWriteLock();
        this.readLock = this.readWriteLock.readLock();
        this.writeLock = this.readWriteLock.writeLock();
        this.compundName = name;
        this.parent = owner;
        this.readOnly = readOnly;
    }
    
    protected Lock getReadLock() {
        return this.readLock;
    }
    
    protected Lock getWriteLock() {
        return this.writeLock;
    }
    
    protected void saveCompound() {
        if (this.parent != null) {
            this.parent.saveCompound();
        }
    }
    
    protected void setResolvedObject(final Object object) {
        if (this.isClosed()) {
            throw new NbtApiException("Tried using closed NBT data!");
        }
        if (this.readOnly) {
            this.readOnlyCache = object;
        }
    }
    
    protected void setClosed() {
        if (this.parent != null) {
            this.parent.setClosed();
        }
    }
    
    protected boolean isClosed() {
        return this.parent != null && this.parent.isClosed();
    }
    
    protected boolean isReadOnly() {
        return this.readOnly;
    }
    
    protected Object getResolvedObject() {
        if (this.isClosed()) {
            throw new NbtApiException("Tried using closed NBT data!");
        }
        if (this.readOnlyCache != null) {
            return this.readOnlyCache;
        }
        final Object rootnbttag = this.getCompound();
        if (rootnbttag == null) {
            return null;
        }
        if (!NBTReflectionUtil.valideCompound(this)) {
            throw new NbtApiException("The Compound wasn't able to be linked back to the root!");
        }
        final Object workingtag = NBTReflectionUtil.getToCompount(rootnbttag, this);
        if (this.readOnly) {
            this.readOnlyCache = workingtag;
        }
        return workingtag;
    }
    
    public String getName() {
        return this.compundName;
    }
    
    public Object getCompound() {
        return this.parent.getCompound();
    }
    
    protected void setCompound(final Object compound) {
        this.parent.setCompound(compound);
    }
    
    public NBTCompound getParent() {
        return this.parent;
    }
    
    public void mergeCompound(final NBTCompound comp) {
        if (comp == null) {
            return;
        }
        try {
            this.writeLock.lock();
            NBTReflectionUtil.mergeOtherNBTCompound(this, comp);
            this.saveCompound();
        }
        finally {
            this.writeLock.unlock();
        }
    }
    
    @Override
    public void mergeCompound(final ReadableNBT comp) {
        if (comp instanceof NBTCompound) {
            this.mergeCompound((NBTCompound)comp);
            return;
        }
        throw new NbtApiException("Unknown NBT object: " + comp);
    }
    
    @Override
    public void setString(final String key, final String value) {
        try {
            this.writeLock.lock();
            NBTReflectionUtil.setData(this, ReflectionMethod.COMPOUND_SET_STRING, key, value);
            this.saveCompound();
        }
        finally {
            this.writeLock.unlock();
        }
    }
    
    @Override
    public String getString(final String key) {
        try {
            this.readLock.lock();
            return (String)NBTReflectionUtil.getData(this, ReflectionMethod.COMPOUND_GET_STRING, key);
        }
        finally {
            this.readLock.unlock();
        }
    }
    
    @Override
    public void setInteger(final String key, final Integer value) {
        try {
            this.writeLock.lock();
            NBTReflectionUtil.setData(this, ReflectionMethod.COMPOUND_SET_INT, key, value);
            this.saveCompound();
        }
        finally {
            this.writeLock.unlock();
        }
    }
    
    @Override
    public Integer getInteger(final String key) {
        try {
            this.readLock.lock();
            return (Integer)NBTReflectionUtil.getData(this, ReflectionMethod.COMPOUND_GET_INT, key);
        }
        finally {
            this.readLock.unlock();
        }
    }
    
    @Override
    public void setDouble(final String key, final Double value) {
        try {
            this.writeLock.lock();
            NBTReflectionUtil.setData(this, ReflectionMethod.COMPOUND_SET_DOUBLE, key, value);
            this.saveCompound();
        }
        finally {
            this.writeLock.unlock();
        }
    }
    
    @Override
    public Double getDouble(final String key) {
        try {
            this.readLock.lock();
            return (Double)NBTReflectionUtil.getData(this, ReflectionMethod.COMPOUND_GET_DOUBLE, key);
        }
        finally {
            this.readLock.unlock();
        }
    }
    
    @Override
    public void setByte(final String key, final Byte value) {
        try {
            this.writeLock.lock();
            NBTReflectionUtil.setData(this, ReflectionMethod.COMPOUND_SET_BYTE, key, value);
            this.saveCompound();
        }
        finally {
            this.writeLock.unlock();
        }
    }
    
    @Override
    public Byte getByte(final String key) {
        try {
            this.readLock.lock();
            return (Byte)NBTReflectionUtil.getData(this, ReflectionMethod.COMPOUND_GET_BYTE, key);
        }
        finally {
            this.readLock.unlock();
        }
    }
    
    @Override
    public void setShort(final String key, final Short value) {
        try {
            this.writeLock.lock();
            NBTReflectionUtil.setData(this, ReflectionMethod.COMPOUND_SET_SHORT, key, value);
            this.saveCompound();
        }
        finally {
            this.writeLock.unlock();
        }
    }
    
    @Override
    public Short getShort(final String key) {
        try {
            this.readLock.lock();
            return (Short)NBTReflectionUtil.getData(this, ReflectionMethod.COMPOUND_GET_SHORT, key);
        }
        finally {
            this.readLock.unlock();
        }
    }
    
    @Override
    public void setLong(final String key, final Long value) {
        try {
            this.writeLock.lock();
            NBTReflectionUtil.setData(this, ReflectionMethod.COMPOUND_SET_LONG, key, value);
            this.saveCompound();
        }
        finally {
            this.writeLock.unlock();
        }
    }
    
    @Override
    public Long getLong(final String key) {
        try {
            this.readLock.lock();
            return (Long)NBTReflectionUtil.getData(this, ReflectionMethod.COMPOUND_GET_LONG, key);
        }
        finally {
            this.readLock.unlock();
        }
    }
    
    @Override
    public void setFloat(final String key, final Float value) {
        try {
            this.writeLock.lock();
            NBTReflectionUtil.setData(this, ReflectionMethod.COMPOUND_SET_FLOAT, key, value);
            this.saveCompound();
        }
        finally {
            this.writeLock.unlock();
        }
    }
    
    @Override
    public Float getFloat(final String key) {
        try {
            this.readLock.lock();
            return (Float)NBTReflectionUtil.getData(this, ReflectionMethod.COMPOUND_GET_FLOAT, key);
        }
        finally {
            this.readLock.unlock();
        }
    }
    
    @Override
    public void setByteArray(final String key, final byte[] value) {
        try {
            this.writeLock.lock();
            NBTReflectionUtil.setData(this, ReflectionMethod.COMPOUND_SET_BYTEARRAY, key, value);
            this.saveCompound();
        }
        finally {
            this.writeLock.unlock();
        }
    }
    
    @Override
    public byte[] getByteArray(final String key) {
        try {
            this.readLock.lock();
            return (byte[])NBTReflectionUtil.getData(this, ReflectionMethod.COMPOUND_GET_BYTEARRAY, key);
        }
        finally {
            this.readLock.unlock();
        }
    }
    
    @Override
    public void setIntArray(final String key, final int[] value) {
        try {
            this.writeLock.lock();
            NBTReflectionUtil.setData(this, ReflectionMethod.COMPOUND_SET_INTARRAY, key, value);
            this.saveCompound();
        }
        finally {
            this.writeLock.unlock();
        }
    }
    
    @Override
    public int[] getIntArray(final String key) {
        try {
            this.readLock.lock();
            return (int[])NBTReflectionUtil.getData(this, ReflectionMethod.COMPOUND_GET_INTARRAY, key);
        }
        finally {
            this.readLock.unlock();
        }
    }
    
    @Override
    public void setLongArray(final String key, final long[] value) {
        CheckUtil.assertAvailable(MinecraftVersion.MC1_16_R1);
        try {
            this.writeLock.lock();
            NBTReflectionUtil.setData(this, ReflectionMethod.COMPOUND_SET_LONGARRAY, key, value);
            this.saveCompound();
        }
        finally {
            this.writeLock.unlock();
        }
    }
    
    @Override
    public long[] getLongArray(final String key) {
        CheckUtil.assertAvailable(MinecraftVersion.MC1_16_R1);
        try {
            this.readLock.lock();
            return (long[])NBTReflectionUtil.getData(this, ReflectionMethod.COMPOUND_GET_LONGARRAY, key);
        }
        finally {
            this.readLock.unlock();
        }
    }
    
    @Override
    public void setBoolean(final String key, final Boolean value) {
        try {
            this.writeLock.lock();
            NBTReflectionUtil.setData(this, ReflectionMethod.COMPOUND_SET_BOOLEAN, key, value);
            this.saveCompound();
        }
        finally {
            this.writeLock.unlock();
        }
    }
    
    protected void set(final String key, final Object val) {
        NBTReflectionUtil.set(this, key, val);
        this.saveCompound();
    }
    
    @Override
    public Boolean getBoolean(final String key) {
        try {
            this.readLock.lock();
            return (Boolean)NBTReflectionUtil.getData(this, ReflectionMethod.COMPOUND_GET_BOOLEAN, key);
        }
        finally {
            this.readLock.unlock();
        }
    }
    
    @Deprecated
    public void setObject(final String key, final Object value) {
        try {
            this.writeLock.lock();
            NBTReflectionUtil.setObject(this, key, value);
            this.saveCompound();
        }
        finally {
            this.writeLock.unlock();
        }
    }
    
    @Deprecated
    public <T> T getObject(final String key, final Class<T> type) {
        try {
            this.readLock.lock();
            return NBTReflectionUtil.getObject(this, key, type);
        }
        finally {
            this.readLock.unlock();
        }
    }
    
    @Override
    public void setItemStack(final String key, final ItemStack item) {
        try {
            this.writeLock.lock();
            this.removeKey(key);
            this.addCompound(key).mergeCompound(NBTItem.convertItemtoNBT(item));
        }
        finally {
            this.writeLock.unlock();
        }
    }
    
    @Override
    public ItemStack getItemStack(final String key) {
        try {
            this.readLock.lock();
            final NBTCompound comp = this.getCompound(key);
            if (comp == null) {
                return null;
            }
            return NBTItem.convertNBTtoItem(comp);
        }
        finally {
            this.readLock.unlock();
        }
    }
    
    @Override
    public void setItemStackArray(final String key, final ItemStack[] items) {
        try {
            this.writeLock.lock();
            this.removeKey(key);
            this.addCompound(key).mergeCompound(NBTItem.convertItemArraytoNBT(items));
        }
        finally {
            this.writeLock.unlock();
        }
    }
    
    @Override
    public ItemStack[] getItemStackArray(final String key) {
        try {
            this.readLock.lock();
            final NBTCompound comp = this.getCompound(key);
            if (comp == null) {
                return null;
            }
            return NBTItem.convertNBTtoItemArray(comp);
        }
        finally {
            this.readLock.unlock();
        }
    }
    
    @Override
    public void setUUID(final String key, final UUID value) {
        try {
            this.writeLock.lock();
            if (MinecraftVersion.isAtLeastVersion(MinecraftVersion.MC1_16_R1)) {
                NBTReflectionUtil.setData(this, ReflectionMethod.COMPOUND_SET_UUID, key, value);
            }
            else {
                this.setString(key, value.toString());
            }
            this.saveCompound();
        }
        finally {
            this.writeLock.unlock();
        }
    }
    
    @Override
    public UUID getUUID(final String key) {
        try {
            this.readLock.lock();
            if (MinecraftVersion.isAtLeastVersion(MinecraftVersion.MC1_16_R1) && this.getType(key) == NBTType.NBTTagIntArray) {
                return (UUID)NBTReflectionUtil.getData(this, ReflectionMethod.COMPOUND_GET_UUID, key);
            }
            if (this.getType(key) == NBTType.NBTTagString) {
                try {
                    return UUID.fromString(this.getString(key));
                }
                catch (final IllegalArgumentException ex) {
                    return null;
                }
            }
            return null;
        }
        finally {
            this.readLock.unlock();
        }
    }
    
    @Deprecated
    public Boolean hasKey(final String key) {
        return this.hasTag(key);
    }
    
    @Override
    public boolean hasTag(final String key) {
        try {
            this.readLock.lock();
            final Boolean b = (Boolean)NBTReflectionUtil.getData(this, ReflectionMethod.COMPOUND_HAS_KEY, key);
            return b != null && b;
        }
        finally {
            this.readLock.unlock();
        }
    }
    
    @Override
    public void removeKey(final String key) {
        try {
            this.writeLock.lock();
            NBTReflectionUtil.remove(this, key);
            this.saveCompound();
        }
        finally {
            this.writeLock.unlock();
        }
    }
    
    @Override
    public Set<String> getKeys() {
        try {
            this.readLock.lock();
            return new HashSet<String>(NBTReflectionUtil.getKeys(this));
        }
        finally {
            this.readLock.unlock();
        }
    }
    
    public NBTCompound addCompound(final String name) {
        try {
            this.writeLock.lock();
            if (this.getType(name) == NBTType.NBTTagCompound) {
                return this.getCompound(name);
            }
            NBTReflectionUtil.addNBTTagCompound(this, name);
            final NBTCompound comp = this.getCompound(name);
            if (comp == null) {
                throw new NbtApiException("Error while adding Compound, got null!");
            }
            this.saveCompound();
            return comp;
        }
        finally {
            this.writeLock.unlock();
        }
    }
    
    @Override
    public NBTCompound getCompound(final String name) {
        try {
            this.readLock.lock();
            if (this.getType(name) != NBTType.NBTTagCompound) {
                return null;
            }
            final NBTCompound next = new NBTCompound(this, name, this.readOnly);
            if (NBTReflectionUtil.valideCompound(next)) {
                return next;
            }
            return null;
        }
        finally {
            this.readLock.unlock();
        }
    }
    
    @Override
    public NBTCompound getOrCreateCompound(final String name) {
        return this.addCompound(name);
    }
    
    @Override
    public NBTList<String> getStringList(final String name) {
        try {
            this.writeLock.lock();
            final NBTList<String> list = NBTReflectionUtil.getList(this, name, NBTType.NBTTagString, String.class);
            this.saveCompound();
            return list;
        }
        finally {
            this.writeLock.unlock();
        }
    }
    
    @Override
    public NBTList<Integer> getIntegerList(final String name) {
        try {
            this.writeLock.lock();
            final NBTList<Integer> list = NBTReflectionUtil.getList(this, name, NBTType.NBTTagInt, Integer.class);
            this.saveCompound();
            return list;
        }
        finally {
            this.writeLock.unlock();
        }
    }
    
    @Override
    public NBTList<int[]> getIntArrayList(final String name) {
        try {
            this.writeLock.lock();
            final NBTList<int[]> list = NBTReflectionUtil.getList(this, name, NBTType.NBTTagIntArray, int[].class);
            this.saveCompound();
            return list;
        }
        finally {
            this.writeLock.unlock();
        }
    }
    
    @Override
    public NBTList<UUID> getUUIDList(final String name) {
        try {
            this.writeLock.lock();
            final NBTList<UUID> list = NBTReflectionUtil.getList(this, name, NBTType.NBTTagIntArray, UUID.class);
            this.saveCompound();
            return list;
        }
        finally {
            this.writeLock.unlock();
        }
    }
    
    @Override
    public NBTList<Float> getFloatList(final String name) {
        try {
            this.writeLock.lock();
            final NBTList<Float> list = NBTReflectionUtil.getList(this, name, NBTType.NBTTagFloat, Float.class);
            this.saveCompound();
            return list;
        }
        finally {
            this.writeLock.unlock();
        }
    }
    
    @Override
    public NBTList<Double> getDoubleList(final String name) {
        try {
            this.writeLock.lock();
            final NBTList<Double> list = NBTReflectionUtil.getList(this, name, NBTType.NBTTagDouble, Double.class);
            this.saveCompound();
            return list;
        }
        finally {
            this.writeLock.unlock();
        }
    }
    
    @Override
    public NBTList<Long> getLongList(final String name) {
        try {
            this.writeLock.lock();
            final NBTList<Long> list = NBTReflectionUtil.getList(this, name, NBTType.NBTTagLong, Long.class);
            this.saveCompound();
            return list;
        }
        finally {
            this.writeLock.unlock();
        }
    }
    
    @Override
    public NBTType getListType(final String name) {
        try {
            this.readLock.lock();
            if (this.getType(name) != NBTType.NBTTagList) {
                return null;
            }
            return NBTReflectionUtil.getListType(this, name);
        }
        finally {
            this.readLock.unlock();
        }
    }
    
    @Override
    public NBTCompoundList getCompoundList(final String name) {
        try {
            this.writeLock.lock();
            final NBTCompoundList list = (NBTCompoundList)NBTReflectionUtil.getList(this, name, NBTType.NBTTagCompound, NBTListCompound.class);
            this.saveCompound();
            return list;
        }
        finally {
            this.writeLock.unlock();
        }
    }
    
    @Override
    public <T> T getOrDefault(final String key, final T defaultValue) {
        if (defaultValue == null) {
            throw new NullPointerException("Default type in getOrDefault can't be null!");
        }
        if (!this.hasTag(key)) {
            return defaultValue;
        }
        final Class<?> clazz = defaultValue.getClass();
        if (clazz == Boolean.class || clazz == Boolean.TYPE) {
            return (T)this.getBoolean(key);
        }
        if (clazz == Byte.class || clazz == Byte.TYPE) {
            return (T)this.getByte(key);
        }
        if (clazz == Short.class || clazz == Short.TYPE) {
            return (T)this.getShort(key);
        }
        if (clazz == Integer.class || clazz == Integer.TYPE) {
            return (T)this.getInteger(key);
        }
        if (clazz == Long.class || clazz == Long.TYPE) {
            return (T)this.getLong(key);
        }
        if (clazz == Float.class || clazz == Float.TYPE) {
            return (T)this.getFloat(key);
        }
        if (clazz == Double.class || clazz == Double.TYPE) {
            return (T)this.getDouble(key);
        }
        if (clazz == byte[].class) {
            return (T)(Object)this.getByteArray(key);
        }
        if (clazz == int[].class) {
            return (T)(Object)this.getIntArray(key);
        }
        if (clazz == long[].class) {
            return (T)(Object)this.getLongArray(key);
        }
        if (clazz == String.class) {
            return (T)this.getString(key);
        }
        if (clazz == UUID.class) {
            final UUID uuid = this.getUUID(key);
            return (T)((uuid == null) ? defaultValue : uuid);
        }
        if (clazz.isEnum()) {
            final Object obj = this.getEnum(key, defaultValue.getClass());
            return (T)((obj == null) ? defaultValue : obj);
        }
        throw new NbtApiException("Unsupported type for getOrDefault: " + clazz.getName());
    }
    
    @Override
    public <T> T getOrNull(final String key, final Class<?> type) {
        if (type == null) {
            throw new NullPointerException("Default type in getOrNull can't be null!");
        }
        if (!this.hasTag(key)) {
            return null;
        }
        if (type == Boolean.class || type == Boolean.TYPE) {
            return (T)this.getBoolean(key);
        }
        if (type == Byte.class || type == Byte.TYPE) {
            return (T)this.getByte(key);
        }
        if (type == Short.class || type == Short.TYPE) {
            return (T)this.getShort(key);
        }
        if (type == Integer.class || type == Integer.TYPE) {
            return (T)this.getInteger(key);
        }
        if (type == Long.class || type == Long.TYPE) {
            return (T)this.getLong(key);
        }
        if (type == Float.class || type == Float.TYPE) {
            return (T)this.getFloat(key);
        }
        if (type == Double.class || type == Double.TYPE) {
            return (T)this.getDouble(key);
        }
        if (type == byte[].class) {
            return (T)(Object)this.getByteArray(key);
        }
        if (type == int[].class) {
            return (T)(Object)this.getIntArray(key);
        }
        if (type == long[].class) {
            return (T)(Object)this.getLongArray(key);
        }
        if (type == String.class) {
            return (T)this.getString(key);
        }
        if (type == UUID.class) {
            return (T)this.getUUID(key);
        }
        if (type.isEnum()) {
            return this.getEnum(key, type);
        }
        throw new NbtApiException("Unsupported type for getOrNull: " + type.getName());
    }
    
    @Override
    public <T> T resolveOrNull(final String key, final Class<?> type) {
        final List<PathUtil.PathSegment> keys = PathUtil.splitPath(key);
        NBTCompound tag = this;
        for (int i = 0; i < keys.size() - 1; ++i) {
            final PathUtil.PathSegment segment = keys.get(i);
            if (!segment.hasIndex()) {
                tag = tag.getCompound(segment.getPath());
                if (tag == null) {
                    return null;
                }
            }
            else if (tag.getType(segment.getPath()) == NBTType.NBTTagList && tag.getListType(segment.getPath()) == NBTType.NBTTagCompound) {
                final NBTCompoundList list = tag.getCompoundList(segment.getPath());
                if (segment.getIndex() >= 0) {
                    tag = list.get(segment.getIndex());
                }
                else {
                    tag = list.get(list.size() + segment.getIndex());
                }
            }
        }
        final PathUtil.PathSegment segment2 = keys.get(keys.size() - 1);
        if (!segment2.hasIndex()) {
            return (T)tag.getOrNull(segment2.getPath(), type);
        }
        return this.getIndexedValue(tag, segment2, type);
    }
    
    @Override
    public <T> T resolveOrDefault(final String key, final T defaultValue) {
        final List<PathUtil.PathSegment> keys = PathUtil.splitPath(key);
        NBTCompound tag = this;
        for (int i = 0; i < keys.size() - 1; ++i) {
            final PathUtil.PathSegment segment = keys.get(i);
            if (!segment.hasIndex()) {
                tag = tag.getCompound(segment.getPath());
                if (tag == null) {
                    return defaultValue;
                }
            }
            else if (tag.getType(segment.getPath()) == NBTType.NBTTagList && tag.getListType(segment.getPath()) == NBTType.NBTTagCompound) {
                final NBTCompoundList list = tag.getCompoundList(segment.getPath());
                if (segment.getIndex() >= 0) {
                    tag = list.get(segment.getIndex());
                }
                else {
                    tag = list.get(list.size() + segment.getIndex());
                }
            }
        }
        final PathUtil.PathSegment segment2 = keys.get(keys.size() - 1);
        if (!segment2.hasIndex()) {
            return (T)tag.getOrDefault(segment2.getPath(), (Object)defaultValue);
        }
        return this.getIndexedValue(tag, segment2, defaultValue.getClass());
    }
    
    private <T> T getIndexedValue(final NBTCompound comp, final PathUtil.PathSegment segment, final Class<T> type) {
        if (type == String.class) {
            if (comp.getType(segment.getPath()) != NBTType.NBTTagList || comp.getListType(segment.getPath()) != NBTType.NBTTagString) {
                throw new NbtApiException("No fitting list/array found for " + segment.getPath() + " of type " + type);
            }
            if (segment.getIndex() >= 0) {
                return (T)comp.getStringList(segment.getPath()).get(segment.getIndex());
            }
            final List<String> list = comp.getStringList(segment.getPath());
            return (T)list.get(list.size() + segment.getIndex());
        }
        else if (type == Integer.TYPE || type == Integer.class) {
            if (comp.getType(segment.getPath()) != NBTType.NBTTagList || comp.getListType(segment.getPath()) != NBTType.NBTTagInt) {
                if (comp.getType(segment.getPath()) == NBTType.NBTTagIntArray) {
                    if (segment.getIndex() >= 0) {
                        final int[] array = comp.getIntArray(segment.getPath());
                        if (array != null) {
                            return (T)Integer.valueOf(array[segment.getIndex()]);
                        }
                    }
                    else {
                        final int[] array = comp.getIntArray(segment.getPath());
                        if (array != null) {
                            return (T)Integer.valueOf(array[array.length + segment.getIndex()]);
                        }
                    }
                }
                throw new NbtApiException("No fitting list/array found for " + segment.getPath() + " of type " + type);
            }
            if (segment.getIndex() >= 0) {
                return (T)comp.getIntegerList(segment.getPath()).get(segment.getIndex());
            }
            final List<Integer> list2 = comp.getIntegerList(segment.getPath());
            return (T)list2.get(list2.size() + segment.getIndex());
        }
        else if (type == Long.TYPE || type == Long.class) {
            if (comp.getType(segment.getPath()) != NBTType.NBTTagList || comp.getListType(segment.getPath()) != NBTType.NBTTagLong) {
                if (comp.getType(segment.getPath()) == NBTType.NBTTagLongArray) {
                    if (segment.getIndex() >= 0) {
                        final long[] array2 = comp.getLongArray(segment.getPath());
                        if (array2 != null) {
                            return (T)Long.valueOf(array2[segment.getIndex()]);
                        }
                    }
                    else {
                        final long[] array2 = comp.getLongArray(segment.getPath());
                        if (array2 != null) {
                            return (T)Long.valueOf(array2[array2.length + segment.getIndex()]);
                        }
                    }
                }
                throw new NbtApiException("No fitting list/array found for " + segment.getPath() + " of type " + type);
            }
            if (segment.getIndex() >= 0) {
                return (T)comp.getLongList(segment.getPath()).get(segment.getIndex());
            }
            final List<Long> list3 = comp.getLongList(segment.getPath());
            return (T)list3.get(list3.size() + segment.getIndex());
        }
        else if (type == Float.TYPE || type == Float.class) {
            if (comp.getType(segment.getPath()) != NBTType.NBTTagList || comp.getListType(segment.getPath()) != NBTType.NBTTagFloat) {
                throw new NbtApiException("No fitting list/array found for " + segment.getPath() + " of type " + type);
            }
            if (segment.getIndex() >= 0) {
                return (T)comp.getFloatList(segment.getPath()).get(segment.getIndex());
            }
            final List<Float> list4 = comp.getFloatList(segment.getPath());
            return (T)list4.get(list4.size() + segment.getIndex());
        }
        else if (type == Double.TYPE || type == Double.class) {
            if (comp.getType(segment.getPath()) != NBTType.NBTTagList || comp.getListType(segment.getPath()) != NBTType.NBTTagDouble) {
                throw new NbtApiException("No fitting list/array found for " + segment.getPath() + " of type " + type);
            }
            if (segment.getIndex() >= 0) {
                return (T)comp.getDoubleList(segment.getPath()).get(segment.getIndex());
            }
            final List<Double> list5 = comp.getDoubleList(segment.getPath());
            return (T)list5.get(list5.size() + segment.getIndex());
        }
        else if (type == int[].class) {
            if (comp.getType(segment.getPath()) != NBTType.NBTTagList || comp.getListType(segment.getPath()) != NBTType.NBTTagIntArray) {
                throw new NbtApiException("No fitting list/array found for " + segment.getPath() + " of type " + type);
            }
            if (segment.getIndex() >= 0) {
                return (T)(Object)comp.getIntArrayList(segment.getPath()).get(segment.getIndex());
            }
            final List<int[]> list6 = comp.getIntArrayList(segment.getPath());
            return (T)(Object)list6.get(list6.size() + segment.getIndex());
        }
        else {
            if (type == Byte.TYPE || type == Byte.class) {
                if (comp.getType(segment.getPath()) == NBTType.NBTTagByteArray) {
                    if (segment.getIndex() >= 0) {
                        final byte[] array3 = comp.getByteArray(segment.getPath());
                        if (array3 != null) {
                            return (T)Byte.valueOf(array3[segment.getIndex()]);
                        }
                    }
                    else {
                        final byte[] array3 = comp.getByteArray(segment.getPath());
                        if (array3 != null) {
                            return (T)Byte.valueOf(array3[array3.length + segment.getIndex()]);
                        }
                    }
                }
                throw new NbtApiException("No fitting list/array found for " + segment.getPath() + " of type " + type);
            }
            throw new NbtApiException("Unable to get indexed value for type " + type);
        }
    }
    
    @Override
    public ReadWriteNBT resolveCompound(final String key) {
        final List<PathUtil.PathSegment> keys = PathUtil.splitPath(key);
        NBTCompound tag = this;
        for (int i = 0; i < keys.size(); ++i) {
            final PathUtil.PathSegment segment = keys.get(i);
            if (!segment.hasIndex()) {
                tag = tag.getCompound(segment.getPath());
                if (tag == null) {
                    return null;
                }
            }
            else if (tag.getType(segment.getPath()) == NBTType.NBTTagList && tag.getListType(segment.getPath()) == NBTType.NBTTagCompound) {
                final NBTCompoundList list = tag.getCompoundList(segment.getPath());
                if (segment.getIndex() >= 0) {
                    tag = list.get(segment.getIndex());
                }
                else {
                    tag = list.get(list.size() + segment.getIndex());
                }
            }
        }
        return tag;
    }
    
    @Override
    public ReadWriteNBT resolveOrCreateCompound(final String key) {
        final List<PathUtil.PathSegment> keys = PathUtil.splitPath(key);
        NBTCompound tag = this;
        for (int i = 0; i < keys.size(); ++i) {
            final PathUtil.PathSegment segment = keys.get(i);
            if (!segment.hasIndex()) {
                tag = tag.getOrCreateCompound(segment.getPath());
                if (tag == null) {
                    return null;
                }
            }
            else if (tag.getType(segment.getPath()) == NBTType.NBTTagList && tag.getListType(segment.getPath()) == NBTType.NBTTagCompound) {
                final NBTCompoundList list = tag.getCompoundList(segment.getPath());
                if (segment.getIndex() >= 0) {
                    tag = list.get(segment.getIndex());
                }
                else {
                    tag = list.get(list.size() + segment.getIndex());
                }
            }
        }
        return tag;
    }
    
    @Override
    public <E extends Enum<?>> void setEnum(final String key, final E value) {
        if (value == null) {
            this.removeKey(key);
            return;
        }
        this.setString(key, value.name());
    }
    
    @Override
    public <E extends Enum<E>> E getEnum(final String key, final Class<E> type) {
        if (key == null || type == null) {
            return null;
        }
        final String name = this.getString(key);
        if (name == null) {
            return null;
        }
        try {
            return Enum.valueOf(type, name);
        }
        catch (final IllegalArgumentException ex) {
            return null;
        }
    }
    
    @Override
    public NBTType getType(final String name) {
        try {
            this.readLock.lock();
            if (MinecraftVersion.getVersion() == MinecraftVersion.MC1_7_R4) {
                final Object nbtbase = NBTReflectionUtil.getData(this, ReflectionMethod.COMPOUND_GET, name);
                if (nbtbase == null) {
                    return null;
                }
                return NBTType.valueOf((byte)ReflectionMethod.COMPOUND_OWN_TYPE.run(nbtbase, new Object[0]));
            }
            else {
                final Object o = NBTReflectionUtil.getData(this, ReflectionMethod.COMPOUND_GET_TYPE, name);
                if (o == null) {
                    return null;
                }
                return NBTType.valueOf((byte)o);
            }
        }
        finally {
            this.readLock.unlock();
        }
    }
    
    @Override
    public void writeCompound(final OutputStream stream) {
        try {
            this.writeLock.lock();
            NBTReflectionUtil.writeApiNBT(this, stream);
        }
        finally {
            this.writeLock.unlock();
        }
    }
    
    @Override
    public <T> T get(final String key, final NBTHandler<T> handler) {
        return handler.get(this, key);
    }
    
    @Override
    public <T> void set(final String key, final T value, final NBTHandler<T> handler) {
        handler.set(this, key, value);
    }
    
    @Override
    public String toString() {
        return this.asNBTString();
    }
    
    @Deprecated
    public String toString(final String key) {
        return this.asNBTString();
    }
    
    @Override
    public void clearNBT() {
        for (final String key : this.getKeys()) {
            this.removeKey(key);
        }
    }
    
    @Deprecated
    public String asNBTString() {
        try {
            this.readLock.lock();
            final Object comp = this.getResolvedObject();
            if (comp == null) {
                return "{}";
            }
            if (MinecraftVersion.isForgePresent() && MinecraftVersion.getVersion() == MinecraftVersion.MC1_7_R4) {
                return Forge1710Mappings.toString(comp);
            }
            return comp.toString();
        }
        finally {
            this.readLock.unlock();
        }
    }
    
    @Override
    public int hashCode() {
        return this.toString().hashCode();
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (obj instanceof NBTCompound) {
            final NBTCompound other = (NBTCompound)obj;
            if (this.getKeys().equals(other.getKeys())) {
                for (final String key : this.getKeys()) {
                    if (!isEqual(this, other, key)) {
                        return false;
                    }
                }
                return true;
            }
        }
        return false;
    }
    
    private static boolean isEqual(final NBTCompound compA, final NBTCompound compB, final String key) {
        if (compA.getType(key) != compB.getType(key)) {
            return false;
        }
        switch (compA.getType(key)) {
            case NBTTagByte: {
                return compA.getByte(key).equals(compB.getByte(key));
            }
            case NBTTagByteArray: {
                return Arrays.equals(compA.getByteArray(key), compB.getByteArray(key));
            }
            case NBTTagCompound: {
                final NBTCompound tmp = compA.getCompound(key);
                return tmp != null && tmp.equals(compB.getCompound(key));
            }
            case NBTTagDouble: {
                return compA.getDouble(key).equals(compB.getDouble(key));
            }
            case NBTTagEnd: {
                return true;
            }
            case NBTTagFloat: {
                return compA.getFloat(key).equals(compB.getFloat(key));
            }
            case NBTTagInt: {
                return compA.getInteger(key).equals(compB.getInteger(key));
            }
            case NBTTagIntArray: {
                return Arrays.equals(compA.getIntArray(key), compB.getIntArray(key));
            }
            case NBTTagList: {
                return NBTReflectionUtil.getEntry(compA, key).toString().equals(NBTReflectionUtil.getEntry(compB, key).toString());
            }
            case NBTTagLong: {
                return compA.getLong(key).equals(compB.getLong(key));
            }
            case NBTTagShort: {
                return compA.getShort(key).equals(compB.getShort(key));
            }
            case NBTTagString: {
                return compA.getString(key).equals(compB.getString(key));
            }
            case NBTTagLongArray: {
                return Arrays.equals(compA.getLongArray(key), compB.getLongArray(key));
            }
            default: {
                return false;
            }
        }
    }
}
