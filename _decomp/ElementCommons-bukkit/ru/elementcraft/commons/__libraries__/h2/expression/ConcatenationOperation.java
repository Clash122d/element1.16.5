// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.expression;

import ru.elementcraft.commons.__libraries__.h2.value.ExtTypeInfo;
import ru.elementcraft.commons.__libraries__.h2.value.Typed;
import ru.elementcraft.commons.__libraries__.h2.value.DataType;
import ru.elementcraft.commons.__libraries__.h2.expression.function.CastSpecification;
import ru.elementcraft.commons.__libraries__.h2.expression.function.ConcatFunction;
import ru.elementcraft.commons.__libraries__.h2.value.TypeInfo;
import ru.elementcraft.commons.__libraries__.h2.value.ValueArray;
import ru.elementcraft.commons.__libraries__.h2.value.ValueVarbinary;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.h2.value.ValueVarchar;
import ru.elementcraft.commons.__libraries__.h2.value.ValueNull;
import ru.elementcraft.commons.__libraries__.h2.engine.CastDataProvider;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;

public final class ConcatenationOperation extends OperationN
{
    public ConcatenationOperation() {
        super(new Expression[4]);
    }
    
    public ConcatenationOperation(final Expression expression, final Expression expression2) {
        super(new Expression[] { expression, expression2 });
        this.argsCount = 2;
    }
    
    @Override
    public boolean needParentheses() {
        return true;
    }
    
    @Override
    public StringBuilder getUnenclosedSQL(final StringBuilder sb, final int n) {
        for (int i = 0; i < this.args.length; ++i) {
            if (i > 0) {
                sb.append(" || ");
            }
            this.args[i].getSQL(sb, n, 0);
        }
        return sb;
    }
    
    @Override
    public Value getValue(final SessionLocal sessionLocal) {
        final int length = this.args.length;
        if (length != 2) {
            return this.getValue(sessionLocal, length);
        }
        final Value convertTo = this.args[0].getValue(sessionLocal).convertTo(this.type, sessionLocal);
        if (convertTo == ValueNull.INSTANCE) {
            return ValueNull.INSTANCE;
        }
        final Value convertTo2 = this.args[1].getValue(sessionLocal).convertTo(this.type, sessionLocal);
        if (convertTo2 == ValueNull.INSTANCE) {
            return ValueNull.INSTANCE;
        }
        return this.getValue(sessionLocal, convertTo, convertTo2);
    }
    
    private Value getValue(final SessionLocal sessionLocal, final Value value, final Value value2) {
        final int valueType = this.type.getValueType();
        if (valueType == 2) {
            final String string = value.getString();
            final String string2 = value2.getString();
            return ValueVarchar.get(new StringBuilder(string.length() + string2.length()).append(string).append(string2).toString());
        }
        if (valueType == 6) {
            final byte[] bytesNoCopy = value.getBytesNoCopy();
            final byte[] bytesNoCopy2 = value2.getBytesNoCopy();
            final int length = bytesNoCopy.length;
            final int length2 = bytesNoCopy2.length;
            final byte[] copy = Arrays.copyOf(bytesNoCopy, length + length2);
            System.arraycopy(bytesNoCopy2, 0, copy, length, length2);
            return ValueVarbinary.getNoCopy(copy);
        }
        final Value[] list = ((ValueArray)value).getList();
        final Value[] list2 = ((ValueArray)value2).getList();
        final int length3 = list.length;
        final int length4 = list2.length;
        final Value[] array = Arrays.copyOf(list, length3 + length4);
        System.arraycopy(list2, 0, array, length3, length4);
        return ValueArray.get((TypeInfo)this.type.getExtTypeInfo(), array, sessionLocal);
    }
    
    private Value getValue(final SessionLocal sessionLocal, final int n) {
        final Value[] array = new Value[n];
        for (int i = 0; i < n; ++i) {
            final Value convertTo = this.args[i].getValue(sessionLocal).convertTo(this.type, sessionLocal);
            if (convertTo == ValueNull.INSTANCE) {
                return ValueNull.INSTANCE;
            }
            array[i] = convertTo;
        }
        final int valueType = this.type.getValueType();
        if (valueType == 2) {
            final StringBuilder sb = new StringBuilder();
            for (int j = 0; j < n; ++j) {
                sb.append(array[j].getString());
            }
            return ValueVarchar.get(sb.toString(), sessionLocal);
        }
        if (valueType == 6) {
            int n2 = 0;
            for (int k = 0; k < n; ++k) {
                n2 += array[k].getBytesNoCopy().length;
            }
            final byte[] array2 = new byte[n2];
            int n3 = 0;
            for (int l = 0; l < n; ++l) {
                final byte[] bytesNoCopy = array[l].getBytesNoCopy();
                final int length = bytesNoCopy.length;
                System.arraycopy(bytesNoCopy, 0, array2, n3, length);
                n3 += length;
            }
            return ValueVarbinary.getNoCopy(array2);
        }
        int n4 = 0;
        for (int n5 = 0; n5 < n; ++n5) {
            n4 += ((ValueArray)array[n5]).getList().length;
        }
        final Value[] array3 = new Value[n4];
        int n6 = 0;
        for (int n7 = 0; n7 < n; ++n7) {
            final Value[] list = ((ValueArray)array[n7]).getList();
            final int length2 = list.length;
            System.arraycopy(list, 0, array3, n6, length2);
            n6 += length2;
        }
        return ValueArray.get((TypeInfo)this.type.getExtTypeInfo(), array3, sessionLocal);
    }
    
    @Override
    public Expression optimize(final SessionLocal sessionLocal) {
        this.determineType(sessionLocal);
        this.inlineArguments();
        if (this.type.getValueType() == 2 && sessionLocal.getMode().treatEmptyStringsAsNull) {
            return new ConcatFunction(0, this.args).optimize(sessionLocal);
        }
        final int length = this.args.length;
        boolean b = true;
        boolean b2 = false;
        for (int i = 0; i < length; ++i) {
            if (this.args[i].isConstant()) {
                b2 = true;
            }
            else {
                b = false;
            }
        }
        if (b) {
            return TypedValueExpression.getTypedIfNull(this.getValue(sessionLocal), this.type);
        }
        if (b2) {
            int argsCount = 0;
            for (int j = 0; j < length; ++j) {
                Expression value = this.args[j];
                if (value.isConstant()) {
                    Value value2 = value.getValue(sessionLocal).convertTo(this.type, sessionLocal);
                    if (value2 == ValueNull.INSTANCE) {
                        return TypedValueExpression.get(ValueNull.INSTANCE, this.type);
                    }
                    if (isEmpty(value2)) {
                        continue;
                    }
                    Expression expression;
                    while (j + 1 < length && (expression = this.args[j + 1]).isConstant()) {
                        final Value convertTo = expression.getValue(sessionLocal).convertTo(this.type, sessionLocal);
                        if (convertTo == ValueNull.INSTANCE) {
                            return TypedValueExpression.get(ValueNull.INSTANCE, this.type);
                        }
                        if (!isEmpty(convertTo)) {
                            value2 = this.getValue(sessionLocal, value2, convertTo);
                        }
                        ++j;
                    }
                    value = ValueExpression.get(value2);
                }
                this.args[argsCount++] = value;
            }
            if (argsCount == 1) {
                final Expression expression2 = this.args[0];
                if (TypeInfo.areSameTypes(this.type, expression2.getType())) {
                    return expression2;
                }
                return new CastSpecification(expression2, this.type);
            }
            else {
                this.argsCount = argsCount;
                this.doneWithParameters();
            }
        }
        return this;
    }
    
    private void determineType(final SessionLocal sessionLocal) {
        final int length = this.args.length;
        boolean b = false;
        boolean b2 = true;
        int n = 1;
        for (int i = 0; i < length; ++i) {
            final Expression optimize = this.args[i].optimize(sessionLocal);
            this.args[i] = optimize;
            final int valueType = optimize.getType().getValueType();
            if (valueType == 40) {
                b = true;
                n = ((b2 = false) ? 1 : 0);
            }
            else if (valueType != 0) {
                if (DataType.isBinaryStringType(valueType)) {
                    n = 0;
                }
                else if (DataType.isCharacterStringType(valueType)) {
                    b2 = false;
                }
                else {
                    n = ((b2 = false) ? 1 : 0);
                }
            }
        }
        if (b) {
            this.type = TypeInfo.getTypeInfo(40, -1L, 0, TypeInfo.getHigherType(this.args).getExtTypeInfo());
        }
        else if (b2) {
            long n2 = this.getPrecision(0);
            for (int j = 1; j < length; ++j) {
                n2 = DataType.addPrecision(n2, this.getPrecision(j));
            }
            this.type = TypeInfo.getTypeInfo(6, n2, 0, null);
        }
        else if (n != 0) {
            long n3 = this.getPrecision(0);
            for (int k = 1; k < length; ++k) {
                n3 = DataType.addPrecision(n3, this.getPrecision(k));
            }
            this.type = TypeInfo.getTypeInfo(2, n3, 0, null);
        }
        else {
            this.type = TypeInfo.TYPE_VARCHAR;
        }
    }
    
    private long getPrecision(final int n) {
        final TypeInfo type = this.args[n].getType();
        return (type.getValueType() != 0) ? type.getPrecision() : 0L;
    }
    
    private void inlineArguments() {
        final int valueType = this.type.getValueType();
        int length;
        final int n = length = this.args.length;
        for (int i = 0; i < n; ++i) {
            final Expression expression = this.args[i];
            if (expression instanceof ConcatenationOperation && expression.getType().getValueType() == valueType) {
                length += expression.getSubexpressionCount() - 1;
            }
        }
        if (length > n) {
            final Expression[] args = new Expression[length];
            int j = 0;
            int n2 = 0;
            while (j < n) {
                final Expression expression2 = this.args[j];
                if (expression2 instanceof ConcatenationOperation && expression2.getType().getValueType() == valueType) {
                    final Expression[] args2 = ((ConcatenationOperation)expression2).args;
                    final int length2 = args2.length;
                    System.arraycopy(args2, 0, args, n2, length2);
                    n2 += length2;
                }
                else {
                    args[n2++] = expression2;
                }
                ++j;
            }
            this.args = args;
            this.argsCount = length;
        }
    }
    
    private static boolean isEmpty(final Value value) {
        final int valueType = value.getValueType();
        if (valueType == 2) {
            return value.getString().isEmpty();
        }
        if (valueType == 6) {
            return value.getBytesNoCopy().length == 0;
        }
        return ((ValueArray)value).getList().length == 0;
    }
}
