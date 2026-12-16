// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.event.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;

public abstract class AbstractPreDatabaseOperationEvent extends AbstractEvent
{
    private final Object entity;
    private final Object id;
    private final EntityPersister persister;
    
    public AbstractPreDatabaseOperationEvent(final EventSource source, final Object entity, final Object id, final EntityPersister persister) {
        super(source);
        this.entity = entity;
        this.id = id;
        this.persister = persister;
    }
    
    public Object getEntity() {
        return this.entity;
    }
    
    public Object getId() {
        return this.id;
    }
    
    public EntityPersister getPersister() {
        return this.persister;
    }
    
    @Override
    public SessionFactoryImplementor getFactory() {
        return this.persister.getFactory();
    }
}
