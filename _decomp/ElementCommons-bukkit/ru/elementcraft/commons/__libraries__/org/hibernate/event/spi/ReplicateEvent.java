// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.event.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.ReplicationMode;

public class ReplicateEvent extends AbstractEvent
{
    private Object object;
    private ReplicationMode replicationMode;
    private String entityName;
    
    public ReplicateEvent(final Object object, final ReplicationMode replicationMode, final EventSource source) {
        this(null, object, replicationMode, source);
    }
    
    public ReplicateEvent(final String entityName, final Object object, final ReplicationMode replicationMode, final EventSource source) {
        super(source);
        this.entityName = entityName;
        if (object == null) {
            throw new IllegalArgumentException("attempt to create replication strategy with null entity");
        }
        if (replicationMode == null) {
            throw new IllegalArgumentException("attempt to create replication strategy with null replication mode");
        }
        this.object = object;
        this.replicationMode = replicationMode;
    }
    
    public Object getObject() {
        return this.object;
    }
    
    public void setObject(final Object object) {
        this.object = object;
    }
    
    public ReplicationMode getReplicationMode() {
        return this.replicationMode;
    }
    
    public void setReplicationMode(final ReplicationMode replicationMode) {
        this.replicationMode = replicationMode;
    }
    
    public String getEntityName() {
        return this.entityName;
    }
    
    public void setEntityName(final String entityName) {
        this.entityName = entityName;
    }
}
