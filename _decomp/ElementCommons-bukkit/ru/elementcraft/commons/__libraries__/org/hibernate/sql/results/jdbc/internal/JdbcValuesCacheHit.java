// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.RowProcessingState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.JdbcValuesMapping;
import java.util.List;

public class JdbcValuesCacheHit extends AbstractJdbcValues
{
    private List<?> cachedResults;
    private final int numberOfRows;
    private final JdbcValuesMapping resolvedMapping;
    private final int[] valueIndexesToCacheIndexes;
    private final int offset;
    private final int resultCount;
    private int position;
    
    public JdbcValuesCacheHit(final List<?> cachedResults, final JdbcValuesMapping resolvedMapping) {
        this.position = -1;
        this.cachedResults = cachedResults;
        this.offset = ((!cachedResults.isEmpty() && cachedResults.get(0) instanceof CachedJdbcValuesMetadata) ? 1 : 0);
        this.numberOfRows = cachedResults.size() - this.offset - 1;
        this.resultCount = (int)(cachedResults.isEmpty() ? 0 : cachedResults.get(cachedResults.size() - 1));
        this.resolvedMapping = resolvedMapping;
        this.valueIndexesToCacheIndexes = resolvedMapping.getValueIndexesToCacheIndexes();
    }
    
    @Override
    protected boolean processNext(final RowProcessingState rowProcessingState) {
        ++this.position;
        if (this.position >= this.numberOfRows) {
            this.position = this.numberOfRows;
            return false;
        }
        return true;
    }
    
    @Override
    protected boolean processPrevious(final RowProcessingState rowProcessingState) {
        --this.position;
        if (this.position >= this.numberOfRows) {
            this.position = this.numberOfRows;
            return false;
        }
        return true;
    }
    
    @Override
    protected boolean processScroll(final int numberOfRows, final RowProcessingState rowProcessingState) {
        this.position += numberOfRows;
        if (this.position > this.numberOfRows) {
            this.position = this.numberOfRows;
            return false;
        }
        return true;
    }
    
    @Override
    public int getPosition() {
        return this.position;
    }
    
    @Override
    protected boolean processPosition(int position, final RowProcessingState rowProcessingState) {
        if (position < 0) {
            position += this.numberOfRows;
        }
        if (position > this.numberOfRows) {
            this.position = this.numberOfRows;
            return false;
        }
        this.position = position;
        return true;
    }
    
    @Override
    public boolean isBeforeFirst(final RowProcessingState rowProcessingState) {
        return this.position < 0;
    }
    
    @Override
    public void beforeFirst(final RowProcessingState rowProcessingState) {
        this.position = -1;
    }
    
    @Override
    public boolean isFirst(final RowProcessingState rowProcessingState) {
        return this.position == 0;
    }
    
    @Override
    public boolean first(final RowProcessingState rowProcessingState) {
        this.position = 0;
        return this.numberOfRows > 0;
    }
    
    @Override
    public boolean isAfterLast(final RowProcessingState rowProcessingState) {
        return this.position >= this.numberOfRows;
    }
    
    @Override
    public void afterLast(final RowProcessingState rowProcessingState) {
        this.position = this.numberOfRows;
    }
    
    @Override
    public boolean isLast(final RowProcessingState rowProcessingState) {
        if (this.numberOfRows == 0) {
            return this.position == 0;
        }
        return this.position == this.numberOfRows - 1;
    }
    
    @Override
    public boolean last(final RowProcessingState rowProcessingState) {
        if (this.numberOfRows == 0) {
            this.position = 0;
            return false;
        }
        this.position = this.numberOfRows - 1;
        return true;
    }
    
    @Override
    public JdbcValuesMapping getValuesMapping() {
        return this.resolvedMapping;
    }
    
    @Override
    public boolean usesFollowOnLocking() {
        return true;
    }
    
    @Override
    public Object getCurrentRowValue(final int valueIndex) {
        if (this.position >= this.numberOfRows) {
            return null;
        }
        final Object row = this.cachedResults.get(this.position + this.offset);
        if (this.valueIndexesToCacheIndexes == null) {
            return ((Object[])row)[valueIndex];
        }
        if (row instanceof Object[]) {
            return ((Object[])row)[this.valueIndexesToCacheIndexes[valueIndex]];
        }
        assert this.valueIndexesToCacheIndexes[valueIndex] == 0;
        return row;
    }
    
    @Override
    public void finishUp(final SharedSessionContractImplementor session) {
        this.cachedResults = null;
    }
    
    @Override
    public void finishRowProcessing(final RowProcessingState rowProcessingState, final boolean wasAdded) {
    }
    
    @Override
    public void setFetchSize(final int fetchSize) {
    }
    
    @Override
    public int getResultCountEstimate() {
        return this.resultCount;
    }
}
