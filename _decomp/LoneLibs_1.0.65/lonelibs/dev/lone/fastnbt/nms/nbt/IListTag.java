// 
// Decompiled by Procyon v0.6.0
// 

package lonelibs.dev.lone.fastnbt.nms.nbt;

import dev.lone.fastnbt_benchmark.libs.org.jetbrains.annotations.Nullable;

public interface IListTag<ListTag, Tag, CompoundTag>
{
    ListTag newNmsInstance();
    
    boolean isEmpty(final ListTag p0);
    
    @Nullable
    CompoundTag getCompoundAt(final ListTag p0, final int p1);
    
    @Nullable
    ListTag getListAt(final ListTag p0, final int p1);
    
    byte getByteAt(final ListTag p0, final int p1);
    
    short getShortAt(final ListTag p0, final int p1);
    
    int getIntAt(final ListTag p0, final int p1);
    
    byte[] getByteArrayAt(final ListTag p0, final int p1);
    
    int[] getIntArrayAt(final ListTag p0, final int p1);
    
    long[] getLongArrayAt(final ListTag p0, final int p1);
    
    double getDoubleAt(final ListTag p0, final int p1);
    
    float getFloatAt(final ListTag p0, final int p1);
    
    String getStringAt(final ListTag p0, final int p1);
    
    int size(final ListTag p0);
    
    Tag get(final ListTag p0, final int p1);
    
    void set(final ListTag p0, final int p1, final Object p2);
    
    void add(final ListTag p0, final int p1, @Nullable final Object p2);
    
    Tag remove(final ListTag p0, final int p1);
    
    String toString(final ListTag p0);
}
