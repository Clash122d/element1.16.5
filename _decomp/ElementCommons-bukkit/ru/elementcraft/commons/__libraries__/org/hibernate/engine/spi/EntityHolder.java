// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.JdbcValuesSourceProcessingState;
import ru.elementcraft.commons.__libraries__.org.hibernate.Internal;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.entity.EntityInitializer;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;

@Incubating
public interface EntityHolder
{
    EntityKey getEntityKey();
    
    EntityPersister getDescriptor();
    
    Object getEntity();
    
    Object getProxy();
    
    EntityInitializer<?> getEntityInitializer();
    
    default Object getManagedObject() {
        final Object proxy = this.getProxy();
        return (proxy == null) ? this.getEntity() : proxy;
    }
    
    EntityEntry getEntityEntry();
    
    @Internal
    void setEntityEntry(final EntityEntry p0);
    
    void markAsReloaded(final JdbcValuesSourceProcessingState p0);
    
    boolean isInitialized();
    
    boolean isEventuallyInitialized();
    
    boolean isDetached();
}
