// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.dao;

import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.support.DatabaseResults;
import java.util.Iterator;

public interface CloseableIterator<T> extends Iterator<T>, AutoCloseable
{
    void closeQuietly();
    
    DatabaseResults getRawResults();
    
    void moveToNext();
    
    T first() throws SQLException;
    
    T previous() throws SQLException;
    
    T current() throws SQLException;
    
    T nextThrow() throws SQLException;
    
    T moveRelative(final int p0) throws SQLException;
    
    T moveAbsolute(final int p0) throws SQLException;
}
