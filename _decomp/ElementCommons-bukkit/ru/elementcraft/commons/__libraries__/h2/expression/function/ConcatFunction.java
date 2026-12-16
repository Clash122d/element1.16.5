// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.expression.function;

import ru.elementcraft.commons.__libraries__.h2.expression.TypedValueExpression;
import ru.elementcraft.commons.__libraries__.h2.value.ExtTypeInfo;
import ru.elementcraft.commons.__libraries__.h2.value.TypeInfo;
import ru.elementcraft.commons.__libraries__.h2.value.DataType;
import ru.elementcraft.commons.__libraries__.h2.engine.CastDataProvider;
import ru.elementcraft.commons.__libraries__.h2.value.ValueVarchar;
import ru.elementcraft.commons.__libraries__.h2.value.ValueNull;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.expression.Expression;

public final class ConcatFunction extends FunctionN
{
    public static final int CONCAT = 0;
    public static final int CONCAT_WS = 1;
    private static final String[] NAMES;
    private final int function;
    
    public ConcatFunction(final int n) {
        this(n, new Expression[4]);
    }
    
    public ConcatFunction(final int function, final Expression... array) {
        super(array);
        this.function = function;
    }
    
    @Override
    public Value getValue(final SessionLocal sessionLocal) {
        int i = 0;
        String string = null;
        if (this.function == 1) {
            i = 1;
            string = this.args[0].getValue(sessionLocal).getString();
        }
        final StringBuilder sb = new StringBuilder();
        int n = 0;
        while (i < this.args.length) {
            final Value value = this.args[i].getValue(sessionLocal);
            if (value != ValueNull.INSTANCE) {
                if (string != null) {
                    if (n != 0) {
                        sb.append(string);
                    }
                    n = 1;
                }
                sb.append(value.getString());
            }
            ++i;
        }
        return ValueVarchar.get(sb.toString(), sessionLocal);
    }
    
    @Override
    public Expression optimize(final SessionLocal sessionLocal) {
        final boolean optimizeArguments = this.optimizeArguments(sessionLocal, true);
        int i = 0;
        long precision = 0L;
        if (this.function == 1) {
            i = 1;
            precision = this.getPrecision(0);
        }
        long n = 0L;
        final int length = this.args.length;
        int n2 = 0;
        while (i < length) {
            if (!this.args[i].isNullConstant()) {
                n = DataType.addPrecision(n, this.getPrecision(i));
                if (precision != 0L && n2 != 0) {
                    n = DataType.addPrecision(n, precision);
                }
                n2 = 1;
            }
            ++i;
        }
        this.type = TypeInfo.getTypeInfo(2, n, 0, null);
        if (optimizeArguments) {
            return TypedValueExpression.getTypedIfNull(this.getValue(sessionLocal), this.type);
        }
        return this;
    }
    
    private long getPrecision(final int n) {
        final TypeInfo type = this.args[n].getType();
        final int valueType = type.getValueType();
        if (valueType == 0) {
            return 0L;
        }
        if (DataType.isCharacterStringType(valueType)) {
            return type.getPrecision();
        }
        return Long.MAX_VALUE;
    }
    
    @Override
    public String getName() {
        return ConcatFunction.NAMES[this.function];
    }
    
    static {
        NAMES = new String[] { "CONCAT", "CONCAT_WS" };
    }
}
