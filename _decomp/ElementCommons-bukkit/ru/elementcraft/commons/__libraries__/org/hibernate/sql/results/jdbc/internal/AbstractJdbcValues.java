// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.RowProcessingState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.JdbcValues;

public abstract class AbstractJdbcValues implements JdbcValues
{
    @Override
    public final boolean next(final RowProcessingState rowProcessingState) {
        return this.processNext(rowProcessingState);
    }
    
    protected abstract boolean processNext(final RowProcessingState p0);
    
    @Override
    public boolean previous(final RowProcessingState rowProcessingState) {
        return this.processPrevious(rowProcessingState);
    }
    
    protected abstract boolean processPrevious(final RowProcessingState p0);
    
    @Override
    public boolean scroll(final int numberOfRows, final RowProcessingState rowProcessingState) {
        return this.processScroll(numberOfRows, rowProcessingState);
    }
    
    protected abstract boolean processScroll(final int p0, final RowProcessingState p1);
    
    @Override
    public boolean position(final int position, final RowProcessingState rowProcessingState) {
        return this.processPosition(position, rowProcessingState);
    }
    
    protected abstract boolean processPosition(final int p0, final RowProcessingState p1);
}
