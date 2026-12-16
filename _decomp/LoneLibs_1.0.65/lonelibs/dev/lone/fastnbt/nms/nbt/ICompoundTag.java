// 
// Decompiled by Procyon v0.6.0
// 

package lonelibs.dev.lone.fastnbt.nms.nbt;

import com.google.gson.JsonParser;
import java.util.Set;
import dev.lone.fastnbt_benchmark.libs.org.jetbrains.annotations.Nullable;
import java.util.List;
import java.util.UUID;

public interface ICompoundTag<Handle, ListTag, CompoundTag>
{
     <I> I newInstance();
    
    void setByte(final Handle p0, final String p1, final byte p2);
    
    void setShort(final Handle p0, final String p1, final short p2);
    
    void setInt(final Handle p0, final String p1, final int p2);
    
    void setLong(final Handle p0, final String p1, final long p2);
    
    void setUUID(final Handle p0, final String p1, final UUID p2);
    
    void setFloat(final Handle p0, final String p1, final float p2);
    
    void setDouble(final Handle p0, final String p1, final double p2);
    
    void setString(final Handle p0, final String p1, final String p2);
    
    void setByteArray(final Handle p0, final String p1, final byte[] p2);
    
    void setIntArray(final Handle p0, final String p1, final int[] p2);
    
    void setIntegerList(final Handle p0, final String p1, final List<Integer> p2);
    
    void setLongArray(final Handle p0, final String p1, final long[] p2);
    
    void setLongList(final Handle p0, final String p1, final List<Long> p2);
    
    void setBoolean(final Handle p0, final String p1, final boolean p2);
    
    boolean hasKey(final Handle p0, final String p1);
    
    boolean hasUUID(final Handle p0, final String p1);
    
    @Nullable
    UUID getUUID(final Handle p0, final String p1);
    
    byte getByte(final Handle p0, final String p1);
    
    short getShort(final Handle p0, final String p1);
    
    int getInt(final Handle p0, final String p1);
    
    long getLong(final Handle p0, final String p1);
    
    float getFloat(final Handle p0, final String p1);
    
    double getDouble(final Handle p0, final String p1);
    
    @Nullable
    String getString(final Handle p0, final String p1);
    
    byte[] getByteArray(final Handle p0, final String p1);
    
    int[] getIntArray(final Handle p0, final String p1);
    
    long[] getLongArray(final Handle p0, final String p1);
    
    @Nullable
    CompoundTag getCompound(final Handle p0, final String p1);
    
    CompoundTag getOrAddCompound(final Handle p0, final String p1);
    
    @Nullable
    ListTag getList(final Handle p0, final String p1, final int p2);
    
    ListTag getOrAddList(final Handle p0, final String p1, final int p2);
    
    void putTag(final Handle p0, final String p1, final Object p2);
    
    boolean getBoolean(final Handle p0, final String p1);
    
    Set<String> getKeys(final Handle p0);
    
    boolean isEmpty(final Handle p0);
    
    void remove(final Handle p0, final String p1);
    
    void merge(final CompoundTag p0, final CompoundTag p1);
    
    @Nullable
    String toString(final Handle p0);
    
    default boolean isValid(final String component) {
        try {
            return JsonParser.parseString(component).getAsJsonObject() != null;
        }
        catch (final Throwable t) {
            return false;
        }
    }
}
