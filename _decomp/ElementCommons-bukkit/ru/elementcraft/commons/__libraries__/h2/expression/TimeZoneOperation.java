// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.expression;

import ru.elementcraft.commons.__libraries__.h2.value.ExtTypeInfo;
import ru.elementcraft.commons.__libraries__.h2.value.TypeInfo;
import ru.elementcraft.commons.__libraries__.h2.value.ValueInterval;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.util.TimeZoneProvider;
import ru.elementcraft.commons.__libraries__.h2.value.DataType;
import ru.elementcraft.commons.__libraries__.h2.value.ValueTimeTimeZone;
import ru.elementcraft.commons.__libraries__.h2.util.DateTimeUtils;
import ru.elementcraft.commons.__libraries__.h2.value.ValueTimestampTimeZone;
import ru.elementcraft.commons.__libraries__.h2.value.ValueNull;
import ru.elementcraft.commons.__libraries__.h2.engine.CastDataProvider;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;

public final class TimeZoneOperation extends Operation1_2
{
    public TimeZoneOperation(final Expression expression, final Expression expression2) {
        super(expression, expression2);
    }
    
    @Override
    public StringBuilder getUnenclosedSQL(final StringBuilder sb, final int n) {
        this.left.getSQL(sb, n, 0).append(" AT ");
        if (this.right != null) {
            this.right.getSQL(sb.append("TIME ZONE "), n, 0);
        }
        else {
            sb.append("LOCAL");
        }
        return sb;
    }
    
    @Override
    public Value getValue(final SessionLocal sessionLocal) {
        Value value = this.left.getValue(sessionLocal).convertTo(this.type, sessionLocal);
        final int valueType = value.getValueType();
        if ((valueType == 21 || valueType == 19) && this.right != null) {
            final Value value2 = this.right.getValue(sessionLocal);
            if (value2 != ValueNull.INSTANCE) {
                if (valueType == 21) {
                    final ValueTimestampTimeZone valueTimestampTimeZone = (ValueTimestampTimeZone)value;
                    final long dateValue = valueTimestampTimeZone.getDateValue();
                    final long timeNanos = valueTimestampTimeZone.getTimeNanos();
                    final int timeZoneOffsetSeconds = valueTimestampTimeZone.getTimeZoneOffsetSeconds();
                    final int timeZone = parseTimeZone(value2, dateValue, timeNanos, timeZoneOffsetSeconds, true);
                    if (timeZoneOffsetSeconds != timeZone) {
                        value = DateTimeUtils.timestampTimeZoneAtOffset(dateValue, timeNanos, timeZoneOffsetSeconds, timeZone);
                    }
                }
                else {
                    final ValueTimeTimeZone valueTimeTimeZone = (ValueTimeTimeZone)value;
                    final long nanos = valueTimeTimeZone.getNanos();
                    final int timeZoneOffsetSeconds2 = valueTimeTimeZone.getTimeZoneOffsetSeconds();
                    final int timeZone2 = parseTimeZone(value2, 1008673L, nanos, timeZoneOffsetSeconds2, false);
                    if (timeZoneOffsetSeconds2 != timeZone2) {
                        value = ValueTimeTimeZone.fromNanos(DateTimeUtils.normalizeNanosOfDay(nanos + (timeZone2 - timeZoneOffsetSeconds2) * 1000000000L), timeZone2);
                    }
                }
            }
            else {
                value = ValueNull.INSTANCE;
            }
        }
        return value;
    }
    
    private static int parseTimeZone(final Value value, final long n, final long n2, final int n3, final boolean b) {
        if (!DataType.isCharacterStringType(value.getValueType())) {
            return parseInterval(value);
        }
        TimeZoneProvider ofId;
        try {
            ofId = TimeZoneProvider.ofId(value.getString());
        }
        catch (final RuntimeException ex) {
            throw DbException.getInvalidValueException("time zone", value.getTraceSQL());
        }
        if (!b && !ofId.hasFixedOffset()) {
            throw DbException.getInvalidValueException("time zone", value.getTraceSQL());
        }
        return ofId.getTimeZoneOffsetUTC(DateTimeUtils.getEpochSeconds(n, n2, n3));
    }
    
    public static int parseInterval(final Value value) {
        final ValueInterval valueInterval = (ValueInterval)value.convertTo(TypeInfo.TYPE_INTERVAL_HOUR_TO_SECOND);
        final long leading = valueInterval.getLeading();
        final long remaining = valueInterval.getRemaining();
        if (leading > 18L || (leading == 18L && remaining != 0L) || remaining % 1000000000L != 0L) {
            throw DbException.getInvalidValueException("time zone", valueInterval.getTraceSQL());
        }
        int n = (int)(leading * 3600L + remaining / 1000000000L);
        if (valueInterval.isNegative()) {
            n = -n;
        }
        return n;
    }
    
    @Override
    public Expression optimize(final SessionLocal sessionLocal) {
        this.left = this.left.optimize(sessionLocal);
        if (this.right != null) {
            this.right = this.right.optimize(sessionLocal);
        }
        final TypeInfo type = this.left.getType();
        int n = 21;
        int n2 = 0;
        switch (type.getValueType()) {
            case 20:
            case 21: {
                n2 = type.getScale();
                break;
            }
            case 18:
            case 19: {
                n = 19;
                n2 = type.getScale();
                break;
            }
            default: {
                final StringBuilder sql = this.left.getSQL(new StringBuilder(), 3, 0);
                final int length = sql.length();
                sql.append(" AT ");
                if (this.right != null) {
                    this.right.getSQL(sql.append("TIME ZONE "), 3, 0);
                }
                else {
                    sql.append("LOCAL");
                }
                throw DbException.getSyntaxError(sql.toString(), length, "time, timestamp");
            }
        }
        this.type = TypeInfo.getTypeInfo(n, -1L, n2, null);
        if (this.left.isConstant() && (this.right == null || this.right.isConstant())) {
            return ValueExpression.get(this.getValue(sessionLocal));
        }
        return this;
    }
}
