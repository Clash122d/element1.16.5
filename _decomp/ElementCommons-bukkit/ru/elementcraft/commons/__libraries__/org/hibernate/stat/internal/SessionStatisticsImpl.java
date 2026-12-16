// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.stat.internal;

import org.checkerframework.dataflow.qual.SideEffectFree;
import java.util.Collections;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.stat.SessionStatistics;

public class SessionStatisticsImpl implements SessionStatistics
{
    private final SessionImplementor session;
    
    public SessionStatisticsImpl(final SessionImplementor session) {
        this.session = session;
    }
    
    @Override
    public int getEntityCount() {
        return this.session.getPersistenceContextInternal().getNumberOfManagedEntities();
    }
    
    @Override
    public int getCollectionCount() {
        return this.session.getPersistenceContextInternal().getCollectionEntriesSize();
    }
    
    @Override
    public Set<?> getEntityKeys() {
        return Collections.unmodifiableSet((Set<?>)this.session.getPersistenceContextInternal().getEntitiesByKey().keySet());
    }
    
    @Override
    public Set<?> getCollectionKeys() {
        return Collections.unmodifiableSet((Set<?>)this.session.getPersistenceContextInternal().getCollectionsByKey().keySet());
    }
    
    @SideEffectFree
    @Override
    public String toString() {
        return "SessionStatistics[entity count=" + this.getEntityCount() + ",collection count=" + this.getCollectionCount();
    }
}
