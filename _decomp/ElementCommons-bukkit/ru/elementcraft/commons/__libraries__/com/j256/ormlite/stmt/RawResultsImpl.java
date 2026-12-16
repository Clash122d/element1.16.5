// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.stmt;

import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.dao.CloseableIterator;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.misc.IOUtils;
import java.util.ArrayList;
import java.util.List;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.dao.Dao;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.dao.ObjectCache;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.support.CompiledStatement;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.support.DatabaseConnection;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.support.ConnectionSource;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.dao.GenericRawResults;

public class RawResultsImpl<T> implements GenericRawResults<T>
{
    private SelectIterator<T, Void> iterator;
    private final String[] columnNames;
    
    public RawResultsImpl(final ConnectionSource connectionSource, final DatabaseConnection connection, final Class<?> clazz, final CompiledStatement compiledStmt, final GenericRowMapper<T> rowMapper, final ObjectCache objectCache) throws SQLException {
        this.iterator = new SelectIterator<T, Void>(clazz, null, rowMapper, connectionSource, connection, compiledStmt, objectCache);
        this.columnNames = this.iterator.getRawResults().getColumnNames();
    }
    
    @Override
    public int getNumberColumns() {
        return this.columnNames.length;
    }
    
    @Override
    public String[] getColumnNames() {
        return this.columnNames;
    }
    
    @Override
    public List<T> getResults() throws SQLException {
        final List<T> results = new ArrayList<T>();
        try {
            while (this.iterator.hasNext()) {
                results.add(this.iterator.next());
            }
            return results;
        }
        finally {
            IOUtils.closeThrowSqlException(this, "raw results iterator");
        }
    }
    
    @Override
    public T getFirstResult() throws SQLException {
        try {
            if (this.iterator.hasNextThrow()) {
                return this.iterator.nextThrow();
            }
            return null;
        }
        finally {
            IOUtils.closeThrowSqlException(this, "raw results iterator");
        }
    }
    
    @Override
    public CloseableIterator<T> iterator() {
        return this.iterator;
    }
    
    @Override
    public CloseableIterator<T> closeableIterator() {
        return this.iterator;
    }
    
    @Override
    public void close() throws Exception {
        if (this.iterator != null) {
            this.iterator.close();
            this.iterator = null;
        }
    }
}
