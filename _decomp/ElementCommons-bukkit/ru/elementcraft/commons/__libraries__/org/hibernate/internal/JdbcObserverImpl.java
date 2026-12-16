// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.internal;

import java.sql.Connection;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionEventListenerManager;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.jdbc.spi.JdbcObserver;

@Deprecated(since = "5.4", forRemoval = true)
public final class JdbcObserverImpl implements JdbcObserver
{
    private final ConnectionObserverStatsBridge observer;
    private final SessionEventListenerManager eventListenerManager;
    private final Runnable abortBatch;
    
    public JdbcObserverImpl(final ConnectionObserverStatsBridge observer, final SessionEventListenerManager eventListenerManager, final Runnable abortBatch) {
        this.observer = observer;
        this.eventListenerManager = eventListenerManager;
        this.abortBatch = abortBatch;
    }
    
    @Override
    public void jdbcConnectionAcquisitionStart() {
    }
    
    @Override
    public void jdbcConnectionAcquisitionEnd(final Connection connection) {
        this.observer.physicalConnectionObtained(connection);
    }
    
    @Override
    public void jdbcConnectionReleaseStart() {
    }
    
    @Override
    public void jdbcConnectionReleaseEnd() {
        this.observer.physicalConnectionReleased();
    }
    
    @Override
    public void jdbcPrepareStatementStart() {
        this.eventListenerManager.jdbcPrepareStatementStart();
    }
    
    @Override
    public void jdbcPrepareStatementEnd() {
        this.observer.statementPrepared();
        this.eventListenerManager.jdbcPrepareStatementEnd();
    }
    
    @Override
    public void jdbcExecuteStatementStart() {
        this.eventListenerManager.jdbcExecuteStatementStart();
    }
    
    @Override
    public void jdbcExecuteStatementEnd() {
        this.eventListenerManager.jdbcExecuteStatementEnd();
    }
    
    @Override
    public void jdbcExecuteBatchStart() {
        this.eventListenerManager.jdbcExecuteBatchStart();
    }
    
    @Override
    public void jdbcExecuteBatchEnd() {
        this.eventListenerManager.jdbcExecuteBatchEnd();
    }
    
    @Override
    public void jdbcReleaseRegistryResourcesStart() {
        this.abortBatch.run();
    }
    
    @Override
    public void jdbcReleaseRegistryResourcesEnd() {
    }
}
