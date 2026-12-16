// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.event.spi;

public class PersistEvent extends AbstractEvent
{
    private Object object;
    private String entityName;
    
    public PersistEvent(final String entityName, final Object original, final EventSource source) {
        this(original, source);
        this.entityName = entityName;
    }
    
    public PersistEvent(final Object object, final EventSource source) {
        super(source);
        if (object == null) {
            throw new IllegalArgumentException("attempt to create event with null entity");
        }
        this.object = object;
    }
    
    public Object getObject() {
        return this.object;
    }
    
    public void setObject(final Object object) {
        this.object = object;
    }
    
    public String getEntityName() {
        return this.entityName;
    }
    
    public void setEntityName(final String entityName) {
        this.entityName = entityName;
    }
}
