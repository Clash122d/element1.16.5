// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.action.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.CollectionEntry;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.AbstractPersistentCollection;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.EventSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.CollectionPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.PersistentCollection;

public final class QueuedOperationCollectionAction extends CollectionAction
{
    public QueuedOperationCollectionAction(final PersistentCollection<?> collection, final CollectionPersister persister, final Object id, final EventSource session) {
        super(persister, collection, id, session);
    }
    
    @Override
    public void execute() throws HibernateException {
        this.getPersister().processQueuedOps(this.getCollection(), this.getKey(), this.getSession());
        final AbstractPersistentCollection<?> collection = (AbstractPersistentCollection)this.getCollection();
        collection.clearOperationQueue();
        final CollectionEntry ce = this.getSession().getPersistenceContextInternal().getCollectionEntry(this.getCollection());
        if (!ce.isDoremove() && !ce.isDoupdate() && !ce.isDorecreate()) {
            ce.afterAction(this.getCollection());
        }
    }
}
