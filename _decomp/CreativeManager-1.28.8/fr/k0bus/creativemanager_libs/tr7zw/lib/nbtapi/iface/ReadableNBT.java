// 
// Decompiled by Procyon v0.6.0
// 

package fr.k0bus.creativemanager_libs.tr7zw.lib.nbtapi.iface;

import java.io.OutputStream;
import fr.k0bus.creativemanager_libs.tr7zw.lib.nbtapi.NBTType;
import java.util.Set;
import java.util.UUID;
import org.bukkit.inventory.ItemStack;

public interface ReadableNBT
{
    String getString(final String p0);
    
    Integer getInteger(final String p0);
    
    Double getDouble(final String p0);
    
    Byte getByte(final String p0);
    
    Short getShort(final String p0);
    
    Long getLong(final String p0);
    
    Float getFloat(final String p0);
    
    byte[] getByteArray(final String p0);
    
    int[] getIntArray(final String p0);
    
    Boolean getBoolean(final String p0);
    
    ItemStack getItemStack(final String p0);
    
    ItemStack[] getItemStackArray(final String p0);
    
    UUID getUUID(final String p0);
    
    boolean hasTag(final String p0);
    
    Set<String> getKeys();
    
    ReadableNBT getCompound(final String p0);
    
    ReadableNBTList<String> getStringList(final String p0);
    
    ReadableNBTList<Integer> getIntegerList(final String p0);
    
    ReadableNBTList<int[]> getIntArrayList(final String p0);
    
    ReadableNBTList<UUID> getUUIDList(final String p0);
    
    ReadableNBTList<Float> getFloatList(final String p0);
    
    ReadableNBTList<Double> getDoubleList(final String p0);
    
    ReadableNBTList<Long> getLongList(final String p0);
    
    NBTType getListType(final String p0);
    
    ReadableNBTList<ReadWriteNBT> getCompoundList(final String p0);
    
     <T> T getOrDefault(final String p0, final T p1);
    
     <T> T getOrNull(final String p0, final Class<?> p1);
    
     <E extends Enum<E>> E getEnum(final String p0, final Class<E> p1);
    
    NBTType getType(final String p0);
    
    void writeCompound(final OutputStream p0);
    
    String toString();
}
