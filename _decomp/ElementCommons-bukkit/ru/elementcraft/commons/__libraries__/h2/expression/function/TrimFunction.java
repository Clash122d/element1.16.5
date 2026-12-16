// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.expression.function;

import ru.elementcraft.commons.__libraries__.h2.expression.TypedValueExpression;
import ru.elementcraft.commons.__libraries__.h2.value.ExtTypeInfo;
import ru.elementcraft.commons.__libraries__.h2.value.TypeInfo;
import ru.elementcraft.commons.__libraries__.h2.engine.CastDataProvider;
import ru.elementcraft.commons.__libraries__.h2.value.ValueVarchar;
import ru.elementcraft.commons.__libraries__.h2.util.StringUtils;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.expression.Expression;

public final class TrimFunction extends Function1_2
{
    public static final int LEADING = 1;
    public static final int TRAILING = 2;
    private int flags;
    
    public TrimFunction(final Expression expression, final Expression expression2, final int flags) {
        super(expression, expression2);
        this.flags = flags;
    }
    
    public Value getValue(final SessionLocal sessionLocal, final Value value, final Value value2) {
        return ValueVarchar.get(StringUtils.trim(value.getString(), (this.flags & 0x1) != 0x0, (this.flags & 0x2) != 0x0, (value2 != null) ? value2.getString() : " "), sessionLocal);
    }
    
    @Override
    public Expression optimize(final SessionLocal sessionLocal) {
        this.left = this.left.optimize(sessionLocal);
        if (this.right != null) {
            this.right = this.right.optimize(sessionLocal);
        }
        this.type = TypeInfo.getTypeInfo(2, this.left.getType().getPrecision(), 0, null);
        if (this.left.isConstant() && (this.right == null || this.right.isConstant())) {
            return TypedValueExpression.getTypedIfNull(this.getValue(sessionLocal), this.type);
        }
        return this;
    }
    
    @Override
    public StringBuilder getUnenclosedSQL(final StringBuilder sb, final int n) {
        sb.append(this.getName()).append('(');
        boolean b = false;
        switch (this.flags) {
            case 1: {
                sb.append("LEADING ");
                b = true;
                break;
            }
            case 2: {
                sb.append("TRAILING ");
                b = true;
                break;
            }
        }
        if (this.right != null) {
            this.right.getUnenclosedSQL(sb, n);
            b = true;
        }
        if (b) {
            sb.append(" FROM ");
        }
        return this.left.getUnenclosedSQL(sb, n).append(')');
    }
    
    @Override
    public String getName() {
        return "TRIM";
    }
}
