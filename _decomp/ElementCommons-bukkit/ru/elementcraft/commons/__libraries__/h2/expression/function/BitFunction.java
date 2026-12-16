// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.expression.function;

import ru.elementcraft.commons.__libraries__.h2.value.Typed;
import ru.elementcraft.commons.__libraries__.h2.mvstore.db.Store;
import ru.elementcraft.commons.__libraries__.h2.value.ExtTypeInfo;
import ru.elementcraft.commons.__libraries__.h2.value.DataType;
import ru.elementcraft.commons.__libraries__.h2.expression.aggregate.AggregateType;
import ru.elementcraft.commons.__libraries__.h2.expression.aggregate.Aggregate;
import ru.elementcraft.commons.__libraries__.h2.expression.TypedValueExpression;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.h2.value.TypeInfo;
import ru.elementcraft.commons.__libraries__.h2.value.ValueInteger;
import ru.elementcraft.commons.__libraries__.h2.value.ValueSmallint;
import ru.elementcraft.commons.__libraries__.h2.value.ValueTinyint;
import ru.elementcraft.commons.__libraries__.h2.value.ValueVarbinary;
import ru.elementcraft.commons.__libraries__.h2.value.ValueBinary;
import ru.elementcraft.commons.__libraries__.h2.util.Bits;
import ru.elementcraft.commons.__libraries__.h2.value.ValueBigint;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.value.ValueBoolean;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.expression.Expression;

public final class BitFunction extends Function1_2
{
    public static final int BITAND = 0;
    public static final int BITOR = 1;
    public static final int BITXOR = 2;
    public static final int BITNOT = 3;
    public static final int BITNAND = 4;
    public static final int BITNOR = 5;
    public static final int BITXNOR = 6;
    public static final int BITGET = 7;
    public static final int BITCOUNT = 8;
    public static final int LSHIFT = 9;
    public static final int RSHIFT = 10;
    public static final int ULSHIFT = 11;
    public static final int URSHIFT = 12;
    public static final int ROTATELEFT = 13;
    public static final int ROTATERIGHT = 14;
    private static final String[] NAMES;
    private final int function;
    
    public BitFunction(final Expression expression, final Expression expression2, final int function) {
        super(expression, expression2);
        this.function = function;
    }
    
    public Value getValue(final SessionLocal sessionLocal, final Value value, final Value value2) {
        switch (this.function) {
            case 7: {
                return bitGet(value, value2);
            }
            case 8: {
                return bitCount(value);
            }
            case 9: {
                return shift(value, value2.getLong(), false);
            }
            case 10: {
                final long long1 = value2.getLong();
                return shift(value, (long1 != Long.MIN_VALUE) ? (-long1) : Long.MAX_VALUE, false);
            }
            case 11: {
                return shift(value, value2.getLong(), true);
            }
            case 12: {
                return shift(value, -value2.getLong(), true);
            }
            case 13: {
                return rotate(value, value2.getLong(), false);
            }
            case 14: {
                return rotate(value, value2.getLong(), true);
            }
            default: {
                return getBitwise(this.function, this.type, value, value2);
            }
        }
    }
    
    private static ValueBoolean bitGet(final Value value, final Value value2) {
        final long long1 = value2.getLong();
        boolean b = false;
        if (long1 >= 0L) {
            switch (value.getValueType()) {
                case 5:
                case 6: {
                    final byte[] bytesNoCopy = value.getBytesNoCopy();
                    final int n = (int)(long1 & 0x7L);
                    final long n2 = long1 >>> 3;
                    b = (n2 < bytesNoCopy.length && (bytesNoCopy[(int)n2] & 1 << n) != 0x0);
                    break;
                }
                case 9: {
                    b = (long1 < 8L && (value.getByte() & 1 << (int)long1) != 0x0);
                    break;
                }
                case 10: {
                    b = (long1 < 16L && (value.getShort() & 1 << (int)long1) != 0x0);
                    break;
                }
                case 11: {
                    b = (long1 < 32L && (value.getInt() & 1 << (int)long1) != 0x0);
                    break;
                }
                case 12: {
                    b = ((value.getLong() & 1L << (int)long1) != 0x0L);
                    break;
                }
                default: {
                    throw DbException.getInvalidValueException("bit function parameter", value.getTraceSQL());
                }
            }
        }
        else {
            b = false;
        }
        return ValueBoolean.get(b);
    }
    
    private static ValueBigint bitCount(final Value value) {
        long n = 0L;
        switch (value.getValueType()) {
            case 5:
            case 6: {
                final byte[] bytesNoCopy = value.getBytesNoCopy();
                final int length = bytesNoCopy.length;
                n = 0L;
                final int n2 = length >>> 3;
                for (int i = 0; i < n2; ++i) {
                    n += Long.bitCount(Bits.readLong(bytesNoCopy, i));
                }
                for (int j = n2 << 3; j < length; ++j) {
                    n += Integer.bitCount(bytesNoCopy[j] & 0xFF);
                }
                break;
            }
            case 9: {
                n = Integer.bitCount(value.getByte() & 0xFF);
                break;
            }
            case 10: {
                n = Integer.bitCount(value.getShort() & 0xFFFF);
                break;
            }
            case 11: {
                n = Integer.bitCount(value.getInt());
                break;
            }
            case 12: {
                n = Long.bitCount(value.getLong());
                break;
            }
            default: {
                throw DbException.getInvalidValueException("bit function parameter", value.getTraceSQL());
            }
        }
        return ValueBigint.get(n);
    }
    
    private static Value shift(final Value value, long n, final boolean b) {
        if (n == 0L) {
            return value;
        }
        final int valueType = value.getValueType();
        switch (valueType) {
            case 5:
            case 6: {
                final byte[] bytesNoCopy = value.getBytesNoCopy();
                int length = bytesNoCopy.length;
                if (length == 0) {
                    return value;
                }
                final byte[] array = new byte[length];
                if (n > -8L * length && n < 8L * length) {
                    if (n > 0L) {
                        final int n2 = (int)(n >> 3);
                        final int n3 = (int)n & 0x7;
                        if (n3 == 0) {
                            System.arraycopy(bytesNoCopy, n2, array, 0, length - n2);
                        }
                        else {
                            final int n4 = 8 - n3;
                            int n5 = 0;
                            int i = n2;
                            --length;
                            while (i < length) {
                                array[n5++] = (byte)(bytesNoCopy[i++] << n3 | (bytesNoCopy[i] & 0xFF) >>> n4);
                            }
                            array[n5] = (byte)(bytesNoCopy[i] << n3);
                        }
                    }
                    else {
                        n = -n;
                        final int n6 = (int)(n >> 3);
                        final int n7 = (int)n & 0x7;
                        if (n7 == 0) {
                            System.arraycopy(bytesNoCopy, 0, array, n6, length - n6);
                        }
                        else {
                            final int n8 = 8 - n7;
                            int j = n6;
                            int n9 = 0;
                            array[j++] = (byte)((bytesNoCopy[n9] & 0xFF) >>> n7);
                            while (j < length) {
                                array[j++] = (byte)(bytesNoCopy[n9++] << n8 | (bytesNoCopy[n9] & 0xFF) >>> n7);
                            }
                        }
                    }
                }
                return (valueType == 5) ? ValueBinary.getNoCopy(array) : ValueVarbinary.getNoCopy(array);
            }
            case 9: {
                byte b2;
                if (n < 8L) {
                    final byte byte1 = value.getByte();
                    if (n > -8L) {
                        if (n > 0L) {
                            b2 = (byte)(byte1 << (int)n);
                        }
                        else if (b) {
                            b2 = (byte)((byte1 & 0xFF) >>> (int)(-n));
                        }
                        else {
                            b2 = (byte)(byte1 >> (int)(-n));
                        }
                    }
                    else if (b) {
                        b2 = 0;
                    }
                    else {
                        b2 = (byte)(byte1 >> 7);
                    }
                }
                else {
                    b2 = 0;
                }
                return ValueTinyint.get(b2);
            }
            case 10: {
                short n10;
                if (n < 16L) {
                    final short short1 = value.getShort();
                    if (n > -16L) {
                        if (n > 0L) {
                            n10 = (short)(short1 << (int)n);
                        }
                        else if (b) {
                            n10 = (short)((short1 & 0xFFFF) >>> (int)(-n));
                        }
                        else {
                            n10 = (short)(short1 >> (int)(-n));
                        }
                    }
                    else if (b) {
                        n10 = 0;
                    }
                    else {
                        n10 = (short)(short1 >> 15);
                    }
                }
                else {
                    n10 = 0;
                }
                return ValueSmallint.get(n10);
            }
            case 11: {
                int n11;
                if (n < 32L) {
                    final int int1 = value.getInt();
                    if (n > -32L) {
                        if (n > 0L) {
                            n11 = int1 << (int)n;
                        }
                        else if (b) {
                            n11 = int1 >>> (int)(-n);
                        }
                        else {
                            n11 = int1 >> (int)(-n);
                        }
                    }
                    else if (b) {
                        n11 = 0;
                    }
                    else {
                        n11 = int1 >> 31;
                    }
                }
                else {
                    n11 = 0;
                }
                return ValueInteger.get(n11);
            }
            case 12: {
                long n12;
                if (n < 64L) {
                    final long long1 = value.getLong();
                    if (n > -64L) {
                        if (n > 0L) {
                            n12 = long1 << (int)n;
                        }
                        else if (b) {
                            n12 = long1 >>> (int)(-n);
                        }
                        else {
                            n12 = long1 >> (int)(-n);
                        }
                    }
                    else if (b) {
                        n12 = 0L;
                    }
                    else {
                        n12 = long1 >> 63;
                    }
                }
                else {
                    n12 = 0L;
                }
                return ValueBigint.get(n12);
            }
            default: {
                throw DbException.getInvalidValueException("bit function parameter", value.getTraceSQL());
            }
        }
    }
    
    private static Value rotate(final Value value, long n, final boolean b) {
        final int valueType = value.getValueType();
        switch (valueType) {
            case 5:
            case 6: {
                final byte[] bytesNoCopy = value.getBytesNoCopy();
                final int length = bytesNoCopy.length;
                if (length == 0) {
                    return value;
                }
                final long n2 = length << 3;
                n %= n2;
                if (b) {
                    n = -n;
                }
                if (n == 0L) {
                    return value;
                }
                if (n < 0L) {
                    n += n2;
                }
                final byte[] array = new byte[length];
                final int n3 = (int)(n >> 3);
                final int n4 = (int)n & 0x7;
                if (n4 == 0) {
                    System.arraycopy(bytesNoCopy, n3, array, 0, length - n3);
                    System.arraycopy(bytesNoCopy, 0, array, length - n3, n3);
                }
                else {
                    for (int n5 = 8 - n4, i = 0, n6 = n3; i < length; array[i++] = (byte)(bytesNoCopy[n6] << n4 | (bytesNoCopy[n6 = (n6 + 1) % length] & 0xFF) >>> n5)) {}
                }
                return (valueType == 5) ? ValueBinary.getNoCopy(array) : ValueVarbinary.getNoCopy(array);
            }
            case 9: {
                int n7 = (int)n;
                if (b) {
                    n7 = -n7;
                }
                final int n8;
                if ((n8 = (n7 & 0x7)) == 0) {
                    return value;
                }
                final int n9 = value.getByte() & 0xFF;
                return ValueTinyint.get((byte)(n9 << n8 | n9 >>> 8 - n8));
            }
            case 10: {
                int n10 = (int)n;
                if (b) {
                    n10 = -n10;
                }
                final int n11;
                if ((n11 = (n10 & 0xF)) == 0) {
                    return value;
                }
                final int n12 = value.getShort() & 0xFFFF;
                return ValueSmallint.get((short)(n12 << n11 | n12 >>> 16 - n11));
            }
            case 11: {
                int n13 = (int)n;
                if (b) {
                    n13 = -n13;
                }
                final int distance;
                if ((distance = (n13 & 0x1F)) == 0) {
                    return value;
                }
                return ValueInteger.get(Integer.rotateLeft(value.getInt(), distance));
            }
            case 12: {
                int n14 = (int)n;
                if (b) {
                    n14 = -n14;
                }
                final int distance2;
                if ((distance2 = (n14 & 0x3F)) == 0) {
                    return value;
                }
                return ValueBigint.get(Long.rotateLeft(value.getLong(), distance2));
            }
            default: {
                throw DbException.getInvalidValueException("bit function parameter", value.getTraceSQL());
            }
        }
    }
    
    public static Value getBitwise(final int n, final TypeInfo typeInfo, final Value value, final Value value2) {
        return (typeInfo.getValueType() < 9) ? getBinaryString(n, typeInfo, value, value2) : getNumeric(n, typeInfo, value, value2);
    }
    
    private static Value getBinaryString(final int i, final TypeInfo typeInfo, final Value value, final Value value2) {
        byte[] bytes;
        if (i == 3) {
            bytes = value.getBytes();
            for (int j = 0; j < bytes.length; ++j) {
                bytes[j] ^= -1;
            }
        }
        else {
            byte[] bytesNoCopy = value.getBytesNoCopy();
            byte[] bytesNoCopy2 = value2.getBytesNoCopy();
            final int length = bytesNoCopy.length;
            final int length2 = bytesNoCopy2.length;
            int n;
            int toIndex;
            if (length <= length2) {
                n = length;
                toIndex = length2;
            }
            else {
                n = length2;
                toIndex = length;
                final byte[] array = bytesNoCopy;
                bytesNoCopy = bytesNoCopy2;
                bytesNoCopy2 = array;
            }
            final int n2 = (int)typeInfo.getPrecision();
            if (n > n2) {
                n = (toIndex = n2);
            }
            else if (toIndex > n2) {
                toIndex = n2;
            }
            bytes = new byte[toIndex];
            int k = 0;
            switch (i) {
                case 0: {
                    while (k < n) {
                        bytes[k] = (byte)(bytesNoCopy[k] & bytesNoCopy2[k]);
                        ++k;
                    }
                    break;
                }
                case 1: {
                    while (k < n) {
                        bytes[k] = (byte)(bytesNoCopy[k] | bytesNoCopy2[k]);
                        ++k;
                    }
                    System.arraycopy(bytesNoCopy2, k, bytes, k, toIndex - k);
                    break;
                }
                case 2: {
                    while (k < n) {
                        bytes[k] = (byte)(bytesNoCopy[k] ^ bytesNoCopy2[k]);
                        ++k;
                    }
                    System.arraycopy(bytesNoCopy2, k, bytes, k, toIndex - k);
                    break;
                }
                case 4: {
                    while (k < n) {
                        bytes[k] = (byte)~(bytesNoCopy[k] & bytesNoCopy2[k]);
                        ++k;
                    }
                    Arrays.fill(bytes, k, toIndex, (byte)(-1));
                    break;
                }
                case 5: {
                    while (k < n) {
                        bytes[k] = (byte)~(bytesNoCopy[k] | bytesNoCopy2[k]);
                        ++k;
                    }
                    while (k < toIndex) {
                        bytes[k] = (byte)~bytesNoCopy2[k];
                        ++k;
                    }
                    break;
                }
                case 6: {
                    while (k < n) {
                        bytes[k] = (byte)~(bytesNoCopy[k] ^ bytesNoCopy2[k]);
                        ++k;
                    }
                    while (k < toIndex) {
                        bytes[k] = (byte)~bytesNoCopy2[k];
                        ++k;
                    }
                    break;
                }
                default: {
                    throw DbException.getInternalError("function=" + i);
                }
            }
        }
        return (typeInfo.getValueType() == 5) ? ValueBinary.getNoCopy(bytes) : ValueVarbinary.getNoCopy(bytes);
    }
    
    private static Value getNumeric(final int i, final TypeInfo typeInfo, final Value value, final Value value2) {
        final long long1 = value.getLong();
        long n = 0L;
        switch (i) {
            case 0: {
                n = (long1 & value2.getLong());
                break;
            }
            case 1: {
                n = (long1 | value2.getLong());
                break;
            }
            case 2: {
                n = (long1 ^ value2.getLong());
                break;
            }
            case 3: {
                n = ~long1;
                break;
            }
            case 4: {
                n = ~(long1 & value2.getLong());
                break;
            }
            case 5: {
                n = ~(long1 | value2.getLong());
                break;
            }
            case 6: {
                n = ~(long1 ^ value2.getLong());
                break;
            }
            default: {
                throw DbException.getInternalError("function=" + i);
            }
        }
        switch (typeInfo.getValueType()) {
            case 9: {
                return ValueTinyint.get((byte)n);
            }
            case 10: {
                return ValueSmallint.get((short)n);
            }
            case 11: {
                return ValueInteger.get((int)n);
            }
            case 12: {
                return ValueBigint.get(n);
            }
            default: {
                throw DbException.getInternalError();
            }
        }
    }
    
    @Override
    public Expression optimize(final SessionLocal sessionLocal) {
        this.left = this.left.optimize(sessionLocal);
        if (this.right != null) {
            this.right = this.right.optimize(sessionLocal);
        }
        switch (this.function) {
            case 3: {
                return this.optimizeNot(sessionLocal);
            }
            case 7: {
                this.type = TypeInfo.TYPE_BOOLEAN;
                break;
            }
            case 8: {
                this.type = TypeInfo.TYPE_BIGINT;
                break;
            }
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14: {
                this.type = checkArgType(this.left);
                break;
            }
            default: {
                this.type = getCommonType(this.left, this.right);
                break;
            }
        }
        if (this.left.isConstant() && (this.right == null || this.right.isConstant())) {
            return TypedValueExpression.getTypedIfNull(this.getValue(sessionLocal), this.type);
        }
        return this;
    }
    
    private Expression optimizeNot(final SessionLocal sessionLocal) {
        this.type = checkArgType(this.left);
        if (this.left.isConstant()) {
            return TypedValueExpression.getTypedIfNull(this.getValue(sessionLocal), this.type);
        }
        if (this.left instanceof BitFunction) {
            final BitFunction bitFunction = (BitFunction)this.left;
            int function = bitFunction.function;
            switch (function) {
                case 0:
                case 1:
                case 2: {
                    function += 4;
                    break;
                }
                case 3: {
                    return bitFunction.left;
                }
                case 4:
                case 5:
                case 6: {
                    function -= 4;
                    break;
                }
                default: {
                    return this;
                }
            }
            return new BitFunction(bitFunction.left, bitFunction.right, function).optimize(sessionLocal);
        }
        if (this.left instanceof Aggregate) {
            final Aggregate aggregate = (Aggregate)this.left;
            AggregateType aggregateType = null;
            switch (aggregate.getAggregateType()) {
                case BIT_AND_AGG: {
                    aggregateType = AggregateType.BIT_NAND_AGG;
                    break;
                }
                case BIT_OR_AGG: {
                    aggregateType = AggregateType.BIT_NOR_AGG;
                    break;
                }
                case BIT_XOR_AGG: {
                    aggregateType = AggregateType.BIT_XNOR_AGG;
                    break;
                }
                case BIT_NAND_AGG: {
                    aggregateType = AggregateType.BIT_AND_AGG;
                    break;
                }
                case BIT_NOR_AGG: {
                    aggregateType = AggregateType.BIT_OR_AGG;
                    break;
                }
                case BIT_XNOR_AGG: {
                    aggregateType = AggregateType.BIT_XOR_AGG;
                    break;
                }
                default: {
                    return this;
                }
            }
            final Aggregate aggregate2 = new Aggregate(aggregateType, new Expression[] { aggregate.getSubexpression(0) }, aggregate.getSelect(), aggregate.isDistinct());
            aggregate2.setFilterCondition(aggregate.getFilterCondition());
            aggregate2.setOverCondition(aggregate.getOverCondition());
            return aggregate2.optimize(sessionLocal);
        }
        return this;
    }
    
    private static TypeInfo getCommonType(final Expression expression, final Expression expression2) {
        final TypeInfo checkArgType = checkArgType(expression);
        final TypeInfo checkArgType2 = checkArgType(expression2);
        int valueType = checkArgType.getValueType();
        final int valueType2 = checkArgType2.getValueType();
        final boolean binaryStringType = DataType.isBinaryStringType(valueType);
        if (binaryStringType != DataType.isBinaryStringType(valueType2)) {
            throw DbException.getInvalidValueException("bit function parameters", checkArgType2.getSQL(checkArgType.getSQL(new StringBuilder(), 3).append(" vs "), 3).toString());
        }
        if (binaryStringType) {
            long a;
            if (valueType == 5) {
                a = checkArgType.getDeclaredPrecision();
                if (valueType2 == 5) {
                    a = Math.max(a, checkArgType2.getDeclaredPrecision());
                }
            }
            else if (valueType2 == 5) {
                valueType = 5;
                a = checkArgType2.getDeclaredPrecision();
            }
            else {
                final long declaredPrecision = checkArgType.getDeclaredPrecision();
                final long declaredPrecision2 = checkArgType2.getDeclaredPrecision();
                a = ((declaredPrecision <= 0L || declaredPrecision2 <= 0L) ? -1L : Math.max(declaredPrecision, declaredPrecision2));
            }
            return TypeInfo.getTypeInfo(valueType, a, 0, null);
        }
        return TypeInfo.getTypeInfo(Math.max(valueType, valueType2));
    }
    
    public static TypeInfo checkArgType(final Expression expression) {
        final TypeInfo type = expression.getType();
        switch (type.getValueType()) {
            case 0:
            case 5:
            case 6:
            case 9:
            case 10:
            case 11:
            case 12: {
                return type;
            }
            default: {
                throw Store.getInvalidExpressionTypeException("bit function argument", expression);
            }
        }
    }
    
    @Override
    public String getName() {
        return BitFunction.NAMES[this.function];
    }
    
    static {
        NAMES = new String[] { "BITAND", "BITOR", "BITXOR", "BITNOT", "BITNAND", "BITNOR", "BITXNOR", "BITGET", "BITCOUNT", "LSHIFT", "RSHIFT", "ULSHIFT", "URSHIFT", "ROTATELEFT", "ROTATERIGHT" };
    }
}
