// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.event.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;

public class PreDeleteEvent extends AbstractPreDatabaseOperationEvent
{
    private Object[] deletedState;
    
    public PreDeleteEvent(final Object entity, final Object id, final Object[] deletedState, final EntityPersister persister, final EventSource source) {
        super(source, entity, id, persister);
        this.deletedState = deletedState;
    }
    
    public Object[] getDeletedState() {
        return this.deletedState;
    }
}
