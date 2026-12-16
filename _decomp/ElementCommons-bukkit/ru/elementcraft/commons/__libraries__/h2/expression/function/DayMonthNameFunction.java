// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.expression.function;

import ru.elementcraft.commons.__libraries__.h2.expression.TypedValueExpression;
import ru.elementcraft.commons.__libraries__.h2.value.ExtTypeInfo;
import ru.elementcraft.commons.__libraries__.h2.value.TypeInfo;
import java.text.DateFormatSymbols;
import java.util.Locale;
import ru.elementcraft.commons.__libraries__.h2.value.ValueVarchar;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.engine.CastDataProvider;
import ru.elementcraft.commons.__libraries__.h2.util.DateTimeUtils;
import ru.elementcraft.commons.__libraries__.h2.value.ValueNull;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.expression.Expression;

public final class DayMonthNameFunction extends Function1
{
    public static final int DAYNAME = 0;
    public static final int MONTHNAME = 1;
    private static final String[] NAMES;
    private static volatile String[][] MONTHS_AND_WEEKS;
    private final int function;
    
    public DayMonthNameFunction(final Expression expression, final int function) {
        super(expression);
        this.function = function;
    }
    
    @Override
    public Value getValue(final SessionLocal sessionLocal) {
        final Value value = this.arg.getValue(sessionLocal);
        if (value == ValueNull.INSTANCE) {
            return ValueNull.INSTANCE;
        }
        final long n = DateTimeUtils.dateAndTimeFromValue(value, sessionLocal)[0];
        String s = null;
        switch (this.function) {
            case 0: {
                s = getMonthsAndWeeks(1)[DateTimeUtils.getDayOfWeek(n, 0)];
                break;
            }
            case 1: {
                s = getMonthsAndWeeks(0)[DateTimeUtils.monthFromDateValue(n) - 1];
                break;
            }
            default: {
                throw DbException.getInternalError("function=" + this.function);
            }
        }
        return ValueVarchar.get(s, sessionLocal);
    }
    
    private static String[] getMonthsAndWeeks(final int n) {
        String[][] months_AND_WEEKS = DayMonthNameFunction.MONTHS_AND_WEEKS;
        if (months_AND_WEEKS == null) {
            months_AND_WEEKS = new String[2][];
            final DateFormatSymbols instance = DateFormatSymbols.getInstance(Locale.ENGLISH);
            months_AND_WEEKS[0] = instance.getMonths();
            months_AND_WEEKS[1] = instance.getWeekdays();
            DayMonthNameFunction.MONTHS_AND_WEEKS = months_AND_WEEKS;
        }
        return months_AND_WEEKS[n];
    }
    
    @Override
    public Expression optimize(final SessionLocal sessionLocal) {
        this.arg = this.arg.optimize(sessionLocal);
        this.type = TypeInfo.getTypeInfo(2, 20L, 0, null);
        if (this.arg.isConstant()) {
            return TypedValueExpression.getTypedIfNull(this.getValue(sessionLocal), this.type);
        }
        return this;
    }
    
    @Override
    public String getName() {
        return DayMonthNameFunction.NAMES[this.function];
    }
    
    static {
        NAMES = new String[] { "DAYNAME", "MONTHNAME" };
    }
}
