// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.event.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.LockMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockOptions;

public class LoadEvent extends AbstractEvent
{
    private Object entityId;
    private String entityClassName;
    private Object instanceToLoad;
    private final LockOptions lockOptions;
    private final boolean isAssociationFetch;
    private Object result;
    private PostLoadEvent postLoadEvent;
    private Boolean readOnly;
    
    public LoadEvent(final Object entityId, final Object instanceToLoad, final EventSource source, final Boolean readOnly) {
        this(entityId, null, instanceToLoad, LockMode.NONE.toLockOptions(), false, source, readOnly);
    }
    
    public LoadEvent(final Object entityId, final String entityClassName, final LockMode lockMode, final EventSource source, final Boolean readOnly) {
        this(entityId, entityClassName, null, lockMode, false, source, readOnly);
    }
    
    public LoadEvent(final Object entityId, final String entityClassName, final LockOptions lockOptions, final EventSource source, final Boolean readOnly) {
        this(entityId, entityClassName, null, lockOptions, false, source, readOnly);
    }
    
    public LoadEvent(final Object entityId, final String entityClassName, final boolean isAssociationFetch, final EventSource source, final Boolean readOnly) {
        this(entityId, entityClassName, null, LockMode.NONE.toLockOptions(), isAssociationFetch, source, readOnly);
    }
    
    private LoadEvent(final Object entityId, final String entityClassName, final Object instanceToLoad, final LockMode lockMode, final boolean isAssociationFetch, final EventSource source, final Boolean readOnly) {
        this(entityId, entityClassName, instanceToLoad, lockMode.toLockOptions(), isAssociationFetch, source, readOnly);
    }
    
    private LoadEvent(final Object entityId, final String entityClassName, final Object instanceToLoad, final LockOptions lockOptions, final boolean isAssociationFetch, final EventSource source, final Boolean readOnly) {
        super(source);
        if (entityId == null) {
            throw new IllegalArgumentException("id to load is required for loading");
        }
        if (lockOptions.getLockMode() == LockMode.WRITE) {
            throw new IllegalArgumentException("Invalid lock mode for loading");
        }
        if (lockOptions.getLockMode() == null) {
            lockOptions.setLockMode(LockMode.NONE);
        }
        this.entityId = entityId;
        this.entityClassName = entityClassName;
        this.instanceToLoad = instanceToLoad;
        this.lockOptions = lockOptions;
        this.isAssociationFetch = isAssociationFetch;
        this.postLoadEvent = new PostLoadEvent(source);
        this.readOnly = readOnly;
    }
    
    public Object getEntityId() {
        return this.entityId;
    }
    
    public void setEntityId(final Object entityId) {
        this.entityId = entityId;
    }
    
    public String getEntityClassName() {
        return this.entityClassName;
    }
    
    public void setEntityClassName(final String entityClassName) {
        this.entityClassName = entityClassName;
    }
    
    public boolean isAssociationFetch() {
        return this.isAssociationFetch;
    }
    
    public Object getInstanceToLoad() {
        return this.instanceToLoad;
    }
    
    public void setInstanceToLoad(final Object instanceToLoad) {
        this.instanceToLoad = instanceToLoad;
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
    
    public Object getResult() {
        return this.result;
    }
    
    public void setResult(final Object result) {
        this.result = result;
    }
    
    public PostLoadEvent getPostLoadEvent() {
        return this.postLoadEvent;
    }
    
    public void setPostLoadEvent(final PostLoadEvent postLoadEvent) {
        this.postLoadEvent = postLoadEvent;
    }
    
    public Boolean getReadOnly() {
        return this.readOnly;
    }
    
    public void setReadOnly(final Boolean readOnly) {
        this.readOnly = readOnly;
    }
}
