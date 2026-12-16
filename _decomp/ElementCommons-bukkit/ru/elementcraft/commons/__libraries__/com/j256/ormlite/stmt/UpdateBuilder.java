// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.stmt;

import java.util.ArrayList;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.stmt.query.SetExpression;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.FieldType;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.stmt.query.SetValue;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.dao.Dao;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.table.TableInfo;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.db.DatabaseType;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.stmt.query.Clause;
import java.util.List;

public class UpdateBuilder<T, ID> extends StatementBuilder<T, ID>
{
    private List<Clause> updateClauseList;
    private Long limit;
    
    public UpdateBuilder(final DatabaseType databaseType, final TableInfo<T, ID> tableInfo, final Dao<T, ID> dao) {
        super(databaseType, tableInfo, dao, StatementType.UPDATE);
        this.updateClauseList = null;
    }
    
    public PreparedUpdate<T> prepare() throws SQLException {
        return super.prepareStatement(this.limit, false);
    }
    
    public UpdateBuilder<T, ID> updateColumnValue(final String columnName, final Object value) throws SQLException {
        final FieldType fieldType = this.verifyColumnName(columnName);
        if (fieldType.isForeignCollection()) {
            throw new SQLException("Can't update foreign colletion field: " + columnName);
        }
        this.addUpdateColumnToList(columnName, new SetValue(columnName, fieldType, value));
        return this;
    }
    
    public UpdateBuilder<T, ID> updateColumnExpression(final String columnName, final String expression) throws SQLException {
        final FieldType fieldType = this.verifyColumnName(columnName);
        if (fieldType.isForeignCollection()) {
            throw new SQLException("Can't update foreign colletion field: " + columnName);
        }
        this.addUpdateColumnToList(columnName, new SetExpression(columnName, fieldType, expression));
        return this;
    }
    
    public void escapeColumnName(final StringBuilder sb, final String columnName) {
        this.databaseType.appendEscapedEntityName(sb, columnName);
    }
    
    public String escapeColumnName(final String columnName) {
        final StringBuilder sb = new StringBuilder(columnName.length() + 4);
        this.databaseType.appendEscapedEntityName(sb, columnName);
        return sb.toString();
    }
    
    public void escapeValue(final StringBuilder sb, final String value) {
        this.databaseType.appendEscapedWord(sb, value);
    }
    
    public String escapeValue(final String value) {
        final StringBuilder sb = new StringBuilder(value.length() + 4);
        this.databaseType.appendEscapedWord(sb, value);
        return sb.toString();
    }
    
    public int update() throws SQLException {
        return this.dao.update(this.prepare());
    }
    
    public UpdateBuilder<T, ID> limit(final Long maxRows) {
        this.limit = maxRows;
        return this;
    }
    
    @Override
    public void reset() {
        super.reset();
        this.updateClauseList = null;
        this.limit = null;
    }
    
    @Override
    protected void appendStatementStart(final StringBuilder sb, final List<ArgumentHolder> argList) throws SQLException {
        if (this.updateClauseList == null || this.updateClauseList.isEmpty()) {
            throw new IllegalArgumentException("UPDATE statements must have at least one SET column");
        }
        sb.append("UPDATE ");
        if (this.tableInfo.getSchemaName() != null && this.tableInfo.getSchemaName().length() > 0) {
            this.databaseType.appendEscapedEntityName(sb, this.tableInfo.getSchemaName());
            sb.append('.');
        }
        if (this.databaseType.isLimitAfterUpdateSupported()) {
            this.appendLimit(sb);
        }
        this.databaseType.appendEscapedEntityName(sb, this.tableInfo.getTableName());
        sb.append(" SET ");
        boolean first = true;
        for (final Clause clause : this.updateClauseList) {
            if (first) {
                first = false;
            }
            else {
                sb.append(',');
            }
            clause.appendSql(this.databaseType, null, sb, argList, null);
        }
    }
    
    @Override
    protected void appendStatementEnd(final StringBuilder sb, final List<ArgumentHolder> argList) {
        if (this.databaseType.isLimitUpdateAtEndSupported()) {
            this.appendLimit(sb);
        }
    }
    
    private void addUpdateColumnToList(final String columnName, final Clause clause) {
        if (this.updateClauseList == null) {
            this.updateClauseList = new ArrayList<Clause>();
        }
        this.updateClauseList.add(clause);
    }
    
    private void appendLimit(final StringBuilder sb) {
        if (this.limit != null) {
            this.databaseType.appendUpdateLimitValue(sb, this.limit);
        }
    }
}
