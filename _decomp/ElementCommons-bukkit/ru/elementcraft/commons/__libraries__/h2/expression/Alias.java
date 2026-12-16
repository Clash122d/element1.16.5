// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.expression;

import ru.elementcraft.commons.__libraries__.h2.util.ParserUtil;
import ru.elementcraft.commons.__libraries__.h2.table.TableFilter;
import ru.elementcraft.commons.__libraries__.h2.table.ColumnResolver;
import ru.elementcraft.commons.__libraries__.h2.value.TypeInfo;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;

public final class Alias extends Expression
{
    private final String alias;
    private Expression expr;
    private final boolean aliasColumnName;
    
    public Alias(final Expression expr, final String alias, final boolean aliasColumnName) {
        this.expr = expr;
        this.alias = alias;
        this.aliasColumnName = aliasColumnName;
    }
    
    @Override
    public Expression getNonAliasExpression() {
        return this.expr;
    }
    
    @Override
    public Value getValue(final SessionLocal sessionLocal) {
        return this.expr.getValue(sessionLocal);
    }
    
    @Override
    public TypeInfo getType() {
        return this.expr.getType();
    }
    
    @Override
    public void mapColumns(final ColumnResolver columnResolver, final int n, final int n2) {
        this.expr.mapColumns(columnResolver, n, n2);
    }
    
    @Override
    public Expression optimize(final SessionLocal sessionLocal) {
        this.expr = this.expr.optimize(sessionLocal);
        return this;
    }
    
    @Override
    public void setEvaluatable(final TableFilter tableFilter, final boolean b) {
        this.expr.setEvaluatable(tableFilter, b);
    }
    
    @Override
    public boolean isIdentity() {
        return this.expr.isIdentity();
    }
    
    @Override
    public StringBuilder getUnenclosedSQL(final StringBuilder sb, final int n) {
        this.expr.getUnenclosedSQL(sb, n).append(" AS ");
        return ParserUtil.quoteIdentifier(sb, this.alias, n);
    }
    
    @Override
    public void updateAggregate(final SessionLocal sessionLocal, final int n) {
        this.expr.updateAggregate(sessionLocal, n);
    }
    
    @Override
    public String getAlias(final SessionLocal sessionLocal, final int n) {
        return this.alias;
    }
    
    @Override
    public String getColumnNameForView(final SessionLocal sessionLocal, final int n) {
        return this.alias;
    }
    
    @Override
    public int getNullable() {
        return this.expr.getNullable();
    }
    
    @Override
    public boolean isEverything(final ExpressionVisitor expressionVisitor) {
        return this.expr.isEverything(expressionVisitor);
    }
    
    @Override
    public int getCost() {
        return this.expr.getCost();
    }
    
    @Override
    public String getSchemaName() {
        if (this.aliasColumnName) {
            return null;
        }
        return this.expr.getSchemaName();
    }
    
    @Override
    public String getTableName() {
        if (this.aliasColumnName) {
            return null;
        }
        return this.expr.getTableName();
    }
    
    @Override
    public String getColumnName(final SessionLocal sessionLocal, final int n) {
        if (!(this.expr instanceof ExpressionColumn) || this.aliasColumnName) {
            return this.alias;
        }
        return this.expr.getColumnName(sessionLocal, n);
    }
}
