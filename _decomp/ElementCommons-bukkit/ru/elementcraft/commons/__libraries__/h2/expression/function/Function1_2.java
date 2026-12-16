// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.expression.function;

import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.value.ValueNull;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.expression.Expression;
import ru.elementcraft.commons.__libraries__.h2.expression.Operation1_2;

public abstract class Function1_2 extends Operation1_2 implements NamedExpression
{
    protected Function1_2(final Expression expression, final Expression expression2) {
        super(expression, expression2);
    }
    
    @Override
    public Value getValue(final SessionLocal sessionLocal) {
        final Value value = this.left.getValue(sessionLocal);
        if (value == ValueNull.INSTANCE) {
            return ValueNull.INSTANCE;
        }
        Value value2;
        if (this.right != null) {
            value2 = this.right.getValue(sessionLocal);
            if (value2 == ValueNull.INSTANCE) {
                return ValueNull.INSTANCE;
            }
        }
        else {
            value2 = null;
        }
        return this.getValue(sessionLocal, value, value2);
    }
    
    protected Value getValue(final SessionLocal sessionLocal, final Value value, final Value value2) {
        throw DbException.getInternalError();
    }
    
    @Override
    public StringBuilder getUnenclosedSQL(final StringBuilder sb, final int n) {
        this.left.getUnenclosedSQL(sb.append(this.getName()).append('('), n);
        if (this.right != null) {
            this.right.getUnenclosedSQL(sb.append(", "), n);
        }
        return sb.append(')');
    }
}
