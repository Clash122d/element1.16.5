// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.action.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EntityEntry;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.action.spi.BeforeTransactionCompletionProcess;

public class EntityIncrementVersionProcess implements BeforeTransactionCompletionProcess
{
    private final Object object;
    
    public EntityIncrementVersionProcess(final Object object) {
        this.object = object;
    }
    
    @Override
    public void doBeforeTransactionCompletion(final SessionImplementor session) {
        final EntityEntry entry = session.getPersistenceContext().getEntry(this.object);
        if (entry == null) {
            return;
        }
        final EntityPersister persister = entry.getPersister();
        final Object nextVersion = persister.forceVersionIncrement(entry.getId(), entry.getVersion(), session);
        entry.forceLocked(this.object, nextVersion);
    }
}
