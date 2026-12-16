// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jakarta.persistence.spi;

import java.util.List;

public interface PersistenceProviderResolver
{
    List<PersistenceProvider> getPersistenceProviders();
    
    void clearCachedProviders();
}
