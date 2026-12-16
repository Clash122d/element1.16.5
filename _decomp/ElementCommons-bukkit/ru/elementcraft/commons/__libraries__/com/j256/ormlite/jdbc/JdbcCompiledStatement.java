// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.jdbc;

import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.SqlType;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.misc.IOUtils;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.support.DatabaseResults;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.dao.ObjectCache;
import java.sql.SQLException;
import java.sql.ResultSetMetaData;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.stmt.StatementBuilder;
import java.sql.PreparedStatement;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.support.CompiledStatement;

public class JdbcCompiledStatement implements CompiledStatement
{
    private final PreparedStatement preparedStatement;
    private final String statement;
    private final StatementBuilder.StatementType type;
    private final boolean cacheStore;
    private ResultSetMetaData metaData;
    
    public JdbcCompiledStatement(final PreparedStatement preparedStatement, final String statement, final StatementBuilder.StatementType type, final boolean cacheStore) {
        this.metaData = null;
        this.preparedStatement = preparedStatement;
        this.statement = statement;
        this.type = type;
        this.cacheStore = cacheStore;
    }
    
    @Override
    public int getColumnCount() throws SQLException {
        if (this.metaData == null) {
            this.metaData = this.preparedStatement.getMetaData();
        }
        return this.metaData.getColumnCount();
    }
    
    @Override
    public String getColumnName(final int column) throws SQLException {
        if (this.metaData == null) {
            this.metaData = this.preparedStatement.getMetaData();
        }
        return this.metaData.getColumnName(column + 1);
    }
    
    @Override
    public int runUpdate() throws SQLException {
        if (!this.type.isOkForUpdate()) {
            throw new IllegalArgumentException("Cannot call update on a " + this.type + " statement");
        }
        return this.preparedStatement.executeUpdate();
    }
    
    @Override
    public DatabaseResults runQuery(final ObjectCache objectCache) throws SQLException {
        if (!this.type.isOkForQuery()) {
            throw new IllegalArgumentException("Cannot call query on a " + this.type + " statement");
        }
        return new JdbcDatabaseResults(this.preparedStatement, this.preparedStatement.executeQuery(), objectCache, this.cacheStore);
    }
    
    @Override
    public int runExecute() throws SQLException {
        if (!this.type.isOkForExecute()) {
            throw new IllegalArgumentException("Cannot call execute on a " + this.type + " statement");
        }
        this.preparedStatement.execute();
        return this.preparedStatement.getUpdateCount();
    }
    
    @Override
    public void close() throws SQLException {
        try {
            this.preparedStatement.close();
        }
        catch (final SQLException e) {
            throw new SQLException("could not close prepared statement", e);
        }
    }
    
    @Override
    public void closeQuietly() {
        IOUtils.closeQuietly(this);
    }
    
    @Override
    public void cancel() throws SQLException {
        this.preparedStatement.cancel();
    }
    
    @Override
    public void setObject(final int parameterIndex, final Object obj, final SqlType sqlType) throws SQLException {
        if (obj == null) {
            this.preparedStatement.setNull(parameterIndex + 1, TypeValMapper.getTypeValForSqlType(sqlType));
        }
        else {
            this.preparedStatement.setObject(parameterIndex + 1, obj, TypeValMapper.getTypeValForSqlType(sqlType));
        }
    }
    
    @Override
    public void setMaxRows(final int max) throws SQLException {
        this.preparedStatement.setMaxRows(max);
    }
    
    @Override
    public void setQueryTimeout(final long millis) throws SQLException {
        this.preparedStatement.setQueryTimeout(millis.intValue() / 1000);
    }
    
    @Override
    public String getStatement() {
        return this.statement;
    }
    
    @Override
    public String toString() {
        return this.statement;
    }
    
    boolean getMoreResults() throws SQLException {
        return this.preparedStatement.getMoreResults();
    }
}
