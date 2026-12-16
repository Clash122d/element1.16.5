// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.expression.function.table;

import ru.elementcraft.commons.__libraries__.h2.result.ResultInterface;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.h2.expression.Expression;
import ru.elementcraft.commons.__libraries__.h2.expression.ExpressionWithVariableParameters;
import ru.elementcraft.commons.__libraries__.h2.expression.function.NamedExpression;
import ru.elementcraft.commons.__libraries__.h2.util.HasSQL;

public abstract class TableFunction implements HasSQL, NamedExpression, ExpressionWithVariableParameters
{
    protected Expression[] args;
    private int argsCount;
    
    protected TableFunction(final Expression[] args) {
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
    
    public abstract ResultInterface getValue(final SessionLocal p0);
    
    public abstract ResultInterface getValueTemplate(final SessionLocal p0);
    
    public void optimize(final SessionLocal sessionLocal) {
        for (int i = 0; i < this.args.length; ++i) {
            this.args[i] = this.args[i].optimize(sessionLocal);
        }
    }
    
    public abstract boolean isDeterministic();
    
    @Override
    public StringBuilder getSQL(final StringBuilder sb, final int n) {
        return Expression.writeExpressions(sb.append(this.getName()).append('('), this.args, n).append(')');
    }
}
