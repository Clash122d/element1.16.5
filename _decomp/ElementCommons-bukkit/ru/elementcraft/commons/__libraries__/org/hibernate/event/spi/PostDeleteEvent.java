// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.event.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;

public class PostDeleteEvent extends AbstractEvent
{
    private final Object entity;
    private final EntityPersister persister;
    private final Object id;
    private final Object[] deletedState;
    
    public PostDeleteEvent(final Object entity, final Object id, final Object[] deletedState, final EntityPersister persister, final EventSource source) {
        super(source);
        this.entity = entity;
        this.id = id;
        this.persister = persister;
        this.deletedState = deletedState;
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
    
    public Object getEntity() {
        return this.entity;
    }
    
    public Object[] getDeletedState() {
        return this.deletedState;
    }
}
