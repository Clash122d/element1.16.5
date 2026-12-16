// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.expression.condition;

import ru.elementcraft.commons.__libraries__.h2.expression.ExpressionVisitor;
import ru.elementcraft.commons.__libraries__.h2.util.StringUtils;
import ru.elementcraft.commons.__libraries__.h2.table.TableFilter;
import ru.elementcraft.commons.__libraries__.h2.expression.Expression;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.table.ColumnResolver;
import ru.elementcraft.commons.__libraries__.h2.command.query.Query;

abstract class PredicateWithSubquery extends Condition
{
    final Query query;
    
    PredicateWithSubquery(final Query query) {
        this.query = query;
    }
    
    @Override
    public void mapColumns(final ColumnResolver columnResolver, final int n, final int n2) {
        this.query.mapColumns(columnResolver, n + 1);
    }
    
    @Override
    public Expression optimize(final SessionLocal sessionLocal) {
        this.query.prepare();
        return this;
    }
    
    @Override
    public void setEvaluatable(final TableFilter tableFilter, final boolean b) {
        this.query.setEvaluatable(tableFilter, b);
    }
    
    @Override
    public StringBuilder getUnenclosedSQL(final StringBuilder sb, final int n) {
        return StringUtils.indent(sb.append('('), this.query.getPlanSQL(n), 4, false).append(')');
    }
    
    @Override
    public void updateAggregate(final SessionLocal sessionLocal, final int n) {
        this.query.updateAggregate(sessionLocal, n);
    }
    
    @Override
    public boolean isEverything(final ExpressionVisitor expressionVisitor) {
        return this.query.isEverything(expressionVisitor);
    }
    
    @Override
    public int getCost() {
        return this.query.getCostAsExpression();
    }
}
