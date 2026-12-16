// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.event.spi;

import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockOptions;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockMode;

public class ResolveNaturalIdEvent extends AbstractEvent
{
    public static final LockMode DEFAULT_LOCK_MODE;
    private final EntityPersister entityPersister;
    private final Map<String, Object> naturalIdValues;
    private final Object[] orderedNaturalIdValues;
    private final LockOptions lockOptions;
    private Object entityId;
    
    public ResolveNaturalIdEvent(final Map<String, Object> naturalIdValues, final EntityPersister entityPersister, final EventSource source) {
        this(naturalIdValues, entityPersister, LockOptions.NONE, source);
    }
    
    public ResolveNaturalIdEvent(final Map<String, Object> naturalIdValues, final EntityPersister entityPersister, final LockOptions lockOptions, final EventSource source) {
        super(source);
        if (entityPersister == null) {
            throw new IllegalArgumentException("EntityPersister is required for loading");
        }
        if (!entityPersister.hasNaturalIdentifier()) {
            throw new HibernateException("Entity did not define a natural-id");
        }
        if (naturalIdValues == null || naturalIdValues.isEmpty()) {
            throw new IllegalArgumentException("natural-id to load is required");
        }
        if (entityPersister.getNaturalIdentifierProperties().length != naturalIdValues.size()) {
            throw new HibernateException(String.format("Entity [%s] defines its natural-id with %d properties but only %d were specified", entityPersister.getEntityName(), entityPersister.getNaturalIdentifierProperties().length, naturalIdValues.size()));
        }
        if (lockOptions.getLockMode() == LockMode.WRITE) {
            throw new IllegalArgumentException("Invalid lock mode for loading");
        }
        if (lockOptions.getLockMode() == null) {
            lockOptions.setLockMode(ResolveNaturalIdEvent.DEFAULT_LOCK_MODE);
        }
        this.entityPersister = entityPersister;
        this.naturalIdValues = naturalIdValues;
        this.lockOptions = lockOptions;
        final int[] naturalIdPropertyPositions = entityPersister.getNaturalIdentifierProperties();
        this.orderedNaturalIdValues = new Object[naturalIdPropertyPositions.length];
        int i = 0;
        for (final int position : naturalIdPropertyPositions) {
            final String propertyName = entityPersister.getPropertyNames()[position];
            if (!naturalIdValues.containsKey(propertyName)) {
                throw new HibernateException(String.format("No value specified for natural-id property %s#%s", this.getEntityName(), propertyName));
            }
            this.orderedNaturalIdValues[i++] = naturalIdValues.get(entityPersister.getPropertyNames()[position]);
        }
    }
    
    public Map<String, Object> getNaturalIdValues() {
        return Collections.unmodifiableMap((Map<? extends String, ?>)this.naturalIdValues);
    }
    
    public Object[] getOrderedNaturalIdValues() {
        return this.orderedNaturalIdValues;
    }
    
    public EntityPersister getEntityPersister() {
        return this.entityPersister;
    }
    
    public String getEntityName() {
        return this.getEntityPersister().getEntityName();
    }
    
    public LockOptions getLockOptions() {
        return this.lockOptions;
    }
    
    public Object getEntityId() {
        return this.entityId;
    }
    
    public void setEntityId(final Object entityId) {
        this.entityId = entityId;
    }
    
    static {
        DEFAULT_LOCK_MODE = LockMode.NONE;
    }
}
