// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreLogging;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.collection.LoadingCollectionEntry;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.CollectionKey;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.JdbcValuesSourceProcessingState;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.StandardStack;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.PersistenceContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;

public class LoadContexts
{
    private static final CoreMessageLogger log;
    private final PersistenceContext persistenceContext;
    private final StandardStack<JdbcValuesSourceProcessingState> jdbcValuesSourceProcessingStateStack;
    
    public LoadContexts(final PersistenceContext persistenceContext) {
        this.jdbcValuesSourceProcessingStateStack = new StandardStack<JdbcValuesSourceProcessingState>(JdbcValuesSourceProcessingState.class);
        this.persistenceContext = persistenceContext;
    }
    
    public void register(final JdbcValuesSourceProcessingState state) {
        this.jdbcValuesSourceProcessingStateStack.push(state);
    }
    
    public void deregister(final JdbcValuesSourceProcessingState state) {
        final JdbcValuesSourceProcessingState previous = this.jdbcValuesSourceProcessingStateStack.pop();
        if (previous != state) {
            throw new IllegalStateException("Illegal pop() with non-matching JdbcValuesSourceProcessingState");
        }
    }
    
    public boolean isLoadingFinished() {
        return this.jdbcValuesSourceProcessingStateStack.getRoot() == null;
    }
    
    public LoadingCollectionEntry findLoadingCollectionEntry(final CollectionKey collectionKey) {
        return this.jdbcValuesSourceProcessingStateStack.findCurrentFirstWithParameter(collectionKey, JdbcValuesSourceProcessingState::findLoadingCollectionLocally);
    }
    
    public PersistenceContext getPersistenceContext() {
        return this.persistenceContext;
    }
    
    public void cleanup() {
        if (!this.jdbcValuesSourceProcessingStateStack.isEmpty()) {
            LoadContexts.log.debug("LoadContexts still contained JdbcValuesSourceProcessingState registrations on cleanup");
        }
        this.jdbcValuesSourceProcessingStateStack.clear();
    }
    
    static {
        log = CoreLogging.messageLogger(LoadContexts.class);
    }
}
