// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.expression;

import java.util.List;
import ru.elementcraft.commons.__libraries__.h2.util.StringUtils;
import ru.elementcraft.commons.__libraries__.h2.table.TableFilter;
import ru.elementcraft.commons.__libraries__.h2.table.ColumnResolver;
import ru.elementcraft.commons.__libraries__.h2.value.TypeInfo;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.h2.table.Column;
import java.util.HashMap;
import java.util.ArrayList;

public final class Wildcard extends Expression
{
    private final String schema;
    private final String table;
    private ArrayList<ExpressionColumn> exceptColumns;
    
    public Wildcard(final String schema, final String table) {
        this.schema = schema;
        this.table = table;
    }
    
    public ArrayList<ExpressionColumn> getExceptColumns() {
        return this.exceptColumns;
    }
    
    public void setExceptColumns(final ArrayList<ExpressionColumn> exceptColumns) {
        this.exceptColumns = exceptColumns;
    }
    
    public HashMap<Column, ExpressionColumn> mapExceptColumns() {
        final HashMap hashMap = new HashMap();
        for (final ExpressionColumn value : this.exceptColumns) {
            final Column column = value.getColumn();
            if (column == null) {
                throw value.getColumnException(42122);
            }
            if (hashMap.putIfAbsent(column, value) != null) {
                throw value.getColumnException(42121);
            }
        }
        return hashMap;
    }
    
    @Override
    public Value getValue(final SessionLocal sessionLocal) {
        throw DbException.getInternalError(this.toString());
    }
    
    @Override
    public TypeInfo getType() {
        throw DbException.getInternalError(this.toString());
    }
    
    @Override
    public void mapColumns(final ColumnResolver columnResolver, final int n, final int n2) {
        if (this.exceptColumns != null) {
            final Iterator<ExpressionColumn> iterator = this.exceptColumns.iterator();
            while (iterator.hasNext()) {
                iterator.next().mapColumns(columnResolver, n, n2);
            }
        }
    }
    
    @Override
    public Expression optimize(final SessionLocal sessionLocal) {
        throw DbException.get(42000, this.table);
    }
    
    @Override
    public void setEvaluatable(final TableFilter tableFilter, final boolean b) {
        throw DbException.getInternalError(this.toString());
    }
    
    @Override
    public String getTableAlias() {
        return this.table;
    }
    
    @Override
    public String getSchemaName() {
        return this.schema;
    }
    
    @Override
    public StringBuilder getUnenclosedSQL(final StringBuilder sb, final int n) {
        if (this.table != null) {
            StringUtils.quoteIdentifier(sb, this.table).append('.');
        }
        sb.append('*');
        if (this.exceptColumns != null) {
            Expression.writeExpressions(sb.append(" EXCEPT ("), this.exceptColumns, n).append(')');
        }
        return sb;
    }
    
    @Override
    public void updateAggregate(final SessionLocal sessionLocal, final int n) {
        throw DbException.getInternalError(this.toString());
    }
    
    @Override
    public boolean isEverything(final ExpressionVisitor expressionVisitor) {
        if (expressionVisitor.getType() == 8) {
            return true;
        }
        throw DbException.getInternalError(Integer.toString(expressionVisitor.getType()));
    }
    
    @Override
    public int getCost() {
        throw DbException.getInternalError(this.toString());
    }
}
