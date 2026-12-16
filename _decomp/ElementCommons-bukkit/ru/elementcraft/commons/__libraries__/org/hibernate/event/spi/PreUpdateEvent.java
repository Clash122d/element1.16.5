// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.event.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;

public class PreUpdateEvent extends AbstractPreDatabaseOperationEvent
{
    private final Object[] state;
    private final Object[] oldState;
    
    public PreUpdateEvent(final Object entity, final Object id, final Object[] state, final Object[] oldState, final EntityPersister persister, final EventSource source) {
        super(source, entity, id, persister);
        this.state = state;
        this.oldState = oldState;
    }
    
    public Object[] getState() {
        return this.state;
    }
    
    public Object[] getOldState() {
        return this.oldState;
    }
}
