// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.expression.function;

import ru.elementcraft.commons.__libraries__.h2.expression.TypedValueExpression;
import ru.elementcraft.commons.__libraries__.h2.value.ExtTypeInfo;
import ru.elementcraft.commons.__libraries__.h2.value.DataType;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.engine.CastDataProvider;
import ru.elementcraft.commons.__libraries__.h2.value.ValueVarchar;
import ru.elementcraft.commons.__libraries__.h2.value.ValueNull;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.h2.value.TypeInfo;
import ru.elementcraft.commons.__libraries__.h2.value.ValueVarbinary;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.expression.Expression;

public final class SubstringFunction extends FunctionN
{
    public SubstringFunction() {
        super(new Expression[3]);
    }
    
    public Value getValue(final SessionLocal sessionLocal, final Value value, final Value value2, final Value value3) {
        if (this.type.getValueType() == 6) {
            final byte[] bytesNoCopy = value.getBytesNoCopy();
            final int length = bytesNoCopy.length;
            int int1 = value2.getInt();
            if (int1 == 0) {
                int1 = 1;
            }
            else if (int1 < 0) {
                int1 = length + int1 + 1;
            }
            final int a = (value3 == null) ? Math.max(length + 1, int1) : (int1 + value3.getInt());
            int max = Math.max(int1, 1);
            int min = Math.min(a, length + 1);
            if (max > length || min <= max) {
                return ValueVarbinary.EMPTY;
            }
            --max;
            --min;
            if (max == 0 && min == bytesNoCopy.length) {
                return value.convertTo(TypeInfo.TYPE_VARBINARY);
            }
            return ValueVarbinary.getNoCopy(Arrays.copyOfRange(bytesNoCopy, max, min));
        }
        else {
            final String string = value.getString();
            final int length2 = string.length();
            int int2 = value2.getInt();
            if (int2 == 0) {
                int2 = 1;
            }
            else if (int2 < 0) {
                int2 = length2 + int2 + 1;
            }
            final int a2 = (value3 == null) ? Math.max(length2 + 1, int2) : (int2 + value3.getInt());
            final int max2 = Math.max(int2, 1);
            final int min2 = Math.min(a2, length2 + 1);
            if (max2 > length2 || min2 <= max2) {
                return sessionLocal.getMode().treatEmptyStringsAsNull ? ValueNull.INSTANCE : ValueVarchar.EMPTY;
            }
            return ValueVarchar.get(string.substring(max2 - 1, min2 - 1), null);
        }
    }
    
    @Override
    public Expression optimize(final SessionLocal sessionLocal) {
        final boolean optimizeArguments = this.optimizeArguments(sessionLocal, true);
        final int length = this.args.length;
        if (length < 2 || length > 3) {
            throw DbException.get(7001, this.getName(), "2..3");
        }
        final TypeInfo type = this.args[0].getType();
        long n = type.getPrecision();
        final Expression expression = this.args[1];
        final Value value;
        if (expression.isConstant() && (value = expression.getValue(sessionLocal)) != ValueNull.INSTANCE) {
            n -= value.getLong() - 1L;
        }
        if (this.args.length == 3) {
            final Expression expression2 = this.args[2];
            final Value value2;
            if (expression2.isConstant() && (value2 = expression2.getValue(sessionLocal)) != ValueNull.INSTANCE) {
                n = Math.min(n, value2.getLong());
            }
        }
        this.type = TypeInfo.getTypeInfo(DataType.isBinaryStringType(type.getValueType()) ? 6 : 2, Math.max(0L, n), 0, null);
        if (optimizeArguments) {
            return TypedValueExpression.getTypedIfNull(this.getValue(sessionLocal), this.type);
        }
        return this;
    }
    
    @Override
    public StringBuilder getUnenclosedSQL(final StringBuilder sb, final int n) {
        this.args[0].getUnenclosedSQL(sb.append(this.getName()).append('('), n);
        this.args[1].getUnenclosedSQL(sb.append(" FROM "), n);
        if (this.args.length > 2) {
            this.args[2].getUnenclosedSQL(sb.append(" FOR "), n);
        }
        return sb.append(')');
    }
    
    @Override
    public String getName() {
        return "SUBSTRING";
    }
}
