// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.event.spi;

public class MergeEvent extends AbstractEvent
{
    private Object original;
    private Object requestedId;
    private String entityName;
    private Object entity;
    private Object result;
    
    public MergeEvent(final String entityName, final Object original, final EventSource source) {
        this(original, source);
        this.entityName = entityName;
    }
    
    public MergeEvent(final String entityName, final Object original, final Object id, final EventSource source) {
        this(entityName, original, source);
        this.requestedId = id;
        if (this.requestedId == null) {
            throw new IllegalArgumentException("attempt to create merge event with null identifier");
        }
    }
    
    public MergeEvent(final Object object, final EventSource source) {
        super(source);
        if (object == null) {
            throw new IllegalArgumentException("attempt to create merge event with null entity");
        }
        this.original = object;
    }
    
    public Object getOriginal() {
        return this.original;
    }
    
    public void setOriginal(final Object object) {
        this.original = object;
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
    
    public Object getResult() {
        return this.result;
    }
    
    public void setResult(final Object result) {
        this.result = result;
    }
}
