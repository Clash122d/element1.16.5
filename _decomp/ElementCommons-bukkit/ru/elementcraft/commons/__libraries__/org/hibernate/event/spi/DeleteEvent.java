// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.event.spi;

public class DeleteEvent extends AbstractEvent
{
    private Object object;
    private String entityName;
    private boolean cascadeDeleteEnabled;
    private boolean orphanRemovalBeforeUpdates;
    
    public DeleteEvent(final Object object, final EventSource source) {
        super(source);
        if (object == null) {
            throw new IllegalArgumentException("attempt to create delete event with null entity");
        }
        this.object = object;
    }
    
    public DeleteEvent(final String entityName, final Object object, final EventSource source) {
        this(object, source);
        this.entityName = entityName;
    }
    
    public DeleteEvent(final String entityName, final Object object, final boolean cascadeDeleteEnabled, final EventSource source) {
        this(object, source);
        this.entityName = entityName;
        this.cascadeDeleteEnabled = cascadeDeleteEnabled;
    }
    
    public DeleteEvent(final String entityName, final Object object, final boolean cascadeDeleteEnabled, final boolean orphanRemovalBeforeUpdates, final EventSource source) {
        this(object, source);
        this.entityName = entityName;
        this.cascadeDeleteEnabled = cascadeDeleteEnabled;
        this.orphanRemovalBeforeUpdates = orphanRemovalBeforeUpdates;
    }
    
    public Object getObject() {
        return this.object;
    }
    
    public String getEntityName() {
        return this.entityName;
    }
    
    public boolean isCascadeDeleteEnabled() {
        return this.cascadeDeleteEnabled;
    }
    
    public boolean isOrphanRemovalBeforeUpdates() {
        return this.orphanRemovalBeforeUpdates;
    }
}
