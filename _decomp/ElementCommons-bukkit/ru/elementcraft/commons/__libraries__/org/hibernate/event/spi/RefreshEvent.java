// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.event.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.LockMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockOptions;

public class RefreshEvent extends AbstractEvent
{
    private final Object object;
    private String entityName;
    private LockOptions lockOptions;
    
    public RefreshEvent(final Object object, final EventSource source) {
        super(source);
        this.lockOptions = new LockOptions(LockMode.READ);
        if (object == null) {
            throw new IllegalArgumentException("Attempt to generate refresh event with null object");
        }
        this.object = object;
    }
    
    public RefreshEvent(final String entityName, final Object object, final EventSource source) {
        this(object, source);
        this.entityName = entityName;
    }
    
    public RefreshEvent(final Object object, final LockMode lockMode, final EventSource source) {
        this(object, source);
        if (lockMode == null) {
            throw new IllegalArgumentException("Attempt to generate refresh event with null lock mode");
        }
        this.lockOptions.setLockMode(lockMode);
    }
    
    public RefreshEvent(final Object object, final LockOptions lockOptions, final EventSource source) {
        this(object, source);
        if (lockOptions == null) {
            throw new IllegalArgumentException("Attempt to generate refresh event with null lock request");
        }
        this.lockOptions = lockOptions;
    }
    
    public RefreshEvent(final String entityName, final Object object, final LockOptions lockOptions, final EventSource source) {
        this(object, lockOptions, source);
        this.entityName = entityName;
    }
    
    public Object getObject() {
        return this.object;
    }
    
    public LockOptions getLockOptions() {
        return this.lockOptions;
    }
    
    public LockMode getLockMode() {
        return this.lockOptions.getLockMode();
    }
    
    public String getEntityName() {
        return this.entityName;
    }
    
    public void setEntityName(final String entityName) {
        this.entityName = entityName;
    }
    
    public int getLockTimeout() {
        return this.lockOptions.getTimeOut();
    }
    
    public boolean getLockScope() {
        return this.lockOptions.getScope();
    }
}
