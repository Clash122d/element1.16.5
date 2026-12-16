// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.result;

import ru.elementcraft.commons.__libraries__.h2.engine.Session;
import ru.elementcraft.commons.__libraries__.h2.value.TypeInfo;
import ru.elementcraft.commons.__libraries__.h2.value.Value;

public interface ResultInterface extends AutoCloseable
{
    void reset();
    
    Value[] currentRow();
    
    boolean next();
    
    long getRowId();
    
    boolean isAfterLast();
    
    int getVisibleColumnCount();
    
    long getRowCount();
    
    boolean hasNext();
    
    boolean needToClose();
    
    void close();
    
    String getAlias(final int p0);
    
    String getSchemaName(final int p0);
    
    String getTableName(final int p0);
    
    String getColumnName(final int p0);
    
    TypeInfo getColumnType(final int p0);
    
    boolean isIdentity(final int p0);
    
    int getNullable(final int p0);
    
    void setFetchSize(final int p0);
    
    int getFetchSize();
    
    boolean isLazy();
    
    boolean isClosed();
    
    ResultInterface createShallowCopy(final Session p0);
}
