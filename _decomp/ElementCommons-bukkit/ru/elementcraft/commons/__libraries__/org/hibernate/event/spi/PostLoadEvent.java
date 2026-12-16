// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.event.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;

public class PostLoadEvent extends AbstractEvent
{
    private Object entity;
    private Object id;
    private EntityPersister persister;
    
    public PostLoadEvent(final EventSource session) {
        super(session);
    }
    
    public void reset() {
        this.entity = null;
        this.id = null;
        this.persister = null;
    }
    
    public Object getEntity() {
        return this.entity;
    }
    
    public EntityPersister getPersister() {
        return this.persister;
    }
    
    public Object getId() {
        return this.id;
    }
    
    public PostLoadEvent setEntity(final Object entity) {
        this.entity = entity;
        return this;
    }
    
    public PostLoadEvent setId(final Object id) {
        this.id = id;
        return this;
    }
    
    public PostLoadEvent setPersister(final EntityPersister persister) {
        this.persister = persister;
        return this;
    }
}
