// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi;

import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;

public interface NaturalIdResolutions
{
    public static final Object INVALID_NATURAL_ID_REFERENCE = new Object();
    
    boolean cacheResolution(final Object p0, final Object p1, final EntityMappingType p2);
    
    Object removeResolution(final Object p0, final Object p1, final EntityMappingType p2);
    
    void cacheResolutionFromLoad(final Object p0, final Object p1, final EntityMappingType p2);
    
    void manageLocalResolution(final Object p0, final Object p1, final EntityMappingType p2, final CachedNaturalIdValueSource p3);
    
    Object removeLocalResolution(final Object p0, final Object p1, final EntityMappingType p2);
    
    void manageSharedResolution(final Object p0, final Object p1, final Object p2, final EntityMappingType p3, final CachedNaturalIdValueSource p4);
    
    void removeSharedResolution(final Object p0, final Object p1, final EntityMappingType p2, final boolean p3);
    
    default void removeSharedResolution(final Object id, final Object naturalId, final EntityMappingType entityDescriptor) {
        this.removeSharedResolution(id, naturalId, entityDescriptor, false);
    }
    
    Object findCachedNaturalIdById(final Object p0, final EntityMappingType p1);
    
    Object findCachedIdByNaturalId(final Object p0, final EntityMappingType p1);
    
    Collection<?> getCachedPkResolutions(final EntityMappingType p0);
    
    void handleSynchronization(final Object p0, final Object p1, final EntityMappingType p2);
    
    void cleanupFromSynchronizations();
    
    void handleEviction(final Object p0, final Object p1, final EntityMappingType p2);
}
