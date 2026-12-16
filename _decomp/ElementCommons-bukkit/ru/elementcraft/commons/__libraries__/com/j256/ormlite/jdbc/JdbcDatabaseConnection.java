// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.jdbc;

import ru.elementcraft.commons.__libraries__.com.j256.ormlite.logger.LoggerFactory;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.support.DatabaseResults;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.dao.ObjectCache;
import java.sql.ResultSetMetaData;
import java.sql.ResultSet;
import java.sql.PreparedStatement;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.support.GeneratedKeyHolder;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.misc.IOUtils;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.support.CompiledStatement;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.stmt.StatementBuilder;
import java.sql.Statement;
import java.sql.DatabaseMetaData;
import java.sql.Savepoint;
import java.sql.SQLException;
import java.sql.Connection;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.stmt.GenericRowMapper;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.FieldType;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.logger.Logger;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.support.DatabaseConnection;

public class JdbcDatabaseConnection implements DatabaseConnection
{
    private static Logger logger;
    private static final String JDBC_META_TABLE_NAME_COLUMN = "TABLE_NAME";
    private static Object[] noArgs;
    private static FieldType[] noArgTypes;
    private static GenericRowMapper<Long> longWrapper;
    private Connection connection;
    private Boolean supportsSavePoints;
    
    public JdbcDatabaseConnection(final Connection connection) {
        this.connection = connection;
        JdbcDatabaseConnection.logger.trace("connection opened: {}", connection);
    }
    
    @Override
    public boolean isAutoCommitSupported() {
        return true;
    }
    
    @Override
    public boolean isAutoCommit() throws SQLException {
        final boolean autoCommit = this.connection.getAutoCommit();
        JdbcDatabaseConnection.logger.trace("connection autoCommit is {}", autoCommit);
        return autoCommit;
    }
    
    @Override
    public void setAutoCommit(final boolean autoCommit) throws SQLException {
        this.connection.setAutoCommit(autoCommit);
        JdbcDatabaseConnection.logger.trace("connection set autoCommit to {}", autoCommit);
    }
    
    @Override
    public Savepoint setSavePoint(final String name) throws SQLException {
        if (this.supportsSavePoints == null) {
            final DatabaseMetaData metaData = this.connection.getMetaData();
            this.supportsSavePoints = metaData.supportsSavepoints();
            JdbcDatabaseConnection.logger.trace("connection supports save points is {}", this.supportsSavePoints);
        }
        if (this.supportsSavePoints) {
            final Savepoint savepoint = this.connection.setSavepoint(name);
            JdbcDatabaseConnection.logger.trace("save-point {} set with name {}", savepoint, name);
            return savepoint;
        }
        return null;
    }
    
    @Override
    public void commit(final Savepoint savepoint) throws SQLException {
        if (savepoint == null) {
            this.connection.commit();
            JdbcDatabaseConnection.logger.trace("connection committed");
        }
        else {
            Object nameOrSavepoint = savepoint.getSavepointName();
            if (nameOrSavepoint == null) {
                nameOrSavepoint = savepoint;
            }
            this.connection.commit();
            JdbcDatabaseConnection.logger.trace("connection is committed for save-point {}", nameOrSavepoint);
        }
    }
    
    @Override
    public void rollback(final Savepoint savepoint) throws SQLException {
        if (savepoint == null) {
            this.connection.rollback();
            JdbcDatabaseConnection.logger.trace("connection is rolled back");
        }
        else {
            Object obj = savepoint.getSavepointName();
            if (obj == null) {
                obj = savepoint;
            }
            this.connection.rollback(savepoint);
            JdbcDatabaseConnection.logger.trace("save-point {} is rolled back", obj);
        }
    }
    
    @Override
    public void releaseSavePoint(final Savepoint savePoint) throws SQLException {
        if (savePoint == null) {
            JdbcDatabaseConnection.logger.trace("release of null savepoint ignored");
        }
        else {
            this.connection.releaseSavepoint(savePoint);
        }
    }
    
    @Override
    public int executeStatement(final String statementStr, int resultFlags) throws SQLException {
        if (resultFlags == -1) {
            resultFlags = 1003;
        }
        final Statement statement = this.connection.createStatement(resultFlags, 1007);
        statement.execute(statementStr);
        return statement.getUpdateCount();
    }
    
    @Override
    public CompiledStatement compileStatement(final String statement, final StatementBuilder.StatementType type, final FieldType[] argFieldTypes, int resultFlags, final boolean cacheStore) throws SQLException {
        if (resultFlags == -1) {
            resultFlags = 1003;
        }
        final JdbcCompiledStatement compiledStatement = new JdbcCompiledStatement(this.connection.prepareStatement(statement, resultFlags, 1007), statement, type, cacheStore);
        JdbcDatabaseConnection.logger.trace("compiled statement: {}", statement);
        return compiledStatement;
    }
    
    @Override
    public void close() throws Exception {
        try {
            this.connection.close();
        }
        catch (final SQLException e) {
            throw new SQLException("could not close SQL connection", e);
        }
        JdbcDatabaseConnection.logger.trace("connection closed: {}", this.connection);
    }
    
    @Override
    public void closeQuietly() {
        IOUtils.closeQuietly(this);
    }
    
    @Override
    public boolean isClosed() throws SQLException {
        final boolean isClosed = this.connection.isClosed();
        JdbcDatabaseConnection.logger.trace("connection is closed returned {}", isClosed);
        return isClosed;
    }
    
    @Override
    public int insert(final String statement, final Object[] args, final FieldType[] argFieldTypes, final GeneratedKeyHolder keyHolder) throws SQLException {
        PreparedStatement stmt;
        if (keyHolder == null) {
            stmt = this.connection.prepareStatement(statement);
        }
        else {
            stmt = this.connection.prepareStatement(statement, new String[] { keyHolder.getColumnName() });
        }
        try {
            this.statementSetArgs(stmt, args, argFieldTypes);
            final int rowN = stmt.executeUpdate();
            JdbcDatabaseConnection.logger.trace("insert statement is prepared and executed: {}", statement);
            if (keyHolder != null) {
                final ResultSet resultSet = stmt.getGeneratedKeys();
                final ResultSetMetaData metaData = resultSet.getMetaData();
                final int colN = metaData.getColumnCount();
                boolean wasSet = false;
                while (resultSet.next()) {
                    for (int colC = 1; colC <= colN; ++colC) {
                        final Number id = this.getIdColumnData(resultSet, metaData, colC);
                        keyHolder.addKey(id);
                        wasSet = true;
                    }
                }
                if (!wasSet) {
                    throw new SQLException("no generated-keys were returned from statement, maybe a schema mismatch between entity and database table?: " + statement);
                }
            }
            return rowN;
        }
        finally {
            stmt.close();
        }
    }
    
    @Override
    public int update(final String statement, final Object[] args, final FieldType[] argFieldTypes) throws SQLException {
        return this.update(statement, args, argFieldTypes, "update");
    }
    
    @Override
    public int delete(final String statement, final Object[] args, final FieldType[] argFieldTypes) throws SQLException {
        return this.update(statement, args, argFieldTypes, "delete");
    }
    
    @Override
    public <T> Object queryForOne(final String statement, final Object[] args, final FieldType[] argFieldTypes, final GenericRowMapper<T> rowMapper, final ObjectCache objectCache) throws SQLException {
        return this.queryForOne(statement, args, argFieldTypes, rowMapper, objectCache, "query for one");
    }
    
    @Override
    public long queryForLong(final String statement) throws SQLException {
        return this.queryForLong(statement, JdbcDatabaseConnection.noArgs, JdbcDatabaseConnection.noArgTypes);
    }
    
    @Override
    public long queryForLong(final String statement, final Object[] args, final FieldType[] argFieldTypes) throws SQLException {
        final Object result = this.queryForOne(statement, args, argFieldTypes, JdbcDatabaseConnection.longWrapper, null, "query for long");
        if (result == null) {
            throw new SQLException("No results returned in query-for-long: " + statement);
        }
        if (result == JdbcDatabaseConnection.MORE_THAN_ONE) {
            throw new SQLException("More than 1 result returned in query-for-long: " + statement);
        }
        return (long)result;
    }
    
    @Override
    public boolean isTableExists(final String tableName) throws SQLException {
        final DatabaseMetaData metaData = this.connection.getMetaData();
        JdbcDatabaseConnection.logger.trace("Got meta data from connection");
        ResultSet results = null;
        try {
            results = metaData.getTables(null, null, "%", new String[] { "TABLE" });
            if (!results.next()) {
                return false;
            }
            final int col = results.findColumn("TABLE_NAME");
            do {
                final String dbTableName = results.getString(col);
                if (tableName.equalsIgnoreCase(dbTableName)) {
                    return true;
                }
            } while (results.next());
            return false;
        }
        finally {
            if (results != null) {
                results.close();
            }
        }
    }
    
    @Override
    public Connection getUnderlyingConnection() {
        return this.connection;
    }
    
    @Deprecated
    public void setInternalConnection(final Connection connection) {
        this.connection = connection;
    }
    
    public void setUnderlyingConnection(final Connection connection) {
        this.connection = connection;
    }
    
    private int update(final String statement, final Object[] args, final FieldType[] argFieldTypes, final String label) throws SQLException {
        final PreparedStatement stmt = this.connection.prepareStatement(statement);
        try {
            this.statementSetArgs(stmt, args, argFieldTypes);
            final int rowCount = stmt.executeUpdate();
            JdbcDatabaseConnection.logger.trace("{} statement is prepared and executed returning {}: {}", label, rowCount, statement);
            return rowCount;
        }
        finally {
            stmt.close();
        }
    }
    
    private <T> Object queryForOne(final String statement, final Object[] args, final FieldType[] argFieldTypes, final GenericRowMapper<T> rowMapper, final ObjectCache objectCache, final String label) throws SQLException {
        final PreparedStatement stmt = this.connection.prepareStatement(statement, 1003, 1007);
        DatabaseResults results = null;
        try {
            this.statementSetArgs(stmt, args, argFieldTypes);
            results = new JdbcDatabaseResults(stmt, stmt.executeQuery(), objectCache, true);
            JdbcDatabaseConnection.logger.trace("{} statement is prepared and executed: {}", label, statement);
            if (!results.first()) {
                return null;
            }
            final T first = rowMapper.mapRow(results);
            if (results.next()) {
                return JdbcDatabaseConnection.MORE_THAN_ONE;
            }
            return first;
        }
        finally {
            IOUtils.closeQuietly(results);
            stmt.close();
        }
    }
    
    private Number getIdColumnData(final ResultSet resultSet, final ResultSetMetaData metaData, final int columnIndex) throws SQLException {
        final int typeVal = metaData.getColumnType(columnIndex);
        switch (typeVal) {
            case -5:
            case 2:
            case 3: {
                return resultSet.getLong(columnIndex);
            }
            case 4: {
                return resultSet.getInt(columnIndex);
            }
            default: {
                final String columnName = metaData.getColumnName(columnIndex);
                throw new SQLException("Unexpected ID column type " + TypeValMapper.getSqlTypeForTypeVal(typeVal) + " (typeVal " + typeVal + ") in column " + columnName + "(#" + columnIndex + ") is not a number");
            }
        }
    }
    
    private void statementSetArgs(final PreparedStatement stmt, final Object[] args, final FieldType[] argFieldTypes) throws SQLException {
        if (args == null) {
            return;
        }
        for (int i = 0; i < args.length; ++i) {
            final Object arg = args[i];
            final int typeVal = TypeValMapper.getTypeValForSqlType(argFieldTypes[i].getSqlType());
            if (arg == null) {
                stmt.setNull(i + 1, typeVal);
            }
            else {
                stmt.setObject(i + 1, arg, typeVal);
            }
        }
    }
    
    static {
        JdbcDatabaseConnection.logger = LoggerFactory.getLogger(JdbcDatabaseConnection.class);
        JdbcDatabaseConnection.noArgs = new Object[0];
        JdbcDatabaseConnection.noArgTypes = new FieldType[0];
        JdbcDatabaseConnection.longWrapper = new OneLongWrapper();
    }
    
    private static class OneLongWrapper implements GenericRowMapper<Long>
    {
        @Override
        public Long mapRow(final DatabaseResults rs) throws SQLException {
            return rs.getLong(0);
        }
    }
}
