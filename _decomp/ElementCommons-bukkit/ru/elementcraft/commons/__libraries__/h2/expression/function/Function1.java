// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.expression.function;

import ru.elementcraft.commons.__libraries__.h2.expression.Expression;
import ru.elementcraft.commons.__libraries__.h2.expression.Operation1;

public abstract class Function1 extends Operation1 implements NamedExpression
{
    protected Function1(final Expression expression) {
        super(expression);
    }
    
    @Override
    public StringBuilder getUnenclosedSQL(final StringBuilder sb, final int n) {
        return this.arg.getUnenclosedSQL(sb.append(this.getName()).append('('), n).append(')');
    }
}
