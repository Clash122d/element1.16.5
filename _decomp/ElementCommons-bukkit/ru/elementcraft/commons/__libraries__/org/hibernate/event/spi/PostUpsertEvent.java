// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.event.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;

public class PostUpsertEvent extends AbstractEvent
{
    private Object entity;
    private EntityPersister persister;
    private Object[] state;
    private Object id;
    private final int[] dirtyProperties;
    
    public PostUpsertEvent(final Object entity, final Object id, final Object[] state, final int[] dirtyProperties, final EntityPersister persister, final EventSource source) {
        super(source);
        this.entity = entity;
        this.id = id;
        this.state = state;
        this.dirtyProperties = dirtyProperties;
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
    
    public Object[] getState() {
        return this.state;
    }
    
    public int[] getDirtyProperties() {
        return this.dirtyProperties;
    }
}
