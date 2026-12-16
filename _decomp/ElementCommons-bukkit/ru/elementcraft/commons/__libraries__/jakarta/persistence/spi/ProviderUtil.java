// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jakarta.persistence.spi;

public interface ProviderUtil
{
    LoadState isLoadedWithoutReference(final Object p0, final String p1);
    
    LoadState isLoadedWithReference(final Object p0, final String p1);
    
    LoadState isLoaded(final Object p0);
}
