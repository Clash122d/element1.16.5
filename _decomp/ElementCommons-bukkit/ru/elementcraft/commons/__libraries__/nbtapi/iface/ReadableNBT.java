// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.nbtapi.iface;

import java.io.OutputStream;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.nbtapi.NBTType;
import java.util.UUID;
import org.bukkit.inventory.ItemStack;
import ru.elementcraft.commons.__libraries__.javax.annotation.Nullable;

public interface ReadableNBT
{
    String getString(final String p0);
    
    Integer getInteger(final String p0);
    
    Double getDouble(final String p0);
    
    Byte getByte(final String p0);
    
    Short getShort(final String p0);
    
    Long getLong(final String p0);
    
    Float getFloat(final String p0);
    
    @Nullable
    byte[] getByteArray(final String p0);
    
    @Nullable
    int[] getIntArray(final String p0);
    
    @Nullable
    long[] getLongArray(final String p0);
    
    Boolean getBoolean(final String p0);
    
    @Nullable
    ItemStack getItemStack(final String p0);
    
    @Nullable
    ItemStack[] getItemStackArray(final String p0);
    
    @Nullable
    UUID getUUID(final String p0);
    
    boolean hasTag(final String p0);
    
    default boolean hasTag(final String key, final NBTType type) {
        return this.hasTag(key) && this.getType(key) == type;
    }
    
    Set<String> getKeys();
    
    @Nullable
    ReadableNBT getCompound(final String p0);
    
    ReadableNBTList<String> getStringList(final String p0);
    
    ReadableNBTList<Integer> getIntegerList(final String p0);
    
    ReadableNBTList<int[]> getIntArrayList(final String p0);
    
    ReadableNBTList<UUID> getUUIDList(final String p0);
    
    ReadableNBTList<Float> getFloatList(final String p0);
    
    ReadableNBTList<Double> getDoubleList(final String p0);
    
    ReadableNBTList<Long> getLongList(final String p0);
    
    @Nullable
    NBTType getListType(final String p0);
    
    ReadableNBTList<ReadWriteNBT> getCompoundList(final String p0);
    
     <T> T getOrDefault(final String p0, final T p1);
    
    @Nullable
     <T> T getOrNull(final String p0, final Class<?> p1);
    
    @Nullable
     <T> T resolveOrNull(final String p0, final Class<?> p1);
    
     <T> T resolveOrDefault(final String p0, final T p1);
    
    @Nullable
    ReadableNBT resolveCompound(final String p0);
    
     <T> T get(final String p0, final NBTHandler<T> p1);
    
    @Nullable
     <E extends Enum<E>> E getEnum(final String p0, final Class<E> p1);
    
    NBTType getType(final String p0);
    
    void writeCompound(final OutputStream p0);
    
    String toString();
}
