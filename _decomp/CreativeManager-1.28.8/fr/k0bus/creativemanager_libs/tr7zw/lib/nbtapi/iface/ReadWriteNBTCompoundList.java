// 
// Decompiled by Procyon v0.6.0
// 

package fr.k0bus.creativemanager_libs.tr7zw.lib.nbtapi.iface;

import java.util.function.Predicate;

public interface ReadWriteNBTCompoundList extends ReadableNBTList<ReadWriteNBT>
{
    ReadWriteNBT addCompound();
    
    ReadWriteNBT remove(final int p0);
    
    void clear();
    
    boolean removeIf(final Predicate<? super ReadWriteNBT> p0);
}
