// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.expression.function;

import ru.elementcraft.commons.__libraries__.h2.expression.TypedValueExpression;
import ru.elementcraft.commons.__libraries__.h2.value.Typed;
import ru.elementcraft.commons.__libraries__.h2.mvstore.db.Store;
import ru.elementcraft.commons.__libraries__.h2.value.DataType;
import ru.elementcraft.commons.__libraries__.h2.value.ExtTypeInfo;
import ru.elementcraft.commons.__libraries__.h2.value.TypeInfo;
import ru.elementcraft.commons.__libraries__.h2.value.ValueDate;
import ru.elementcraft.commons.__libraries__.h2.value.ValueTime;
import ru.elementcraft.commons.__libraries__.h2.value.ValueNumeric;
import java.util.Locale;
import ru.elementcraft.commons.__libraries__.h2.util.MathUtils;
import ru.elementcraft.commons.__libraries__.h2.value.ValueTimestamp;
import ru.elementcraft.commons.__libraries__.h2.value.ValueTimeTimeZone;
import ru.elementcraft.commons.__libraries__.h2.value.ValueTimestampTimeZone;
import ru.elementcraft.commons.__libraries__.h2.engine.Mode;
import ru.elementcraft.commons.__libraries__.h2.engine.CastDataProvider;
import ru.elementcraft.commons.__libraries__.h2.util.DateTimeUtils;
import ru.elementcraft.commons.__libraries__.h2.api.IntervalQualifier;
import ru.elementcraft.commons.__libraries__.h2.util.IntervalUtils;
import ru.elementcraft.commons.__libraries__.h2.value.ValueInterval;
import ru.elementcraft.commons.__libraries__.h2.value.ValueBigint;
import ru.elementcraft.commons.__libraries__.h2.value.ValueInteger;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.expression.Expression;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.util.StringUtils;
import java.time.temporal.WeekFields;
import java.math.BigInteger;
import java.math.BigDecimal;

public final class DateTimeFunction extends Function1_2
{
    public static final int EXTRACT = 0;
    public static final int DATE_TRUNC = 1;
    public static final int DATEADD = 2;
    public static final int DATEDIFF = 3;
    private static final String[] NAMES;
    public static final int YEAR = 0;
    public static final int MONTH = 1;
    public static final int DAY = 2;
    public static final int HOUR = 3;
    public static final int MINUTE = 4;
    public static final int SECOND = 5;
    public static final int TIMEZONE_HOUR = 6;
    public static final int TIMEZONE_MINUTE = 7;
    public static final int TIMEZONE_SECOND = 8;
    public static final int MILLENNIUM = 9;
    public static final int CENTURY = 10;
    public static final int DECADE = 11;
    public static final int QUARTER = 12;
    public static final int MILLISECOND = 13;
    public static final int MICROSECOND = 14;
    public static final int NANOSECOND = 15;
    public static final int DAY_OF_YEAR = 16;
    public static final int ISO_DAY_OF_WEEK = 17;
    public static final int ISO_WEEK = 18;
    public static final int ISO_WEEK_YEAR = 19;
    public static final int DAY_OF_WEEK = 20;
    public static final int WEEK = 21;
    public static final int WEEK_YEAR = 22;
    public static final int EPOCH = 23;
    public static final int DOW = 24;
    private static final int FIELDS_COUNT = 25;
    private static final String[] FIELD_NAMES;
    private static final BigDecimal BD_SECONDS_PER_DAY;
    private static final BigInteger BI_SECONDS_PER_DAY;
    private static final BigDecimal BD_NANOS_PER_SECOND;
    private static volatile WeekFields WEEK_FIELDS;
    private final int function;
    private final int field;
    
    public static int getField(final String s) {
        final String upperEnglish = StringUtils.toUpperEnglish(s);
        switch (upperEnglish) {
            case "YEAR":
            case "YY":
            case "YYYY":
            case "SQL_TSI_YEAR": {
                return 0;
            }
            case "MONTH":
            case "M":
            case "MM":
            case "SQL_TSI_MONTH": {
                return 1;
            }
            case "DAY":
            case "D":
            case "DD":
            case "SQL_TSI_DAY": {
                return 2;
            }
            case "HOUR":
            case "HH":
            case "SQL_TSI_HOUR": {
                return 3;
            }
            case "MINUTE":
            case "MI":
            case "N":
            case "SQL_TSI_MINUTE": {
                return 4;
            }
            case "SECOND":
            case "S":
            case "SS":
            case "SQL_TSI_SECOND": {
                return 5;
            }
            case "TIMEZONE_HOUR": {
                return 6;
            }
            case "TIMEZONE_MINUTE": {
                return 7;
            }
            case "TIMEZONE_SECOND": {
                return 8;
            }
            case "MILLENNIUM": {
                return 9;
            }
            case "CENTURY": {
                return 10;
            }
            case "DECADE": {
                return 11;
            }
            case "QUARTER": {
                return 12;
            }
            case "MILLISECOND":
            case "MILLISECONDS":
            case "MS": {
                return 13;
            }
            case "MICROSECOND":
            case "MICROSECONDS":
            case "MCS": {
                return 14;
            }
            case "NANOSECOND":
            case "NS": {
                return 15;
            }
            case "DAY_OF_YEAR":
            case "DAYOFYEAR":
            case "DY":
            case "DOY": {
                return 16;
            }
            case "ISO_DAY_OF_WEEK":
            case "ISODOW": {
                return 17;
            }
            case "ISO_WEEK": {
                return 18;
            }
            case "ISO_WEEK_YEAR":
            case "ISO_YEAR":
            case "ISOYEAR": {
                return 19;
            }
            case "DAY_OF_WEEK":
            case "DAYOFWEEK": {
                return 20;
            }
            case "WEEK":
            case "WK":
            case "WW":
            case "SQL_TSI_WEEK": {
                return 21;
            }
            case "WEEK_YEAR": {
                return 22;
            }
            case "EPOCH": {
                return 23;
            }
            case "DOW": {
                return 24;
            }
            default: {
                throw DbException.getInvalidValueException("date-time field", s);
            }
        }
    }
    
    public static String getFieldName(final int i) {
        if (i < 0 || i >= 25) {
            throw DbException.getUnsupportedException("datetime field " + i);
        }
        return DateTimeFunction.FIELD_NAMES[i];
    }
    
    public DateTimeFunction(final int function, final int field, final Expression expression, final Expression expression2) {
        super(expression, expression2);
        this.function = function;
        this.field = field;
    }
    
    public Value getValue(final SessionLocal sessionLocal, Value value, final Value value2) {
        switch (this.function) {
            case 0: {
                value = ((this.field == 23) ? extractEpoch(sessionLocal, value) : ValueInteger.get(extractInteger(sessionLocal, value, this.field)));
                break;
            }
            case 1: {
                value = truncateDate(sessionLocal, this.field, value);
                break;
            }
            case 2: {
                value = dateadd(sessionLocal, this.field, value.getLong(), value2);
                break;
            }
            case 3: {
                value = ValueBigint.get(datediff(sessionLocal, this.field, value, value2));
                break;
            }
            default: {
                throw DbException.getInternalError("function=" + this.function);
            }
        }
        return value;
    }
    
    private static int extractInteger(final SessionLocal sessionLocal, final Value value, final int n) {
        return (value instanceof ValueInterval) ? extractInterval(value, n) : extractDateTime(sessionLocal, value, n);
    }
    
    private static int extractInterval(final Value obj, final int i) {
        final ValueInterval valueInterval = (ValueInterval)obj;
        final IntervalQualifier qualifier = valueInterval.getQualifier();
        final boolean negative = valueInterval.isNegative();
        final long leading = valueInterval.getLeading();
        final long remaining = valueInterval.getRemaining();
        long n = 0L;
        switch (i) {
            case 0: {
                n = IntervalUtils.yearsFromInterval(qualifier, negative, leading, remaining);
                break;
            }
            case 1: {
                n = IntervalUtils.monthsFromInterval(qualifier, negative, leading, remaining);
                break;
            }
            case 2:
            case 16: {
                n = IntervalUtils.daysFromInterval(qualifier, negative, leading, remaining);
                break;
            }
            case 3: {
                n = IntervalUtils.hoursFromInterval(qualifier, negative, leading, remaining);
                break;
            }
            case 4: {
                n = IntervalUtils.minutesFromInterval(qualifier, negative, leading, remaining);
                break;
            }
            case 5: {
                n = IntervalUtils.nanosFromInterval(qualifier, negative, leading, remaining) / 1000000000L;
                break;
            }
            case 13: {
                n = IntervalUtils.nanosFromInterval(qualifier, negative, leading, remaining) / 1000000L % 1000L;
                break;
            }
            case 14: {
                n = IntervalUtils.nanosFromInterval(qualifier, negative, leading, remaining) / 1000L % 1000000L;
                break;
            }
            case 15: {
                n = IntervalUtils.nanosFromInterval(qualifier, negative, leading, remaining) % 1000000000L;
                break;
            }
            default: {
                throw DbException.getUnsupportedException("getDatePart(" + obj + ", " + i + ')');
            }
        }
        return (int)n;
    }
    
    static int extractDateTime(final SessionLocal sessionLocal, final Value obj, final int n) {
        final long[] dateAndTimeFromValue = DateTimeUtils.dateAndTimeFromValue(obj, sessionLocal);
        final long n2 = dateAndTimeFromValue[0];
        final long n3 = dateAndTimeFromValue[1];
        switch (n) {
            case 0: {
                return DateTimeUtils.yearFromDateValue(n2);
            }
            case 1: {
                return DateTimeUtils.monthFromDateValue(n2);
            }
            case 2: {
                return DateTimeUtils.dayFromDateValue(n2);
            }
            case 3: {
                return (int)(n3 / 3600000000000L % 24L);
            }
            case 4: {
                return (int)(n3 / 60000000000L % 60L);
            }
            case 5: {
                return (int)(n3 / 1000000000L % 60L);
            }
            case 13: {
                return (int)(n3 / 1000000L % 1000L);
            }
            case 14: {
                return (int)(n3 / 1000L % 1000000L);
            }
            case 15: {
                return (int)(n3 % 1000000000L);
            }
            case 9: {
                return millennium(DateTimeUtils.yearFromDateValue(n2));
            }
            case 10: {
                return century(DateTimeUtils.yearFromDateValue(n2));
            }
            case 11: {
                return decade(DateTimeUtils.yearFromDateValue(n2));
            }
            case 16: {
                return DateTimeUtils.getDayOfYear(n2);
            }
            case 24: {
                if (sessionLocal.getMode().getEnum() == Mode.ModeEnum.PostgreSQL) {
                    return DateTimeUtils.getSundayDayOfWeek(n2) - 1;
                }
                return getLocalDayOfWeek(n2);
            }
            case 20: {
                return getLocalDayOfWeek(n2);
            }
            case 21: {
                return getLocalWeekOfYear(n2);
            }
            case 22: {
                final WeekFields weekFields = getWeekFields();
                return DateTimeUtils.getWeekYear(n2, weekFields.getFirstDayOfWeek().getValue(), weekFields.getMinimalDaysInFirstWeek());
            }
            case 12: {
                return (DateTimeUtils.monthFromDateValue(n2) - 1) / 3 + 1;
            }
            case 19: {
                return DateTimeUtils.getIsoWeekYear(n2);
            }
            case 18: {
                return DateTimeUtils.getIsoWeekOfYear(n2);
            }
            case 17: {
                return DateTimeUtils.getIsoDayOfWeek(n2);
            }
            case 6:
            case 7:
            case 8: {
                int n4;
                if (obj instanceof ValueTimestampTimeZone) {
                    n4 = ((ValueTimestampTimeZone)obj).getTimeZoneOffsetSeconds();
                }
                else if (obj instanceof ValueTimeTimeZone) {
                    n4 = ((ValueTimeTimeZone)obj).getTimeZoneOffsetSeconds();
                }
                else {
                    n4 = sessionLocal.currentTimeZone().getTimeZoneOffsetLocal(n2, n3);
                }
                if (n == 6) {
                    return n4 / 3600;
                }
                if (n == 7) {
                    return n4 % 3600 / 60;
                }
                return n4 % 60;
            }
            default: {
                throw DbException.getUnsupportedException("EXTRACT(" + getFieldName(n) + " FROM " + obj + ')');
            }
        }
    }
    
    private static Value truncateDate(final SessionLocal sessionLocal, final int n, final Value value) {
        final long[] dateAndTimeFromValue = DateTimeUtils.dateAndTimeFromValue(value, sessionLocal);
        long n2 = dateAndTimeFromValue[0];
        long n3 = dateAndTimeFromValue[1];
        switch (n) {
            case 14: {
                n3 = n3 / 1000L * 1000L;
                break;
            }
            case 13: {
                n3 = n3 / 1000000L * 1000000L;
                break;
            }
            case 5: {
                n3 = n3 / 1000000000L * 1000000000L;
                break;
            }
            case 4: {
                n3 = n3 / 60000000000L * 60000000000L;
                break;
            }
            case 3: {
                n3 = n3 / 3600000000000L * 3600000000000L;
                break;
            }
            case 2: {
                n3 = 0L;
                break;
            }
            case 18: {
                n2 = truncateToWeek(n2, 1);
                n3 = 0L;
                break;
            }
            case 21: {
                n2 = truncateToWeek(n2, getWeekFields().getFirstDayOfWeek().getValue());
                n3 = 0L;
                break;
            }
            case 19: {
                n2 = truncateToWeekYear(n2, 1, 4);
                n3 = 0L;
                break;
            }
            case 22: {
                final WeekFields weekFields = getWeekFields();
                n2 = truncateToWeekYear(n2, weekFields.getFirstDayOfWeek().getValue(), weekFields.getMinimalDaysInFirstWeek());
                break;
            }
            case 1: {
                n2 = ((n2 & 0xFFFFFFFFFFFFFFE0L) | 0x1L);
                n3 = 0L;
                break;
            }
            case 12: {
                n2 = DateTimeUtils.dateValue(DateTimeUtils.yearFromDateValue(n2), (DateTimeUtils.monthFromDateValue(n2) - 1) / 3 * 3 + 1, 1);
                n3 = 0L;
                break;
            }
            case 0: {
                n2 = ((n2 & 0xFFFFFFFFFFFFFE00L) | 0x21L);
                n3 = 0L;
                break;
            }
            case 11: {
                final int yearFromDateValue = DateTimeUtils.yearFromDateValue(n2);
                int n4;
                if (yearFromDateValue >= 0) {
                    n4 = yearFromDateValue / 10 * 10;
                }
                else {
                    n4 = (yearFromDateValue - 9) / 10 * 10;
                }
                n2 = DateTimeUtils.dateValue(n4, 1, 1);
                n3 = 0L;
                break;
            }
            case 10: {
                final int yearFromDateValue2 = DateTimeUtils.yearFromDateValue(n2);
                int n5;
                if (yearFromDateValue2 > 0) {
                    n5 = (yearFromDateValue2 - 1) / 100 * 100 + 1;
                }
                else {
                    n5 = yearFromDateValue2 / 100 * 100 - 99;
                }
                n2 = DateTimeUtils.dateValue(n5, 1, 1);
                n3 = 0L;
                break;
            }
            case 9: {
                final int yearFromDateValue3 = DateTimeUtils.yearFromDateValue(n2);
                int n6;
                if (yearFromDateValue3 > 0) {
                    n6 = (yearFromDateValue3 - 1) / 1000 * 1000 + 1;
                }
                else {
                    n6 = yearFromDateValue3 / 1000 * 1000 - 999;
                }
                n2 = DateTimeUtils.dateValue(n6, 1, 1);
                n3 = 0L;
                break;
            }
            default: {
                throw DbException.getUnsupportedException("DATE_TRUNC " + getFieldName(n));
            }
        }
        Value value2 = DateTimeUtils.dateTimeToValue(value, n2, n3);
        if (sessionLocal.getMode().getEnum() == Mode.ModeEnum.PostgreSQL && value2.getValueType() == 17) {
            value2 = value2.convertTo(21, sessionLocal);
        }
        return value2;
    }
    
    private static long truncateToWeek(long dateValueFromAbsoluteDay, final int n) {
        final long absoluteDayFromDateValue = DateTimeUtils.absoluteDayFromDateValue(dateValueFromAbsoluteDay);
        final int dayOfWeekFromAbsolute = DateTimeUtils.getDayOfWeekFromAbsolute(absoluteDayFromDateValue, n);
        if (dayOfWeekFromAbsolute != 1) {
            dateValueFromAbsoluteDay = DateTimeUtils.dateValueFromAbsoluteDay(absoluteDayFromDateValue - dayOfWeekFromAbsolute + 1L);
        }
        return dateValueFromAbsoluteDay;
    }
    
    private static long truncateToWeekYear(final long n, final int n2, final int n3) {
        final long absoluteDayFromDateValue = DateTimeUtils.absoluteDayFromDateValue(n);
        final int yearFromDateValue = DateTimeUtils.yearFromDateValue(n);
        long n4 = DateTimeUtils.getWeekYearAbsoluteStart(yearFromDateValue, n2, n3);
        if (absoluteDayFromDateValue < n4) {
            n4 = DateTimeUtils.getWeekYearAbsoluteStart(yearFromDateValue - 1, n2, n3);
        }
        else if (DateTimeUtils.monthFromDateValue(n) == 12 && 24 + n3 < DateTimeUtils.dayFromDateValue(n)) {
            final long weekYearAbsoluteStart = DateTimeUtils.getWeekYearAbsoluteStart(yearFromDateValue + 1, n2, n3);
            if (absoluteDayFromDateValue >= weekYearAbsoluteStart) {
                n4 = weekYearAbsoluteStart;
            }
        }
        return DateTimeUtils.dateValueFromAbsoluteDay(n4);
    }
    
    public static Value dateadd(final SessionLocal sessionLocal, final int n, long l, final Value value) {
        if (n != 13 && n != 14 && n != 15 && (l > 2147483647L || l < -2147483648L)) {
            throw DbException.getInvalidValueException("DATEADD count", l);
        }
        final long[] dateAndTimeFromValue = DateTimeUtils.dateAndTimeFromValue(value, sessionLocal);
        long dateValueFromAbsoluteDay = dateAndTimeFromValue[0];
        final long n2 = dateAndTimeFromValue[1];
        final int valueType = value.getValueType();
        switch (n) {
            case 9: {
                return addYearsMonths(n, true, l * 1000L, value, valueType, dateValueFromAbsoluteDay, n2);
            }
            case 10: {
                return addYearsMonths(n, true, l * 100L, value, valueType, dateValueFromAbsoluteDay, n2);
            }
            case 11: {
                return addYearsMonths(n, true, l * 10L, value, valueType, dateValueFromAbsoluteDay, n2);
            }
            case 0: {
                return addYearsMonths(n, true, l, value, valueType, dateValueFromAbsoluteDay, n2);
            }
            case 12: {
                return addYearsMonths(n, false, l *= 3L, value, valueType, dateValueFromAbsoluteDay, n2);
            }
            case 1: {
                return addYearsMonths(n, false, l, value, valueType, dateValueFromAbsoluteDay, n2);
            }
            case 18:
            case 21: {
                l *= 7L;
            }
            case 2:
            case 16:
            case 17:
            case 20:
            case 24: {
                if (valueType == 18 || valueType == 19) {
                    throw DbException.getInvalidValueException("DATEADD time part", getFieldName(n));
                }
                return DateTimeUtils.dateTimeToValue(value, DateTimeUtils.dateValueFromAbsoluteDay(DateTimeUtils.absoluteDayFromDateValue(dateValueFromAbsoluteDay) + l), n2);
            }
            case 3: {
                l *= 3600000000000L;
                break;
            }
            case 4: {
                l *= 60000000000L;
                break;
            }
            case 5:
            case 23: {
                l *= 1000000000L;
                break;
            }
            case 13: {
                l *= 1000000L;
                break;
            }
            case 14: {
                l *= 1000L;
                break;
            }
            case 15: {
                break;
            }
            case 6: {
                return addToTimeZone(n, l * 3600L, value, valueType, dateValueFromAbsoluteDay, n2);
            }
            case 7: {
                return addToTimeZone(n, l * 60L, value, valueType, dateValueFromAbsoluteDay, n2);
            }
            case 8: {
                return addToTimeZone(n, l, value, valueType, dateValueFromAbsoluteDay, n2);
            }
            default: {
                throw DbException.getUnsupportedException("DATEADD " + getFieldName(n));
            }
        }
        long n3 = n2 + l;
        if (n3 >= 86400000000000L || n3 < 0L) {
            long n4;
            if (n3 >= 86400000000000L) {
                n4 = n3 / 86400000000000L;
            }
            else {
                n4 = (n3 - 86400000000000L + 1L) / 86400000000000L;
            }
            dateValueFromAbsoluteDay = DateTimeUtils.dateValueFromAbsoluteDay(DateTimeUtils.absoluteDayFromDateValue(dateValueFromAbsoluteDay) + n4);
            n3 -= n4 * 86400000000000L;
        }
        if (valueType == 17) {
            return ValueTimestamp.fromDateValueAndNanos(dateValueFromAbsoluteDay, n3);
        }
        return DateTimeUtils.dateTimeToValue(value, dateValueFromAbsoluteDay, n3);
    }
    
    private static Value addYearsMonths(final int n, final boolean b, final long n2, final Value value, final int n3, final long n4, final long n5) {
        if (n3 == 18 || n3 == 19) {
            throw DbException.getInvalidValueException("DATEADD time part", getFieldName(n));
        }
        long n6 = DateTimeUtils.yearFromDateValue(n4);
        long n7 = DateTimeUtils.monthFromDateValue(n4);
        if (b) {
            n6 += n2;
        }
        else {
            n7 += n2;
        }
        return DateTimeUtils.dateTimeToValue(value, DateTimeUtils.dateValueFromDenormalizedDate(n6, n7, DateTimeUtils.dayFromDateValue(n4)), n5);
    }
    
    private static Value addToTimeZone(final int n, final long n2, final Value value, final int n3, final long n4, final long n5) {
        if (n3 == 21) {
            return ValueTimestampTimeZone.fromDateValueAndNanos(n4, n5, MathUtils.convertLongToInt(n2 + ((ValueTimestampTimeZone)value).getTimeZoneOffsetSeconds()));
        }
        if (n3 == 19) {
            return ValueTimeTimeZone.fromNanos(n5, MathUtils.convertLongToInt(n2 + ((ValueTimeTimeZone)value).getTimeZoneOffsetSeconds()));
        }
        throw DbException.getUnsupportedException("DATEADD " + getFieldName(n));
    }
    
    private static long datediff(final SessionLocal sessionLocal, final int n, final Value value, final Value value2) {
        final long[] dateAndTimeFromValue = DateTimeUtils.dateAndTimeFromValue(value, sessionLocal);
        final long n2 = dateAndTimeFromValue[0];
        final long absoluteDayFromDateValue = DateTimeUtils.absoluteDayFromDateValue(n2);
        final long[] dateAndTimeFromValue2 = DateTimeUtils.dateAndTimeFromValue(value2, sessionLocal);
        final long n3 = dateAndTimeFromValue2[0];
        final long absoluteDayFromDateValue2 = DateTimeUtils.absoluteDayFromDateValue(n3);
        switch (n) {
            case 3:
            case 4:
            case 5:
            case 13:
            case 14:
            case 15:
            case 23: {
                final long n4 = dateAndTimeFromValue[1];
                final long n5 = dateAndTimeFromValue2[1];
                switch (n) {
                    case 15: {
                        return (absoluteDayFromDateValue2 - absoluteDayFromDateValue) * 86400000000000L + (n5 - n4);
                    }
                    case 14: {
                        return (absoluteDayFromDateValue2 - absoluteDayFromDateValue) * 86400000000L + (n5 / 1000L - n4 / 1000L);
                    }
                    case 13: {
                        return (absoluteDayFromDateValue2 - absoluteDayFromDateValue) * 86400000L + (n5 / 1000000L - n4 / 1000000L);
                    }
                    case 5:
                    case 23: {
                        return (absoluteDayFromDateValue2 - absoluteDayFromDateValue) * 86400L + (n5 / 1000000000L - n4 / 1000000000L);
                    }
                    case 4: {
                        return (absoluteDayFromDateValue2 - absoluteDayFromDateValue) * 1440L + (n5 / 60000000000L - n4 / 60000000000L);
                    }
                    case 3: {
                        return (absoluteDayFromDateValue2 - absoluteDayFromDateValue) * 24L + (n5 / 3600000000000L - n4 / 3600000000000L);
                    }
                    default: {
                        return absoluteDayFromDateValue2 - absoluteDayFromDateValue;
                    }
                }
                break;
            }
            case 2:
            case 16:
            case 17:
            case 20:
            case 24: {
                return absoluteDayFromDateValue2 - absoluteDayFromDateValue;
            }
            case 21: {
                return weekdiff(absoluteDayFromDateValue, absoluteDayFromDateValue2, getWeekFields().getFirstDayOfWeek().getValue());
            }
            case 18: {
                return weekdiff(absoluteDayFromDateValue, absoluteDayFromDateValue2, 1);
            }
            case 1: {
                return (DateTimeUtils.yearFromDateValue(n3) - DateTimeUtils.yearFromDateValue(n2)) * 12 + DateTimeUtils.monthFromDateValue(n3) - DateTimeUtils.monthFromDateValue(n2);
            }
            case 12: {
                return (DateTimeUtils.yearFromDateValue(n3) - DateTimeUtils.yearFromDateValue(n2)) * 4 + (DateTimeUtils.monthFromDateValue(n3) - 1) / 3 - (DateTimeUtils.monthFromDateValue(n2) - 1) / 3;
            }
            case 9: {
                return millennium(DateTimeUtils.yearFromDateValue(n3)) - millennium(DateTimeUtils.yearFromDateValue(n2));
            }
            case 10: {
                return century(DateTimeUtils.yearFromDateValue(n3)) - century(DateTimeUtils.yearFromDateValue(n2));
            }
            case 11: {
                return decade(DateTimeUtils.yearFromDateValue(n3)) - decade(DateTimeUtils.yearFromDateValue(n2));
            }
            case 0: {
                return DateTimeUtils.yearFromDateValue(n3) - DateTimeUtils.yearFromDateValue(n2);
            }
            case 6:
            case 7:
            case 8: {
                int n6;
                if (value instanceof ValueTimestampTimeZone) {
                    n6 = ((ValueTimestampTimeZone)value).getTimeZoneOffsetSeconds();
                }
                else if (value instanceof ValueTimeTimeZone) {
                    n6 = ((ValueTimeTimeZone)value).getTimeZoneOffsetSeconds();
                }
                else {
                    n6 = sessionLocal.currentTimeZone().getTimeZoneOffsetLocal(n2, dateAndTimeFromValue[1]);
                }
                int n7;
                if (value2 instanceof ValueTimestampTimeZone) {
                    n7 = ((ValueTimestampTimeZone)value2).getTimeZoneOffsetSeconds();
                }
                else if (value2 instanceof ValueTimeTimeZone) {
                    n7 = ((ValueTimeTimeZone)value2).getTimeZoneOffsetSeconds();
                }
                else {
                    n7 = sessionLocal.currentTimeZone().getTimeZoneOffsetLocal(n3, dateAndTimeFromValue2[1]);
                }
                if (n == 6) {
                    return n7 / 3600 - n6 / 3600;
                }
                if (n == 7) {
                    return n7 / 60 - n6 / 60;
                }
                return n7 - n6;
            }
            default: {
                throw DbException.getUnsupportedException("DATEDIFF " + getFieldName(n));
            }
        }
    }
    
    private static long weekdiff(long n, long n2, final int n3) {
        n += 4 - n3;
        long n4 = n / 7L;
        if (n < 0L && n4 * 7L != n) {
            --n4;
        }
        n2 += 4 - n3;
        long n5 = n2 / 7L;
        if (n2 < 0L && n5 * 7L != n2) {
            --n5;
        }
        return n5 - n4;
    }
    
    private static int millennium(final int n) {
        return (n > 0) ? ((n + 999) / 1000) : (n / 1000);
    }
    
    private static int century(final int n) {
        return (n > 0) ? ((n + 99) / 100) : (n / 100);
    }
    
    private static int decade(final int n) {
        return (n >= 0) ? (n / 10) : ((n - 9) / 10);
    }
    
    private static int getLocalDayOfWeek(final long n) {
        return DateTimeUtils.getDayOfWeek(n, getWeekFields().getFirstDayOfWeek().getValue());
    }
    
    private static int getLocalWeekOfYear(final long n) {
        final WeekFields weekFields = getWeekFields();
        return DateTimeUtils.getWeekOfYear(n, weekFields.getFirstDayOfWeek().getValue(), weekFields.getMinimalDaysInFirstWeek());
    }
    
    private static WeekFields getWeekFields() {
        WeekFields week_FIELDS = DateTimeFunction.WEEK_FIELDS;
        if (week_FIELDS == null) {
            week_FIELDS = (DateTimeFunction.WEEK_FIELDS = WeekFields.of(Locale.getDefault()));
        }
        return week_FIELDS;
    }
    
    private static ValueNumeric extractEpoch(final SessionLocal sessionLocal, final Value value) {
        if (!(value instanceof ValueInterval)) {
            final long[] dateAndTimeFromValue = DateTimeUtils.dateAndTimeFromValue(value, sessionLocal);
            final long n = dateAndTimeFromValue[0];
            final long n2 = dateAndTimeFromValue[1];
            ValueNumeric valueNumeric;
            if (value instanceof ValueTime) {
                valueNumeric = ValueNumeric.get(BigDecimal.valueOf(n2).divide(DateTimeFunction.BD_NANOS_PER_SECOND));
            }
            else if (value instanceof ValueDate) {
                valueNumeric = ValueNumeric.get(BigInteger.valueOf(DateTimeUtils.absoluteDayFromDateValue(n)).multiply(DateTimeFunction.BI_SECONDS_PER_DAY));
            }
            else {
                final BigDecimal add = BigDecimal.valueOf(n2).divide(DateTimeFunction.BD_NANOS_PER_SECOND).add(BigDecimal.valueOf(DateTimeUtils.absoluteDayFromDateValue(n)).multiply(DateTimeFunction.BD_SECONDS_PER_DAY));
                if (value instanceof ValueTimestampTimeZone) {
                    valueNumeric = ValueNumeric.get(add.subtract(BigDecimal.valueOf(((ValueTimestampTimeZone)value).getTimeZoneOffsetSeconds())));
                }
                else if (value instanceof ValueTimeTimeZone) {
                    valueNumeric = ValueNumeric.get(add.subtract(BigDecimal.valueOf(((ValueTimeTimeZone)value).getTimeZoneOffsetSeconds())));
                }
                else {
                    valueNumeric = ValueNumeric.get(add);
                }
            }
            return valueNumeric;
        }
        final ValueInterval valueInterval = (ValueInterval)value;
        if (valueInterval.getQualifier().isYearMonth()) {
            final ValueInterval valueInterval2 = (ValueInterval)valueInterval.convertTo(TypeInfo.TYPE_INTERVAL_YEAR_TO_MONTH);
            BigInteger bigInteger = BigInteger.valueOf(valueInterval2.getLeading()).multiply(BigInteger.valueOf(31557600L)).add(BigInteger.valueOf(valueInterval2.getRemaining() * 2592000L));
            if (valueInterval2.isNegative()) {
                bigInteger = bigInteger.negate();
            }
            return ValueNumeric.get(bigInteger);
        }
        return ValueNumeric.get(new BigDecimal(IntervalUtils.intervalToAbsolute(valueInterval)).divide(DateTimeFunction.BD_NANOS_PER_SECOND));
    }
    
    @Override
    public Expression optimize(final SessionLocal sessionLocal) {
        this.left = this.left.optimize(sessionLocal);
        if (this.right != null) {
            this.right = this.right.optimize(sessionLocal);
        }
        switch (this.function) {
            case 0: {
                this.type = ((this.field == 23) ? TypeInfo.getTypeInfo(13, 28L, 9, null) : TypeInfo.TYPE_INTEGER);
                break;
            }
            case 1: {
                this.type = this.left.getType();
                final int valueType = this.type.getValueType();
                if (!DataType.isDateTimeType(valueType)) {
                    throw Store.getInvalidExpressionTypeException("DATE_TRUNC datetime argument", this.left);
                }
                if (sessionLocal.getMode().getEnum() == Mode.ModeEnum.PostgreSQL && valueType == 17) {
                    this.type = TypeInfo.TYPE_TIMESTAMP_TZ;
                    break;
                }
                break;
            }
            case 2: {
                int valueType2 = this.right.getType().getValueType();
                if (valueType2 == 17) {
                    switch (this.field) {
                        case 3:
                        case 4:
                        case 5:
                        case 13:
                        case 14:
                        case 15:
                        case 23: {
                            valueType2 = 20;
                            break;
                        }
                    }
                }
                this.type = TypeInfo.getTypeInfo(valueType2);
                break;
            }
            case 3: {
                this.type = TypeInfo.TYPE_BIGINT;
                break;
            }
            default: {
                throw DbException.getInternalError("function=" + this.function);
            }
        }
        if (this.left.isConstant() && (this.right == null || this.right.isConstant())) {
            return TypedValueExpression.getTypedIfNull(this.getValue(sessionLocal), this.type);
        }
        return this;
    }
    
    @Override
    public StringBuilder getUnenclosedSQL(final StringBuilder sb, final int n) {
        sb.append(this.getName()).append('(').append(getFieldName(this.field));
        switch (this.function) {
            case 0: {
                this.left.getUnenclosedSQL(sb.append(" FROM "), n);
                break;
            }
            case 1: {
                this.left.getUnenclosedSQL(sb.append(", "), n);
                break;
            }
            case 2:
            case 3: {
                this.left.getUnenclosedSQL(sb.append(", "), n).append(", ");
                this.right.getUnenclosedSQL(sb, n);
                break;
            }
            default: {
                throw DbException.getInternalError("function=" + this.function);
            }
        }
        return sb.append(')');
    }
    
    @Override
    public String getName() {
        return DateTimeFunction.NAMES[this.function];
    }
    
    static {
        NAMES = new String[] { "EXTRACT", "DATE_TRUNC", "DATEADD", "DATEDIFF" };
        FIELD_NAMES = new String[] { "YEAR", "MONTH", "DAY", "HOUR", "MINUTE", "SECOND", "TIMEZONE_HOUR", "TIMEZONE_MINUTE", "TIMEZONE_SECOND", "MILLENNIUM", "CENTURY", "DECADE", "QUARTER", "MILLISECOND", "MICROSECOND", "NANOSECOND", "DAY_OF_YEAR", "ISO_DAY_OF_WEEK", "ISO_WEEK", "ISO_WEEK_YEAR", "DAY_OF_WEEK", "WEEK", "WEEK_YEAR", "EPOCH", "DOW" };
        BD_SECONDS_PER_DAY = new BigDecimal(86400L);
        BI_SECONDS_PER_DAY = BigInteger.valueOf(86400L);
        BD_NANOS_PER_SECOND = new BigDecimal(1000000000L);
    }
}
