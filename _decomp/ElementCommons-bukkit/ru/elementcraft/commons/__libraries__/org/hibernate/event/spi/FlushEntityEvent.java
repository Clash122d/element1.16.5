// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.event.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EntityEntry;

public class FlushEntityEvent extends AbstractEvent
{
    private Object entity;
    private Object[] propertyValues;
    private Object[] databaseSnapshot;
    private int[] dirtyProperties;
    private boolean hasDirtyCollection;
    private boolean dirtyCheckPossible;
    private boolean dirtyCheckHandledByInterceptor;
    private EntityEntry entityEntry;
    private boolean allowedToReuse;
    private int instanceGenerationId;
    
    public FlushEntityEvent(final EventSource source, final Object entity, final EntityEntry entry) {
        super(source);
        this.entity = entity;
        this.entityEntry = entry;
    }
    
    public EntityEntry getEntityEntry() {
        return this.entityEntry;
    }
    
    public Object[] getDatabaseSnapshot() {
        return this.databaseSnapshot;
    }
    
    public void setDatabaseSnapshot(final Object[] databaseSnapshot) {
        this.databaseSnapshot = databaseSnapshot;
    }
    
    public boolean hasDatabaseSnapshot() {
        return this.databaseSnapshot != null;
    }
    
    public boolean isDirtyCheckHandledByInterceptor() {
        return this.dirtyCheckHandledByInterceptor;
    }
    
    public void setDirtyCheckHandledByInterceptor(final boolean dirtyCheckHandledByInterceptor) {
        this.dirtyCheckHandledByInterceptor = dirtyCheckHandledByInterceptor;
    }
    
    public boolean isDirtyCheckPossible() {
        return this.dirtyCheckPossible;
    }
    
    public void setDirtyCheckPossible(final boolean dirtyCheckPossible) {
        this.dirtyCheckPossible = dirtyCheckPossible;
    }
    
    public int[] getDirtyProperties() {
        return this.dirtyProperties;
    }
    
    public void setDirtyProperties(final int[] dirtyProperties) {
        this.dirtyProperties = dirtyProperties;
    }
    
    public boolean hasDirtyProperties() {
        return this.dirtyProperties != null && this.dirtyProperties.length != 0;
    }
    
    public boolean hasDirtyCollection() {
        return this.hasDirtyCollection;
    }
    
    public void setHasDirtyCollection(final boolean hasDirtyCollection) {
        this.hasDirtyCollection = hasDirtyCollection;
    }
    
    public Object[] getPropertyValues() {
        return this.propertyValues;
    }
    
    public void setPropertyValues(final Object[] propertyValues) {
        this.propertyValues = propertyValues;
    }
    
    public Object getEntity() {
        return this.entity;
    }
    
    public void resetAndReuseEventInstance(final Object entity, final EntityEntry entry) {
        this.entity = entity;
        this.entityEntry = entry;
        this.allowedToReuse = false;
        this.propertyValues = null;
        this.databaseSnapshot = null;
        this.dirtyProperties = null;
        this.hasDirtyCollection = false;
        this.dirtyCheckPossible = false;
        this.dirtyCheckHandledByInterceptor = false;
    }
    
    public boolean isAllowedToReuse() {
        return this.allowedToReuse;
    }
    
    public void setAllowedToReuse(final boolean allowedToReuse) {
        this.allowedToReuse = allowedToReuse;
    }
    
    public int getInstanceGenerationId() {
        return this.instanceGenerationId;
    }
    
    public void setInstanceGenerationId(final int instanceGenerationId) {
        this.instanceGenerationId = instanceGenerationId;
    }
}
