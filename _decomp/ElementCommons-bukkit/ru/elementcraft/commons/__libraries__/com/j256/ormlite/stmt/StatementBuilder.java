// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.stmt;

import ru.elementcraft.commons.__libraries__.com.j256.ormlite.logger.LoggerFactory;
import java.sql.SQLException;
import java.util.List;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.stmt.mapped.MappedPreparedStmt;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.dao.Dao;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.db.DatabaseType;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.table.TableInfo;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.logger.Logger;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.FieldType;

public abstract class StatementBuilder<T, ID>
{
    private static final ArgumentHolder[] EMPTY_ARGUMENT_HOLDERS;
    private static final FieldType[] EMPTY_FIELD_TYPES;
    private static final Logger logger;
    protected final TableInfo<T, ID> tableInfo;
    protected final String tableName;
    protected final DatabaseType databaseType;
    protected final Dao<T, ID> dao;
    protected StatementType type;
    protected boolean addTableName;
    protected Where<T, ID> where;
    
    public StatementBuilder(final DatabaseType databaseType, final TableInfo<T, ID> tableInfo, final Dao<T, ID> dao, final StatementType type) {
        this.where = null;
        this.databaseType = databaseType;
        this.tableInfo = tableInfo;
        this.tableName = tableInfo.getTableName();
        this.dao = dao;
        this.type = type;
        if (!type.isOkForStatementBuilder()) {
            throw new IllegalStateException("Building a statement from a " + type + " statement is not allowed");
        }
    }
    
    public Where<T, ID> where() {
        return this.where = new Where<T, ID>(this.tableInfo, this, this.databaseType);
    }
    
    public void setWhere(final Where<T, ID> where) {
        this.where = where;
    }
    
    protected MappedPreparedStmt<T, ID> prepareStatement(final Long limit, final boolean cacheStore) throws SQLException {
        final List<ArgumentHolder> argList = new ArrayList<ArgumentHolder>();
        final String statement = this.buildStatementString(argList);
        ArgumentHolder[] selectArgs;
        FieldType[] argFieldTypes;
        if (argList.isEmpty()) {
            selectArgs = StatementBuilder.EMPTY_ARGUMENT_HOLDERS;
            argFieldTypes = StatementBuilder.EMPTY_FIELD_TYPES;
        }
        else {
            selectArgs = argList.toArray(new ArgumentHolder[argList.size()]);
            argFieldTypes = new FieldType[argList.size()];
            for (int selectC = 0; selectC < selectArgs.length; ++selectC) {
                argFieldTypes[selectC] = selectArgs[selectC].getFieldType();
            }
        }
        final FieldType[] resultFieldTypes = this.getResultFieldTypes();
        return new MappedPreparedStmt<T, ID>(this.dao, this.tableInfo, statement, argFieldTypes, resultFieldTypes, selectArgs, this.databaseType.isLimitSqlSupported() ? null : limit, this.type, cacheStore);
    }
    
    public String prepareStatementString() throws SQLException {
        final List<ArgumentHolder> argList = new ArrayList<ArgumentHolder>();
        return this.buildStatementString(argList);
    }
    
    public StatementInfo prepareStatementInfo() throws SQLException {
        final List<ArgumentHolder> argList = new ArrayList<ArgumentHolder>();
        final String statement = this.buildStatementString(argList);
        return new StatementInfo(statement, argList);
    }
    
    public void reset() {
        this.where = null;
    }
    
    protected String buildStatementString(final List<ArgumentHolder> argList) throws SQLException {
        final StringBuilder sb = new StringBuilder(128);
        this.appendStatementString(sb, argList);
        final int len = sb.length();
        if (len > 0 && sb.charAt() == ' ') {
            sb.setLength();
        }
        final String statement = sb.toString();
        StatementBuilder.logger.debug("built statement {}", statement);
        return statement;
    }
    
    protected void appendStatementString(final StringBuilder sb, final List<ArgumentHolder> argList) throws SQLException {
        this.appendStatementStart(sb, argList);
        this.appendWhereStatement(sb, argList, WhereOperation.FIRST);
        this.appendStatementEnd(sb, argList);
    }
    
    protected abstract void appendStatementStart(final StringBuilder p0, final List<ArgumentHolder> p1) throws SQLException;
    
    protected boolean appendWhereStatement(final StringBuilder sb, final List<ArgumentHolder> argList, final WhereOperation operation) throws SQLException {
        if (this.where == null) {
            return operation == WhereOperation.FIRST;
        }
        operation.appendBefore(sb);
        this.where.appendSql(this.addTableName ? this.getTableName() : null, sb, argList);
        operation.appendAfter(sb);
        return false;
    }
    
    protected abstract void appendStatementEnd(final StringBuilder p0, final List<ArgumentHolder> p1) throws SQLException;
    
    protected boolean shouldPrependTableNameToColumns() {
        return false;
    }
    
    protected FieldType[] getResultFieldTypes() {
        return null;
    }
    
    protected FieldType verifyColumnName(final String columnName) {
        return this.tableInfo.getFieldTypeByColumnName(columnName);
    }
    
    protected String getTableName() {
        return this.tableName;
    }
    
    StatementType getType() {
        return this.type;
    }
    
    static {
        EMPTY_ARGUMENT_HOLDERS = new ArgumentHolder[0];
        EMPTY_FIELD_TYPES = new FieldType[0];
        logger = LoggerFactory.getLogger(StatementBuilder.class);
    }
    
    public enum StatementType
    {
        SELECT(true, true, false, false), 
        SELECT_LONG(true, true, false, false), 
        SELECT_RAW(true, true, false, false), 
        UPDATE(true, false, true, false), 
        DELETE(true, false, true, false), 
        EXECUTE(false, false, false, true);
        
        private final boolean okForStatementBuilder;
        private final boolean okForQuery;
        private final boolean okForUpdate;
        private final boolean okForExecute;
        
        private StatementType(final boolean okForStatementBuilder, final boolean okForQuery, final boolean okForUpdate, final boolean okForExecute) {
            this.okForStatementBuilder = okForStatementBuilder;
            this.okForQuery = okForQuery;
            this.okForUpdate = okForUpdate;
            this.okForExecute = okForExecute;
        }
        
        public boolean isOkForStatementBuilder() {
            return this.okForStatementBuilder;
        }
        
        public boolean isOkForQuery() {
            return this.okForQuery;
        }
        
        public boolean isOkForUpdate() {
            return this.okForUpdate;
        }
        
        public boolean isOkForExecute() {
            return this.okForExecute;
        }
    }
    
    public static class StatementInfo
    {
        private final String statement;
        private final List<ArgumentHolder> argList;
        
        StatementInfo(final String statement, final List<ArgumentHolder> argList) {
            this.argList = argList;
            this.statement = statement;
        }
        
        public String getStatement() {
            return this.statement;
        }
        
        public List<ArgumentHolder> getArgList() {
            return this.argList;
        }
    }
    
    protected enum WhereOperation
    {
        FIRST("WHERE ", (String)null), 
        AND("AND (", ") "), 
        OR("OR (", ") ");
        
        private final String before;
        private final String after;
        
        private WhereOperation(final String before, final String after) {
            this.before = before;
            this.after = after;
        }
        
        public void appendBefore(final StringBuilder sb) {
            if (this.before != null) {
                sb.append(this.before);
            }
        }
        
        public void appendAfter(final StringBuilder sb) {
            if (this.after != null) {
                sb.append(this.after);
            }
        }
    }
}
