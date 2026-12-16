// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.ArrayHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.ScrollableResultsImplementor;

public class EmptyScrollableResults implements ScrollableResultsImplementor
{
    public static final ScrollableResultsImplementor INSTANCE;
    
    @Override
    public boolean isClosed() {
        return true;
    }
    
    @Override
    public void close() {
    }
    
    @Override
    public boolean next() {
        return false;
    }
    
    @Override
    public boolean previous() {
        return false;
    }
    
    @Override
    public boolean scroll(final int positions) {
        return false;
    }
    
    @Override
    public boolean position(final int position) {
        return false;
    }
    
    @Override
    public boolean last() {
        return true;
    }
    
    @Override
    public boolean first() {
        return false;
    }
    
    @Override
    public void beforeFirst() {
    }
    
    @Override
    public void afterLast() {
    }
    
    @Override
    public boolean isFirst() {
        return false;
    }
    
    @Override
    public boolean isLast() {
        return false;
    }
    
    @Override
    public int getRowNumber() {
        return 0;
    }
    
    @Override
    public boolean setRowNumber(final int rowNumber) {
        return false;
    }
    
    @Override
    public void setFetchSize(final int fetchSize) {
    }
    
    @Override
    public Object[] get() {
        return ArrayHelper.EMPTY_OBJECT_ARRAY;
    }
    
    static {
        INSTANCE = new EmptyScrollableResults();
    }
}
