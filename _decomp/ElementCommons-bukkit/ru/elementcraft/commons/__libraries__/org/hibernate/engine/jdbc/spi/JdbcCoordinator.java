// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.spi;

import java.io.IOException;
import java.io.ObjectOutputStream;
import java.sql.Statement;
import ru.elementcraft.commons.__libraries__.org.hibernate.jdbc.WorkExecutorVisitable;
import java.sql.Connection;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.batch.spi.Batch;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.group.PreparedStatementGroup;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.batch.spi.BatchKey;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.jdbc.spi.LogicalConnectionImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.transaction.backend.jdbc.spi.JdbcResourceTransactionAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.transaction.spi.TransactionCoordinatorOwner;
import java.io.Serializable;

public interface JdbcCoordinator extends Serializable, TransactionCoordinatorOwner, JdbcResourceTransactionAccess
{
    LogicalConnectionImplementor getLogicalConnection();
    
    MutationStatementPreparer getMutationStatementPreparer();
    
    Batch getBatch(final BatchKey p0, final Integer p1, final Supplier<PreparedStatementGroup> p2);
    
    void executeBatch();
    
    void conditionallyExecuteBatch(final BatchKey p0);
    
    void abortBatch();
    
    StatementPreparer getStatementPreparer();
    
    ResultSetReturn getResultSetReturn();
    
    void flushBeginning();
    
    void flushEnding();
    
    Connection close();
    
    void afterTransaction();
    
    void afterStatementExecution();
    
     <T> T coordinateWork(final WorkExecutorVisitable<T> p0);
    
    void cancelLastQuery();
    
    int determineRemainingTransactionTimeOutPeriod();
    
    void enableReleases();
    
    void disableReleases();
    
    void registerLastQuery(final Statement p0);
    
    boolean isReadyForSerialization();
    
    void serialize(final ObjectOutputStream p0) throws IOException;
}
