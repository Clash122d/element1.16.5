// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.RowProcessingState;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.spi.RowReader;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.internal.RowProcessingStateStandardImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.internal.JdbcValuesSourceProcessingStateStandardImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.JdbcValuesSourceProcessingOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.JdbcValues;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.ScrollableResultsImplementor;

public abstract class AbstractScrollableResults<R> implements ScrollableResultsImplementor<R>
{
    private final JdbcValues jdbcValues;
    private final JdbcValuesSourceProcessingOptions processingOptions;
    private final JdbcValuesSourceProcessingStateStandardImpl jdbcValuesSourceProcessingState;
    private final RowProcessingStateStandardImpl rowProcessingState;
    private final RowReader<R> rowReader;
    private final SharedSessionContractImplementor persistenceContext;
    private boolean closed;
    
    public AbstractScrollableResults(final JdbcValues jdbcValues, final JdbcValuesSourceProcessingOptions processingOptions, final JdbcValuesSourceProcessingStateStandardImpl jdbcValuesSourceProcessingState, final RowProcessingStateStandardImpl rowProcessingState, final RowReader<R> rowReader, final SharedSessionContractImplementor persistenceContext) {
        this.jdbcValues = jdbcValues;
        this.processingOptions = processingOptions;
        this.jdbcValuesSourceProcessingState = jdbcValuesSourceProcessingState;
        this.rowProcessingState = rowProcessingState;
        this.rowReader = rowReader;
        this.persistenceContext = persistenceContext;
    }
    
    @Override
    public final R get() throws HibernateException {
        if (this.closed) {
            throw new IllegalStateException("ScrollableResults is closed");
        }
        return this.getCurrentRow();
    }
    
    protected abstract R getCurrentRow();
    
    protected JdbcValues getJdbcValues() {
        return this.jdbcValues;
    }
    
    protected JdbcValuesSourceProcessingOptions getProcessingOptions() {
        return this.processingOptions;
    }
    
    protected JdbcValuesSourceProcessingStateStandardImpl getJdbcValuesSourceProcessingState() {
        return this.jdbcValuesSourceProcessingState;
    }
    
    protected RowProcessingStateStandardImpl getRowProcessingState() {
        return this.rowProcessingState;
    }
    
    protected RowReader<R> getRowReader() {
        return this.rowReader;
    }
    
    protected SharedSessionContractImplementor getPersistenceContext() {
        return this.persistenceContext;
    }
    
    protected void afterScrollOperation() {
        this.getPersistenceContext().afterScrollOperation();
    }
    
    @Override
    public void setFetchSize(final int fetchSize) {
        this.getJdbcValues().setFetchSize(fetchSize);
    }
    
    @Override
    public final void close() {
        if (this.closed) {
            return;
        }
        this.rowReader.finishUp(this.rowProcessingState);
        this.jdbcValues.finishUp(this.persistenceContext);
        this.getPersistenceContext().getJdbcCoordinator().afterStatementExecution();
        this.closed = true;
    }
    
    @Override
    public boolean isClosed() {
        return this.closed;
    }
}
