// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.expression;

import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.table.TableFilter;
import ru.elementcraft.commons.__libraries__.h2.table.ColumnResolver;
import ru.elementcraft.commons.__libraries__.h2.value.TypeInfo;

public abstract class Operation1 extends Expression
{
    protected Expression arg;
    protected TypeInfo type;
    
    protected Operation1(final Expression arg) {
        this.arg = arg;
    }
    
    @Override
    public TypeInfo getType() {
        return this.type;
    }
    
    @Override
    public void mapColumns(final ColumnResolver columnResolver, final int n, final int n2) {
        this.arg.mapColumns(columnResolver, n, n2);
    }
    
    @Override
    public void setEvaluatable(final TableFilter tableFilter, final boolean b) {
        this.arg.setEvaluatable(tableFilter, b);
    }
    
    @Override
    public void updateAggregate(final SessionLocal sessionLocal, final int n) {
        this.arg.updateAggregate(sessionLocal, n);
    }
    
    @Override
    public boolean isEverything(final ExpressionVisitor expressionVisitor) {
        return this.arg.isEverything(expressionVisitor);
    }
    
    @Override
    public int getCost() {
        return this.arg.getCost() + 1;
    }
    
    @Override
    public int getSubexpressionCount() {
        return 1;
    }
    
    @Override
    public Expression getSubexpression(final int n) {
        if (n == 0) {
            return this.arg;
        }
        throw new IndexOutOfBoundsException();
    }
}
