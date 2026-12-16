// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.expression;

import ru.elementcraft.commons.__libraries__.h2.engine.CastDataProvider;
import ru.elementcraft.commons.__libraries__.h2.util.DateTimeUtils;
import ru.elementcraft.commons.__libraries__.h2.value.ValueTimestampTimeZone;
import ru.elementcraft.commons.__libraries__.h2.value.ValueTimeTimeZone;
import ru.elementcraft.commons.__libraries__.h2.value.ValueTimestamp;
import ru.elementcraft.commons.__libraries__.h2.value.ValueTime;
import ru.elementcraft.commons.__libraries__.h2.value.ValueDate;
import ru.elementcraft.commons.__libraries__.h2.value.ValueNull;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.value.ExtTypeInfo;
import ru.elementcraft.commons.__libraries__.h2.value.TypeInfo;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;

public class CompatibilityDatePlusTimeOperation extends Operation2
{
    public CompatibilityDatePlusTimeOperation(final Expression expression, final Expression expression2) {
        super(expression, expression2);
        final TypeInfo type = expression.getType();
        final TypeInfo type2 = expression2.getType();
        int n = 0;
        switch (type.getValueType()) {
            case 21: {
                if (type2.getValueType() == 19) {
                    throw DbException.getUnsupportedException("TIMESTAMP WITH TIME ZONE + TIME WITH TIME ZONE");
                }
            }
            case 18: {
                n = ((type2.getValueType() == 17) ? 20 : type.getValueType());
                break;
            }
            case 19: {
                if (type2.getValueType() == 19) {
                    throw DbException.getUnsupportedException("TIME WITH TIME ZONE + TIME WITH TIME ZONE");
                }
                n = ((type2.getValueType() == 17) ? 21 : type.getValueType());
                break;
            }
            case 20: {
                n = ((type2.getValueType() == 19) ? 21 : 20);
                break;
            }
            default: {
                throw DbException.getUnsupportedException(Value.getTypeName(type.getValueType()) + " + " + Value.getTypeName(type2.getValueType()));
            }
        }
        this.type = TypeInfo.getTypeInfo(n, 0L, Math.max(type.getScale(), type2.getScale()), null);
    }
    
    @Override
    public boolean needParentheses() {
        return true;
    }
    
    @Override
    public StringBuilder getUnenclosedSQL(final StringBuilder sb, final int n) {
        this.left.getSQL(sb, n, 0).append(" + ");
        return this.right.getSQL(sb, n, 0);
    }
    
    @Override
    public Value getValue(final SessionLocal sessionLocal) {
        Value value = this.left.getValue(sessionLocal);
        final Value value2 = this.right.getValue(sessionLocal);
        if (value == ValueNull.INSTANCE || value2 == ValueNull.INSTANCE) {
            return ValueNull.INSTANCE;
        }
        switch (value.getValueType()) {
            case 18: {
                if (value2.getValueType() == 17) {
                    return ValueTimestamp.fromDateValueAndNanos(((ValueDate)value2).getDateValue(), ((ValueTime)value).getNanos());
                }
                break;
            }
            case 19: {
                if (value2.getValueType() == 17) {
                    final ValueTimeTimeZone valueTimeTimeZone = (ValueTimeTimeZone)value;
                    return ValueTimestampTimeZone.fromDateValueAndNanos(((ValueDate)value2).getDateValue(), valueTimeTimeZone.getNanos(), valueTimeTimeZone.getTimeZoneOffsetSeconds());
                }
                break;
            }
            case 20: {
                if (value2.getValueType() == 19) {
                    final ValueTimestamp valueTimestamp = (ValueTimestamp)value;
                    value = ValueTimestampTimeZone.fromDateValueAndNanos(valueTimestamp.getDateValue(), valueTimestamp.getTimeNanos(), ((ValueTimeTimeZone)value2).getTimeZoneOffsetSeconds());
                    break;
                }
                break;
            }
        }
        final long[] dateAndTimeFromValue = DateTimeUtils.dateAndTimeFromValue(value, sessionLocal);
        long incrementDateValue = dateAndTimeFromValue[0];
        long n = dateAndTimeFromValue[1] + ((value2 instanceof ValueTime) ? ((ValueTime)value2).getNanos() : ((ValueTimeTimeZone)value2).getNanos());
        if (n >= 86400000000000L) {
            n -= 86400000000000L;
            incrementDateValue = DateTimeUtils.incrementDateValue(incrementDateValue);
        }
        return DateTimeUtils.dateTimeToValue(value, incrementDateValue, n);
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
}
