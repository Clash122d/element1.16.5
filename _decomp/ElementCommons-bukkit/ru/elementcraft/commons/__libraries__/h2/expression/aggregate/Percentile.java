// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.expression.aggregate;

import java.math.BigInteger;
import ru.elementcraft.commons.__libraries__.h2.value.ValueInterval;
import ru.elementcraft.commons.__libraries__.h2.api.IntervalQualifier;
import ru.elementcraft.commons.__libraries__.h2.value.ValueTimestampTimeZone;
import ru.elementcraft.commons.__libraries__.h2.util.IntervalUtils;
import ru.elementcraft.commons.__libraries__.h2.value.ValueTimestamp;
import ru.elementcraft.commons.__libraries__.h2.util.DateTimeUtils;
import ru.elementcraft.commons.__libraries__.h2.value.ValueDate;
import ru.elementcraft.commons.__libraries__.h2.value.ValueTimeTimeZone;
import ru.elementcraft.commons.__libraries__.h2.value.ValueTime;
import ru.elementcraft.commons.__libraries__.h2.value.ValueNumeric;
import ru.elementcraft.commons.__libraries__.h2.engine.CastDataProvider;
import ru.elementcraft.commons.__libraries__.h2.index.Cursor;
import ru.elementcraft.commons.__libraries__.h2.result.SearchRow;
import ru.elementcraft.commons.__libraries__.h2.value.ValueNull;
import ru.elementcraft.commons.__libraries__.h2.value.CompareMode;
import java.util.Comparator;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.h2.command.query.QueryOrderBy;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.h2.table.TableFilter;
import ru.elementcraft.commons.__libraries__.h2.table.Column;
import ru.elementcraft.commons.__libraries__.h2.expression.ExpressionColumn;
import ru.elementcraft.commons.__libraries__.h2.expression.Expression;
import ru.elementcraft.commons.__libraries__.h2.engine.Database;
import ru.elementcraft.commons.__libraries__.h2.index.Index;
import ru.elementcraft.commons.__libraries__.h2.mode.DefaultNullOrdering;
import java.math.BigDecimal;

final class Percentile
{
    static final BigDecimal HALF;
    
    private static boolean isNullsLast(final DefaultNullOrdering defaultNullOrdering, final Index index) {
        return defaultNullOrdering.compareNull(true, index.getIndexColumns()[0].sortType) > 0;
    }
    
    static Index getColumnIndex(final Database database, final Expression expression) {
        final DefaultNullOrdering defaultNullOrdering = database.getDefaultNullOrdering();
        if (expression instanceof ExpressionColumn) {
            final ExpressionColumn expressionColumn = (ExpressionColumn)expression;
            final Column column = expressionColumn.getColumn();
            final TableFilter tableFilter = expressionColumn.getTableFilter();
            if (tableFilter != null) {
                final ArrayList<Index> indexes = tableFilter.getTable().getIndexes();
                Index index = null;
                if (indexes != null) {
                    final boolean nullable = column.isNullable();
                    for (int i = 1; i < indexes.size(); ++i) {
                        final Index index2 = indexes.get(i);
                        if (index2.canFindNext()) {
                            if (index2.isFirstColumn(column)) {
                                if (index == null || index.getColumns().length > index2.getColumns().length || (nullable && isNullsLast(defaultNullOrdering, index) && !isNullsLast(defaultNullOrdering, index2))) {
                                    index = index2;
                                }
                            }
                        }
                    }
                }
                return index;
            }
        }
        return null;
    }
    
    static Value getValue(final SessionLocal sessionLocal, final Value[] a, final int n, final ArrayList<QueryOrderBy> list, final BigDecimal multiplicand, boolean b) {
        final CompareMode compareMode = sessionLocal.getDatabase().getCompareMode();
        Arrays.sort(a, compareMode);
        final int length = a.length;
        final boolean b2 = list != null && (list.get(0).sortType & 0x1) != 0x0;
        final BigDecimal multiply = BigDecimal.valueOf(length - 1).multiply(multiplicand);
        int intValue = multiply.intValue();
        final BigDecimal subtract = multiply.subtract(BigDecimal.valueOf(intValue));
        int n2;
        if (subtract.signum() == 0) {
            b = false;
            n2 = intValue;
        }
        else {
            n2 = intValue + 1;
            if (!b) {
                if (subtract.compareTo(Percentile.HALF) > 0) {
                    intValue = n2;
                }
                else {
                    n2 = intValue;
                }
            }
        }
        if (b2) {
            intValue = length - 1 - intValue;
            n2 = length - 1 - n2;
        }
        final Value value = a[intValue];
        if (!b) {
            return value;
        }
        return interpolate(value, a[n2], subtract, n, sessionLocal, compareMode);
    }
    
    static Value getFromIndex(final SessionLocal sessionLocal, final Expression expression, final int n, final ArrayList<QueryOrderBy> list, final BigDecimal multiplicand, boolean b) {
        final Database database = sessionLocal.getDatabase();
        final Index columnIndex = getColumnIndex(database, expression);
        long rowCount = columnIndex.getRowCount(sessionLocal);
        if (rowCount == 0L) {
            return ValueNull.INSTANCE;
        }
        final Cursor find = columnIndex.find(sessionLocal, null, null);
        find.next();
        final int columnId = columnIndex.getColumns()[0].getColumnId();
        final ExpressionColumn expressionColumn = (ExpressionColumn)expression;
        if (expressionColumn.getColumn().isNullable()) {
            boolean b2 = false;
            while (rowCount > 0L) {
                final SearchRow searchRow = find.getSearchRow();
                if (searchRow == null) {
                    return ValueNull.INSTANCE;
                }
                if (searchRow.getValue(columnId) != ValueNull.INSTANCE) {
                    break;
                }
                --rowCount;
                find.next();
                b2 = true;
            }
            if (rowCount == 0L) {
                return ValueNull.INSTANCE;
            }
            if (!b2 && isNullsLast(database.getDefaultNullOrdering(), columnIndex)) {
                final SearchRow templateSimpleRow = expressionColumn.getTableFilter().getTable().getTemplateSimpleRow(true);
                templateSimpleRow.setValue(columnId, ValueNull.INSTANCE);
                while (columnIndex.find(sessionLocal, templateSimpleRow, templateSimpleRow).next()) {
                    --rowCount;
                }
                if (rowCount <= 0L) {
                    return ValueNull.INSTANCE;
                }
            }
        }
        final boolean b3 = ((list != null) ? (list.get(0).sortType & 0x1) : 0) != (columnIndex.getIndexColumns()[0].sortType & 0x1);
        final BigDecimal multiply = BigDecimal.valueOf(rowCount - 1L).multiply(multiplicand);
        long longValue = multiply.longValue();
        final BigDecimal subtract = multiply.subtract(BigDecimal.valueOf(longValue));
        long n2;
        if (subtract.signum() == 0) {
            b = false;
            n2 = longValue;
        }
        else {
            n2 = longValue + 1L;
            if (!b) {
                if (subtract.compareTo(Percentile.HALF) > 0) {
                    longValue = n2;
                }
                else {
                    n2 = longValue;
                }
            }
        }
        final long n3 = b3 ? (rowCount - 1L - n2) : longValue;
        for (int n4 = 0; n4 < n3; ++n4) {
            find.next();
        }
        final SearchRow searchRow2 = find.getSearchRow();
        if (searchRow2 == null) {
            return ValueNull.INSTANCE;
        }
        Value value = searchRow2.getValue(columnId);
        if (value == ValueNull.INSTANCE) {
            return value;
        }
        if (!b) {
            return value;
        }
        find.next();
        final SearchRow searchRow3 = find.getSearchRow();
        if (searchRow3 == null) {
            return value;
        }
        Value value2 = searchRow3.getValue(columnId);
        if (value2 == ValueNull.INSTANCE) {
            return value;
        }
        if (b3) {
            final ValueNull valueNull = (ValueNull)value;
            value = value2;
            value2 = valueNull;
        }
        return interpolate(value, value2, subtract, n, sessionLocal, database.getCompareMode());
    }
    
    private static Value interpolate(final Value value, final Value value2, final BigDecimal bigDecimal, final int n, final SessionLocal sessionLocal, final CompareMode compareMode) {
        if (value.compareTo(value2, sessionLocal, compareMode) == 0) {
            return value;
        }
        switch (n) {
            case 9:
            case 10:
            case 11: {
                return ValueNumeric.get(interpolateDecimal(BigDecimal.valueOf(value.getInt()), BigDecimal.valueOf(value2.getInt()), bigDecimal));
            }
            case 12: {
                return ValueNumeric.get(interpolateDecimal(BigDecimal.valueOf(value.getLong()), BigDecimal.valueOf(value2.getLong()), bigDecimal));
            }
            case 13:
            case 16: {
                return ValueNumeric.get(interpolateDecimal(value.getBigDecimal(), value2.getBigDecimal(), bigDecimal));
            }
            case 14:
            case 15: {
                return ValueNumeric.get(interpolateDecimal(BigDecimal.valueOf(value.getDouble()), BigDecimal.valueOf(value2.getDouble()), bigDecimal));
            }
            case 18: {
                return ValueTime.fromNanos(interpolateDecimal(BigDecimal.valueOf(((ValueTime)value).getNanos()), BigDecimal.valueOf(((ValueTime)value2).getNanos()), bigDecimal).longValue());
            }
            case 19: {
                final ValueTimeTimeZone valueTimeTimeZone = (ValueTimeTimeZone)value;
                final ValueTimeTimeZone valueTimeTimeZone2 = (ValueTimeTimeZone)value2;
                final BigDecimal value3 = BigDecimal.valueOf(valueTimeTimeZone.getNanos());
                final BigDecimal value4 = BigDecimal.valueOf(valueTimeTimeZone2.getNanos());
                final BigDecimal add = BigDecimal.valueOf(valueTimeTimeZone.getTimeZoneOffsetSeconds()).multiply(BigDecimal.ONE.subtract(bigDecimal)).add(BigDecimal.valueOf(valueTimeTimeZone2.getTimeZoneOffsetSeconds()).multiply(bigDecimal));
                int intValue = add.intValue();
                final BigDecimal value5 = BigDecimal.valueOf(intValue);
                BigDecimal bigDecimal2 = interpolateDecimal(value3, value4, bigDecimal);
                if (add.compareTo(value5) != 0) {
                    bigDecimal2 = bigDecimal2.add(add.subtract(value5).multiply(BigDecimal.valueOf(1000000000L)));
                }
                long longValue = bigDecimal2.longValue();
                if (longValue < 0L) {
                    longValue += 1000000000L;
                    ++intValue;
                }
                else if (longValue >= 86400000000000L) {
                    longValue -= 1000000000L;
                    --intValue;
                }
                return ValueTimeTimeZone.fromNanos(longValue, intValue);
            }
            case 17: {
                return ValueDate.fromDateValue(DateTimeUtils.dateValueFromAbsoluteDay(interpolateDecimal(BigDecimal.valueOf(DateTimeUtils.absoluteDayFromDateValue(((ValueDate)value).getDateValue())), BigDecimal.valueOf(DateTimeUtils.absoluteDayFromDateValue(((ValueDate)value2).getDateValue())), bigDecimal).longValue()));
            }
            case 20: {
                final ValueTimestamp valueTimestamp = (ValueTimestamp)value;
                final ValueTimestamp valueTimestamp2 = (ValueTimestamp)value2;
                final BigInteger[] divideAndRemainder = interpolateDecimal(timestampToDecimal(valueTimestamp.getDateValue(), valueTimestamp.getTimeNanos()), timestampToDecimal(valueTimestamp2.getDateValue(), valueTimestamp2.getTimeNanos()), bigDecimal).toBigInteger().divideAndRemainder(IntervalUtils.NANOS_PER_DAY_BI);
                long longValue2 = divideAndRemainder[0].longValue();
                long longValue3 = divideAndRemainder[1].longValue();
                if (longValue3 < 0L) {
                    longValue3 += 86400000000000L;
                    --longValue2;
                }
                return ValueTimestamp.fromDateValueAndNanos(DateTimeUtils.dateValueFromAbsoluteDay(longValue2), longValue3);
            }
            case 21: {
                final ValueTimestampTimeZone valueTimestampTimeZone = (ValueTimestampTimeZone)value;
                final ValueTimestampTimeZone valueTimestampTimeZone2 = (ValueTimestampTimeZone)value2;
                final BigDecimal timestampToDecimal = timestampToDecimal(valueTimestampTimeZone.getDateValue(), valueTimestampTimeZone.getTimeNanos());
                final BigDecimal timestampToDecimal2 = timestampToDecimal(valueTimestampTimeZone2.getDateValue(), valueTimestampTimeZone2.getTimeNanos());
                final BigDecimal add2 = BigDecimal.valueOf(valueTimestampTimeZone.getTimeZoneOffsetSeconds()).multiply(BigDecimal.ONE.subtract(bigDecimal)).add(BigDecimal.valueOf(valueTimestampTimeZone2.getTimeZoneOffsetSeconds()).multiply(bigDecimal));
                final int intValue2 = add2.intValue();
                final BigDecimal value6 = BigDecimal.valueOf(intValue2);
                BigDecimal bigDecimal3 = interpolateDecimal(timestampToDecimal, timestampToDecimal2, bigDecimal);
                if (add2.compareTo(value6) != 0) {
                    bigDecimal3 = bigDecimal3.add(add2.subtract(value6).multiply(BigDecimal.valueOf(1000000000L)));
                }
                final BigInteger[] divideAndRemainder2 = bigDecimal3.toBigInteger().divideAndRemainder(IntervalUtils.NANOS_PER_DAY_BI);
                long longValue4 = divideAndRemainder2[0].longValue();
                long longValue5 = divideAndRemainder2[1].longValue();
                if (longValue5 < 0L) {
                    longValue5 += 86400000000000L;
                    --longValue4;
                }
                return ValueTimestampTimeZone.fromDateValueAndNanos(DateTimeUtils.dateValueFromAbsoluteDay(longValue4), longValue5, intValue2);
            }
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34: {
                return IntervalUtils.intervalFromAbsolute(IntervalQualifier.valueOf(n - 22), interpolateDecimal(new BigDecimal(IntervalUtils.intervalToAbsolute((ValueInterval)value)), new BigDecimal(IntervalUtils.intervalToAbsolute((ValueInterval)value2)), bigDecimal).toBigInteger());
            }
            default: {
                return (bigDecimal.compareTo(Percentile.HALF) > 0) ? value2 : value;
            }
        }
    }
    
    private static BigDecimal timestampToDecimal(final long n, final long val) {
        return new BigDecimal(BigInteger.valueOf(DateTimeUtils.absoluteDayFromDateValue(n)).multiply(IntervalUtils.NANOS_PER_DAY_BI).add(BigInteger.valueOf(val)));
    }
    
    private static BigDecimal interpolateDecimal(final BigDecimal bigDecimal, final BigDecimal bigDecimal2, final BigDecimal bigDecimal3) {
        return bigDecimal.multiply(BigDecimal.ONE.subtract(bigDecimal3)).add(bigDecimal2.multiply(bigDecimal3));
    }
    
    private Percentile() {
    }
    
    static {
        HALF = BigDecimal.valueOf(0.5);
    }
}
