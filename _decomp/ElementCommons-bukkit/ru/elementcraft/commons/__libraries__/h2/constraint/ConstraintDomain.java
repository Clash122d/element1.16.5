// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.constraint;

import ru.elementcraft.commons.__libraries__.h2.command.ddl.AlterDomain;
import ru.elementcraft.commons.__libraries__.h2.command.query.AllColumnsForPlan;
import ru.elementcraft.commons.__libraries__.h2.table.IndexHints;
import ru.elementcraft.commons.__libraries__.h2.command.query.Select;
import ru.elementcraft.commons.__libraries__.h2.table.TableFilter;
import ru.elementcraft.commons.__libraries__.h2.expression.ExpressionVisitor;
import ru.elementcraft.commons.__libraries__.h2.table.Column;
import java.util.HashSet;
import ru.elementcraft.commons.__libraries__.h2.index.Index;
import ru.elementcraft.commons.__libraries__.h2.command.Parser;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.result.Row;
import ru.elementcraft.commons.__libraries__.h2.util.StringUtils;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.value.ValueNull;
import ru.elementcraft.commons.__libraries__.h2.table.ColumnResolver;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.table.Table;
import ru.elementcraft.commons.__libraries__.h2.schema.Schema;
import ru.elementcraft.commons.__libraries__.h2.expression.Expression;
import ru.elementcraft.commons.__libraries__.h2.schema.Domain;

public class ConstraintDomain extends Constraint
{
    private Domain domain;
    private Expression expr;
    private DomainColumnResolver resolver;
    
    public ConstraintDomain(final Schema schema, final int n, final String s, final Domain domain) {
        super(schema, n, s, null);
        this.domain = domain;
        this.resolver = new DomainColumnResolver(domain.getDataType());
    }
    
    @Override
    public Type getConstraintType() {
        return Type.DOMAIN;
    }
    
    public Domain getDomain() {
        return this.domain;
    }
    
    public void setExpression(final SessionLocal sessionLocal, Expression optimize) {
        optimize.mapColumns(this.resolver, 0, 0);
        optimize = optimize.optimize(sessionLocal);
        synchronized (this) {
            this.resolver.setValue(ValueNull.INSTANCE);
            optimize.getValue(sessionLocal);
        }
        this.expr = optimize;
    }
    
    @Override
    public String getCreateSQLWithoutIndexes() {
        return this.getCreateSQL();
    }
    
    @Override
    public String getCreateSQL() {
        final StringBuilder sb = new StringBuilder("ALTER DOMAIN ");
        this.domain.getSQL(sb, 0).append(" ADD CONSTRAINT ");
        this.getSQL(sb, 0);
        if (this.comment != null) {
            sb.append(" COMMENT ");
            StringUtils.quoteStringSQL(sb, this.comment);
        }
        sb.append(" CHECK");
        this.expr.getEnclosedSQL(sb, 0).append(" NOCHECK");
        return sb.toString();
    }
    
    @Override
    public void removeChildrenAndResources(final SessionLocal sessionLocal) {
        this.domain.removeConstraint(this);
        this.database.removeMeta(sessionLocal, this.getId());
        this.domain = null;
        this.expr = null;
        this.invalidate();
    }
    
    @Override
    public void checkRow(final SessionLocal sessionLocal, final Table table, final Row row, final Row row2) {
        throw DbException.getInternalError(this.toString());
    }
    
    public void check(final SessionLocal sessionLocal, final Value value) {
        final Value value2;
        synchronized (this) {
            this.resolver.setValue(value);
            value2 = this.expr.getValue(sessionLocal);
        }
        if (value2.isFalse()) {
            throw DbException.get(23513, this.expr.getTraceSQL());
        }
    }
    
    public Expression getCheckConstraint(final SessionLocal sessionLocal, final String columnName) {
        if (columnName != null) {
            String sql;
            synchronized (this) {
                try {
                    this.resolver.setColumnName(columnName);
                    sql = this.expr.getSQL(0);
                }
                finally {
                    this.resolver.resetColumnName();
                }
            }
            return new Parser(sessionLocal).parseExpression(sql);
        }
        final String sql2;
        synchronized (this) {
            sql2 = this.expr.getSQL(0);
        }
        return new Parser(sessionLocal).parseDomainConstraintExpression(sql2);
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
        new CheckExistingData(sessionLocal, this.domain);
    }
    
    @Override
    public void rebuild() {
    }
    
    @Override
    public boolean isEverything(final ExpressionVisitor expressionVisitor) {
        return this.expr.isEverything(expressionVisitor);
    }
    
    private class CheckExistingData
    {
        private final SessionLocal session;
        
        CheckExistingData(final SessionLocal session, final Domain domain) {
            this.session = session;
            this.checkDomain(null, domain);
        }
        
        private boolean checkColumn(final Domain domain, final Column column) {
            final TableFilter tableFilter = new TableFilter(this.session, column.getTable(), null, true, null, 0, null);
            final TableFilter[] array = { tableFilter };
            tableFilter.setPlanItem(tableFilter.getBestPlanItem(this.session, array, 0, new AllColumnsForPlan(array)));
            tableFilter.prepare();
            tableFilter.startQuery(this.session);
            tableFilter.reset();
            while (tableFilter.next()) {
                ConstraintDomain.this.check(this.session, tableFilter.getValue(column));
            }
            return false;
        }
        
        private boolean checkDomain(final Domain domain, final Domain domain2) {
            AlterDomain.forAllDependencies(this.session, domain2, this::checkColumn, this::checkDomain, false);
            return false;
        }
    }
}
