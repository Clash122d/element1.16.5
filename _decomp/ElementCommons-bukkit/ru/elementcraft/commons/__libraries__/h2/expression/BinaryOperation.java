// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.expression;

import ru.elementcraft.commons.__libraries__.h2.value.ValueInteger;
import ru.elementcraft.commons.__libraries__.h2.expression.function.DateTimeFunction;
import ru.elementcraft.commons.__libraries__.h2.value.ExtTypeInfo;
import ru.elementcraft.commons.__libraries__.h2.value.DataType;
import ru.elementcraft.commons.__libraries__.h2.value.ValueNull;
import ru.elementcraft.commons.__libraries__.h2.engine.CastDataProvider;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.value.TypeInfo;

public class BinaryOperation extends Operation2
{
    private OpType opType;
    private TypeInfo forcedType;
    private boolean convertRight;
    
    public BinaryOperation(final OpType opType, final Expression expression, final Expression expression2) {
        super(expression, expression2);
        this.convertRight = true;
        this.opType = opType;
    }
    
    public void setForcedType(final TypeInfo forcedType) {
        if (this.opType != OpType.MINUS) {
            throw this.getUnexpectedForcedTypeException();
        }
        this.forcedType = forcedType;
    }
    
    @Override
    public boolean needParentheses() {
        return true;
    }
    
    @Override
    public StringBuilder getUnenclosedSQL(final StringBuilder sb, final int n) {
        this.left.getSQL(sb, n, 0).append(' ').append(this.getOperationToken()).append(' ');
        return this.right.getSQL(sb, n, 0);
    }
    
    private String getOperationToken() {
        switch (this.opType) {
            case PLUS: {
                return "+";
            }
            case MINUS: {
                return "-";
            }
            case MULTIPLY: {
                return "*";
            }
            case DIVIDE: {
                return "/";
            }
            default: {
                throw DbException.getInternalError("opType=" + this.opType);
            }
        }
    }
    
    @Override
    public Value getValue(final SessionLocal sessionLocal) {
        final Value convertTo = this.left.getValue(sessionLocal).convertTo(this.type, sessionLocal);
        Value value = this.right.getValue(sessionLocal);
        if (this.convertRight) {
            value = value.convertTo(this.type, sessionLocal);
        }
        switch (this.opType) {
            case PLUS: {
                if (convertTo == ValueNull.INSTANCE || value == ValueNull.INSTANCE) {
                    return ValueNull.INSTANCE;
                }
                return convertTo.add(value);
            }
            case MINUS: {
                if (convertTo == ValueNull.INSTANCE || value == ValueNull.INSTANCE) {
                    return ValueNull.INSTANCE;
                }
                return convertTo.subtract(value);
            }
            case MULTIPLY: {
                if (convertTo == ValueNull.INSTANCE || value == ValueNull.INSTANCE) {
                    return ValueNull.INSTANCE;
                }
                return convertTo.multiply(value);
            }
            case DIVIDE: {
                if (convertTo == ValueNull.INSTANCE || value == ValueNull.INSTANCE) {
                    return ValueNull.INSTANCE;
                }
                return convertTo.divide(value, this.type);
            }
            default: {
                throw DbException.getInternalError("type=" + this.opType);
            }
        }
    }
    
    @Override
    public Expression optimize(final SessionLocal sessionLocal) {
        this.left = this.left.optimize(sessionLocal);
        this.right = this.right.optimize(sessionLocal);
        final TypeInfo type = this.left.getType();
        final TypeInfo type2 = this.right.getType();
        final int valueType = type.getValueType();
        final int valueType2 = type2.getValueType();
        if ((valueType == 0 && valueType2 == 0) || (valueType == -1 && valueType2 == -1)) {
            if (this.opType == OpType.PLUS && sessionLocal.getDatabase().getMode().allowPlusForStringConcat) {
                return new ConcatenationOperation(this.left, this.right).optimize(sessionLocal);
            }
            this.type = TypeInfo.TYPE_NUMERIC_FLOATING_POINT;
        }
        else if (DataType.isIntervalType(valueType) || DataType.isIntervalType(valueType2)) {
            if (this.forcedType != null) {
                throw this.getUnexpectedForcedTypeException();
            }
            return this.optimizeInterval(valueType, valueType2);
        }
        else {
            if (DataType.isDateTimeType(valueType) || DataType.isDateTimeType(valueType2)) {
                return this.optimizeDateTime(sessionLocal, valueType, valueType2);
            }
            if (this.forcedType != null) {
                throw this.getUnexpectedForcedTypeException();
            }
            final int higherOrder = Value.getHigherOrder(valueType, valueType2);
            if (higherOrder == 13) {
                this.optimizeNumeric(type, type2);
            }
            else if (higherOrder == 16) {
                this.optimizeDecfloat(type, type2);
            }
            else if (higherOrder == 36) {
                this.type = TypeInfo.TYPE_INTEGER;
            }
            else {
                if (DataType.isCharacterStringType(higherOrder) && this.opType == OpType.PLUS && sessionLocal.getDatabase().getMode().allowPlusForStringConcat) {
                    return new ConcatenationOperation(this.left, this.right).optimize(sessionLocal);
                }
                this.type = TypeInfo.getTypeInfo(higherOrder);
            }
        }
        if (this.left.isConstant() && this.right.isConstant()) {
            return ValueExpression.get(this.getValue(sessionLocal));
        }
        return this;
    }
    
    private void optimizeNumeric(TypeInfo numericType, TypeInfo numericType2) {
        numericType = numericType.toNumericType();
        numericType2 = numericType2.toNumericType();
        long precision = numericType.getPrecision();
        long precision2 = numericType2.getPrecision();
        final int scale = numericType.getScale();
        final int scale2 = numericType2.getScale();
        int n = 0;
        long n2 = 0L;
        switch (this.opType) {
            case PLUS:
            case MINUS: {
                if (scale < scale2) {
                    precision += scale2 - scale;
                    n = scale2;
                }
                else {
                    precision2 += scale - scale2;
                    n = scale;
                }
                n2 = Math.max(precision, precision2) + 1L;
                break;
            }
            case MULTIPLY: {
                n2 = precision + precision2;
                n = scale + scale2;
                break;
            }
            case DIVIDE: {
                final long n3 = scale - scale2 + precision2 * 2L;
                if (n3 >= 100000L) {
                    n = 100000;
                }
                else if (n3 <= 0L) {
                    n = 0;
                }
                else {
                    n = (int)n3;
                }
                n2 = precision + scale2 - scale + n;
                break;
            }
            default: {
                throw DbException.getInternalError("type=" + this.opType);
            }
        }
        this.type = TypeInfo.getTypeInfo(13, n2, n, null);
    }
    
    private void optimizeDecfloat(TypeInfo decfloatType, TypeInfo decfloatType2) {
        decfloatType = decfloatType.toDecfloatType();
        decfloatType2 = decfloatType2.toDecfloatType();
        final long precision = decfloatType.getPrecision();
        final long precision2 = decfloatType2.getPrecision();
        long n = 0L;
        switch (this.opType) {
            case PLUS:
            case MINUS:
            case DIVIDE: {
                n = Math.max(precision, precision2) + 1L;
                break;
            }
            case MULTIPLY: {
                n = precision + precision2;
                break;
            }
            default: {
                throw DbException.getInternalError("type=" + this.opType);
            }
        }
        this.type = TypeInfo.getTypeInfo(16, n, 0, null);
    }
    
    private Expression optimizeInterval(final int n, final int n2) {
        boolean b = false;
        boolean b2 = false;
        boolean b3 = false;
        if (DataType.isIntervalType(n)) {
            b = true;
        }
        else if (DataType.isNumericType(n)) {
            b2 = true;
        }
        else {
            if (!DataType.isDateTimeType(n)) {
                throw this.getUnsupported(n, n2);
            }
            b3 = true;
        }
        boolean b4 = false;
        boolean b5 = false;
        boolean b6 = false;
        if (DataType.isIntervalType(n2)) {
            b4 = true;
        }
        else if (DataType.isNumericType(n2)) {
            b5 = true;
        }
        else {
            if (!DataType.isDateTimeType(n2)) {
                throw this.getUnsupported(n, n2);
            }
            b6 = true;
        }
        switch (this.opType) {
            case PLUS: {
                if (b && b4) {
                    if (DataType.isYearMonthIntervalType(n) == DataType.isYearMonthIntervalType(n2)) {
                        return new IntervalOperation(IntervalOperation.IntervalOpType.INTERVAL_PLUS_INTERVAL, this.left, this.right);
                    }
                    break;
                }
                else if (b && b6) {
                    if (n2 == 18 && DataType.isYearMonthIntervalType(n)) {
                        break;
                    }
                    return new IntervalOperation(IntervalOperation.IntervalOpType.DATETIME_PLUS_INTERVAL, this.right, this.left);
                }
                else {
                    if (!b3 || !b4) {
                        break;
                    }
                    if (n == 18 && DataType.isYearMonthIntervalType(n2)) {
                        break;
                    }
                    return new IntervalOperation(IntervalOperation.IntervalOpType.DATETIME_PLUS_INTERVAL, this.left, this.right);
                }
                break;
            }
            case MINUS: {
                if (b && b4) {
                    if (DataType.isYearMonthIntervalType(n) == DataType.isYearMonthIntervalType(n2)) {
                        return new IntervalOperation(IntervalOperation.IntervalOpType.INTERVAL_MINUS_INTERVAL, this.left, this.right);
                    }
                    break;
                }
                else {
                    if (!b3 || !b4) {
                        break;
                    }
                    if (n == 18 && DataType.isYearMonthIntervalType(n2)) {
                        break;
                    }
                    return new IntervalOperation(IntervalOperation.IntervalOpType.DATETIME_MINUS_INTERVAL, this.left, this.right);
                }
                break;
            }
            case MULTIPLY: {
                if (b && b5) {
                    return new IntervalOperation(IntervalOperation.IntervalOpType.INTERVAL_MULTIPLY_NUMERIC, this.left, this.right);
                }
                if (b2 && b4) {
                    return new IntervalOperation(IntervalOperation.IntervalOpType.INTERVAL_MULTIPLY_NUMERIC, this.right, this.left);
                }
                break;
            }
            case DIVIDE: {
                if (!b) {
                    break;
                }
                if (b5) {
                    return new IntervalOperation(IntervalOperation.IntervalOpType.INTERVAL_DIVIDE_NUMERIC, this.left, this.right);
                }
                if (b4 && DataType.isYearMonthIntervalType(n) == DataType.isYearMonthIntervalType(n2)) {
                    return new IntervalOperation(IntervalOperation.IntervalOpType.INTERVAL_DIVIDE_INTERVAL, this.left, this.right);
                }
                break;
            }
        }
        throw this.getUnsupported(n, n2);
    }
    
    private Expression optimizeDateTime(final SessionLocal sessionLocal, int n, int n2) {
        Label_0521: {
            switch (this.opType) {
                case PLUS: {
                    if (DataType.isDateTimeType(n)) {
                        if (DataType.isDateTimeType(n2)) {
                            if (n > n2) {
                                this.swap();
                                final int n3 = n;
                                n = n2;
                                n2 = n3;
                            }
                            return new CompatibilityDatePlusTimeOperation(this.right, this.left).optimize(sessionLocal);
                        }
                        this.swap();
                        final int n4 = n;
                        n = n2;
                        n2 = n4;
                    }
                    switch (n) {
                        case 11: {
                            return new DateTimeFunction(2, 2, this.left, this.right).optimize(sessionLocal);
                        }
                        case 13:
                        case 14:
                        case 15:
                        case 16: {
                            return new DateTimeFunction(2, 5, new BinaryOperation(OpType.MULTIPLY, ValueExpression.get(ValueInteger.get(86400)), this.left), this.right).optimize(sessionLocal);
                        }
                        default: {
                            break Label_0521;
                        }
                    }
                    break;
                }
                case MINUS: {
                    Label_0454: {
                        switch (n) {
                            case 17:
                            case 20:
                            case 21: {
                                switch (n2) {
                                    case 11: {
                                        if (this.forcedType != null) {
                                            throw this.getUnexpectedForcedTypeException();
                                        }
                                        return new DateTimeFunction(2, 2, new UnaryOperation(this.right), this.left).optimize(sessionLocal);
                                    }
                                    case 13:
                                    case 14:
                                    case 15:
                                    case 16: {
                                        if (this.forcedType != null) {
                                            throw this.getUnexpectedForcedTypeException();
                                        }
                                        return new DateTimeFunction(2, 5, new BinaryOperation(OpType.MULTIPLY, ValueExpression.get(ValueInteger.get(-86400)), this.right), this.left).optimize(sessionLocal);
                                    }
                                    case 17:
                                    case 18:
                                    case 19:
                                    case 20:
                                    case 21: {
                                        return new IntervalOperation(IntervalOperation.IntervalOpType.DATETIME_MINUS_DATETIME, this.left, this.right, this.forcedType);
                                    }
                                    default: {
                                        break Label_0454;
                                    }
                                }
                                break;
                            }
                            case 18:
                            case 19: {
                                if (DataType.isDateTimeType(n2)) {
                                    return new IntervalOperation(IntervalOperation.IntervalOpType.DATETIME_MINUS_DATETIME, this.left, this.right, this.forcedType);
                                }
                                break;
                            }
                        }
                    }
                    break;
                }
                case MULTIPLY: {
                    if (n == 18) {
                        this.type = TypeInfo.TYPE_TIME;
                        this.convertRight = false;
                        return this;
                    }
                    if (n2 == 18) {
                        this.swap();
                        this.type = TypeInfo.TYPE_TIME;
                        this.convertRight = false;
                        return this;
                    }
                    break;
                }
                case DIVIDE: {
                    if (n == 18) {
                        this.type = TypeInfo.TYPE_TIME;
                        this.convertRight = false;
                        return this;
                    }
                    break;
                }
            }
        }
        throw this.getUnsupported(n, n2);
    }
    
    private DbException getUnsupported(final int n, final int n2) {
        return DbException.getUnsupportedException(Value.getTypeName(n) + ' ' + this.getOperationToken() + ' ' + Value.getTypeName(n2));
    }
    
    private DbException getUnexpectedForcedTypeException() {
        final StringBuilder unenclosedSQL = this.getUnenclosedSQL(new StringBuilder(), 3);
        return DbException.getSyntaxError(IntervalOperation.getForcedTypeSQL(unenclosedSQL.append(' '), this.forcedType).toString(), unenclosedSQL.length(), "");
    }
    
    private void swap() {
        final Expression left = this.left;
        this.left = this.right;
        this.right = left;
    }
    
    public OpType getOperationType() {
        return this.opType;
    }
    
    public enum OpType
    {
        PLUS, 
        MINUS, 
        MULTIPLY, 
        DIVIDE;
    }
}
