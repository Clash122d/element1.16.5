// 
// Decompiled by Procyon v0.6.0
// 

package eu.decentsoftware.holograms.libs.nbtapi.iface;

import javax.annotation.Nonnull;

public interface NBTHandler<T>
{
    default boolean fuzzyMatch(final Object obj) {
        return false;
    }
    
    void set(@Nonnull final ReadWriteNBT p0, @Nonnull final String p1, @Nonnull final T p2);
    
    T get(@Nonnull final ReadableNBT p0, @Nonnull final String p1);
}
