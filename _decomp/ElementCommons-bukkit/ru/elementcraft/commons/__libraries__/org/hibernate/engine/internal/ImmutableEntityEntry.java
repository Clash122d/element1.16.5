// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.AssertionFailure;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EntityEntry;
import java.io.ObjectInputStream;
import ru.elementcraft.commons.__libraries__.org.hibernate.UnsupportedLockAttemptException;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.PersistenceContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.Status;

public final class ImmutableEntityEntry extends AbstractEntityEntry
{
    public ImmutableEntityEntry(final Status status, final Object[] loadedState, final Object rowId, final Object id, final Object version, final LockMode lockMode, final boolean existsInDatabase, final EntityPersister persister, final boolean disableVersionIncrement) {
        super(status, loadedState, rowId, id, version, lockMode, existsInDatabase, persister, disableVersionIncrement, null);
    }
    
    private ImmutableEntityEntry(final SessionFactoryImplementor factory, final String entityName, final Object id, final Status status, final Status previousStatus, final Object[] loadedState, final Object[] deletedState, final Object version, final LockMode lockMode, final boolean existsInDatabase, final boolean isBeingReplicated, final PersistenceContext persistenceContext) {
        super(factory, entityName, id, status, previousStatus, loadedState, deletedState, version, lockMode, existsInDatabase, isBeingReplicated, persistenceContext);
    }
    
    @Override
    public void setLockMode(final LockMode lockMode) {
        switch (lockMode) {
            case NONE:
            case READ: {
                this.setCompressedValue(EnumState.LOCK_MODE, lockMode);
                return;
            }
            default: {
                throw new UnsupportedLockAttemptException("Lock mode not supported");
            }
        }
    }
    
    public static EntityEntry deserialize(final ObjectInputStream ois, final PersistenceContext persistenceContext) throws IOException, ClassNotFoundException {
        final String previousStatusString;
        return new ImmutableEntityEntry(persistenceContext.getSession().getFactory(), (String)ois.readObject(), ois.readObject(), Status.valueOf((String)ois.readObject()), ((previousStatusString = (String)ois.readObject()).length() == 0) ? null : Status.valueOf(previousStatusString), (Object[])ois.readObject(), (Object[])ois.readObject(), ois.readObject(), LockMode.valueOf((String)ois.readObject()), ois.readBoolean(), ois.readBoolean(), null);
    }
    
    @Override
    public PersistenceContext getPersistenceContext() {
        throw new AssertionFailure("Session/PersistenceContext is not available from an ImmutableEntityEntry");
    }
}
