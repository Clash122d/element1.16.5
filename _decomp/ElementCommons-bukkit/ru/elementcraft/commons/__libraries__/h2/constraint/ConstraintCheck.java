// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.constraint;

import ru.elementcraft.commons.__libraries__.h2.expression.ExpressionVisitor;
import ru.elementcraft.commons.__libraries__.h2.table.Column;
import java.util.HashSet;
import ru.elementcraft.commons.__libraries__.h2.index.Index;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.result.Row;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.util.StringUtils;
import ru.elementcraft.commons.__libraries__.h2.table.Table;
import ru.elementcraft.commons.__libraries__.h2.schema.Schema;
import ru.elementcraft.commons.__libraries__.h2.expression.Expression;
import ru.elementcraft.commons.__libraries__.h2.table.TableFilter;

public class ConstraintCheck extends Constraint
{
    private TableFilter filter;
    private Expression expr;
    
    public ConstraintCheck(final Schema schema, final int n, final String s, final Table table) {
        super(schema, n, s, table);
    }
    
    @Override
    public Type getConstraintType() {
        return Type.CHECK;
    }
    
    public void setTableFilter(final TableFilter filter) {
        this.filter = filter;
    }
    
    public void setExpression(final Expression expr) {
        this.expr = expr;
    }
    
    @Override
    public String getCreateSQLForCopy(final Table table, final String str) {
        final StringBuilder sb = new StringBuilder("ALTER TABLE ");
        table.getSQL(sb, 0).append(" ADD CONSTRAINT ");
        if (table.isHidden()) {
            sb.append("IF NOT EXISTS ");
        }
        sb.append(str);
        if (this.comment != null) {
            sb.append(" COMMENT ");
            StringUtils.quoteStringSQL(sb, this.comment);
        }
        sb.append(" CHECK");
        this.expr.getEnclosedSQL(sb, 0).append(" NOCHECK");
        return sb.toString();
    }
    
    private String getShortDescription() {
        final StringBuilder append = new StringBuilder().append(this.getName()).append(": ");
        this.expr.getTraceSQL();
        return append.toString();
    }
    
    @Override
    public String getCreateSQLWithoutIndexes() {
        return this.getCreateSQL();
    }
    
    @Override
    public String getCreateSQL() {
        return this.getCreateSQLForCopy(this.table, this.getSQL(0));
    }
    
    @Override
    public void removeChildrenAndResources(final SessionLocal sessionLocal) {
        this.table.removeConstraint(this);
        this.database.removeMeta(sessionLocal, this.getId());
        this.filter = null;
        this.expr = null;
        this.table = null;
        this.invalidate();
    }
    
    @Override
    public void checkRow(final SessionLocal sessionLocal, final Table table, final Row row, final Row row2) {
        if (row2 == null) {
            return;
        }
        boolean false;
        try {
            final Value value;
            synchronized (this) {
                this.filter.set(row2);
                value = this.expr.getValue(sessionLocal);
            }
            false = value.isFalse();
        }
        catch (final DbException ex) {
            throw DbException.get(23514, ex, this.getShortDescription());
        }
        if (false) {
            throw DbException.get(23513, this.getShortDescription());
        }
    }
    
    @Override
    public boolean usesIndex(final Index index) {
        return false;
    }
    
    @Override
    public void setIndexOwner(final Index index) {
        throw DbException.getInternalError(this.toString());
    }
    
    @Override
    public HashSet<Column> getReferencedColumns(final Table table) {
        final HashSet set = new HashSet();
        this.expr.isEverything(ExpressionVisitor.getColumnsVisitor(set, table));
        return set;
    }
    
    @Override
    public Expression getExpression() {
        return this.expr;
    }
    
    @Override
    public boolean isBefore() {
        return true;
    }
    
    @Override
    public void checkExistingData(final SessionLocal sessionLocal) {
        if (sessionLocal.getDatabase().isStarting()) {
            return;
        }
        final StringBuilder append = new StringBuilder().append("SELECT NULL FROM ");
        this.filter.getTable().getSQL(append, 0).append(" WHERE NOT ");
        this.expr.getSQL(append, 0, 0);
        if (sessionLocal.prepare(append.toString()).query(1L).next()) {
            throw DbException.get(23513, this.getName());
        }
    }
    
    @Override
    public void rebuild() {
    }
    
    @Override
    public boolean isEverything(final ExpressionVisitor expressionVisitor) {
        return this.expr.isEverything(expressionVisitor);
    }
}
