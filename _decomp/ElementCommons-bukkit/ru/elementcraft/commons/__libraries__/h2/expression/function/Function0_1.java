// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.expression.function;

import ru.elementcraft.commons.__libraries__.h2.expression.ExpressionVisitor;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.table.TableFilter;
import ru.elementcraft.commons.__libraries__.h2.table.ColumnResolver;
import ru.elementcraft.commons.__libraries__.h2.value.TypeInfo;
import ru.elementcraft.commons.__libraries__.h2.expression.Expression;

public abstract class Function0_1 extends Expression implements NamedExpression
{
    protected Expression arg;
    protected TypeInfo type;
    
    protected Function0_1(final Expression arg) {
        this.arg = arg;
    }
    
    @Override
    public TypeInfo getType() {
        return this.type;
    }
    
    @Override
    public void mapColumns(final ColumnResolver columnResolver, final int n, final int n2) {
        if (this.arg != null) {
            this.arg.mapColumns(columnResolver, n, n2);
        }
    }
    
    @Override
    public void setEvaluatable(final TableFilter tableFilter, final boolean b) {
        if (this.arg != null) {
            this.arg.setEvaluatable(tableFilter, b);
        }
    }
    
    @Override
    public void updateAggregate(final SessionLocal sessionLocal, final int n) {
        if (this.arg != null) {
            this.arg.updateAggregate(sessionLocal, n);
        }
    }
    
    @Override
    public boolean isEverything(final ExpressionVisitor expressionVisitor) {
        return this.arg == null || this.arg.isEverything(expressionVisitor);
    }
    
    @Override
    public int getCost() {
        int n = 1;
        if (this.arg != null) {
            n += this.arg.getCost();
        }
        return n;
    }
    
    @Override
    public int getSubexpressionCount() {
        return (this.arg != null) ? 1 : 0;
    }
    
    @Override
    public Expression getSubexpression(final int n) {
        if (n == 0 && this.arg != null) {
            return this.arg;
        }
        throw new IndexOutOfBoundsException();
    }
    
    @Override
    public StringBuilder getUnenclosedSQL(final StringBuilder sb, final int n) {
        sb.append(this.getName()).append('(');
        if (this.arg != null) {
            this.arg.getUnenclosedSQL(sb, n);
        }
        return sb.append(')');
    }
}
