// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.table;

import ru.elementcraft.commons.__libraries__.com.j256.ormlite.logger.LoggerFactory;
import java.util.Map;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.support.DatabaseResults;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.dao.ObjectCache;
import java.util.Iterator;
import java.util.Set;
import java.util.HashSet;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.support.DatabaseConnection;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.support.CompiledStatement;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.misc.IOUtils;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.stmt.StatementBuilder;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.db.DatabaseType;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.dao.BaseDaoImpl;
import java.util.ArrayList;
import java.util.List;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.dao.Dao;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.dao.DaoManager;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.support.ConnectionSource;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.FieldType;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.logger.Logger;

public class TableUtils
{
    private static Logger logger;
    private static final FieldType[] noFieldTypes;
    
    private TableUtils() {
    }
    
    public static <T> int createTable(final ConnectionSource connectionSource, final Class<T> dataClass) throws SQLException {
        final Dao<T, ?> dao = DaoManager.createDao(connectionSource, dataClass);
        return doCreateTable(dao, false);
    }
    
    public static int createTable(final Dao<?, ?> dao) throws SQLException {
        return doCreateTable(dao, false);
    }
    
    public static <T> int createTableIfNotExists(final ConnectionSource connectionSource, final Class<T> dataClass) throws SQLException {
        final Dao<T, ?> dao = DaoManager.createDao(connectionSource, dataClass);
        return doCreateTable(dao, true);
    }
    
    public static <T> int createTable(final ConnectionSource connectionSource, final DatabaseTableConfig<T> tableConfig) throws SQLException {
        final Dao<T, ?> dao = DaoManager.createDao(connectionSource, tableConfig);
        return doCreateTable(dao, false);
    }
    
    public static <T> int createTableIfNotExists(final ConnectionSource connectionSource, final DatabaseTableConfig<T> tableConfig) throws SQLException {
        final Dao<T, ?> dao = DaoManager.createDao(connectionSource, tableConfig);
        return doCreateTable(dao, true);
    }
    
    public static <T, ID> List<String> getCreateTableStatements(final ConnectionSource connectionSource, final Class<T> dataClass) throws SQLException {
        final List<String> statementList = new ArrayList<String>();
        final Dao<T, ?> dao = DaoManager.createDao(connectionSource, dataClass);
        addCreateTableStatements(connectionSource.getDatabaseType(), dao.getTableInfo(), statementList, statementList, false, false);
        return statementList;
    }
    
    public static <T, ID> List<String> getCreateTableStatements(final ConnectionSource connectionSource, final DatabaseTableConfig<T> tableConfig) throws SQLException {
        final Dao<T, ID> dao = DaoManager.createDao(connectionSource, tableConfig);
        final DatabaseType databaseType = connectionSource.getDatabaseType();
        if (dao instanceof BaseDaoImpl) {
            return addCreateTableStatements(databaseType, ((BaseDaoImpl)dao).getTableInfo(), false, false);
        }
        tableConfig.extractFieldTypes(databaseType);
        final TableInfo<T, ID> tableInfo = new TableInfo<T, ID>(databaseType, tableConfig);
        return addCreateTableStatements(databaseType, tableInfo, false, false);
    }
    
    @Deprecated
    public static <T> List<String> getCreateTableStatements(final DatabaseType databaseType, final Class<T> dataClass) throws SQLException {
        final List<String> statementList = new ArrayList<String>();
        final TableInfo<T, Object> tableInfo = new TableInfo<T, Object>(databaseType, dataClass);
        addCreateTableStatements(databaseType, tableInfo, statementList, statementList, false, false);
        return statementList;
    }
    
    public static <T, ID> int dropTable(final ConnectionSource connectionSource, final Class<T> dataClass, final boolean ignoreErrors) throws SQLException {
        final Dao<T, ID> dao = DaoManager.createDao(connectionSource, dataClass);
        return dropTable(dao, ignoreErrors);
    }
    
    public static <T, ID> int dropTable(final Dao<T, ID> dao, final boolean ignoreErrors) throws SQLException {
        final ConnectionSource connectionSource = dao.getConnectionSource();
        final Class<T> dataClass = dao.getDataClass();
        final DatabaseType databaseType = connectionSource.getDatabaseType();
        if (dao instanceof BaseDaoImpl) {
            return doDropTable(databaseType, connectionSource, ((BaseDaoImpl)dao).getTableInfo(), ignoreErrors);
        }
        final TableInfo<T, ID> tableInfo = new TableInfo<T, ID>(databaseType, dataClass);
        return doDropTable(databaseType, connectionSource, tableInfo, ignoreErrors);
    }
    
    public static <T, ID> int dropTable(final ConnectionSource connectionSource, final DatabaseTableConfig<T> tableConfig, final boolean ignoreErrors) throws SQLException {
        final DatabaseType databaseType = connectionSource.getDatabaseType();
        final Dao<T, ID> dao = DaoManager.createDao(connectionSource, tableConfig);
        if (dao instanceof BaseDaoImpl) {
            return doDropTable(databaseType, connectionSource, ((BaseDaoImpl)dao).getTableInfo(), ignoreErrors);
        }
        tableConfig.extractFieldTypes(databaseType);
        final TableInfo<T, ID> tableInfo = new TableInfo<T, ID>(databaseType, tableConfig);
        return doDropTable(databaseType, connectionSource, tableInfo, ignoreErrors);
    }
    
    public static <T> int clearTable(final ConnectionSource connectionSource, final Class<T> dataClass) throws SQLException {
        final DatabaseType databaseType = connectionSource.getDatabaseType();
        String tableName = DatabaseTableConfig.extractTableName(databaseType, dataClass);
        final String schemaName = DatabaseTableConfig.extractSchemaName(dataClass);
        if (databaseType.isEntityNamesMustBeUpCase()) {
            tableName = databaseType.upCaseEntityName(tableName);
        }
        return clearTable(connectionSource, schemaName, tableName);
    }
    
    public static <T> int clearTable(final ConnectionSource connectionSource, final DatabaseTableConfig<T> tableConfig) throws SQLException {
        return clearTable(connectionSource, tableConfig.getSchemaName(), tableConfig.getTableName());
    }
    
    private static <T> int clearTable(final ConnectionSource connectionSource, final String schemaName, final String tableName) throws SQLException {
        final DatabaseType databaseType = connectionSource.getDatabaseType();
        final StringBuilder sb = new StringBuilder(48);
        if (databaseType.isTruncateSupported()) {
            sb.append("TRUNCATE TABLE ");
        }
        else {
            sb.append("DELETE FROM ");
        }
        if (schemaName != null && schemaName.length() > 0) {
            databaseType.appendEscapedEntityName(sb, schemaName);
            sb.append('.');
        }
        databaseType.appendEscapedEntityName(sb, tableName);
        final String statement = sb.toString();
        TableUtils.logger.info("clearing table '{}' with '{}", tableName, statement);
        CompiledStatement compiledStmt = null;
        final DatabaseConnection connection = connectionSource.getReadWriteConnection(tableName);
        try {
            compiledStmt = connection.compileStatement(statement, StatementBuilder.StatementType.EXECUTE, TableUtils.noFieldTypes, -1, false);
            return compiledStmt.runExecute();
        }
        finally {
            IOUtils.closeThrowSqlException(compiledStmt, "compiled statement");
            connectionSource.releaseConnection(connection);
        }
    }
    
    private static <T, ID> int doDropTable(final DatabaseType databaseType, final ConnectionSource connectionSource, final TableInfo<T, ID> tableInfo, final boolean ignoreErrors) throws SQLException {
        final List<String> statements = new ArrayList<String>();
        addDropIndexStatements(databaseType, tableInfo, statements, true);
        addDropTableStatements(databaseType, tableInfo, statements, true);
        final DatabaseConnection connection = connectionSource.getReadWriteConnection(tableInfo.getTableName());
        try {
            return doStatements(connection, "drop", statements, ignoreErrors, databaseType.isCreateTableReturnsNegative(), false);
        }
        finally {
            connectionSource.releaseConnection(connection);
        }
    }
    
    private static <T, ID> void addDropIndexStatements(final DatabaseType databaseType, final TableInfo<T, ID> tableInfo, final List<String> statements, final boolean logDetails) {
        final Set<String> indexSet = new HashSet<String>();
        for (final FieldType fieldType : tableInfo.getFieldTypes()) {
            final String indexName = fieldType.getIndexName();
            if (indexName != null) {
                indexSet.add(indexName);
            }
            final String uniqueIndexName = fieldType.getUniqueIndexName();
            if (uniqueIndexName != null) {
                indexSet.add(uniqueIndexName);
            }
        }
        final StringBuilder sb = new StringBuilder(48);
        for (final String indexName2 : indexSet) {
            TableUtils.logger.info("dropping index '{}' for table '{}", indexName2, tableInfo.getTableName());
            sb.append("DROP INDEX ");
            databaseType.appendEscapedEntityName(sb, indexName2);
            statements.add(sb.toString());
            sb.setLength();
        }
    }
    
    private static <T, ID> void addDropTableStatements(final DatabaseType databaseType, final TableInfo<T, ID> tableInfo, final List<String> statements, final boolean logDetails) {
        final List<String> statementsBefore = new ArrayList<String>();
        final List<String> statementsAfter = new ArrayList<String>();
        for (final FieldType fieldType : tableInfo.getFieldTypes()) {
            databaseType.dropColumnArg(fieldType, statementsBefore, statementsAfter);
        }
        final StringBuilder sb = new StringBuilder(64);
        if (logDetails) {
            TableUtils.logger.info("dropping table '{}'", tableInfo.getTableName());
        }
        sb.append("DROP TABLE ");
        if (tableInfo.getSchemaName() != null && tableInfo.getSchemaName().length() > 0) {
            databaseType.appendEscapedEntityName(sb, tableInfo.getSchemaName());
            sb.append('.');
        }
        databaseType.appendEscapedEntityName(sb, tableInfo.getTableName());
        sb.append(' ');
        statements.addAll(statementsBefore);
        statements.add(sb.toString());
        statements.addAll(statementsAfter);
    }
    
    private static <T, ID> int doCreateTable(final Dao<T, ID> dao, final boolean createIfNotExists) throws SQLException {
        final ConnectionSource connectionSource = dao.getConnectionSource();
        final DatabaseType databaseType = connectionSource.getDatabaseType();
        if (dao instanceof BaseDaoImpl) {
            return doCreateTable(connectionSource, ((BaseDaoImpl)dao).getTableInfo(), createIfNotExists);
        }
        final TableInfo<T, ID> tableInfo = new TableInfo<T, ID>(databaseType, dao.getDataClass());
        return doCreateTable(connectionSource, tableInfo, createIfNotExists);
    }
    
    private static <T, ID> int doCreateTable(final ConnectionSource connectionSource, final TableInfo<T, ID> tableInfo, final boolean createIfNotExists) throws SQLException {
        final DatabaseType databaseType = connectionSource.getDatabaseType();
        final List<String> statements = new ArrayList<String>();
        final List<String> queriesAfter = new ArrayList<String>();
        addCreateTableStatements(databaseType, tableInfo, statements, queriesAfter, createIfNotExists, true);
        final DatabaseConnection connection = connectionSource.getReadWriteConnection(tableInfo.getTableName());
        try {
            int stmtC = doStatements(connection, "create", statements, false, databaseType.isCreateTableReturnsNegative(), databaseType.isCreateTableReturnsZero());
            stmtC += doCreateTestQueries(connection, databaseType, queriesAfter);
            return stmtC;
        }
        finally {
            connectionSource.releaseConnection(connection);
        }
    }
    
    private static int doStatements(final DatabaseConnection connection, final String label, final Collection<String> statements, final boolean ignoreErrors, final boolean returnsNegative, final boolean expectingZero) throws SQLException {
        int stmtC = 0;
        for (final String statement : statements) {
            int rowC = 0;
            CompiledStatement compiledStmt = null;
            try {
                compiledStmt = connection.compileStatement(statement, StatementBuilder.StatementType.EXECUTE, TableUtils.noFieldTypes, -1, false);
                rowC = compiledStmt.runExecute();
                TableUtils.logger.info("executed {} table statement changed {} rows: {}", label, rowC, statement);
            }
            catch (final SQLException e) {
                if (!ignoreErrors) {
                    throw new SQLException("SQL statement failed: " + statement, e);
                }
                TableUtils.logger.info("ignoring {} error '{}' for statement: {}", label, e, statement);
            }
            finally {
                IOUtils.closeThrowSqlException(compiledStmt, "compiled statement");
            }
            if (rowC < 0) {
                if (!returnsNegative) {
                    throw new SQLException("SQL statement " + statement + " updated " + rowC + " rows, we were expecting >= 0");
                }
            }
            else if (rowC > 0 && expectingZero) {
                throw new SQLException("SQL statement updated " + rowC + " rows, we were expecting == 0: " + statement);
            }
            ++stmtC;
        }
        return stmtC;
    }
    
    private static int doCreateTestQueries(final DatabaseConnection connection, final DatabaseType databaseType, final List<String> queriesAfter) throws SQLException {
        int stmtC = 0;
        for (final String query : queriesAfter) {
            CompiledStatement compiledStmt = null;
            try {
                compiledStmt = connection.compileStatement(query, StatementBuilder.StatementType.SELECT, TableUtils.noFieldTypes, -1, false);
                final DatabaseResults results = compiledStmt.runQuery(null);
                int rowC = 0;
                for (boolean isThereMore = results.first(); isThereMore; isThereMore = results.next()) {
                    ++rowC;
                }
                TableUtils.logger.info("executing create table after-query got {} results: {}", rowC, query);
            }
            catch (final SQLException e) {
                throw new SQLException("executing create table after-query failed: " + query, e);
            }
            finally {
                IOUtils.closeThrowSqlException(compiledStmt, "compiled statement");
            }
            ++stmtC;
        }
        return stmtC;
    }
    
    private static <T, ID> List<String> addCreateTableStatements(final DatabaseType databaseType, final TableInfo<T, ID> tableInfo, final boolean createIfNotExists, final boolean logDetails) throws SQLException {
        final List<String> statements = new ArrayList<String>();
        final List<String> queriesAfter = new ArrayList<String>();
        addCreateTableStatements(databaseType, tableInfo, statements, queriesAfter, createIfNotExists, logDetails);
        return statements;
    }
    
    private static <T, ID> void addCreateTableStatements(final DatabaseType databaseType, final TableInfo<T, ID> tableInfo, final List<String> statements, final List<String> queriesAfter, final boolean createIfNotExists, final boolean logDetails) throws SQLException {
        final StringBuilder sb = new StringBuilder(256);
        if (logDetails) {
            TableUtils.logger.info("creating table '{}'", tableInfo.getTableName());
        }
        sb.append("CREATE TABLE ");
        if (createIfNotExists && databaseType.isCreateIfNotExistsSupported()) {
            sb.append("IF NOT EXISTS ");
        }
        if (tableInfo.getSchemaName() != null && tableInfo.getSchemaName().length() > 0) {
            databaseType.appendEscapedEntityName(sb, tableInfo.getSchemaName());
            sb.append('.');
        }
        databaseType.appendEscapedEntityName(sb, tableInfo.getTableName());
        sb.append(" (");
        final List<String> additionalArgs = new ArrayList<String>();
        final List<String> statementsBefore = new ArrayList<String>();
        final List<String> statementsAfter = new ArrayList<String>();
        boolean first = true;
        for (final FieldType fieldType : tableInfo.getFieldTypes()) {
            if (!fieldType.isForeignCollection()) {
                if (first) {
                    first = false;
                }
                else {
                    sb.append(", ");
                }
                final String columnDefinition = fieldType.getColumnDefinition();
                if (columnDefinition == null) {
                    databaseType.appendColumnArg(tableInfo.getTableName(), sb, fieldType, additionalArgs, statementsBefore, statementsAfter, queriesAfter);
                }
                else {
                    databaseType.appendEscapedEntityName(sb, fieldType.getColumnName());
                    sb.append(' ').append(columnDefinition).append(' ');
                }
            }
        }
        databaseType.addPrimaryKeySql(tableInfo.getFieldTypes(), additionalArgs, statementsBefore, statementsAfter, queriesAfter);
        databaseType.addUniqueComboSql(tableInfo.getFieldTypes(), additionalArgs, statementsBefore, statementsAfter, queriesAfter);
        for (final String arg : additionalArgs) {
            sb.append(", ").append(arg);
        }
        sb.append(") ");
        databaseType.appendCreateTableSuffix(sb);
        statements.addAll(statementsBefore);
        statements.add(sb.toString());
        statements.addAll(statementsAfter);
        addCreateIndexStatements(databaseType, tableInfo, statements, createIfNotExists, false, logDetails);
        addCreateIndexStatements(databaseType, tableInfo, statements, createIfNotExists, true, logDetails);
    }
    
    private static <T, ID> void addCreateIndexStatements(final DatabaseType databaseType, final TableInfo<T, ID> tableInfo, final List<String> statements, final boolean createIfNotExists, final boolean unique, final boolean logDetails) {
        final Map<String, List<String>> indexMap = new HashMap<String, List<String>>();
        for (final FieldType fieldType : tableInfo.getFieldTypes()) {
            String indexName;
            if (unique) {
                indexName = fieldType.getUniqueIndexName();
            }
            else {
                indexName = fieldType.getIndexName();
            }
            if (indexName != null) {
                List<String> columnList = indexMap.get(indexName);
                if (columnList == null) {
                    columnList = new ArrayList<String>();
                    indexMap.put(indexName, columnList);
                }
                columnList.add(fieldType.getColumnName());
            }
        }
        final StringBuilder sb = new StringBuilder(128);
        for (final Map.Entry<String, List<String>> indexEntry : indexMap.entrySet()) {
            if (logDetails) {
                TableUtils.logger.info("creating index '{}' for table '{}", indexEntry.getKey(), tableInfo.getTableName());
            }
            sb.append("CREATE ");
            if (unique) {
                sb.append("UNIQUE ");
            }
            sb.append("INDEX ");
            if (createIfNotExists && databaseType.isCreateIndexIfNotExistsSupported()) {
                sb.append("IF NOT EXISTS ");
            }
            databaseType.appendEscapedEntityName(sb, indexEntry.getKey());
            sb.append(" ON ");
            databaseType.appendEscapedEntityName(sb, tableInfo.getTableName());
            sb.append(" ( ");
            boolean first = true;
            for (final String columnName : indexEntry.getValue()) {
                if (first) {
                    first = false;
                }
                else {
                    sb.append(", ");
                }
                databaseType.appendEscapedEntityName(sb, columnName);
            }
            sb.append(" )");
            statements.add(sb.toString());
            sb.setLength();
        }
    }
    
    static {
        TableUtils.logger = LoggerFactory.getLogger(TableUtils.class);
        noFieldTypes = new FieldType[0];
    }
}
