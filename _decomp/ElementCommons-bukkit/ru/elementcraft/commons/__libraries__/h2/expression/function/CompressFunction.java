// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.expression.function;

import ru.elementcraft.commons.__libraries__.h2.expression.TypedValueExpression;
import ru.elementcraft.commons.__libraries__.h2.value.TypeInfo;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.value.ValueVarbinary;
import ru.elementcraft.commons.__libraries__.h2.tools.CompressTool;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.expression.Expression;

public final class CompressFunction extends Function1_2
{
    public static final int COMPRESS = 0;
    public static final int EXPAND = 1;
    private static final String[] NAMES;
    private final int function;
    
    public CompressFunction(final Expression expression, final Expression expression2, final int function) {
        super(expression, expression2);
        this.function = function;
    }
    
    public Value getValue(final SessionLocal sessionLocal, final Value value, final Value value2) {
        ValueVarbinary valueVarbinary = null;
        switch (this.function) {
            case 0: {
                valueVarbinary = ValueVarbinary.getNoCopy(CompressTool.getInstance().compress(value.getBytesNoCopy(), (value2 != null) ? value2.getString() : null));
                break;
            }
            case 1: {
                valueVarbinary = ValueVarbinary.getNoCopy(CompressTool.getInstance().expand(value.getBytesNoCopy()));
                break;
            }
            default: {
                throw DbException.getInternalError("function=" + this.function);
            }
        }
        return valueVarbinary;
    }
    
    @Override
    public Expression optimize(final SessionLocal sessionLocal) {
        this.left = this.left.optimize(sessionLocal);
        if (this.right != null) {
            this.right = this.right.optimize(sessionLocal);
        }
        this.type = TypeInfo.TYPE_VARBINARY;
        if (this.left.isConstant() && (this.right == null || this.right.isConstant())) {
            return TypedValueExpression.getTypedIfNull(this.getValue(sessionLocal), this.type);
        }
        return this;
    }
    
    @Override
    public String getName() {
        return CompressFunction.NAMES[this.function];
    }
    
    static {
        NAMES = new String[] { "COMPRESS", "EXPAND" };
    }
}
