// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.spi.LoadContexts;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.PersistenceContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.RowProcessingState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.JdbcValuesSourceProcessingState;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.spi.RowReader;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.internal.RowProcessingStateStandardImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.internal.JdbcValuesSourceProcessingStateStandardImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.JdbcValuesSourceProcessingOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.JdbcValues;

public class ScrollableResultsImpl<R> extends AbstractScrollableResults<R>
{
    private R currentRow;
    
    public ScrollableResultsImpl(final JdbcValues jdbcValues, final JdbcValuesSourceProcessingOptions processingOptions, final JdbcValuesSourceProcessingStateStandardImpl jdbcValuesSourceProcessingState, final RowProcessingStateStandardImpl rowProcessingState, final RowReader<R> rowReader, final SharedSessionContractImplementor persistenceContext) {
        super(jdbcValues, processingOptions, jdbcValuesSourceProcessingState, rowProcessingState, rowReader, persistenceContext);
    }
    
    @Override
    protected R getCurrentRow() {
        return this.currentRow;
    }
    
    @Override
    public boolean next() {
        final boolean result = this.getRowProcessingState().next();
        this.prepareCurrentRow(result);
        return result;
    }
    
    @Override
    public boolean previous() {
        final boolean result = this.getRowProcessingState().previous();
        this.prepareCurrentRow(result);
        return result;
    }
    
    @Override
    public boolean scroll(final int i) {
        final boolean hasResult = this.getRowProcessingState().scroll(i);
        this.prepareCurrentRow(hasResult);
        return hasResult;
    }
    
    @Override
    public boolean position(final int position) {
        final boolean hasResult = this.getRowProcessingState().position(position);
        this.prepareCurrentRow(hasResult);
        return hasResult;
    }
    
    @Override
    public boolean first() {
        final boolean hasResult = this.getRowProcessingState().first();
        this.prepareCurrentRow(hasResult);
        return hasResult;
    }
    
    @Override
    public boolean last() {
        final boolean hasResult = this.getRowProcessingState().last();
        this.prepareCurrentRow(hasResult);
        return hasResult;
    }
    
    @Override
    public void afterLast() {
        this.getRowProcessingState().afterLast();
    }
    
    @Override
    public void beforeFirst() {
        this.getRowProcessingState().beforeFirst();
    }
    
    @Override
    public boolean isFirst() {
        return this.getRowProcessingState().isFirst();
    }
    
    @Override
    public boolean isLast() {
        return this.getRowProcessingState().isLast();
    }
    
    @Override
    public int getRowNumber() throws HibernateException {
        return this.getRowProcessingState().getPosition();
    }
    
    @Override
    public boolean setRowNumber(final int rowNumber) throws HibernateException {
        return this.position(rowNumber);
    }
    
    private void prepareCurrentRow(final boolean underlyingScrollSuccessful) {
        if (!underlyingScrollSuccessful) {
            this.currentRow = null;
            return;
        }
        final PersistenceContext persistenceContext = this.getPersistenceContext().getPersistenceContext();
        final LoadContexts loadContexts = persistenceContext.getLoadContexts();
        loadContexts.register(this.getJdbcValuesSourceProcessingState());
        persistenceContext.beforeLoad();
        try {
            try {
                this.currentRow = this.getRowReader().readRow(this.getRowProcessingState());
                this.getRowProcessingState().finishRowProcessing(true);
                this.getJdbcValuesSourceProcessingState().finishUp(false);
            }
            finally {
                persistenceContext.afterLoad();
            }
            persistenceContext.initializeNonLazyCollections();
        }
        finally {
            loadContexts.deregister(this.getJdbcValuesSourceProcessingState());
        }
        this.afterScrollOperation();
    }
}
