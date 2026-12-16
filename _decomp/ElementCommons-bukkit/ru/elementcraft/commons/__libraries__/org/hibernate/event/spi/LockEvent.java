// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.event.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.LockMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockOptions;

public class LockEvent extends AbstractEvent
{
    private Object object;
    private final LockOptions lockOptions;
    private String entityName;
    
    public LockEvent(final String entityName, final Object original, final LockMode lockMode, final EventSource source) {
        this(original, lockMode, source);
        this.entityName = entityName;
    }
    
    public LockEvent(final String entityName, final Object original, final LockOptions lockOptions, final EventSource source) {
        this(original, lockOptions, source);
        this.entityName = entityName;
    }
    
    public LockEvent(final Object object, final LockMode lockMode, final EventSource source) {
        super(source);
        this.object = object;
        this.lockOptions = lockMode.toLockOptions();
    }
    
    public LockEvent(final Object object, final LockOptions lockOptions, final EventSource source) {
        super(source);
        this.object = object;
        this.lockOptions = lockOptions;
    }
    
    public Object getObject() {
        return this.object;
    }
    
    public void setObject(final Object object) {
        this.object = object;
    }
    
    public LockOptions getLockOptions() {
        return this.lockOptions;
    }
    
    public LockMode getLockMode() {
        return this.lockOptions.getLockMode();
    }
    
    public int getLockTimeout() {
        return this.lockOptions.getTimeOut();
    }
    
    public boolean getLockScope() {
        return this.lockOptions.getScope();
    }
    
    public String getEntityName() {
        return this.entityName;
    }
    
    public void setEntityName(final String entityName) {
        this.entityName = entityName;
    }
}
