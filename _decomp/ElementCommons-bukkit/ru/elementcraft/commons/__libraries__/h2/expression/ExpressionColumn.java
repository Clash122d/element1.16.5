// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.expression;

import ru.elementcraft.commons.__libraries__.h2.expression.condition.Comparison;
import ru.elementcraft.commons.__libraries__.h2.value.ValueDecfloat;
import ru.elementcraft.commons.__libraries__.h2.value.ValueDouble;
import ru.elementcraft.commons.__libraries__.h2.value.ValueReal;
import ru.elementcraft.commons.__libraries__.h2.value.ValueNumeric;
import ru.elementcraft.commons.__libraries__.h2.value.ValueBigint;
import ru.elementcraft.commons.__libraries__.h2.value.ValueInteger;
import ru.elementcraft.commons.__libraries__.h2.value.ValueSmallint;
import ru.elementcraft.commons.__libraries__.h2.value.ValueTinyint;
import ru.elementcraft.commons.__libraries__.h2.value.ValueBoolean;
import ru.elementcraft.commons.__libraries__.h2.index.IndexCondition;
import ru.elementcraft.commons.__libraries__.h2.engine.DbObject;
import ru.elementcraft.commons.__libraries__.h2.table.Table;
import ru.elementcraft.commons.__libraries__.h2.value.TypeInfo;
import ru.elementcraft.commons.__libraries__.h2.command.query.SelectGroups;
import ru.elementcraft.commons.__libraries__.h2.command.query.Select;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.mode.ModeFunction;
import ru.elementcraft.commons.__libraries__.h2.util.StringUtils;
import ru.elementcraft.commons.__libraries__.h2.schema.Constant;
import ru.elementcraft.commons.__libraries__.h2.schema.Schema;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.command.query.SelectListColumnResolver;
import ru.elementcraft.commons.__libraries__.h2.table.TableFilter;
import ru.elementcraft.commons.__libraries__.h2.util.ParserUtil;
import ru.elementcraft.commons.__libraries__.h2.table.Column;
import ru.elementcraft.commons.__libraries__.h2.table.ColumnResolver;
import ru.elementcraft.commons.__libraries__.h2.engine.Database;

public final class ExpressionColumn extends Expression
{
    private final Database database;
    private final String schemaName;
    private final String tableAlias;
    private final String columnName;
    private final boolean rowId;
    private final boolean quotedName;
    private ColumnResolver columnResolver;
    private int queryLevel;
    private Column column;
    
    public ExpressionColumn(final Database database, final Column column) {
        this.database = database;
        this.column = column;
        final String columnName = null;
        this.schemaName = columnName;
        this.tableAlias = columnName;
        this.columnName = columnName;
        this.rowId = column.isRowId();
        this.quotedName = true;
    }
    
    public ExpressionColumn(final Database database, final String s, final String s2, final String s3) {
        this(database, s, s2, s3, true);
    }
    
    public ExpressionColumn(final Database database, final String schemaName, final String tableAlias, final String columnName, final boolean quotedName) {
        this.database = database;
        this.schemaName = schemaName;
        this.tableAlias = tableAlias;
        this.columnName = columnName;
        this.rowId = false;
        this.quotedName = quotedName;
    }
    
    public ExpressionColumn(final Database database, final String schemaName, final String tableAlias) {
        this.database = database;
        this.schemaName = schemaName;
        this.tableAlias = tableAlias;
        this.columnName = "_ROWID_";
        final boolean b = true;
        this.rowId = b;
        this.quotedName = b;
    }
    
    @Override
    public StringBuilder getUnenclosedSQL(final StringBuilder sb, final int n) {
        if (this.schemaName != null) {
            ParserUtil.quoteIdentifier(sb, this.schemaName, n).append('.');
        }
        if (this.tableAlias != null) {
            ParserUtil.quoteIdentifier(sb, this.tableAlias, n).append('.');
        }
        if (this.column != null) {
            if (this.columnResolver != null && this.columnResolver.hasDerivedColumnList()) {
                ParserUtil.quoteIdentifier(sb, this.columnResolver.getColumnName(this.column), n);
            }
            else {
                this.column.getSQL(sb, n);
            }
        }
        else if (this.rowId) {
            sb.append(this.columnName);
        }
        else {
            ParserUtil.quoteIdentifier(sb, this.columnName, n);
        }
        return sb;
    }
    
    public TableFilter getTableFilter() {
        return (this.columnResolver == null) ? null : this.columnResolver.getTableFilter();
    }
    
    @Override
    public void mapColumns(final ColumnResolver columnResolver, final int n, final int n2) {
        if (this.tableAlias != null && !this.database.equalsIdentifiers(this.tableAlias, columnResolver.getTableAlias())) {
            return;
        }
        if (this.schemaName != null && !this.database.equalsIdentifiers(this.schemaName, columnResolver.getSchemaName())) {
            return;
        }
        if (this.rowId) {
            final Column rowIdColumn = columnResolver.getRowIdColumn();
            if (rowIdColumn != null) {
                this.mapColumn(columnResolver, rowIdColumn, n);
            }
            return;
        }
        final Column column = columnResolver.findColumn(this.columnName);
        if (column != null) {
            this.mapColumn(columnResolver, column, n);
            return;
        }
        final Column[] systemColumns = columnResolver.getSystemColumns();
        for (int n3 = 0; systemColumns != null && n3 < systemColumns.length; ++n3) {
            final Column column2 = systemColumns[n3];
            if (this.database.equalsIdentifiers(this.columnName, column2.getName())) {
                this.mapColumn(columnResolver, column2, n);
                return;
            }
        }
    }
    
    private void mapColumn(final ColumnResolver columnResolver, final Column column, final int queryLevel) {
        if (this.columnResolver == null) {
            this.queryLevel = queryLevel;
            this.column = column;
            this.columnResolver = columnResolver;
        }
        else if (this.queryLevel == queryLevel && this.columnResolver != columnResolver) {
            if (!(columnResolver instanceof SelectListColumnResolver)) {
                throw DbException.get(90059, this.columnName);
            }
        }
    }
    
    @Override
    public Expression optimize(final SessionLocal sessionLocal) {
        if (this.columnResolver == null) {
            final Schema schema = sessionLocal.getDatabase().findSchema((this.tableAlias == null) ? sessionLocal.getCurrentSchemaName() : this.tableAlias);
            if (schema != null) {
                final Constant constant = schema.findConstant(this.columnName);
                if (constant != null) {
                    return constant.getValue();
                }
            }
            return this.optimizeOther();
        }
        return this.columnResolver.optimize(this, this.column);
    }
    
    private Expression optimizeOther() {
        if (this.tableAlias == null && !this.quotedName) {
            final Expression compatibilityDateTimeValueFunction = ModeFunction.getCompatibilityDateTimeValueFunction(this.database, StringUtils.toUpperEnglish(this.columnName), -1);
            if (compatibilityDateTimeValueFunction != null) {
                return compatibilityDateTimeValueFunction;
            }
        }
        throw this.getColumnException(42122);
    }
    
    public DbException getColumnException(final int n) {
        String s = this.columnName;
        if (this.tableAlias != null) {
            if (this.schemaName != null) {
                s = this.schemaName + '.' + this.tableAlias + '.' + s;
            }
            else {
                s = this.tableAlias + '.' + s;
            }
        }
        return DbException.get(n, s);
    }
    
    @Override
    public void updateAggregate(final SessionLocal sessionLocal, final int n) {
        final Select select = this.columnResolver.getSelect();
        if (select == null) {
            throw DbException.get(90016, this.getTraceSQL());
        }
        if (n == 0) {
            return;
        }
        final SelectGroups groupDataIfCurrent = select.getGroupDataIfCurrent(false);
        if (groupDataIfCurrent == null) {
            return;
        }
        final Value value = (Value)groupDataIfCurrent.getCurrentGroupExprData(this);
        if (value == null) {
            groupDataIfCurrent.setCurrentGroupExprData(this, this.columnResolver.getValue(this.column));
        }
        else if (!select.isGroupWindowStage2() && !sessionLocal.areEqual(this.columnResolver.getValue(this.column), value)) {
            throw DbException.get(90016, this.getTraceSQL());
        }
    }
    
    @Override
    public Value getValue(final SessionLocal sessionLocal) {
        final Select select = this.columnResolver.getSelect();
        if (select != null) {
            final SelectGroups groupDataIfCurrent = select.getGroupDataIfCurrent(false);
            if (groupDataIfCurrent != null) {
                final Value value = (Value)groupDataIfCurrent.getCurrentGroupExprData(this);
                if (value != null) {
                    return value;
                }
                if (select.isGroupWindowStage2()) {
                    throw DbException.get(90016, this.getTraceSQL());
                }
            }
        }
        final Value value2 = this.columnResolver.getValue(this.column);
        if (value2 != null) {
            return value2;
        }
        if (select == null) {
            throw DbException.get(23502, this.getTraceSQL());
        }
        throw DbException.get(90016, this.getTraceSQL());
    }
    
    @Override
    public TypeInfo getType() {
        return (this.column != null) ? this.column.getType() : (this.rowId ? TypeInfo.TYPE_BIGINT : TypeInfo.TYPE_UNKNOWN);
    }
    
    @Override
    public void setEvaluatable(final TableFilter tableFilter, final boolean b) {
    }
    
    public Column getColumn() {
        return this.column;
    }
    
    public String getOriginalColumnName() {
        return this.columnName;
    }
    
    public String getOriginalTableAliasName() {
        return this.tableAlias;
    }
    
    @Override
    public String getColumnName(final SessionLocal sessionLocal, final int n) {
        if (this.column == null) {
            return this.columnName;
        }
        if (this.columnResolver != null) {
            return this.columnResolver.getColumnName(this.column);
        }
        return this.column.getName();
    }
    
    @Override
    public String getSchemaName() {
        final Table table = this.column.getTable();
        return (table == null) ? null : table.getSchema().getName();
    }
    
    @Override
    public String getTableName() {
        final Table table = this.column.getTable();
        return (table == null) ? null : table.getName();
    }
    
    @Override
    public String getAlias(final SessionLocal sessionLocal, final int n) {
        if (this.column != null) {
            if (this.columnResolver != null) {
                return this.columnResolver.getColumnName(this.column);
            }
            return this.column.getName();
        }
        else {
            if (this.tableAlias != null) {
                return this.tableAlias + '.' + this.columnName;
            }
            return this.columnName;
        }
    }
    
    @Override
    public String getColumnNameForView(final SessionLocal sessionLocal, final int n) {
        return this.getAlias(sessionLocal, n);
    }
    
    @Override
    public boolean isIdentity() {
        return this.column.isIdentity();
    }
    
    @Override
    public int getNullable() {
        return this.column.isNullable() ? 1 : 0;
    }
    
    @Override
    public boolean isEverything(final ExpressionVisitor expressionVisitor) {
        switch (expressionVisitor.getType()) {
            case 1: {
                return false;
            }
            case 0: {
                return this.queryLevel < expressionVisitor.getQueryLevel();
            }
            case 3: {
                return expressionVisitor.getQueryLevel() < this.queryLevel || (this.getTableFilter() != null && this.getTableFilter().isEvaluatable());
            }
            case 4: {
                expressionVisitor.addDataModificationId(this.column.getTable().getMaxDataModificationId());
                return true;
            }
            case 6: {
                return this.columnResolver != expressionVisitor.getResolver();
            }
            case 7: {
                if (this.column != null) {
                    expressionVisitor.addDependency(this.column.getTable());
                }
                return true;
            }
            case 9: {
                if (this.column == null) {
                    throw DbException.get(42122, this.getTraceSQL());
                }
                expressionVisitor.addColumn1(this.column);
                return true;
            }
            case 10: {
                if (this.column == null) {
                    throw DbException.get(42122, this.getTraceSQL());
                }
                expressionVisitor.addColumn2(this.column);
                return true;
            }
            case 11: {
                if (this.column == null) {
                    throw DbException.get(42122, this.getTraceSQL());
                }
                if (!expressionVisitor.getColumnResolvers().contains(this.columnResolver)) {
                    break;
                }
                if (expressionVisitor.getQueryLevel() <= 0) {
                    return this.queryLevel > 0;
                }
                if (this.queryLevel > 0) {
                    --this.queryLevel;
                    return true;
                }
                throw DbException.getInternalError("queryLevel=0");
            }
        }
        return true;
    }
    
    @Override
    public int getCost() {
        return 2;
    }
    
    @Override
    public void createIndexConditions(final SessionLocal sessionLocal, final TableFilter tableFilter) {
        if (tableFilter == this.getTableFilter() && this.column.getType().getValueType() == 8) {
            tableFilter.addIndexCondition(IndexCondition.get(0, this, ValueExpression.TRUE));
        }
    }
    
    @Override
    public Expression getNotIfPossible(final SessionLocal sessionLocal) {
        final Expression optimize = this.optimize(sessionLocal);
        if (optimize != this) {
            return optimize.getNotIfPossible(sessionLocal);
        }
        Value value = null;
        switch (this.column.getType().getValueType()) {
            case 8: {
                value = ValueBoolean.FALSE;
                break;
            }
            case 9: {
                value = ValueTinyint.get((byte)0);
                break;
            }
            case 10: {
                value = ValueSmallint.get((short)0);
                break;
            }
            case 11: {
                value = ValueInteger.get(0);
                break;
            }
            case 12: {
                value = ValueBigint.get(0L);
                break;
            }
            case 13: {
                value = ValueNumeric.ZERO;
                break;
            }
            case 14: {
                value = ValueReal.ZERO;
                break;
            }
            case 15: {
                value = ValueDouble.ZERO;
                break;
            }
            case 16: {
                value = ValueDecfloat.ZERO;
                break;
            }
            default: {
                return null;
            }
        }
        return new Comparison(0, this, ValueExpression.get(value), false);
    }
}
