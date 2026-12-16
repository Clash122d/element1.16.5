// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.expression.function;

import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.value.ValueNull;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.expression.Expression;
import ru.elementcraft.commons.__libraries__.h2.expression.OperationN;

public abstract class FunctionN extends OperationN implements NamedExpression
{
    protected FunctionN(final Expression[] array) {
        super(array);
    }
    
    @Override
    public Value getValue(final SessionLocal sessionLocal) {
        final int length = this.args.length;
        Value value;
        Value value2;
        Value value3;
        if (length >= 1) {
            value = this.args[0].getValue(sessionLocal);
            if (value == ValueNull.INSTANCE) {
                return ValueNull.INSTANCE;
            }
            if (length >= 2) {
                value2 = this.args[1].getValue(sessionLocal);
                if (value2 == ValueNull.INSTANCE) {
                    return ValueNull.INSTANCE;
                }
                if (length >= 3) {
                    value3 = this.args[2].getValue(sessionLocal);
                    if (value3 == ValueNull.INSTANCE) {
                        return ValueNull.INSTANCE;
                    }
                }
                else {
                    value3 = null;
                }
            }
            else {
                value2 = (value3 = null);
            }
        }
        else {
            value2 = (value3 = (value = null));
        }
        return this.getValue(sessionLocal, value, value2, value3);
    }
    
    protected Value getValue(final SessionLocal sessionLocal, final Value value, final Value value2, final Value value3) {
        throw DbException.getInternalError();
    }
    
    @Override
    public StringBuilder getUnenclosedSQL(final StringBuilder sb, final int n) {
        return Expression.writeExpressions(sb.append(this.getName()).append('('), this.args, n).append(')');
    }
}
