// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.support;

import java.sql.Connection;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.dao.ObjectCache;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.stmt.GenericRowMapper;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.FieldType;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.stmt.StatementBuilder;
import java.sql.Savepoint;
import java.sql.SQLException;

public class DatabaseConnectionProxy implements DatabaseConnection
{
    private final DatabaseConnection proxy;
    
    public DatabaseConnectionProxy(final DatabaseConnection proxy) {
        this.proxy = proxy;
    }
    
    @Override
    public boolean isAutoCommitSupported() throws SQLException {
        return this.proxy != null && this.proxy.isAutoCommitSupported();
    }
    
    @Override
    public boolean isAutoCommit() throws SQLException {
        return this.proxy != null && this.proxy.isAutoCommit();
    }
    
    @Override
    public void setAutoCommit(final boolean autoCommit) throws SQLException {
        if (this.proxy != null) {
            this.proxy.setAutoCommit(autoCommit);
        }
    }
    
    @Override
    public Savepoint setSavePoint(final String name) throws SQLException {
        if (this.proxy == null) {
            return null;
        }
        return this.proxy.setSavePoint(name);
    }
    
    @Override
    public void commit(final Savepoint savePoint) throws SQLException {
        if (this.proxy != null) {
            this.proxy.commit(savePoint);
        }
    }
    
    @Override
    public void rollback(final Savepoint savePoint) throws SQLException {
        if (this.proxy != null) {
            this.proxy.rollback(savePoint);
        }
    }
    
    @Override
    public void releaseSavePoint(final Savepoint savePoint) throws SQLException {
        if (this.proxy != null) {
            this.proxy.releaseSavePoint(savePoint);
        }
    }
    
    @Override
    public int executeStatement(final String statementStr, final int resultFlags) throws SQLException {
        if (this.proxy == null) {
            return 0;
        }
        return this.proxy.executeStatement(statementStr, resultFlags);
    }
    
    @Override
    public CompiledStatement compileStatement(final String statement, final StatementBuilder.StatementType type, final FieldType[] argFieldTypes, final int resultFlags, final boolean cacheStore) throws SQLException {
        if (this.proxy == null) {
            return null;
        }
        return this.proxy.compileStatement(statement, type, argFieldTypes, resultFlags, cacheStore);
    }
    
    @Override
    public int insert(final String statement, final Object[] args, final FieldType[] argfieldTypes, final GeneratedKeyHolder keyHolder) throws SQLException {
        if (this.proxy == null) {
            return 0;
        }
        return this.proxy.insert(statement, args, argfieldTypes, keyHolder);
    }
    
    @Override
    public int update(final String statement, final Object[] args, final FieldType[] argfieldTypes) throws SQLException {
        if (this.proxy == null) {
            return 0;
        }
        return this.proxy.update(statement, args, argfieldTypes);
    }
    
    @Override
    public int delete(final String statement, final Object[] args, final FieldType[] argfieldTypes) throws SQLException {
        if (this.proxy == null) {
            return 0;
        }
        return this.proxy.delete(statement, args, argfieldTypes);
    }
    
    @Override
    public <T> Object queryForOne(final String statement, final Object[] args, final FieldType[] argfieldTypes, final GenericRowMapper<T> rowMapper, final ObjectCache objectCache) throws SQLException {
        if (this.proxy == null) {
            return null;
        }
        return this.proxy.queryForOne(statement, args, argfieldTypes, rowMapper, objectCache);
    }
    
    @Override
    public long queryForLong(final String statement) throws SQLException {
        if (this.proxy == null) {
            return 0L;
        }
        return this.proxy.queryForLong(statement);
    }
    
    @Override
    public long queryForLong(final String statement, final Object[] args, final FieldType[] argFieldTypes) throws SQLException {
        if (this.proxy == null) {
            return 0L;
        }
        return this.proxy.queryForLong(statement, args, argFieldTypes);
    }
    
    @Override
    public void close() throws Exception {
        if (this.proxy != null) {
            this.proxy.close();
        }
    }
    
    @Override
    public void closeQuietly() {
        if (this.proxy != null) {
            this.proxy.closeQuietly();
        }
    }
    
    @Override
    public boolean isClosed() throws SQLException {
        return this.proxy == null || this.proxy.isClosed();
    }
    
    @Override
    public boolean isTableExists(final String tableName) throws SQLException {
        return this.proxy != null && this.proxy.isTableExists(tableName);
    }
    
    @Override
    public Connection getUnderlyingConnection() {
        if (this.proxy == null) {
            return null;
        }
        return this.proxy.getUnderlyingConnection();
    }
}
