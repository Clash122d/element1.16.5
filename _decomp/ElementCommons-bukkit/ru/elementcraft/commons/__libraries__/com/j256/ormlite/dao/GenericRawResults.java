// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.dao;

import java.sql.SQLException;
import java.util.List;

public interface GenericRawResults<T> extends CloseableWrappedIterable<T>
{
    int getNumberColumns();
    
    String[] getColumnNames();
    
    List<T> getResults() throws SQLException;
    
    T getFirstResult() throws SQLException;
    
    void close() throws Exception;
}
