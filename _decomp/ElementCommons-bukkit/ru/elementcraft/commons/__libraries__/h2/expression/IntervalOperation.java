// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.expression;

import ru.elementcraft.commons.__libraries__.h2.value.ExtTypeInfo;
import ru.elementcraft.commons.__libraries__.h2.expression.function.DateTimeFunction;
import ru.elementcraft.commons.__libraries__.h2.value.ValueTimestampTimeZone;
import ru.elementcraft.commons.__libraries__.h2.value.ValueDate;
import ru.elementcraft.commons.__libraries__.h2.value.ValueTimeTimeZone;
import ru.elementcraft.commons.__libraries__.h2.value.ValueTime;
import java.math.BigDecimal;
import ru.elementcraft.commons.__libraries__.h2.value.ValueNumeric;
import ru.elementcraft.commons.__libraries__.h2.value.ValueInterval;
import ru.elementcraft.commons.__libraries__.h2.value.ValueNull;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.api.IntervalQualifier;
import ru.elementcraft.commons.__libraries__.h2.value.DataType;
import ru.elementcraft.commons.__libraries__.h2.util.IntervalUtils;
import ru.elementcraft.commons.__libraries__.h2.engine.CastDataProvider;
import ru.elementcraft.commons.__libraries__.h2.util.DateTimeUtils;
import java.math.BigInteger;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.value.TypeInfo;

public class IntervalOperation extends Operation2
{
    private static final int INTERVAL_YEAR_DIGITS = 20;
    private static final int INTERVAL_DAY_DIGITS = 32;
    private static final TypeInfo INTERVAL_DIVIDE_INTERVAL_YEAR_TYPE;
    private static final TypeInfo INTERVAL_DIVIDE_INTERVAL_DAY_TYPE;
    private final IntervalOpType opType;
    private TypeInfo forcedType;
    
    private static BigInteger nanosFromValue(final SessionLocal sessionLocal, final Value value) {
        final long[] dateAndTimeFromValue = DateTimeUtils.dateAndTimeFromValue(value, sessionLocal);
        return BigInteger.valueOf(DateTimeUtils.absoluteDayFromDateValue(dateAndTimeFromValue[0])).multiply(IntervalUtils.NANOS_PER_DAY_BI).add(BigInteger.valueOf(dateAndTimeFromValue[1]));
    }
    
    public IntervalOperation(final IntervalOpType intervalOpType, final Expression expression, final Expression expression2, final TypeInfo forcedType) {
        this(intervalOpType, expression, expression2);
        this.forcedType = forcedType;
    }
    
    public IntervalOperation(final IntervalOpType opType, final Expression expression, final Expression expression2) {
        super(expression, expression2);
        this.opType = opType;
        final int valueType = expression.getType().getValueType();
        final int valueType2 = expression2.getType().getValueType();
        switch (opType) {
            case INTERVAL_PLUS_INTERVAL:
            case INTERVAL_MINUS_INTERVAL: {
                this.type = TypeInfo.getTypeInfo(Value.getHigherOrder(valueType, valueType2));
                break;
            }
            case INTERVAL_DIVIDE_INTERVAL: {
                this.type = (DataType.isYearMonthIntervalType(valueType) ? IntervalOperation.INTERVAL_DIVIDE_INTERVAL_YEAR_TYPE : IntervalOperation.INTERVAL_DIVIDE_INTERVAL_DAY_TYPE);
                break;
            }
            case DATETIME_PLUS_INTERVAL:
            case DATETIME_MINUS_INTERVAL:
            case INTERVAL_MULTIPLY_NUMERIC:
            case INTERVAL_DIVIDE_NUMERIC: {
                this.type = expression.getType();
                break;
            }
            case DATETIME_MINUS_DATETIME: {
                if (this.forcedType != null) {
                    this.type = this.forcedType;
                    break;
                }
                if ((valueType == 18 || valueType == 19) && (valueType2 == 18 || valueType2 == 19)) {
                    this.type = TypeInfo.TYPE_INTERVAL_HOUR_TO_SECOND;
                    break;
                }
                if (valueType == 17 && valueType2 == 17) {
                    this.type = TypeInfo.TYPE_INTERVAL_DAY;
                    break;
                }
                this.type = TypeInfo.TYPE_INTERVAL_DAY_TO_SECOND;
                break;
            }
        }
    }
    
    @Override
    public boolean needParentheses() {
        return this.forcedType == null;
    }
    
    @Override
    public StringBuilder getUnenclosedSQL(final StringBuilder sb, final int n) {
        if (this.forcedType != null) {
            this.getInnerSQL2(sb.append('('), n);
            getForcedTypeSQL(sb.append(") "), this.forcedType);
        }
        else {
            this.getInnerSQL2(sb, n);
        }
        return sb;
    }
    
    private void getInnerSQL2(final StringBuilder sb, final int n) {
        this.left.getSQL(sb, n, 0).append(' ').append(this.getOperationToken()).append(' ');
        this.right.getSQL(sb, n, 0);
    }
    
    static StringBuilder getForcedTypeSQL(final StringBuilder sb, final TypeInfo typeInfo) {
        final int n = (int)typeInfo.getPrecision();
        final int scale = typeInfo.getScale();
        return IntervalQualifier.valueOf(typeInfo.getValueType() - 22).getTypeName(sb, (n == 2) ? -1 : n, (scale == 6) ? -1 : scale, true);
    }
    
    private char getOperationToken() {
        switch (this.opType) {
            case INTERVAL_PLUS_INTERVAL:
            case DATETIME_PLUS_INTERVAL: {
                return '+';
            }
            case INTERVAL_MINUS_INTERVAL:
            case DATETIME_MINUS_INTERVAL:
            case DATETIME_MINUS_DATETIME: {
                return '-';
            }
            case INTERVAL_MULTIPLY_NUMERIC: {
                return '*';
            }
            case INTERVAL_DIVIDE_INTERVAL:
            case INTERVAL_DIVIDE_NUMERIC: {
                return '/';
            }
            default: {
                throw DbException.getInternalError("opType=" + this.opType);
            }
        }
    }
    
    @Override
    public Value getValue(final SessionLocal sessionLocal) {
        final Value value = this.left.getValue(sessionLocal);
        final Value value2 = this.right.getValue(sessionLocal);
        if (value == ValueNull.INSTANCE || value2 == ValueNull.INSTANCE) {
            return ValueNull.INSTANCE;
        }
        final int valueType = value.getValueType();
        final int valueType2 = value2.getValueType();
        switch (this.opType) {
            case INTERVAL_PLUS_INTERVAL:
            case INTERVAL_MINUS_INTERVAL: {
                final BigInteger intervalToAbsolute = IntervalUtils.intervalToAbsolute((ValueInterval)value);
                final BigInteger intervalToAbsolute2 = IntervalUtils.intervalToAbsolute((ValueInterval)value2);
                return IntervalUtils.intervalFromAbsolute(IntervalQualifier.valueOf(Value.getHigherOrder(valueType, valueType2) - 22), (this.opType == IntervalOpType.INTERVAL_PLUS_INTERVAL) ? intervalToAbsolute.add(intervalToAbsolute2) : intervalToAbsolute.subtract(intervalToAbsolute2));
            }
            case INTERVAL_DIVIDE_INTERVAL: {
                return ValueNumeric.get(IntervalUtils.intervalToAbsolute((ValueInterval)value)).divide(ValueNumeric.get(IntervalUtils.intervalToAbsolute((ValueInterval)value2)), this.type);
            }
            case DATETIME_PLUS_INTERVAL:
            case DATETIME_MINUS_INTERVAL: {
                return this.getDateTimeWithInterval(sessionLocal, value, value2, valueType, valueType2);
            }
            case INTERVAL_MULTIPLY_NUMERIC:
            case INTERVAL_DIVIDE_NUMERIC: {
                final BigDecimal bigDecimal = new BigDecimal(IntervalUtils.intervalToAbsolute((ValueInterval)value));
                final BigDecimal bigDecimal2 = value2.getBigDecimal();
                return IntervalUtils.intervalFromAbsolute(IntervalQualifier.valueOf(valueType - 22), ((this.opType == IntervalOpType.INTERVAL_MULTIPLY_NUMERIC) ? bigDecimal.multiply(bigDecimal2) : bigDecimal.divide(bigDecimal2)).toBigInteger());
            }
            case DATETIME_MINUS_DATETIME: {
                Value value3;
                if ((valueType == 18 || valueType == 19) && (valueType2 == 18 || valueType2 == 19)) {
                    long n;
                    if (valueType == 18 && valueType2 == 18) {
                        n = ((ValueTime)value).getNanos() - ((ValueTime)value2).getNanos();
                    }
                    else {
                        final ValueTimeTimeZone valueTimeTimeZone = (ValueTimeTimeZone)value.convertTo(TypeInfo.TYPE_TIME_TZ, sessionLocal);
                        final ValueTimeTimeZone valueTimeTimeZone2 = (ValueTimeTimeZone)value2.convertTo(TypeInfo.TYPE_TIME_TZ, sessionLocal);
                        n = valueTimeTimeZone.getNanos() - valueTimeTimeZone2.getNanos() + (valueTimeTimeZone2.getTimeZoneOffsetSeconds() - valueTimeTimeZone.getTimeZoneOffsetSeconds()) * 1000000000L;
                    }
                    final boolean b = n < 0L;
                    if (b) {
                        n = -n;
                    }
                    value3 = ValueInterval.from(IntervalQualifier.HOUR_TO_SECOND, b, n / 3600000000000L, n % 3600000000000L);
                }
                else if (this.forcedType != null && DataType.isYearMonthIntervalType(this.forcedType.getValueType())) {
                    final long[] dateAndTimeFromValue = DateTimeUtils.dateAndTimeFromValue(value, sessionLocal);
                    final long[] dateAndTimeFromValue2 = DateTimeUtils.dateAndTimeFromValue(value2, sessionLocal);
                    final long n2 = (valueType == 18 || valueType == 19) ? sessionLocal.currentTimestamp().getDateValue() : dateAndTimeFromValue[0];
                    final long n3 = (valueType2 == 18 || valueType2 == 19) ? sessionLocal.currentTimestamp().getDateValue() : dateAndTimeFromValue2[0];
                    long n4 = 12L * (DateTimeUtils.yearFromDateValue(n2) - DateTimeUtils.yearFromDateValue(n3)) + DateTimeUtils.monthFromDateValue(n2) - DateTimeUtils.monthFromDateValue(n3);
                    final int dayFromDateValue = DateTimeUtils.dayFromDateValue(n2);
                    final int dayFromDateValue2 = DateTimeUtils.dayFromDateValue(n3);
                    if (n4 >= 0L) {
                        if (dayFromDateValue < dayFromDateValue2 || (dayFromDateValue == dayFromDateValue2 && dateAndTimeFromValue[1] < dateAndTimeFromValue2[1])) {
                            --n4;
                        }
                    }
                    else if (dayFromDateValue > dayFromDateValue2 || (dayFromDateValue == dayFromDateValue2 && dateAndTimeFromValue[1] > dateAndTimeFromValue2[1])) {
                        ++n4;
                    }
                    boolean b2;
                    if (n4 < 0L) {
                        b2 = true;
                        n4 = -n4;
                    }
                    else {
                        b2 = false;
                    }
                    value3 = ValueInterval.from(IntervalQualifier.MONTH, b2, n4, 0L);
                }
                else if (valueType == 17 && valueType2 == 17) {
                    long n5 = DateTimeUtils.absoluteDayFromDateValue(((ValueDate)value).getDateValue()) - DateTimeUtils.absoluteDayFromDateValue(((ValueDate)value2).getDateValue());
                    final boolean b3 = n5 < 0L;
                    if (b3) {
                        n5 = -n5;
                    }
                    value3 = ValueInterval.from(IntervalQualifier.DAY, b3, n5, 0L);
                }
                else {
                    BigInteger bigInteger = nanosFromValue(sessionLocal, value).subtract(nanosFromValue(sessionLocal, value2));
                    if (valueType == 21 || valueType2 == 21) {
                        bigInteger = bigInteger.add(BigInteger.valueOf((((ValueTimestampTimeZone)value2.convertTo(TypeInfo.TYPE_TIMESTAMP_TZ, sessionLocal)).getTimeZoneOffsetSeconds() - ((ValueTimestampTimeZone)value.convertTo(TypeInfo.TYPE_TIMESTAMP_TZ, sessionLocal)).getTimeZoneOffsetSeconds()) * 1000000000L));
                    }
                    value3 = IntervalUtils.intervalFromAbsolute(IntervalQualifier.DAY_TO_SECOND, bigInteger);
                }
                if (this.forcedType != null) {
                    value3 = value3.castTo(this.forcedType, sessionLocal);
                }
                return value3;
            }
            default: {
                throw DbException.getInternalError("type=" + this.opType);
            }
        }
    }
    
    private Value getDateTimeWithInterval(final SessionLocal sessionLocal, final Value value, final Value value2, final int n, final int n2) {
        switch (n) {
            case 18: {
                if (DataType.isYearMonthIntervalType(n2)) {
                    throw DbException.getInternalError("type=" + n2);
                }
                return ValueTime.fromNanos(this.getTimeWithInterval(value2, ((ValueTime)value).getNanos()));
            }
            case 19: {
                if (DataType.isYearMonthIntervalType(n2)) {
                    throw DbException.getInternalError("type=" + n2);
                }
                final ValueTimeTimeZone valueTimeTimeZone = (ValueTimeTimeZone)value;
                return ValueTimeTimeZone.fromNanos(this.getTimeWithInterval(value2, valueTimeTimeZone.getNanos()), valueTimeTimeZone.getTimeZoneOffsetSeconds());
            }
            case 17:
            case 20:
            case 21: {
                if (DataType.isYearMonthIntervalType(n2)) {
                    long longValue = IntervalUtils.intervalToAbsolute((ValueInterval)value2).longValue();
                    if (this.opType == IntervalOpType.DATETIME_MINUS_INTERVAL) {
                        longValue = -longValue;
                    }
                    return DateTimeFunction.dateadd(sessionLocal, 1, longValue, value);
                }
                final BigInteger intervalToAbsolute = IntervalUtils.intervalToAbsolute((ValueInterval)value2);
                if (n == 17) {
                    final BigInteger value3 = BigInteger.valueOf(DateTimeUtils.absoluteDayFromDateValue(((ValueDate)value).getDateValue()));
                    final BigInteger divide = intervalToAbsolute.divide(IntervalUtils.NANOS_PER_DAY_BI);
                    return ValueDate.fromDateValue(DateTimeUtils.dateValueFromAbsoluteDay(((this.opType == IntervalOpType.DATETIME_PLUS_INTERVAL) ? value3.add(divide) : value3.subtract(divide)).longValue()));
                }
                final long[] dateAndTimeFromValue = DateTimeUtils.dateAndTimeFromValue(value, sessionLocal);
                final long absoluteDayFromDateValue = DateTimeUtils.absoluteDayFromDateValue(dateAndTimeFromValue[0]);
                final long n3 = dateAndTimeFromValue[1];
                final BigInteger[] divideAndRemainder = intervalToAbsolute.divideAndRemainder(IntervalUtils.NANOS_PER_DAY_BI);
                long n4;
                long n5;
                if (this.opType == IntervalOpType.DATETIME_PLUS_INTERVAL) {
                    n4 = absoluteDayFromDateValue + divideAndRemainder[0].longValue();
                    n5 = n3 + divideAndRemainder[1].longValue();
                }
                else {
                    n4 = absoluteDayFromDateValue - divideAndRemainder[0].longValue();
                    n5 = n3 - divideAndRemainder[1].longValue();
                }
                if (n5 >= 86400000000000L) {
                    n5 -= 86400000000000L;
                    ++n4;
                }
                else if (n5 < 0L) {
                    n5 += 86400000000000L;
                    --n4;
                }
                return DateTimeUtils.dateTimeToValue(value, DateTimeUtils.dateValueFromAbsoluteDay(n4), n5);
            }
            default: {
                throw DbException.getInternalError("type=" + this.opType);
            }
        }
    }
    
    private long getTimeWithInterval(final Value value, long longValue) {
        final BigInteger value2 = BigInteger.valueOf(longValue);
        final BigInteger intervalToAbsolute = IntervalUtils.intervalToAbsolute((ValueInterval)value);
        final BigInteger bigInteger = (this.opType == IntervalOpType.DATETIME_PLUS_INTERVAL) ? value2.add(intervalToAbsolute) : value2.subtract(intervalToAbsolute);
        if (bigInteger.signum() < 0 || bigInteger.compareTo(IntervalUtils.NANOS_PER_DAY_BI) >= 0) {
            throw DbException.get(22003, bigInteger.toString());
        }
        longValue = bigInteger.longValue();
        return longValue;
    }
    
    @Override
    public Expression optimize(final SessionLocal sessionLocal) {
        this.left = this.left.optimize(sessionLocal);
        this.right = this.right.optimize(sessionLocal);
        if (this.left.isConstant() && this.right.isConstant()) {
            return ValueExpression.get(this.getValue(sessionLocal));
        }
        return this;
    }
    
    static {
        INTERVAL_DIVIDE_INTERVAL_YEAR_TYPE = TypeInfo.getTypeInfo(13, 60L, 40, null);
        INTERVAL_DIVIDE_INTERVAL_DAY_TYPE = TypeInfo.getTypeInfo(13, 96L, 64, null);
    }
    
    public enum IntervalOpType
    {
        INTERVAL_PLUS_INTERVAL, 
        INTERVAL_MINUS_INTERVAL, 
        INTERVAL_DIVIDE_INTERVAL, 
        DATETIME_PLUS_INTERVAL, 
        DATETIME_MINUS_INTERVAL, 
        INTERVAL_MULTIPLY_NUMERIC, 
        INTERVAL_DIVIDE_NUMERIC, 
        DATETIME_MINUS_DATETIME;
    }
}
