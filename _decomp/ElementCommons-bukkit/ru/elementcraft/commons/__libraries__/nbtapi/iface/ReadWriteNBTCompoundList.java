// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.nbtapi.iface;

import java.util.function.Predicate;

public interface ReadWriteNBTCompoundList extends ReadableNBTList<ReadWriteNBT>
{
    ReadWriteNBT addCompound();
    
    ReadWriteNBT addCompound(final ReadableNBT p0);
    
    ReadWriteNBT remove(final int p0);
    
    void clear();
    
    boolean removeIf(final Predicate<? super ReadWriteNBT> p0);
}
