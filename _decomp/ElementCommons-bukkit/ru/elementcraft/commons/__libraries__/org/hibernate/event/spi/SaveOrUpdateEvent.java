// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.event.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EntityEntry;

public class SaveOrUpdateEvent extends AbstractEvent
{
    private Object object;
    private Object requestedId;
    private String entityName;
    private Object entity;
    private EntityEntry entry;
    private Object resultId;
    
    public SaveOrUpdateEvent(final String entityName, final Object original, final EventSource source) {
        this(original, source);
        this.entityName = entityName;
    }
    
    public SaveOrUpdateEvent(final String entityName, final Object original, final Object id, final EventSource source) {
        this(entityName, original, source);
        this.requestedId = id;
        if (this.requestedId == null) {
            throw new IllegalArgumentException("attempt to create saveOrUpdate event with null identifier");
        }
    }
    
    public SaveOrUpdateEvent(final Object object, final EventSource source) {
        super(source);
        if (object == null) {
            throw new IllegalArgumentException("attempt to create saveOrUpdate event with null entity");
        }
        this.object = object;
    }
    
    public Object getObject() {
        return this.object;
    }
    
    public void setObject(final Object object) {
        this.object = object;
    }
    
    public Object getRequestedId() {
        return this.requestedId;
    }
    
    public void setRequestedId(final Object requestedId) {
        this.requestedId = requestedId;
    }
    
    public String getEntityName() {
        return this.entityName;
    }
    
    public void setEntityName(final String entityName) {
        this.entityName = entityName;
    }
    
    public Object getEntity() {
        return this.entity;
    }
    
    public void setEntity(final Object entity) {
        this.entity = entity;
    }
    
    public EntityEntry getEntry() {
        return this.entry;
    }
    
    public void setEntry(final EntityEntry entry) {
        this.entry = entry;
    }
    
    public Object getResultId() {
        return this.resultId;
    }
    
    public void setResultId(final Object resultId) {
        this.resultId = resultId;
    }
}
