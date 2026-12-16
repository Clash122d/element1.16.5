// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.expression;

import ru.elementcraft.commons.__libraries__.h2.table.TableFilter;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.table.ColumnResolver;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.h2.value.TypeInfo;

public abstract class OperationN extends Expression implements ExpressionWithVariableParameters
{
    protected Expression[] args;
    protected int argsCount;
    protected TypeInfo type;
    
    protected OperationN(final Expression[] args) {
        this.args = args;
    }
    
    @Override
    public void addParameter(final Expression expression) {
        final int length = this.args.length;
        if (this.argsCount >= length) {
            this.args = Arrays.copyOf(this.args, length * 2);
        }
        this.args[this.argsCount++] = expression;
    }
    
    @Override
    public void doneWithParameters() throws DbException {
        if (this.args.length != this.argsCount) {
            this.args = Arrays.copyOf(this.args, this.argsCount);
        }
    }
    
    @Override
    public TypeInfo getType() {
        return this.type;
    }
    
    @Override
    public void mapColumns(final ColumnResolver columnResolver, final int n, final int n2) {
        final Expression[] args = this.args;
        for (int length = args.length, i = 0; i < length; ++i) {
            args[i].mapColumns(columnResolver, n, n2);
        }
    }
    
    protected boolean optimizeArguments(final SessionLocal sessionLocal, boolean b) {
        for (int i = 0; i < this.args.length; ++i) {
            final Expression optimize = this.args[i].optimize(sessionLocal);
            this.args[i] = optimize;
            if (b && !optimize.isConstant()) {
                b = false;
            }
        }
        return b;
    }
    
    @Override
    public void setEvaluatable(final TableFilter tableFilter, final boolean b) {
        final Expression[] args = this.args;
        for (int length = args.length, i = 0; i < length; ++i) {
            args[i].setEvaluatable(tableFilter, b);
        }
    }
    
    @Override
    public void updateAggregate(final SessionLocal sessionLocal, final int n) {
        final Expression[] args = this.args;
        for (int length = args.length, i = 0; i < length; ++i) {
            args[i].updateAggregate(sessionLocal, n);
        }
    }
    
    @Override
    public boolean isEverything(final ExpressionVisitor expressionVisitor) {
        final Expression[] args = this.args;
        for (int length = args.length, i = 0; i < length; ++i) {
            if (!args[i].isEverything(expressionVisitor)) {
                return false;
            }
        }
        return true;
    }
    
    @Override
    public int getCost() {
        int n = this.args.length + 1;
        final Expression[] args = this.args;
        for (int length = args.length, i = 0; i < length; ++i) {
            n += args[i].getCost();
        }
        return n;
    }
    
    @Override
    public int getSubexpressionCount() {
        return this.args.length;
    }
    
    @Override
    public Expression getSubexpression(final int n) {
        return this.args[n];
    }
}
