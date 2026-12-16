// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.expression;

import ru.elementcraft.commons.__libraries__.h2.value.TypeInfo;
import ru.elementcraft.commons.__libraries__.h2.value.ValueNull;
import ru.elementcraft.commons.__libraries__.h2.engine.CastDataProvider;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;

public class UnaryOperation extends Operation1
{
    public UnaryOperation(final Expression expression) {
        super(expression);
    }
    
    @Override
    public boolean needParentheses() {
        return true;
    }
    
    @Override
    public StringBuilder getUnenclosedSQL(final StringBuilder sb, final int n) {
        return this.arg.getSQL(sb.append("- "), n, 0);
    }
    
    @Override
    public Value getValue(final SessionLocal sessionLocal) {
        final Value convertTo = this.arg.getValue(sessionLocal).convertTo(this.type, sessionLocal);
        return (convertTo == ValueNull.INSTANCE) ? convertTo : convertTo.negate();
    }
    
    @Override
    public Expression optimize(final SessionLocal sessionLocal) {
        this.arg = this.arg.optimize(sessionLocal);
        this.type = this.arg.getType();
        if (this.type.getValueType() == -1) {
            this.type = TypeInfo.TYPE_NUMERIC_FLOATING_POINT;
        }
        else if (this.type.getValueType() == 36) {
            this.type = TypeInfo.TYPE_INTEGER;
        }
        if (this.arg.isConstant()) {
            return ValueExpression.get(this.getValue(sessionLocal));
        }
        return this;
    }
}
