// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.nbtapi.iface;

import ru.elementcraft.commons.__libraries__.javax.annotation.Nullable;
import java.util.UUID;
import org.bukkit.inventory.ItemStack;

public interface ReadWriteNBT extends ReadableNBT
{
    void mergeCompound(final ReadableNBT p0);
    
    void setString(final String p0, final String p1);
    
    void setInteger(final String p0, final Integer p1);
    
    void setDouble(final String p0, final Double p1);
    
    void setByte(final String p0, final Byte p1);
    
    void setShort(final String p0, final Short p1);
    
    void setLong(final String p0, final Long p1);
    
    void setFloat(final String p0, final Float p1);
    
    void setByteArray(final String p0, final byte[] p1);
    
    void setIntArray(final String p0, final int[] p1);
    
    void setLongArray(final String p0, final long[] p1);
    
    void setBoolean(final String p0, final Boolean p1);
    
    void setItemStack(final String p0, final ItemStack p1);
    
    void setItemStackArray(final String p0, final ItemStack[] p1);
    
    void setUUID(final String p0, final UUID p1);
    
    void removeKey(final String p0);
    
    ReadWriteNBT getOrCreateCompound(final String p0);
    
    @Nullable
    ReadWriteNBT getCompound(final String p0);
    
    ReadWriteNBT resolveOrCreateCompound(final String p0);
    
     <T> void set(final String p0, final T p1, final NBTHandler<T> p2);
    
     <E extends Enum<?>> void setEnum(final String p0, final E p1);
    
    ReadWriteNBTList<String> getStringList(final String p0);
    
    ReadWriteNBTList<Integer> getIntegerList(final String p0);
    
    ReadWriteNBTList<int[]> getIntArrayList(final String p0);
    
    ReadWriteNBTList<UUID> getUUIDList(final String p0);
    
    ReadWriteNBTList<Float> getFloatList(final String p0);
    
    ReadWriteNBTList<Double> getDoubleList(final String p0);
    
    ReadWriteNBTList<Long> getLongList(final String p0);
    
    ReadWriteNBTCompoundList getCompoundList(final String p0);
    
    @Nullable
    ReadWriteNBT resolveCompound(final String p0);
    
    void clearNBT();
}
