// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.stmt.mapped;

import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.SqlType;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.misc.IOUtils;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.logger.Level;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.support.CompiledStatement;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.support.DatabaseConnection;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.FieldType;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.table.TableInfo;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.dao.Dao;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.stmt.StatementBuilder;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.stmt.ArgumentHolder;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.stmt.PreparedUpdate;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.stmt.PreparedDelete;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.stmt.PreparedQuery;

public class MappedPreparedStmt<T, ID> extends BaseMappedQuery<T, ID> implements PreparedQuery<T>, PreparedDelete<T>, PreparedUpdate<T>
{
    private final ArgumentHolder[] argHolders;
    private final Long limit;
    private final StatementBuilder.StatementType type;
    private final boolean cacheStore;
    
    public MappedPreparedStmt(final Dao<T, ID> dao, final TableInfo<T, ID> tableInfo, final String statement, final FieldType[] argFieldTypes, final FieldType[] resultFieldTypes, final ArgumentHolder[] argHolders, final Long limit, final StatementBuilder.StatementType type, final boolean cacheStore) {
        super(dao, tableInfo, statement, argFieldTypes, resultFieldTypes);
        this.argHolders = argHolders;
        this.limit = limit;
        this.type = type;
        this.cacheStore = cacheStore;
    }
    
    @Override
    public CompiledStatement compile(final DatabaseConnection databaseConnection, final StatementBuilder.StatementType type) throws SQLException {
        return this.compile(databaseConnection, type, -1);
    }
    
    @Override
    public CompiledStatement compile(final DatabaseConnection databaseConnection, final StatementBuilder.StatementType type, final int resultFlags) throws SQLException {
        if (this.type != type) {
            throw new SQLException("Could not compile this " + this.type + " statement since the caller is expecting a " + type + " statement.  Check your QueryBuilder methods.");
        }
        final CompiledStatement stmt = databaseConnection.compileStatement(this.statement, type, this.argFieldTypes, resultFlags, this.cacheStore);
        return this.assignStatementArguments(stmt);
    }
    
    @Override
    public String getStatement() {
        return this.statement;
    }
    
    @Override
    public StatementBuilder.StatementType getType() {
        return this.type;
    }
    
    @Override
    public void setArgumentHolderValue(final int index, final Object value) throws SQLException {
        if (index < 0) {
            throw new SQLException("argument holder index " + index + " must be >= 0");
        }
        if (this.argHolders.length <= index) {
            throw new SQLException("argument holder index " + index + " is not valid, only " + this.argHolders.length + " in statement (index starts at 0)");
        }
        this.argHolders[index].setValue(value);
    }
    
    @Override
    public int getNumArgs() {
        if (this.argHolders == null) {
            return 0;
        }
        return this.argHolders.length;
    }
    
    private CompiledStatement assignStatementArguments(final CompiledStatement stmt) throws SQLException {
        boolean ok = false;
        try {
            if (this.limit != null) {
                stmt.setMaxRows(this.limit.intValue());
            }
            Object[] argValues = null;
            if (MappedPreparedStmt.logger.isLevelEnabled(Level.TRACE) && this.argHolders.length > 0) {
                argValues = new Object[this.argHolders.length];
            }
            for (int i = 0; i < this.argHolders.length; ++i) {
                final Object argValue = this.argHolders[i].getSqlArgValue();
                final FieldType fieldType = this.argFieldTypes[i];
                SqlType sqlType;
                if (fieldType == null) {
                    sqlType = this.argHolders[i].getSqlType();
                }
                else {
                    sqlType = fieldType.getSqlType();
                }
                stmt.setObject(i, argValue, sqlType);
                if (argValues != null) {
                    argValues[i] = argValue;
                }
            }
            MappedPreparedStmt.logger.debug("prepared statement '{}' with {} args", this.statement, this.argHolders.length);
            if (argValues != null) {
                MappedPreparedStmt.logger.trace("prepared statement arguments: {}", (Object)argValues);
            }
            ok = true;
            return stmt;
        }
        finally {
            if (!ok) {
                IOUtils.closeThrowSqlException(stmt, "statement");
            }
        }
    }
}
