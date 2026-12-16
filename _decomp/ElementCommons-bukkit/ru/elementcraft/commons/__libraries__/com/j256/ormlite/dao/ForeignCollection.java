// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.dao;

import java.sql.SQLException;
import java.util.Collection;

public interface ForeignCollection<T> extends Collection<T>, CloseableIterable<T>
{
    CloseableIterator<T> iterator(final int p0);
    
    CloseableIterator<T> closeableIterator(final int p0);
    
    CloseableIterator<T> iteratorThrow() throws SQLException;
    
    CloseableIterator<T> iteratorThrow(final int p0) throws SQLException;
    
    CloseableWrappedIterable<T> getWrappedIterable();
    
    CloseableWrappedIterable<T> getWrappedIterable(final int p0);
    
    void closeLastIterator() throws Exception;
    
    boolean isEager();
    
    int update(final T p0) throws SQLException;
    
    int updateAll() throws SQLException;
    
    int refresh(final T p0) throws SQLException;
    
    int refreshAll() throws SQLException;
    
    int refreshCollection() throws SQLException;
    
    boolean add(final T p0);
    
    Dao<T, ?> getDao();
}
