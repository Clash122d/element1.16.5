// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.stmt;

import ru.elementcraft.commons.__libraries__.com.j256.ormlite.logger.LoggerFactory;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.misc.IOUtils;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.dao.ObjectCache;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.support.DatabaseResults;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.support.CompiledStatement;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.support.DatabaseConnection;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.support.ConnectionSource;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.dao.Dao;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.logger.Logger;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.dao.CloseableIterator;

public class SelectIterator<T, ID> implements CloseableIterator<T>
{
    private static final Logger logger;
    private final Class<?> dataClass;
    private final Dao<T, ID> classDao;
    private final ConnectionSource connectionSource;
    private final DatabaseConnection connection;
    private final CompiledStatement compiledStmt;
    private final DatabaseResults results;
    private final GenericRowMapper<T> rowMapper;
    private boolean first;
    private boolean closed;
    private boolean alreadyMoved;
    private T last;
    private int rowC;
    
    public SelectIterator(final Class<?> dataClass, final Dao<T, ID> classDao, final GenericRowMapper<T> rowMapper, final ConnectionSource connectionSource, final DatabaseConnection connection, final CompiledStatement compiledStmt, final ObjectCache objectCache) throws SQLException {
        this.first = true;
        this.dataClass = dataClass;
        this.classDao = classDao;
        this.rowMapper = rowMapper;
        this.connectionSource = connectionSource;
        this.connection = connection;
        this.compiledStmt = compiledStmt;
        this.results = compiledStmt.runQuery(objectCache);
        SelectIterator.logger.debug("starting iterator @{} for '{}'", this.hashCode(), compiledStmt);
    }
    
    public boolean hasNextThrow() throws SQLException {
        if (this.closed) {
            return false;
        }
        if (this.alreadyMoved) {
            return true;
        }
        boolean result;
        if (this.first) {
            this.first = false;
            result = this.results.first();
        }
        else {
            result = this.results.next();
        }
        if (!result) {
            IOUtils.closeThrowSqlException(this, "iterator");
        }
        this.alreadyMoved = true;
        return result;
    }
    
    @Override
    public boolean hasNext() {
        try {
            return this.hasNextThrow();
        }
        catch (final SQLException e) {
            this.last = null;
            this.closeQuietly();
            throw new IllegalStateException("Errors getting more results of " + this.dataClass, e);
        }
    }
    
    @Override
    public T first() throws SQLException {
        if (this.closed) {
            return null;
        }
        this.first = false;
        if (this.results.first()) {
            return this.getCurrent();
        }
        return null;
    }
    
    @Override
    public T previous() throws SQLException {
        if (this.closed) {
            return null;
        }
        this.first = false;
        if (this.results.previous()) {
            return this.getCurrent();
        }
        return null;
    }
    
    @Override
    public T current() throws SQLException {
        if (this.closed) {
            return null;
        }
        if (this.first) {
            return this.first();
        }
        return this.getCurrent();
    }
    
    @Override
    public T nextThrow() throws SQLException {
        if (this.closed) {
            return null;
        }
        if (!this.alreadyMoved) {
            boolean hasResult;
            if (this.first) {
                this.first = false;
                hasResult = this.results.first();
            }
            else {
                hasResult = this.results.next();
            }
            if (!hasResult) {
                this.first = false;
                return null;
            }
        }
        this.first = false;
        return this.getCurrent();
    }
    
    @Override
    public T next() {
        SQLException sqlException = null;
        try {
            final T result = this.nextThrow();
            if (result != null) {
                return result;
            }
        }
        catch (final SQLException e) {
            sqlException = e;
        }
        this.last = null;
        this.closeQuietly();
        throw new IllegalStateException("Could not get next result for " + this.dataClass, sqlException);
    }
    
    @Override
    public T moveRelative(final int offset) throws SQLException {
        if (this.closed) {
            return null;
        }
        this.first = false;
        if (this.results.moveRelative(offset)) {
            return this.getCurrent();
        }
        return null;
    }
    
    @Override
    public T moveAbsolute(final int position) throws SQLException {
        if (this.closed) {
            return null;
        }
        this.first = false;
        if (this.results.moveAbsolute(position)) {
            return this.getCurrent();
        }
        return null;
    }
    
    public void removeThrow() throws SQLException {
        if (this.last == null) {
            throw new IllegalStateException("No last " + this.dataClass + " object to remove. Must be called after a call to next.");
        }
        if (this.classDao == null) {
            throw new IllegalStateException("Cannot remove " + this.dataClass + " object because classDao not initialized");
        }
        try {
            this.classDao.delete(this.last);
        }
        finally {
            this.last = null;
        }
    }
    
    @Override
    public void remove() {
        try {
            this.removeThrow();
        }
        catch (final SQLException e) {
            this.closeQuietly();
            throw new IllegalStateException("Could not delete " + this.dataClass + " object " + this.last, e);
        }
    }
    
    @Override
    public void close() throws Exception {
        if (!this.closed) {
            this.compiledStmt.close();
            this.closed = true;
            this.last = null;
            SelectIterator.logger.debug("closed iterator @{} after {} rows", this.hashCode(), this.rowC);
            try {
                this.connectionSource.releaseConnection(this.connection);
            }
            catch (final SQLException e) {
                throw new SQLException("could not release connection", e);
            }
        }
    }
    
    @Override
    public void closeQuietly() {
        IOUtils.closeQuietly(this);
    }
    
    @Override
    public DatabaseResults getRawResults() {
        return this.results;
    }
    
    @Override
    public void moveToNext() {
        this.last = null;
        this.first = false;
        this.alreadyMoved = false;
    }
    
    private T getCurrent() throws SQLException {
        this.last = this.rowMapper.mapRow(this.results);
        this.alreadyMoved = false;
        ++this.rowC;
        return this.last;
    }
    
    static {
        logger = LoggerFactory.getLogger(SelectIterator.class);
    }
}
