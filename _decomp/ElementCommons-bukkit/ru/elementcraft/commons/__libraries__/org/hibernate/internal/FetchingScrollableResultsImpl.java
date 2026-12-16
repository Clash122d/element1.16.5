// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.spi.LoadContexts;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.PersistenceContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.RowProcessingState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.JdbcValuesSourceProcessingState;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EntityKey;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.spi.RowReader;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.internal.RowProcessingStateStandardImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.internal.JdbcValuesSourceProcessingStateStandardImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.JdbcValuesSourceProcessingOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.JdbcValues;

public class FetchingScrollableResultsImpl<R> extends AbstractScrollableResults<R>
{
    private R currentRow;
    private int currentPosition;
    private Integer maxPosition;
    private boolean beforeFirst;
    private boolean afterLast;
    
    public FetchingScrollableResultsImpl(final JdbcValues jdbcValues, final JdbcValuesSourceProcessingOptions processingOptions, final JdbcValuesSourceProcessingStateStandardImpl jdbcValuesSourceProcessingState, final RowProcessingStateStandardImpl rowProcessingState, final RowReader<R> rowReader, final SharedSessionContractImplementor persistenceContext) {
        super(jdbcValues, processingOptions, jdbcValuesSourceProcessingState, rowProcessingState, rowReader, persistenceContext);
        this.maxPosition = jdbcValuesSourceProcessingState.getQueryOptions().getEffectiveLimit().getMaxRows();
        this.beforeFirst = true;
    }
    
    @Override
    protected R getCurrentRow() {
        return this.currentRow;
    }
    
    @Override
    public boolean next() {
        if (this.afterLast || this.isResultSetEmpty()) {
            return false;
        }
        if (this.maxPosition != null && this.maxPosition <= this.currentPosition) {
            this.currentPosition = this.maxPosition + 1;
            this.currentRow = null;
            this.afterLast = true;
            return this.beforeFirst = false;
        }
        if (this.beforeFirst && !this.getRowProcessingState().next()) {
            this.currentPosition = 0;
            return this.beforeFirst = false;
        }
        final boolean last = this.prepareCurrentRow();
        this.beforeFirst = false;
        ++this.currentPosition;
        if (last && this.maxPosition == null) {
            this.maxPosition = this.currentPosition;
        }
        this.afterScrollOperation();
        return true;
    }
    
    @Override
    public boolean previous() {
        if (this.beforeFirst || this.isResultSetEmpty()) {
            return false;
        }
        if (this.currentPosition == 1) {
            this.beforeFirst();
            return false;
        }
        EntityKey keyToRead = null;
        if (this.afterLast) {
            this.getRowProcessingState().last();
            keyToRead = this.getEntityKey();
        }
        else {
            this.getRowProcessingState().previous();
            boolean firstPass = true;
            final EntityKey lastKey = this.getEntityKey();
            while (this.getRowProcessingState().previous()) {
                final EntityKey checkKey = this.getEntityKey();
                if (firstPass) {
                    firstPass = false;
                    keyToRead = checkKey;
                }
                if (!lastKey.equals(checkKey)) {
                    break;
                }
            }
        }
        while (this.getRowProcessingState().previous()) {
            final EntityKey checkKey2 = this.getEntityKey();
            if (!keyToRead.equals(checkKey2)) {
                break;
            }
        }
        this.getRowProcessingState().next();
        this.prepareCurrentRow();
        this.afterLast = false;
        --this.currentPosition;
        this.afterScrollOperation();
        return true;
    }
    
    @Override
    public boolean scroll(final int positions) {
        boolean more = false;
        if (positions > 0) {
            for (int i = 0; i < positions; ++i) {
                more = this.next();
                if (!more) {
                    break;
                }
            }
        }
        else {
            if (positions >= 0) {
                throw new HibernateException("scroll(0) not valid");
            }
            for (int i = 0; i < -positions; ++i) {
                more = this.previous();
                if (!more) {
                    break;
                }
            }
        }
        this.afterScrollOperation();
        return more;
    }
    
    @Override
    public boolean position(final int position) {
        final boolean underlyingScrollSuccessful = this.getRowProcessingState().position(position);
        if (!underlyingScrollSuccessful) {
            this.currentRow = null;
            return false;
        }
        this.currentPosition = position - 1;
        return this.next();
    }
    
    @Override
    public boolean last() {
        boolean more = false;
        if (this.maxPosition != null) {
            if (this.currentPosition > this.maxPosition) {
                more = this.previous();
            }
            for (int i = this.currentPosition; i < this.maxPosition; ++i) {
                more = this.next();
            }
        }
        else {
            final RowProcessingStateStandardImpl rowProcessingState = this.getRowProcessingState();
            if (this.isResultSetEmpty() || this.afterLast) {
                return false;
            }
            while (!this.afterLast) {
                more = this.next();
            }
        }
        this.afterScrollOperation();
        return more;
    }
    
    @Override
    public boolean first() {
        this.beforeFirst();
        final boolean more = this.next();
        this.afterScrollOperation();
        return more;
    }
    
    @Override
    public void beforeFirst() {
        this.getRowProcessingState().beforeFirst();
        this.beforeFirst = true;
        this.afterLast = false;
        this.currentRow = null;
        this.currentPosition = 0;
    }
    
    @Override
    public void afterLast() {
        this.last();
        this.next();
        this.afterScrollOperation();
    }
    
    @Override
    public boolean isFirst() {
        return this.currentPosition == 1;
    }
    
    @Override
    public boolean isLast() {
        return this.maxPosition != null && this.currentPosition == this.maxPosition;
    }
    
    @Override
    public int getRowNumber() {
        return this.currentPosition;
    }
    
    @Override
    public boolean setRowNumber(final int rowNumber) {
        if (rowNumber == 1) {
            return this.first();
        }
        if (rowNumber == -1) {
            return this.last();
        }
        if (this.maxPosition != null && rowNumber == this.maxPosition) {
            return this.last();
        }
        return this.scroll(rowNumber - this.currentPosition);
    }
    
    private boolean prepareCurrentRow() {
        final RowProcessingStateStandardImpl rowProcessingState = this.getRowProcessingState();
        final RowReader<R> rowReader = this.getRowReader();
        boolean last = false;
        boolean resultProcessed = false;
        final EntityKey entityKey = this.getEntityKey();
        final PersistenceContext persistenceContext = rowProcessingState.getSession().getPersistenceContext();
        final LoadContexts loadContexts = persistenceContext.getLoadContexts();
        loadContexts.register(this.getJdbcValuesSourceProcessingState());
        persistenceContext.beforeLoad();
        try {
            this.currentRow = rowReader.readRow(rowProcessingState);
            rowProcessingState.finishRowProcessing(true);
            while (!resultProcessed) {
                if (rowProcessingState.next()) {
                    final EntityKey entityKey2 = this.getEntityKey();
                    if (!entityKey.equals(entityKey2)) {
                        resultProcessed = true;
                        last = false;
                    }
                    else {
                        rowReader.readRow(rowProcessingState);
                        rowProcessingState.finishRowProcessing(false);
                    }
                }
                else {
                    last = true;
                    resultProcessed = true;
                }
            }
            this.getJdbcValuesSourceProcessingState().finishUp(false);
        }
        finally {
            persistenceContext.afterLoad();
            loadContexts.deregister(this.getJdbcValuesSourceProcessingState());
        }
        persistenceContext.initializeNonLazyCollections();
        this.afterScrollOperation();
        return last;
    }
    
    private boolean isResultSetEmpty() {
        return this.currentPosition == 0 && !this.beforeFirst && !this.afterLast;
    }
    
    private EntityKey getEntityKey() {
        return this.getRowReader().resolveSingleResultEntityKey(this.getRowProcessingState());
    }
}
