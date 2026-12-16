// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.event.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;

public class PreUpsertEvent extends AbstractPreDatabaseOperationEvent
{
    private final Object[] state;
    
    public PreUpsertEvent(final Object entity, final Object id, final Object[] state, final EntityPersister persister, final EventSource source) {
        super(source, entity, id, persister);
        this.state = state;
    }
    
    public Object[] getState() {
        return this.state;
    }
}
