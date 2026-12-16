// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.stmt;

import ru.elementcraft.commons.__libraries__.com.j256.ormlite.logger.LoggerFactory;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.SqlType;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.misc.TransactionManager;
import java.util.concurrent.Callable;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.stmt.mapped.MappedDeleteCollection;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.dao.DatabaseResultsMapper;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.dao.RawRowObjectMapper;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.DataType;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.dao.GenericRawResults;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.dao.BaseDaoImpl;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.support.ConnectionSource;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.support.DatabaseResults;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.support.CompiledStatement;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.misc.IOUtils;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.dao.ObjectCache;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.support.DatabaseConnection;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.dao.RawRowMapper;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.stmt.mapped.MappedRefresh;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.stmt.mapped.MappedDelete;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.stmt.mapped.MappedUpdateId;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.stmt.mapped.MappedUpdate;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.stmt.mapped.MappedCreate;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.stmt.mapped.MappedQueryForFieldEq;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.dao.Dao;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.table.TableInfo;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.db.DatabaseType;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.FieldType;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.logger.Logger;

public class StatementExecutor<T, ID> implements GenericRowMapper<String[]>
{
    private static Logger logger;
    private static final FieldType[] noFieldTypes;
    private final DatabaseType databaseType;
    private final TableInfo<T, ID> tableInfo;
    private final Dao<T, ID> dao;
    private MappedQueryForFieldEq<T, ID> mappedQueryForId;
    private PreparedQuery<T> preparedQueryForAll;
    private MappedCreate<T, ID> mappedInsert;
    private MappedUpdate<T, ID> mappedUpdate;
    private MappedUpdateId<T, ID> mappedUpdateId;
    private MappedDelete<T, ID> mappedDelete;
    private MappedRefresh<T, ID> mappedRefresh;
    private String countStarQuery;
    private String ifExistsQuery;
    private FieldType[] ifExistsFieldTypes;
    private RawRowMapper<T> rawRowMapper;
    private final ThreadLocal<Boolean> localIsInBatchMode;
    
    public StatementExecutor(final DatabaseType databaseType, final TableInfo<T, ID> tableInfo, final Dao<T, ID> dao) {
        this.localIsInBatchMode = new ThreadLocal<Boolean>() {
            @Override
            protected Boolean initialValue() {
                return false;
            }
        };
        this.databaseType = databaseType;
        this.tableInfo = tableInfo;
        this.dao = dao;
    }
    
    public T queryForId(final DatabaseConnection databaseConnection, final ID id, final ObjectCache objectCache) throws SQLException {
        if (this.mappedQueryForId == null) {
            this.mappedQueryForId = MappedQueryForFieldEq.build(this.dao, this.tableInfo, null);
        }
        return this.mappedQueryForId.execute(databaseConnection, id, objectCache);
    }
    
    public T queryForFirst(final DatabaseConnection databaseConnection, final PreparedStmt<T> preparedStmt, final ObjectCache objectCache) throws SQLException {
        final CompiledStatement compiledStatement = preparedStmt.compile(databaseConnection, StatementBuilder.StatementType.SELECT);
        DatabaseResults results = null;
        try {
            compiledStatement.setMaxRows(1);
            results = compiledStatement.runQuery(objectCache);
            if (results.first()) {
                StatementExecutor.logger.debug("query-for-first of '{}' with {} args returned at least 1 result", preparedStmt, preparedStmt.getNumArgs());
                return preparedStmt.mapRow(results);
            }
            StatementExecutor.logger.debug("query-for-first of '{}' with {} args returned 0 results", preparedStmt, preparedStmt.getNumArgs());
            return null;
        }
        finally {
            IOUtils.closeThrowSqlException(results, "results");
            IOUtils.closeThrowSqlException(compiledStatement, "compiled statement");
        }
    }
    
    public List<T> queryForAll(final ConnectionSource connectionSource, final ObjectCache objectCache) throws SQLException {
        this.prepareQueryForAll();
        return this.query(connectionSource, this.preparedQueryForAll, objectCache);
    }
    
    public long queryForCountStar(final DatabaseConnection databaseConnection) throws SQLException {
        if (this.countStarQuery == null) {
            final StringBuilder sb = new StringBuilder(64);
            sb.append("SELECT COUNT(*) FROM ");
            if (this.tableInfo.getSchemaName() != null && this.tableInfo.getSchemaName().length() > 0) {
                this.databaseType.appendEscapedEntityName(sb, this.tableInfo.getSchemaName());
                sb.append('.');
            }
            this.databaseType.appendEscapedEntityName(sb, this.tableInfo.getTableName());
            this.countStarQuery = sb.toString();
        }
        final long count = databaseConnection.queryForLong(this.countStarQuery);
        StatementExecutor.logger.debug("query of '{}' returned {}", this.countStarQuery, count);
        return count;
    }
    
    public long queryForLong(final DatabaseConnection databaseConnection, final PreparedStmt<T> preparedStmt) throws SQLException {
        final CompiledStatement compiledStatement = preparedStmt.compile(databaseConnection, StatementBuilder.StatementType.SELECT_LONG);
        DatabaseResults results = null;
        try {
            results = compiledStatement.runQuery(null);
            if (results.first()) {
                return results.getLong(0);
            }
            throw new SQLException("No result found in queryForLong: " + preparedStmt);
        }
        finally {
            IOUtils.closeThrowSqlException(results, "results");
            IOUtils.closeThrowSqlException(compiledStatement, "compiled statement");
        }
    }
    
    public long queryForLong(final DatabaseConnection databaseConnection, final String query, final String[] arguments) throws SQLException {
        StatementExecutor.logger.debug("executing raw query for long: {}", query);
        if (arguments.length > 0) {
            StatementExecutor.logger.trace("query arguments: {}", (Object)arguments);
        }
        CompiledStatement compiledStatement = null;
        DatabaseResults results = null;
        try {
            compiledStatement = databaseConnection.compileStatement(query, StatementBuilder.StatementType.SELECT, StatementExecutor.noFieldTypes, -1, false);
            this.assignStatementArguments(compiledStatement, arguments);
            results = compiledStatement.runQuery(null);
            if (results.first()) {
                return results.getLong(0);
            }
            throw new SQLException("No result found in queryForLong: " + query);
        }
        finally {
            IOUtils.closeThrowSqlException(results, "results");
            IOUtils.closeThrowSqlException(compiledStatement, "compiled statement");
        }
    }
    
    public List<T> query(final ConnectionSource connectionSource, final PreparedStmt<T> preparedStmt, final ObjectCache objectCache) throws SQLException {
        final SelectIterator<T, ID> iterator = this.buildIterator(null, connectionSource, preparedStmt, objectCache, -1);
        try {
            final List<T> results = new ArrayList<T>();
            while (iterator.hasNextThrow()) {
                results.add(iterator.nextThrow());
            }
            StatementExecutor.logger.debug("query of '{}' with {} args returned {} results", preparedStmt, preparedStmt.getNumArgs(), results.size());
            return results;
        }
        finally {
            IOUtils.closeThrowSqlException(iterator, "iterator");
        }
    }
    
    public SelectIterator<T, ID> buildIterator(final BaseDaoImpl<T, ID> classDao, final ConnectionSource connectionSource, final int resultFlags, final ObjectCache objectCache) throws SQLException {
        this.prepareQueryForAll();
        return this.buildIterator(classDao, connectionSource, this.preparedQueryForAll, objectCache, resultFlags);
    }
    
    public GenericRowMapper<T> getSelectStarRowMapper() throws SQLException {
        this.prepareQueryForAll();
        return this.preparedQueryForAll;
    }
    
    public RawRowMapper<T> getRawRowMapper() {
        if (this.rawRowMapper == null) {
            this.rawRowMapper = new RawRowMapperImpl<T, Object>(this.dao);
        }
        return this.rawRowMapper;
    }
    
    public SelectIterator<T, ID> buildIterator(final BaseDaoImpl<T, ID> classDao, final ConnectionSource connectionSource, final PreparedStmt<T> preparedStmt, final ObjectCache objectCache, final int resultFlags) throws SQLException {
        DatabaseConnection connection = connectionSource.getReadOnlyConnection(this.tableInfo.getTableName());
        CompiledStatement compiledStatement = null;
        try {
            compiledStatement = preparedStmt.compile(connection, StatementBuilder.StatementType.SELECT, resultFlags);
            final SelectIterator<T, ID> iterator = new SelectIterator<T, ID>(this.tableInfo.getDataClass(), classDao, preparedStmt, connectionSource, connection, compiledStatement, objectCache);
            connection = null;
            compiledStatement = null;
            return iterator;
        }
        finally {
            IOUtils.closeThrowSqlException(compiledStatement, "compiled statement");
            if (connection != null) {
                connectionSource.releaseConnection(connection);
            }
        }
    }
    
    public GenericRawResults<String[]> queryRaw(final ConnectionSource connectionSource, final String query, final String[] arguments, final ObjectCache objectCache) throws SQLException {
        StatementExecutor.logger.debug("executing raw query for: {}", query);
        if (arguments.length > 0) {
            StatementExecutor.logger.trace("query arguments: {}", (Object)arguments);
        }
        DatabaseConnection connection = connectionSource.getReadOnlyConnection(this.tableInfo.getTableName());
        CompiledStatement compiledStatement = null;
        try {
            compiledStatement = connection.compileStatement(query, StatementBuilder.StatementType.SELECT, StatementExecutor.noFieldTypes, -1, false);
            this.assignStatementArguments(compiledStatement, arguments);
            final GenericRawResults<String[]> rawResults = new RawResultsImpl<String[]>(connectionSource, connection, String[].class, compiledStatement, this, objectCache);
            compiledStatement = null;
            connection = null;
            return rawResults;
        }
        finally {
            IOUtils.closeThrowSqlException(compiledStatement, "compiled statement");
            if (connection != null) {
                connectionSource.releaseConnection(connection);
            }
        }
    }
    
    public <UO> GenericRawResults<UO> queryRaw(final ConnectionSource connectionSource, final String query, final RawRowMapper<UO> rowMapper, final String[] arguments, final ObjectCache objectCache) throws SQLException {
        StatementExecutor.logger.debug("executing raw query for: {}", query);
        if (arguments.length > 0) {
            StatementExecutor.logger.trace("query arguments: {}", (Object)arguments);
        }
        DatabaseConnection connection = connectionSource.getReadOnlyConnection(this.tableInfo.getTableName());
        CompiledStatement compiledStatement = null;
        try {
            compiledStatement = connection.compileStatement(query, StatementBuilder.StatementType.SELECT, StatementExecutor.noFieldTypes, -1, false);
            this.assignStatementArguments(compiledStatement, arguments);
            final RawResultsImpl<UO> rawResults = new RawResultsImpl<UO>(connectionSource, connection, String[].class, compiledStatement, new UserRawRowMapper<UO>(rowMapper, this), objectCache);
            compiledStatement = null;
            connection = null;
            return rawResults;
        }
        finally {
            IOUtils.closeThrowSqlException(compiledStatement, "compiled statement");
            if (connection != null) {
                connectionSource.releaseConnection(connection);
            }
        }
    }
    
    public <UO> GenericRawResults<UO> queryRaw(final ConnectionSource connectionSource, final String query, final DataType[] columnTypes, final RawRowObjectMapper<UO> rowMapper, final String[] arguments, final ObjectCache objectCache) throws SQLException {
        StatementExecutor.logger.debug("executing raw query for: {}", query);
        if (arguments.length > 0) {
            StatementExecutor.logger.trace("query arguments: {}", (Object)arguments);
        }
        DatabaseConnection connection = connectionSource.getReadOnlyConnection(this.tableInfo.getTableName());
        CompiledStatement compiledStatement = null;
        try {
            compiledStatement = connection.compileStatement(query, StatementBuilder.StatementType.SELECT, StatementExecutor.noFieldTypes, -1, false);
            this.assignStatementArguments(compiledStatement, arguments);
            final RawResultsImpl<UO> rawResults = new RawResultsImpl<UO>(connectionSource, connection, String[].class, compiledStatement, new UserRawRowObjectMapper<UO>(rowMapper, columnTypes), objectCache);
            compiledStatement = null;
            connection = null;
            return rawResults;
        }
        finally {
            IOUtils.closeThrowSqlException(compiledStatement, "compiled statement");
            if (connection != null) {
                connectionSource.releaseConnection(connection);
            }
        }
    }
    
    public GenericRawResults<Object[]> queryRaw(final ConnectionSource connectionSource, final String query, final DataType[] columnTypes, final String[] arguments, final ObjectCache objectCache) throws SQLException {
        StatementExecutor.logger.debug("executing raw query for: {}", query);
        if (arguments.length > 0) {
            StatementExecutor.logger.trace("query arguments: {}", (Object)arguments);
        }
        DatabaseConnection connection = connectionSource.getReadOnlyConnection(this.tableInfo.getTableName());
        CompiledStatement compiledStatement = null;
        try {
            compiledStatement = connection.compileStatement(query, StatementBuilder.StatementType.SELECT, StatementExecutor.noFieldTypes, -1, false);
            this.assignStatementArguments(compiledStatement, arguments);
            final RawResultsImpl<Object[]> rawResults = new RawResultsImpl<Object[]>(connectionSource, connection, Object[].class, compiledStatement, new ObjectArrayRowMapper(columnTypes), objectCache);
            compiledStatement = null;
            connection = null;
            return rawResults;
        }
        finally {
            IOUtils.closeThrowSqlException(compiledStatement, "compiled statement");
            if (connection != null) {
                connectionSource.releaseConnection(connection);
            }
        }
    }
    
    public <UO> GenericRawResults<UO> queryRaw(final ConnectionSource connectionSource, final String query, final DatabaseResultsMapper<UO> mapper, final String[] arguments, final ObjectCache objectCache) throws SQLException {
        StatementExecutor.logger.debug("executing raw query for: {}", query);
        if (arguments.length > 0) {
            StatementExecutor.logger.trace("query arguments: {}", (Object)arguments);
        }
        DatabaseConnection connection = connectionSource.getReadOnlyConnection(this.tableInfo.getTableName());
        CompiledStatement compiledStatement = null;
        try {
            compiledStatement = connection.compileStatement(query, StatementBuilder.StatementType.SELECT, StatementExecutor.noFieldTypes, -1, false);
            this.assignStatementArguments(compiledStatement, arguments);
            final RawResultsImpl<UO> rawResults = new RawResultsImpl<UO>(connectionSource, connection, Object[].class, compiledStatement, new UserDatabaseResultsMapper<UO>((DatabaseResultsMapper)mapper), objectCache);
            compiledStatement = null;
            connection = null;
            return rawResults;
        }
        finally {
            IOUtils.closeThrowSqlException(compiledStatement, "compiled statement");
            if (connection != null) {
                connectionSource.releaseConnection(connection);
            }
        }
    }
    
    public int updateRaw(final DatabaseConnection connection, final String statement, final String[] arguments) throws SQLException {
        StatementExecutor.logger.debug("running raw update statement: {}", statement);
        if (arguments.length > 0) {
            StatementExecutor.logger.trace("update arguments: {}", (Object)arguments);
        }
        final CompiledStatement compiledStatement = connection.compileStatement(statement, StatementBuilder.StatementType.UPDATE, StatementExecutor.noFieldTypes, -1, false);
        try {
            this.assignStatementArguments(compiledStatement, arguments);
            return compiledStatement.runUpdate();
        }
        finally {
            IOUtils.closeThrowSqlException(compiledStatement, "compiled statement");
        }
    }
    
    public int executeRawNoArgs(final DatabaseConnection connection, final String statement) throws SQLException {
        StatementExecutor.logger.debug("running raw execute statement: {}", statement);
        return connection.executeStatement(statement, -1);
    }
    
    public int executeRaw(final DatabaseConnection connection, final String statement, final String[] arguments) throws SQLException {
        StatementExecutor.logger.debug("running raw execute statement: {}", statement);
        if (arguments.length > 0) {
            StatementExecutor.logger.trace("execute arguments: {}", (Object)arguments);
        }
        final CompiledStatement compiledStatement = connection.compileStatement(statement, StatementBuilder.StatementType.EXECUTE, StatementExecutor.noFieldTypes, -1, false);
        try {
            this.assignStatementArguments(compiledStatement, arguments);
            return compiledStatement.runExecute();
        }
        finally {
            IOUtils.closeThrowSqlException(compiledStatement, "compiled statement");
        }
    }
    
    public int create(final DatabaseConnection databaseConnection, final T data, final ObjectCache objectCache) throws SQLException {
        if (this.mappedInsert == null) {
            this.mappedInsert = MappedCreate.build(this.dao, this.tableInfo);
        }
        final int result = this.mappedInsert.insert(this.databaseType, databaseConnection, data, objectCache);
        if (this.dao != null && !this.localIsInBatchMode.get()) {
            this.dao.notifyChanges();
        }
        return result;
    }
    
    public int update(final DatabaseConnection databaseConnection, final T data, final ObjectCache objectCache) throws SQLException {
        if (this.mappedUpdate == null) {
            this.mappedUpdate = MappedUpdate.build(this.dao, this.tableInfo);
        }
        final int result = this.mappedUpdate.update(databaseConnection, data, objectCache);
        if (this.dao != null && !this.localIsInBatchMode.get()) {
            this.dao.notifyChanges();
        }
        return result;
    }
    
    public int updateId(final DatabaseConnection databaseConnection, final T data, final ID newId, final ObjectCache objectCache) throws SQLException {
        if (this.mappedUpdateId == null) {
            this.mappedUpdateId = MappedUpdateId.build(this.dao, this.tableInfo);
        }
        final int result = this.mappedUpdateId.execute(databaseConnection, data, newId, objectCache);
        if (this.dao != null && !this.localIsInBatchMode.get()) {
            this.dao.notifyChanges();
        }
        return result;
    }
    
    public int update(final DatabaseConnection databaseConnection, final PreparedUpdate<T> preparedUpdate) throws SQLException {
        final CompiledStatement compiledStatement = preparedUpdate.compile(databaseConnection, StatementBuilder.StatementType.UPDATE);
        try {
            final int result = compiledStatement.runUpdate();
            if (this.dao != null && !this.localIsInBatchMode.get()) {
                this.dao.notifyChanges();
            }
            return result;
        }
        finally {
            IOUtils.closeThrowSqlException(compiledStatement, "compiled statement");
        }
    }
    
    public int refresh(final DatabaseConnection databaseConnection, final T data, final ObjectCache objectCache) throws SQLException {
        if (this.mappedRefresh == null) {
            this.mappedRefresh = MappedRefresh.build(this.dao, this.tableInfo);
        }
        return this.mappedRefresh.executeRefresh(databaseConnection, data, objectCache);
    }
    
    public int delete(final DatabaseConnection databaseConnection, final T data, final ObjectCache objectCache) throws SQLException {
        if (this.mappedDelete == null) {
            this.mappedDelete = MappedDelete.build(this.dao, this.tableInfo);
        }
        final int result = this.mappedDelete.delete(databaseConnection, data, objectCache);
        if (this.dao != null && !this.localIsInBatchMode.get()) {
            this.dao.notifyChanges();
        }
        return result;
    }
    
    public int deleteById(final DatabaseConnection databaseConnection, final ID id, final ObjectCache objectCache) throws SQLException {
        if (this.mappedDelete == null) {
            this.mappedDelete = MappedDelete.build(this.dao, this.tableInfo);
        }
        final int result = this.mappedDelete.deleteById(databaseConnection, id, objectCache);
        if (this.dao != null && !this.localIsInBatchMode.get()) {
            this.dao.notifyChanges();
        }
        return result;
    }
    
    public int deleteObjects(final DatabaseConnection databaseConnection, final Collection<T> datas, final ObjectCache objectCache) throws SQLException {
        final int result = MappedDeleteCollection.deleteObjects(this.dao, this.tableInfo, databaseConnection, datas, objectCache);
        if (this.dao != null && !this.localIsInBatchMode.get()) {
            this.dao.notifyChanges();
        }
        return result;
    }
    
    public int deleteIds(final DatabaseConnection databaseConnection, final Collection<ID> ids, final ObjectCache objectCache) throws SQLException {
        final int result = MappedDeleteCollection.deleteIds(this.dao, this.tableInfo, databaseConnection, ids, objectCache);
        if (this.dao != null && !this.localIsInBatchMode.get()) {
            this.dao.notifyChanges();
        }
        return result;
    }
    
    public int delete(final DatabaseConnection databaseConnection, final PreparedDelete<T> preparedDelete) throws SQLException {
        final CompiledStatement compiledStatement = preparedDelete.compile(databaseConnection, StatementBuilder.StatementType.DELETE);
        try {
            final int result = compiledStatement.runUpdate();
            if (this.dao != null && !this.localIsInBatchMode.get()) {
                this.dao.notifyChanges();
            }
            return result;
        }
        finally {
            IOUtils.closeThrowSqlException(compiledStatement, "compiled statement");
        }
    }
    
    public <CT> CT callBatchTasks(final ConnectionSource connectionSource, final Callable<CT> callable) throws SQLException {
        if (connectionSource.isSingleConnection(this.tableInfo.getTableName())) {
            synchronized (this) {
                return (CT)this.doCallBatchTasks(connectionSource, (Callable<Object>)callable);
            }
        }
        return (CT)this.doCallBatchTasks(connectionSource, (Callable<Object>)callable);
    }
    
    private <CT> CT doCallBatchTasks(final ConnectionSource connectionSource, final Callable<CT> callable) throws SQLException {
        final DatabaseConnection connection = connectionSource.getReadWriteConnection(this.tableInfo.getTableName());
        try {
            this.localIsInBatchMode.set(true);
            final boolean saved = connectionSource.saveSpecialConnection(connection);
            return this.doCallBatchTasks(connection, saved, callable);
        }
        finally {
            connectionSource.clearSpecialConnection(connection);
            connectionSource.releaseConnection(connection);
            this.localIsInBatchMode.set(false);
            if (this.dao != null) {
                this.dao.notifyChanges();
            }
        }
    }
    
    private <CT> CT doCallBatchTasks(final DatabaseConnection connection, final boolean saved, final Callable<CT> callable) throws SQLException {
        if (this.databaseType.isBatchUseTransaction()) {
            return TransactionManager.callInTransaction(connection, saved, this.databaseType, callable);
        }
        boolean resetAutoCommit = false;
        try {
            if (connection.isAutoCommitSupported() && connection.isAutoCommit()) {
                connection.setAutoCommit(false);
                resetAutoCommit = true;
                StatementExecutor.logger.debug("disabled auto-commit on table {} before batch tasks", this.tableInfo.getTableName());
            }
            try {
                return callable.call();
            }
            catch (final SQLException e) {
                throw e;
            }
            catch (final Exception e2) {
                throw new SQLException("Batch tasks callable threw non-SQL exception", e2);
            }
        }
        finally {
            if (resetAutoCommit) {
                connection.setAutoCommit(true);
                StatementExecutor.logger.debug("re-enabled auto-commit on table {} after batch tasks", this.tableInfo.getTableName());
            }
        }
    }
    
    @Override
    public String[] mapRow(final DatabaseResults results) throws SQLException {
        final int columnN = results.getColumnCount();
        final String[] result = new String[columnN];
        for (int colC = 0; colC < columnN; ++colC) {
            result[colC] = results.getString(colC);
        }
        return result;
    }
    
    public boolean ifExists(final DatabaseConnection connection, final ID id) throws SQLException {
        if (this.ifExistsQuery == null) {
            final QueryBuilder<T, ID> qb = new QueryBuilder<T, ID>(this.databaseType, this.tableInfo, this.dao);
            qb.selectRaw("COUNT(*)");
            qb.where().eq(this.tableInfo.getIdField().getColumnName(), new SelectArg());
            this.ifExistsQuery = qb.prepareStatementString();
            this.ifExistsFieldTypes = new FieldType[] { this.tableInfo.getIdField() };
        }
        final Object idSqlArg = this.tableInfo.getIdField().convertJavaFieldToSqlArgValue(id);
        final long count = connection.queryForLong(this.ifExistsQuery, new Object[] { idSqlArg }, this.ifExistsFieldTypes);
        StatementExecutor.logger.debug("query of '{}' returned {}", this.ifExistsQuery, count);
        return count != 0L;
    }
    
    private void assignStatementArguments(final CompiledStatement compiledStatement, final String[] arguments) throws SQLException {
        for (int i = 0; i < arguments.length; ++i) {
            compiledStatement.setObject(i, arguments[i], SqlType.STRING);
        }
    }
    
    private void prepareQueryForAll() throws SQLException {
        if (this.preparedQueryForAll == null) {
            this.preparedQueryForAll = new QueryBuilder<T, Object>(this.databaseType, (TableInfo<T, ID>)this.tableInfo, (Dao<T, ID>)this.dao).prepare();
        }
    }
    
    static {
        StatementExecutor.logger = LoggerFactory.getLogger(StatementExecutor.class);
        noFieldTypes = new FieldType[0];
    }
    
    private static class UserRawRowMapper<UO> implements GenericRowMapper<UO>
    {
        private final RawRowMapper<UO> mapper;
        private final GenericRowMapper<String[]> stringRowMapper;
        private String[] columnNames;
        
        public UserRawRowMapper(final RawRowMapper<UO> mapper, final GenericRowMapper<String[]> stringMapper) {
            this.mapper = mapper;
            this.stringRowMapper = stringMapper;
        }
        
        @Override
        public UO mapRow(final DatabaseResults results) throws SQLException {
            final String[] stringResults = this.stringRowMapper.mapRow(results);
            return this.mapper.mapRow(this.getColumnNames(results), stringResults);
        }
        
        private String[] getColumnNames(final DatabaseResults results) throws SQLException {
            if (this.columnNames != null) {
                return this.columnNames;
            }
            return this.columnNames = results.getColumnNames();
        }
    }
    
    private static class UserRawRowObjectMapper<UO> implements GenericRowMapper<UO>
    {
        private final RawRowObjectMapper<UO> mapper;
        private final DataType[] columnTypes;
        private String[] columnNames;
        
        public UserRawRowObjectMapper(final RawRowObjectMapper<UO> mapper, final DataType[] columnTypes) {
            this.mapper = mapper;
            this.columnTypes = columnTypes;
        }
        
        @Override
        public UO mapRow(final DatabaseResults results) throws SQLException {
            final int columnN = results.getColumnCount();
            final Object[] objectResults = new Object[columnN];
            for (int colC = 0; colC < columnN; ++colC) {
                if (colC >= this.columnTypes.length) {
                    objectResults[colC] = null;
                }
                else {
                    objectResults[colC] = this.columnTypes[colC].getDataPersister().resultToJava(null, results, colC);
                }
            }
            return this.mapper.mapRow(this.getColumnNames(results), this.columnTypes, objectResults);
        }
        
        private String[] getColumnNames(final DatabaseResults results) throws SQLException {
            if (this.columnNames != null) {
                return this.columnNames;
            }
            return this.columnNames = results.getColumnNames();
        }
    }
    
    private static class ObjectArrayRowMapper implements GenericRowMapper<Object[]>
    {
        private final DataType[] columnTypes;
        
        public ObjectArrayRowMapper(final DataType[] columnTypes) {
            this.columnTypes = columnTypes;
        }
        
        @Override
        public Object[] mapRow(final DatabaseResults results) throws SQLException {
            final int columnN = results.getColumnCount();
            final Object[] result = new Object[columnN];
            for (int colC = 0; colC < columnN; ++colC) {
                DataType dataType;
                if (colC >= this.columnTypes.length) {
                    dataType = DataType.STRING;
                }
                else {
                    dataType = this.columnTypes[colC];
                }
                result[colC] = dataType.getDataPersister().resultToJava(null, results, colC);
            }
            return result;
        }
    }
    
    private static class UserDatabaseResultsMapper<UO> implements GenericRowMapper<UO>
    {
        public final DatabaseResultsMapper<UO> mapper;
        
        private UserDatabaseResultsMapper(final DatabaseResultsMapper<UO> mapper) {
            this.mapper = mapper;
        }
        
        @Override
        public UO mapRow(final DatabaseResults results) throws SQLException {
            return this.mapper.mapRow(results);
        }
    }
}
