// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.event.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;

public class PreLoadEvent extends AbstractEvent
{
    private Object entity;
    private Object[] state;
    private Object id;
    private EntityPersister persister;
    
    public PreLoadEvent(final EventSource session) {
        super(session);
    }
    
    public void reset() {
        this.entity = null;
        this.state = null;
        this.id = null;
        this.persister = null;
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
    
    public Object[] getState() {
        return this.state;
    }
    
    public PreLoadEvent setEntity(final Object entity) {
        this.entity = entity;
        return this;
    }
    
    public PreLoadEvent setId(final Object id) {
        this.id = id;
        return this;
    }
    
    public PreLoadEvent setPersister(final EntityPersister persister) {
        this.persister = persister;
        return this;
    }
    
    public PreLoadEvent setState(final Object[] state) {
        this.state = state;
        return this;
    }
}
