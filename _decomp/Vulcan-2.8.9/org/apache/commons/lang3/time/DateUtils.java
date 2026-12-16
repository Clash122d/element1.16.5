// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.commons.lang3.time;

import java.util.NoSuchElementException;
import org.apache.commons.lang3.Validate;
import java.util.concurrent.TimeUnit;
import java.util.Iterator;
import java.text.ParseException;
import java.text.ParsePosition;
import org.apache.commons.lang3.LocaleUtils;
import java.util.TimeZone;
import java.util.Locale;
import java.util.Calendar;
import java.util.Date;

public class DateUtils
{
    public static final long MILLIS_PER_SECOND = 1000L;
    public static final long MILLIS_PER_MINUTE = 60000L;
    public static final long MILLIS_PER_HOUR = 3600000L;
    public static final long MILLIS_PER_DAY = 86400000L;
    public static final int SEMI_MONTH = 1001;
    private static final int[][] fields;
    public static final int RANGE_WEEK_SUNDAY = 1;
    public static final int RANGE_WEEK_MONDAY = 2;
    public static final int RANGE_WEEK_RELATIVE = 3;
    public static final int RANGE_WEEK_CENTER = 4;
    public static final int RANGE_MONTH_SUNDAY = 5;
    public static final int RANGE_MONTH_MONDAY = 6;
    
    public static boolean isSameDay(final Date time, final Date time2) {
        if (time == null || time2 == null) {
            throw nullDateIllegalArgumentException();
        }
        final Calendar instance = Calendar.getInstance();
        instance.setTime(time);
        final Calendar instance2 = Calendar.getInstance();
        instance2.setTime(time2);
        return isSameDay(instance, instance2);
    }
    
    public static boolean isSameDay(final Calendar calendar, final Calendar calendar2) {
        if (calendar == null || calendar2 == null) {
            throw nullDateIllegalArgumentException();
        }
        return calendar.get(0) == calendar2.get(0) && calendar.get(1) == calendar2.get(1) && calendar.get(6) == calendar2.get(6);
    }
    
    public static boolean isSameInstant(final Date date, final Date date2) {
        if (date == null || date2 == null) {
            throw nullDateIllegalArgumentException();
        }
        return date.getTime() == date2.getTime();
    }
    
    public static boolean isSameInstant(final Calendar calendar, final Calendar calendar2) {
        if (calendar == null || calendar2 == null) {
            throw nullDateIllegalArgumentException();
        }
        return calendar.getTime().getTime() == calendar2.getTime().getTime();
    }
    
    public static boolean isSameLocalTime(final Calendar calendar, final Calendar calendar2) {
        if (calendar == null || calendar2 == null) {
            throw nullDateIllegalArgumentException();
        }
        return calendar.get(14) == calendar2.get(14) && calendar.get(13) == calendar2.get(13) && calendar.get(12) == calendar2.get(12) && calendar.get(11) == calendar2.get(11) && calendar.get(6) == calendar2.get(6) && calendar.get(1) == calendar2.get(1) && calendar.get(0) == calendar2.get(0) && calendar.getClass() == calendar2.getClass();
    }
    
    public static Date parseDate(final String s, final String... array) {
        return parseDate(s, (Locale)null, array);
    }
    
    public static Date parseDate(final String s, final Locale locale, final String... array) {
        return parseDateWithLeniency(s, locale, array, true);
    }
    
    public static Date parseDateStrictly(final String s, final String... array) {
        return parseDateStrictly(s, (Locale)null, array);
    }
    
    public static Date parseDateStrictly(final String s, final Locale locale, final String... array) {
        return parseDateWithLeniency(s, locale, array, false);
    }
    
    private static Date parseDateWithLeniency(final String str, final Locale locale, final String[] array, final boolean lenient) {
        if (str == null || array == null) {
            throw new IllegalArgumentException("Date and Patterns must not be null");
        }
        final TimeZone default1 = TimeZone.getDefault();
        final Locale locale2 = LocaleUtils.toLocale(locale);
        final ParsePosition parsePosition = new ParsePosition(0);
        final Calendar instance = Calendar.getInstance(default1, locale2);
        instance.setLenient(lenient);
        for (int length = array.length, i = 0; i < length; ++i) {
            final FastDateParser fastDateParser = new FastDateParser(array[i], default1, locale2);
            instance.clear();
            try {
                if (fastDateParser.parse(str, parsePosition, instance) && parsePosition.getIndex() == str.length()) {
                    return instance.getTime();
                }
            }
            catch (final IllegalArgumentException ex) {}
            parsePosition.setIndex(0);
        }
        throw new ParseException("Unable to parse the date: " + str, -1);
    }
    
    public static Date addYears(final Date date, final int n) {
        return add(date, 1, n);
    }
    
    public static Date addMonths(final Date date, final int n) {
        return add(date, 2, n);
    }
    
    public static Date addWeeks(final Date date, final int n) {
        return add(date, 3, n);
    }
    
    public static Date addDays(final Date date, final int n) {
        return add(date, 5, n);
    }
    
    public static Date addHours(final Date date, final int n) {
        return add(date, 11, n);
    }
    
    public static Date addMinutes(final Date date, final int n) {
        return add(date, 12, n);
    }
    
    public static Date addSeconds(final Date date, final int n) {
        return add(date, 13, n);
    }
    
    public static Date addMilliseconds(final Date date, final int n) {
        return add(date, 14, n);
    }
    
    private static Date add(final Date time, final int n, final int n2) {
        validateDateNotNull(time);
        final Calendar instance = Calendar.getInstance();
        instance.setTime(time);
        instance.add(n, n2);
        return instance.getTime();
    }
    
    public static Date setYears(final Date date, final int n) {
        return set(date, 1, n);
    }
    
    public static Date setMonths(final Date date, final int n) {
        return set(date, 2, n);
    }
    
    public static Date setDays(final Date date, final int n) {
        return set(date, 5, n);
    }
    
    public static Date setHours(final Date date, final int n) {
        return set(date, 11, n);
    }
    
    public static Date setMinutes(final Date date, final int n) {
        return set(date, 12, n);
    }
    
    public static Date setSeconds(final Date date, final int n) {
        return set(date, 13, n);
    }
    
    public static Date setMilliseconds(final Date date, final int n) {
        return set(date, 14, n);
    }
    
    private static Date set(final Date time, final int field, final int value) {
        validateDateNotNull(time);
        final Calendar instance = Calendar.getInstance();
        instance.setLenient(false);
        instance.setTime(time);
        instance.set(field, value);
        return instance.getTime();
    }
    
    public static Calendar toCalendar(final Date time) {
        final Calendar instance = Calendar.getInstance();
        instance.setTime(time);
        return instance;
    }
    
    public static Calendar toCalendar(final Date time, final TimeZone zone) {
        final Calendar instance = Calendar.getInstance(zone);
        instance.setTime(time);
        return instance;
    }
    
    public static Date round(final Date time, final int n) {
        validateDateNotNull(time);
        final Calendar instance = Calendar.getInstance();
        instance.setTime(time);
        modify(instance, n, ModifyType.ROUND);
        return instance.getTime();
    }
    
    public static Calendar round(final Calendar calendar, final int n) {
        if (calendar == null) {
            throw nullDateIllegalArgumentException();
        }
        final Calendar calendar2 = (Calendar)calendar.clone();
        modify(calendar2, n, ModifyType.ROUND);
        return calendar2;
    }
    
    private static IllegalArgumentException nullDateIllegalArgumentException() {
        return new IllegalArgumentException("The date must not be null");
    }
    
    public static Date round(final Object obj, final int n) {
        if (obj == null) {
            throw nullDateIllegalArgumentException();
        }
        if (obj instanceof Date) {
            return round((Date)obj, n);
        }
        if (obj instanceof Calendar) {
            return round((Calendar)obj, n).getTime();
        }
        throw new ClassCastException("Could not round " + obj);
    }
    
    public static Date truncate(final Date time, final int n) {
        validateDateNotNull(time);
        final Calendar instance = Calendar.getInstance();
        instance.setTime(time);
        modify(instance, n, ModifyType.TRUNCATE);
        return instance.getTime();
    }
    
    public static Calendar truncate(final Calendar calendar, final int n) {
        if (calendar == null) {
            throw nullDateIllegalArgumentException();
        }
        final Calendar calendar2 = (Calendar)calendar.clone();
        modify(calendar2, n, ModifyType.TRUNCATE);
        return calendar2;
    }
    
    public static Date truncate(final Object obj, final int n) {
        if (obj == null) {
            throw nullDateIllegalArgumentException();
        }
        if (obj instanceof Date) {
            return truncate((Date)obj, n);
        }
        if (obj instanceof Calendar) {
            return truncate((Calendar)obj, n).getTime();
        }
        throw new ClassCastException("Could not truncate " + obj);
    }
    
    public static Date ceiling(final Date time, final int n) {
        validateDateNotNull(time);
        final Calendar instance = Calendar.getInstance();
        instance.setTime(time);
        modify(instance, n, ModifyType.CEILING);
        return instance.getTime();
    }
    
    public static Calendar ceiling(final Calendar calendar, final int n) {
        if (calendar == null) {
            throw nullDateIllegalArgumentException();
        }
        final Calendar calendar2 = (Calendar)calendar.clone();
        modify(calendar2, n, ModifyType.CEILING);
        return calendar2;
    }
    
    public static Date ceiling(final Object o, final int n) {
        if (o == null) {
            throw nullDateIllegalArgumentException();
        }
        if (o instanceof Date) {
            return ceiling((Date)o, n);
        }
        if (o instanceof Calendar) {
            return ceiling((Calendar)o, n).getTime();
        }
        throw new ClassCastException("Could not find ceiling of for type: " + o.getClass());
    }
    
    private static void modify(final Calendar calendar, final int i, final ModifyType modifyType) {
        if (calendar.get(1) > 280000000) {
            throw new ArithmeticException("Calendar value too large for accurate calculations");
        }
        if (i == 14) {
            return;
        }
        final Date time = calendar.getTime();
        long time2 = time.getTime();
        int n = 0;
        final int value = calendar.get(14);
        if (ModifyType.TRUNCATE == modifyType || value < 500) {
            time2 -= value;
        }
        if (i == 13) {
            n = 1;
        }
        final int value2 = calendar.get(13);
        if (n == 0 && (ModifyType.TRUNCATE == modifyType || value2 < 30)) {
            time2 -= value2 * 1000L;
        }
        if (i == 12) {
            n = 1;
        }
        final int value3 = calendar.get(12);
        if (n == 0 && (ModifyType.TRUNCATE == modifyType || value3 < 30)) {
            time2 -= value3 * 60000L;
        }
        if (time.getTime() != time2) {
            time.setTime(time2);
            calendar.setTime(time);
        }
        boolean b = false;
        for (final int[] array2 : DateUtils.fields) {
            final int[] array = array2;
            for (int length2 = array2.length, k = 0; k < length2; ++k) {
                if (array2[k] == i) {
                    if (modifyType == ModifyType.CEILING || (modifyType == ModifyType.ROUND && b)) {
                        if (i == 1001) {
                            if (calendar.get(5) == 1) {
                                calendar.add(5, 15);
                            }
                            else {
                                calendar.add(5, -15);
                                calendar.add(2, 1);
                            }
                        }
                        else if (i == 9) {
                            if (calendar.get(11) == 0) {
                                calendar.add(11, 12);
                            }
                            else {
                                calendar.add(11, -12);
                                calendar.add(5, 1);
                            }
                        }
                        else {
                            calendar.add(array[0], 1);
                        }
                    }
                    return;
                }
            }
            int value4 = 0;
            boolean b2 = false;
            switch (i) {
                case 1001: {
                    if (array[0] == 5) {
                        value4 = calendar.get(5) - 1;
                        if (value4 >= 15) {
                            value4 -= 15;
                        }
                        b = (value4 > 7);
                        b2 = true;
                        break;
                    }
                    break;
                }
                case 9: {
                    if (array[0] == 11) {
                        value4 = calendar.get(11);
                        if (value4 >= 12) {
                            value4 -= 12;
                        }
                        b = (value4 >= 6);
                        b2 = true;
                        break;
                    }
                    break;
                }
            }
            if (!b2) {
                final int actualMinimum = calendar.getActualMinimum(array[0]);
                final int actualMaximum = calendar.getActualMaximum(array[0]);
                value4 = calendar.get(array[0]) - actualMinimum;
                b = (value4 > (actualMaximum - actualMinimum) / 2);
            }
            if (value4 != 0) {
                calendar.set(array[0], calendar.get(array[0]) - value4);
            }
        }
        throw new IllegalArgumentException("The field " + i + " is not supported");
    }
    
    public static Iterator<Calendar> iterator(final Date time, final int n) {
        validateDateNotNull(time);
        final Calendar instance = Calendar.getInstance();
        instance.setTime(time);
        return iterator(instance, n);
    }
    
    public static Iterator<Calendar> iterator(final Calendar calendar, final int i) {
        if (calendar == null) {
            throw nullDateIllegalArgumentException();
        }
        int value = 1;
        int n = 7;
        Calendar calendar2 = null;
        Calendar truncate = null;
        Label_0233: {
            switch (i) {
                case 5:
                case 6: {
                    calendar2 = truncate(calendar, 2);
                    truncate = (Calendar)calendar2.clone();
                    truncate.add(2, 1);
                    truncate.add(5, -1);
                    if (i == 6) {
                        value = 2;
                        n = 1;
                        break;
                    }
                    break;
                }
                case 1:
                case 2:
                case 3:
                case 4: {
                    calendar2 = truncate(calendar, 5);
                    truncate = truncate(calendar, 5);
                    switch (i) {
                        case 1: {
                            break Label_0233;
                        }
                        case 2: {
                            value = 2;
                            n = 1;
                            break Label_0233;
                        }
                        case 3: {
                            value = calendar.get(7);
                            n = value - 1;
                            break Label_0233;
                        }
                        case 4: {
                            value = calendar.get(7) - 3;
                            n = calendar.get(7) + 3;
                            break Label_0233;
                        }
                        default: {
                            break Label_0233;
                        }
                    }
                    break;
                }
                default: {
                    throw new IllegalArgumentException("The range style " + i + " is not valid.");
                }
            }
        }
        if (value < 1) {
            value += 7;
        }
        if (value > 7) {
            value -= 7;
        }
        if (n < 1) {
            n += 7;
        }
        if (n > 7) {
            n -= 7;
        }
        while (calendar2.get(7) != value) {
            calendar2.add(5, -1);
        }
        while (truncate.get(7) != n) {
            truncate.add(5, 1);
        }
        return new DateIterator(calendar2, truncate);
    }
    
    public static Iterator<?> iterator(final Object obj, final int n) {
        if (obj == null) {
            throw nullDateIllegalArgumentException();
        }
        if (obj instanceof Date) {
            return iterator((Date)obj, n);
        }
        if (obj instanceof Calendar) {
            return iterator((Calendar)obj, n);
        }
        throw new ClassCastException("Could not iterate based on " + obj);
    }
    
    public static long getFragmentInMilliseconds(final Date date, final int n) {
        return getFragment(date, n, TimeUnit.MILLISECONDS);
    }
    
    public static long getFragmentInSeconds(final Date date, final int n) {
        return getFragment(date, n, TimeUnit.SECONDS);
    }
    
    public static long getFragmentInMinutes(final Date date, final int n) {
        return getFragment(date, n, TimeUnit.MINUTES);
    }
    
    public static long getFragmentInHours(final Date date, final int n) {
        return getFragment(date, n, TimeUnit.HOURS);
    }
    
    public static long getFragmentInDays(final Date date, final int n) {
        return getFragment(date, n, TimeUnit.DAYS);
    }
    
    public static long getFragmentInMilliseconds(final Calendar calendar, final int n) {
        return getFragment(calendar, n, TimeUnit.MILLISECONDS);
    }
    
    public static long getFragmentInSeconds(final Calendar calendar, final int n) {
        return getFragment(calendar, n, TimeUnit.SECONDS);
    }
    
    public static long getFragmentInMinutes(final Calendar calendar, final int n) {
        return getFragment(calendar, n, TimeUnit.MINUTES);
    }
    
    public static long getFragmentInHours(final Calendar calendar, final int n) {
        return getFragment(calendar, n, TimeUnit.HOURS);
    }
    
    public static long getFragmentInDays(final Calendar calendar, final int n) {
        return getFragment(calendar, n, TimeUnit.DAYS);
    }
    
    private static long getFragment(final Date time, final int n, final TimeUnit timeUnit) {
        validateDateNotNull(time);
        final Calendar instance = Calendar.getInstance();
        instance.setTime(time);
        return getFragment(instance, n, timeUnit);
    }
    
    private static long getFragment(final Calendar calendar, final int i, final TimeUnit timeUnit) {
        if (calendar == null) {
            throw nullDateIllegalArgumentException();
        }
        long n = 0L;
        final int n2 = (timeUnit != TimeUnit.DAYS) ? 1 : 0;
        switch (i) {
            case 1: {
                n += timeUnit.convert(calendar.get(6) - n2, TimeUnit.DAYS);
                break;
            }
            case 2: {
                n += timeUnit.convert(calendar.get(5) - n2, TimeUnit.DAYS);
                break;
            }
        }
        switch (i) {
            case 1:
            case 2:
            case 5:
            case 6: {
                n += timeUnit.convert(calendar.get(11), TimeUnit.HOURS);
            }
            case 11: {
                n += timeUnit.convert(calendar.get(12), TimeUnit.MINUTES);
            }
            case 12: {
                n += timeUnit.convert(calendar.get(13), TimeUnit.SECONDS);
            }
            case 13: {
                n += timeUnit.convert(calendar.get(14), TimeUnit.MILLISECONDS);
                break;
            }
            case 14: {
                break;
            }
            default: {
                throw new IllegalArgumentException("The fragment " + i + " is not supported");
            }
        }
        return n;
    }
    
    public static boolean truncatedEquals(final Calendar calendar, final Calendar calendar2, final int n) {
        return truncatedCompareTo(calendar, calendar2, n) == 0;
    }
    
    public static boolean truncatedEquals(final Date date, final Date date2, final int n) {
        return truncatedCompareTo(date, date2, n) == 0;
    }
    
    public static int truncatedCompareTo(final Calendar calendar, final Calendar calendar2, final int n) {
        return truncate(calendar, n).compareTo(truncate(calendar2, n));
    }
    
    public static int truncatedCompareTo(final Date date, final Date date2, final int n) {
        return truncate(date, n).compareTo(truncate(date2, n));
    }
    
    private static void validateDateNotNull(final Date date) {
        Validate.notNull(date, "date", new Object[0]);
    }
    
    static {
        fields = new int[][] { { 14 }, { 13 }, { 12 }, { 11, 10 }, { 5, 5, 9 }, { 2, 1001 }, { 1 }, { 0 } };
    }
    
    private enum ModifyType
    {
        TRUNCATE, 
        ROUND, 
        CEILING;
    }
    
    static class DateIterator implements Iterator<Calendar>
    {
        private final Calendar endFinal;
        private final Calendar spot;
        
        DateIterator(final Calendar spot, final Calendar endFinal) {
            this.endFinal = endFinal;
            (this.spot = spot).add(5, -1);
        }
        
        @Override
        public boolean hasNext() {
            return this.spot.before(this.endFinal);
        }
        
        @Override
        public Calendar next() {
            if (this.spot.equals(this.endFinal)) {
                throw new NoSuchElementException();
            }
            this.spot.add(5, 1);
            return (Calendar)this.spot.clone();
        }
        
        @Override
        public void remove() {
            throw new UnsupportedOperationException();
        }
    }
}
