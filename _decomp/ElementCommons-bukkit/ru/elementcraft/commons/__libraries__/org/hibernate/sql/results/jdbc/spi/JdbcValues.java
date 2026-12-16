// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;

public interface JdbcValues
{
    JdbcValuesMapping getValuesMapping();
    
    boolean usesFollowOnLocking();
    
    boolean next(final RowProcessingState p0);
    
    boolean previous(final RowProcessingState p0);
    
    boolean scroll(final int p0, final RowProcessingState p1);
    
    boolean position(final int p0, final RowProcessingState p1);
    
    int getPosition();
    
    boolean isBeforeFirst(final RowProcessingState p0);
    
    void beforeFirst(final RowProcessingState p0);
    
    boolean isFirst(final RowProcessingState p0);
    
    boolean first(final RowProcessingState p0);
    
    boolean isAfterLast(final RowProcessingState p0);
    
    void afterLast(final RowProcessingState p0);
    
    boolean isLast(final RowProcessingState p0);
    
    boolean last(final RowProcessingState p0);
    
    Object getCurrentRowValue(final int p0);
    
    void finishRowProcessing(final RowProcessingState p0, final boolean p1);
    
    void finishUp(final SharedSessionContractImplementor p0);
    
    void setFetchSize(final int p0);
    
    int getResultCountEstimate();
}
