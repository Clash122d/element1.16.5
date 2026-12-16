// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.expression;

import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.table.TableFilter;
import ru.elementcraft.commons.__libraries__.h2.table.ColumnResolver;
import ru.elementcraft.commons.__libraries__.h2.value.TypeInfo;

public abstract class Operation1_2 extends Expression
{
    protected Expression left;
    protected Expression right;
    protected TypeInfo type;
    
    protected Operation1_2(final Expression left, final Expression right) {
        this.left = left;
        this.right = right;
    }
    
    @Override
    public TypeInfo getType() {
        return this.type;
    }
    
    @Override
    public void mapColumns(final ColumnResolver columnResolver, final int n, final int n2) {
        this.left.mapColumns(columnResolver, n, n2);
        if (this.right != null) {
            this.right.mapColumns(columnResolver, n, n2);
        }
    }
    
    @Override
    public void setEvaluatable(final TableFilter tableFilter, final boolean b) {
        this.left.setEvaluatable(tableFilter, b);
        if (this.right != null) {
            this.right.setEvaluatable(tableFilter, b);
        }
    }
    
    @Override
    public void updateAggregate(final SessionLocal sessionLocal, final int n) {
        this.left.updateAggregate(sessionLocal, n);
        if (this.right != null) {
            this.right.updateAggregate(sessionLocal, n);
        }
    }
    
    @Override
    public boolean isEverything(final ExpressionVisitor expressionVisitor) {
        return this.left.isEverything(expressionVisitor) && (this.right == null || this.right.isEverything(expressionVisitor));
    }
    
    @Override
    public int getCost() {
        int n = this.left.getCost() + 1;
        if (this.right != null) {
            n += this.right.getCost();
        }
        return n;
    }
    
    @Override
    public int getSubexpressionCount() {
        return (this.right != null) ? 2 : 1;
    }
    
    @Override
    public Expression getSubexpression(final int n) {
        if (n == 0) {
            return this.left;
        }
        if (n == 1 && this.right != null) {
            return this.right;
        }
        throw new IndexOutOfBoundsException();
    }
}
