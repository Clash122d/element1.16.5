// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.mode;

import ru.elementcraft.commons.__libraries__.h2.expression.ExpressionVisitor;
import ru.elementcraft.commons.__libraries__.h2.value.ValueTimestampTimeZone;
import ru.elementcraft.commons.__libraries__.h2.engine.CastDataProvider;
import ru.elementcraft.commons.__libraries__.h2.value.ValueTimestamp;
import ru.elementcraft.commons.__libraries__.h2.util.DateTimeUtils;
import ru.elementcraft.commons.__libraries__.h2.util.TimeZoneProvider;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.value.ExtTypeInfo;
import ru.elementcraft.commons.__libraries__.h2.value.TypeInfo;
import ru.elementcraft.commons.__libraries__.h2.expression.function.NamedExpression;
import ru.elementcraft.commons.__libraries__.h2.expression.Operation0;

final class CompatibilityDateTimeValueFunction extends Operation0 implements NamedExpression
{
    static final int SYSDATE = 0;
    static final int SYSTIMESTAMP = 1;
    private static final int[] TYPES;
    private static final String[] NAMES;
    private final int function;
    private final int scale;
    private final TypeInfo type;
    
    CompatibilityDateTimeValueFunction(final int function, int scale) {
        this.function = function;
        this.scale = scale;
        if (scale < 0) {
            scale = ((function == 0) ? 0 : 6);
        }
        this.type = TypeInfo.getTypeInfo(CompatibilityDateTimeValueFunction.TYPES[function], 0L, scale, null);
    }
    
    @Override
    public Value getValue(final SessionLocal sessionLocal) {
        ValueTimestampTimeZone valueTimestampTimeZone = sessionLocal.currentTimestamp();
        final long dateValue = valueTimestampTimeZone.getDateValue();
        final long timeNanos = valueTimestampTimeZone.getTimeNanos();
        final int timeZoneOffsetSeconds = valueTimestampTimeZone.getTimeZoneOffsetSeconds();
        final int timeZoneOffsetUTC = TimeZoneProvider.getDefault().getTimeZoneOffsetUTC(DateTimeUtils.getEpochSeconds(dateValue, timeNanos, timeZoneOffsetSeconds));
        if (timeZoneOffsetSeconds != timeZoneOffsetUTC) {
            valueTimestampTimeZone = DateTimeUtils.timestampTimeZoneAtOffset(dateValue, timeNanos, timeZoneOffsetSeconds, timeZoneOffsetUTC);
        }
        return ((this.function == 0) ? ValueTimestamp.fromDateValueAndNanos(valueTimestampTimeZone.getDateValue(), valueTimestampTimeZone.getTimeNanos()) : valueTimestampTimeZone).castTo(this.type, sessionLocal);
    }
    
    @Override
    public StringBuilder getUnenclosedSQL(final StringBuilder sb, final int n) {
        sb.append(this.getName());
        if (this.scale >= 0) {
            sb.append('(').append(this.scale).append(')');
        }
        return sb;
    }
    
    @Override
    public boolean isEverything(final ExpressionVisitor expressionVisitor) {
        switch (expressionVisitor.getType()) {
            case 2: {
                return false;
            }
            default: {
                return true;
            }
        }
    }
    
    @Override
    public TypeInfo getType() {
        return this.type;
    }
    
    @Override
    public int getCost() {
        return 1;
    }
    
    @Override
    public String getName() {
        return CompatibilityDateTimeValueFunction.NAMES[this.function];
    }
    
    static {
        TYPES = new int[] { 20, 21 };
        NAMES = new String[] { "SYSDATE", "SYSTIMESTAMP" };
    }
}
