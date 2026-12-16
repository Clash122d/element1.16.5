// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.action.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EntityEntry;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.lock.OptimisticEntityLockException;
import ru.elementcraft.commons.__libraries__.org.hibernate.pretty.MessageHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.action.spi.BeforeTransactionCompletionProcess;

public class EntityVerifyVersionProcess implements BeforeTransactionCompletionProcess
{
    private final Object object;
    
    public EntityVerifyVersionProcess(final Object object) {
        this.object = object;
    }
    
    @Override
    public void doBeforeTransactionCompletion(final SessionImplementor session) {
        final EntityEntry entry = session.getPersistenceContext().getEntry(this.object);
        if (entry != null) {
            final Object latestVersion = entry.getPersister().getCurrentVersion(entry.getId(), session);
            if (!entry.getVersion().equals(latestVersion)) {
                throw new OptimisticEntityLockException(this.object, "Newer version [" + latestVersion + "] of entity [" + MessageHelper.infoString(entry.getEntityName(), entry.getId()) + "] found in database");
            }
        }
    }
}
