// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.table;

import ru.elementcraft.commons.__libraries__.com.j256.ormlite.logger.LoggerFactory;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.support.DatabaseResults;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.dao.ObjectCache;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.support.CompiledStatement;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.misc.IOUtils;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.stmt.StatementBuilder;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.support.DatabaseConnection;
import java.util.Collection;
import java.util.ArrayList;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.db.DatabaseType;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.dao.Dao;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.dao.DaoManager;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.support.ConnectionSource;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.FieldType;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.logger.Logger;

public class SchemaUtils
{
    private static Logger logger;
    private static final FieldType[] noFieldTypes;
    
    private SchemaUtils() {
    }
    
    public static <T> int createSchema(final ConnectionSource connectionSource, final Class<T> dataClass) throws SQLException {
        final Dao<T, ?> dao = DaoManager.createDao(connectionSource, dataClass);
        return doCreateSchema(connectionSource, dao.getTableInfo().getSchemaName(), false);
    }
    
    public static int createSchema(final Dao<?, ?> dao) throws SQLException {
        return doCreateSchema(dao.getConnectionSource(), dao.getTableInfo().getSchemaName(), false);
    }
    
    public static <T> int createSchemaIfNotExists(final ConnectionSource connectionSource, final Class<T> dataClass) throws SQLException {
        final Dao<T, ?> dao = DaoManager.createDao(connectionSource, dataClass);
        return doCreateSchema(dao.getConnectionSource(), dao.getTableInfo().getSchemaName(), true);
    }
    
    public static <T> int createSchema(final ConnectionSource connectionSource, final String schemaName) throws SQLException {
        return doCreateSchema(connectionSource, schemaName, false);
    }
    
    public static <T> int createSchemaIfNotExists(final ConnectionSource connectionSource, final String schemaName) throws SQLException {
        return doCreateSchema(connectionSource, schemaName, true);
    }
    
    public static <T> List<String> getCreateSchemaStatements(final DatabaseType databaseType, final String schemaName) {
        final List<String> statementList = new ArrayList<String>();
        addCreateSchemaStatements(databaseType, schemaName, statementList, statementList, false, false);
        return statementList;
    }
    
    public static <T, ID> int dropSchema(final ConnectionSource connectionSource, final Class<T> dataClass, final boolean ignoreErrors) throws SQLException {
        final Dao<T, ID> dao = DaoManager.createDao(connectionSource, dataClass);
        return dropSchema(dao.getConnectionSource(), dao.getTableInfo().getSchemaName(), ignoreErrors);
    }
    
    public static <T, ID> int dropSchema(final ConnectionSource connectionSource, final String schemaName, final boolean ignoreErrors) throws SQLException {
        final DatabaseType databaseType = connectionSource.getDatabaseType();
        return doDropSchema(databaseType, connectionSource, schemaName, ignoreErrors);
    }
    
    private static <T, ID> int doDropSchema(final DatabaseType databaseType, final ConnectionSource connectionSource, final String schemaName, final boolean ignoreErrors) throws SQLException {
        final List<String> statements = new ArrayList<String>();
        addDropSchemaStatements(databaseType, schemaName, statements, true);
        final DatabaseConnection connection = connectionSource.getReadWriteConnection(schemaName);
        try {
            return doStatements(connection, "drop", statements, ignoreErrors, databaseType.isCreateSchemaReturnsNegative(), false);
        }
        finally {
            connectionSource.releaseConnection(connection);
        }
    }
    
    private static <T, ID> void addDropSchemaStatements(final DatabaseType databaseType, final String schemaName, final List<String> statements, final boolean logDetails) {
        final StringBuilder sb = new StringBuilder(64);
        if (logDetails) {
            SchemaUtils.logger.info("dropping schema '{}'", schemaName);
        }
        sb.append("DROP SCHEMA ");
        databaseType.appendEscapedEntityName(sb, schemaName);
        sb.append(' ');
        statements.add(sb.toString());
    }
    
    private static <T, ID> int doCreateSchema(final ConnectionSource connectionSource, final String schemaName, final boolean ifNotExists) throws SQLException {
        final DatabaseType databaseType = connectionSource.getDatabaseType();
        final List<String> statements = new ArrayList<String>();
        final List<String> queriesAfter = new ArrayList<String>();
        addCreateSchemaStatements(databaseType, schemaName, statements, queriesAfter, ifNotExists, true);
        final DatabaseConnection connection = connectionSource.getReadWriteConnection(schemaName);
        try {
            int stmtC = doStatements(connection, "create", statements, false, databaseType.isCreateSchemaReturnsNegative(), databaseType.isCreateSchemaReturnsZero());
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
                compiledStmt = connection.compileStatement(statement, StatementBuilder.StatementType.EXECUTE, SchemaUtils.noFieldTypes, -1, false);
                rowC = compiledStmt.runExecute();
                SchemaUtils.logger.info("executed {} schema statement changed {} rows: {}", label, rowC, statement);
            }
            catch (final SQLException e) {
                if (!ignoreErrors) {
                    throw new SQLException("SQL statement failed: " + statement, e);
                }
                SchemaUtils.logger.info("ignoring {} error '{}' for statement: {}", label, e, statement);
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
                compiledStmt = connection.compileStatement(query, StatementBuilder.StatementType.SELECT, SchemaUtils.noFieldTypes, -1, false);
                final DatabaseResults results = compiledStmt.runQuery(null);
                int rowC = 0;
                for (boolean isThereMore = results.first(); isThereMore; isThereMore = results.next()) {
                    ++rowC;
                }
                SchemaUtils.logger.info("executing create schema after-query got {} results: {}", rowC, query);
            }
            catch (final SQLException e) {
                throw new SQLException("executing create schema after-query failed: " + query, e);
            }
            finally {
                IOUtils.closeThrowSqlException(compiledStmt, "compiled statement");
            }
            ++stmtC;
        }
        return stmtC;
    }
    
    private static <T, ID> void addCreateSchemaStatements(final DatabaseType databaseType, final String schemaName, final List<String> statements, final List<String> queriesAfter, final boolean ifNotExists, final boolean logDetails) {
        final StringBuilder sb = new StringBuilder(256);
        if (logDetails) {
            SchemaUtils.logger.info("creating schema '{}'", schemaName);
        }
        sb.append("CREATE SCHEMA ");
        if (ifNotExists && databaseType.isCreateIfNotExistsSupported()) {
            sb.append("IF NOT EXISTS ");
        }
        databaseType.appendEscapedEntityName(sb, schemaName);
        databaseType.appendCreateSchemaSuffix(sb);
        statements.add(sb.toString());
    }
    
    static {
        SchemaUtils.logger = LoggerFactory.getLogger(SchemaUtils.class);
        noFieldTypes = new FieldType[0];
    }
}
