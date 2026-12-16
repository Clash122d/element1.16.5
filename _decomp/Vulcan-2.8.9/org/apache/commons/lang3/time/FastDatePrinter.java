// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.commons.lang3.time;

import java.util.concurrent.ConcurrentHashMap;
import java.io.ObjectInputStream;
import java.io.IOException;
import org.apache.commons.lang3.exception.ExceptionUtils;
import java.util.Calendar;
import java.util.Date;
import java.text.FieldPosition;
import java.util.ArrayList;
import java.text.DateFormatSymbols;
import java.util.List;
import org.apache.commons.lang3.LocaleUtils;
import java.util.concurrent.ConcurrentMap;
import java.util.Locale;
import java.util.TimeZone;
import java.io.Serializable;

public class FastDatePrinter implements DatePrinter, Serializable
{
    private static final Rule[] EMPTY_RULE_ARRAY;
    private static final long serialVersionUID = 1L;
    public static final int FULL = 0;
    public static final int LONG = 1;
    public static final int MEDIUM = 2;
    public static final int SHORT = 3;
    private final String mPattern;
    private final TimeZone mTimeZone;
    private final Locale mLocale;
    private transient Rule[] mRules;
    private transient int mMaxLengthEstimate;
    private static final int MAX_DIGITS = 10;
    private static final ConcurrentMap<TimeZoneDisplayKey, String> cTimeZoneDisplayCache;
    
    protected FastDatePrinter(final String mPattern, final TimeZone mTimeZone, final Locale locale) {
        this.mPattern = mPattern;
        this.mTimeZone = mTimeZone;
        this.mLocale = LocaleUtils.toLocale(locale);
        this.init();
    }
    
    private void init() {
        this.mRules = this.parsePattern().toArray(FastDatePrinter.EMPTY_RULE_ARRAY);
        int mMaxLengthEstimate = 0;
        int length = this.mRules.length;
        while (--length >= 0) {
            mMaxLengthEstimate += this.mRules[length].estimateLength();
        }
        this.mMaxLengthEstimate = mMaxLengthEstimate;
    }
    
    protected List<Rule> parsePattern() {
        final DateFormatSymbols dateFormatSymbols = new DateFormatSymbols(this.mLocale);
        final ArrayList list = new ArrayList();
        final String[] eras = dateFormatSymbols.getEras();
        final String[] months = dateFormatSymbols.getMonths();
        final String[] shortMonths = dateFormatSymbols.getShortMonths();
        final String[] weekdays = dateFormatSymbols.getWeekdays();
        final String[] shortWeekdays = dateFormatSymbols.getShortWeekdays();
        final String[] amPmStrings = dateFormatSymbols.getAmPmStrings();
        final int length = this.mPattern.length();
        final int[] array = { 0 };
        for (int i = 0; i < length; ++i) {
            array[0] = i;
            final String token = this.parseToken(this.mPattern, array);
            i = array[0];
            final int length2 = token.length();
            if (length2 == 0) {
                break;
            }
            final char char1 = token.charAt(0);
            Rule rule = null;
            switch (char1) {
                case 71: {
                    rule = new TextField(0, eras);
                    break;
                }
                case 89:
                case 121: {
                    if (length2 == 2) {
                        rule = TwoDigitYearField.INSTANCE;
                    }
                    else {
                        rule = this.selectNumberRule(1, Math.max(length2, 4));
                    }
                    if (char1 == 'Y') {
                        rule = new WeekYear((NumberRule)rule);
                        break;
                    }
                    break;
                }
                case 77: {
                    if (length2 >= 4) {
                        rule = new TextField(2, months);
                        break;
                    }
                    if (length2 == 3) {
                        rule = new TextField(2, shortMonths);
                        break;
                    }
                    if (length2 == 2) {
                        rule = TwoDigitMonthField.INSTANCE;
                        break;
                    }
                    rule = UnpaddedMonthField.INSTANCE;
                    break;
                }
                case 100: {
                    rule = this.selectNumberRule(5, length2);
                    break;
                }
                case 104: {
                    rule = new TwelveHourField(this.selectNumberRule(10, length2));
                    break;
                }
                case 72: {
                    rule = this.selectNumberRule(11, length2);
                    break;
                }
                case 109: {
                    rule = this.selectNumberRule(12, length2);
                    break;
                }
                case 115: {
                    rule = this.selectNumberRule(13, length2);
                    break;
                }
                case 83: {
                    rule = this.selectNumberRule(14, length2);
                    break;
                }
                case 69: {
                    rule = new TextField(7, (length2 < 4) ? shortWeekdays : weekdays);
                    break;
                }
                case 117: {
                    rule = new DayInWeekField(this.selectNumberRule(7, length2));
                    break;
                }
                case 68: {
                    rule = this.selectNumberRule(6, length2);
                    break;
                }
                case 70: {
                    rule = this.selectNumberRule(8, length2);
                    break;
                }
                case 119: {
                    rule = this.selectNumberRule(3, length2);
                    break;
                }
                case 87: {
                    rule = this.selectNumberRule(4, length2);
                    break;
                }
                case 97: {
                    rule = new TextField(9, amPmStrings);
                    break;
                }
                case 107: {
                    rule = new TwentyFourHourField(this.selectNumberRule(11, length2));
                    break;
                }
                case 75: {
                    rule = this.selectNumberRule(10, length2);
                    break;
                }
                case 88: {
                    rule = Iso8601_Rule.getRule(length2);
                    break;
                }
                case 122: {
                    if (length2 >= 4) {
                        rule = new TimeZoneNameRule(this.mTimeZone, this.mLocale, 1);
                        break;
                    }
                    rule = new TimeZoneNameRule(this.mTimeZone, this.mLocale, 0);
                    break;
                }
                case 90: {
                    if (length2 == 1) {
                        rule = TimeZoneNumberRule.INSTANCE_NO_COLON;
                        break;
                    }
                    if (length2 == 2) {
                        rule = Iso8601_Rule.ISO8601_HOURS_COLON_MINUTES;
                        break;
                    }
                    rule = TimeZoneNumberRule.INSTANCE_COLON;
                    break;
                }
                case 39: {
                    final String substring = token.substring(1);
                    if (substring.length() == 1) {
                        rule = new CharacterLiteral(substring.charAt(0));
                        break;
                    }
                    rule = new StringLiteral(substring);
                    break;
                }
                default: {
                    throw new IllegalArgumentException("Illegal pattern component: " + token);
                }
            }
            list.add(rule);
        }
        return list;
    }
    
    protected String parseToken(final String s, final int[] array) {
        final StringBuilder sb = new StringBuilder();
        int i = array[0];
        final int length = s.length();
        final char char1 = s.charAt(i);
        if ((char1 >= 'A' && char1 <= 'Z') || (char1 >= 'a' && char1 <= 'z')) {
            sb.append(char1);
            while (i + 1 < length && s.charAt(i + 1) == char1) {
                sb.append(char1);
                ++i;
            }
        }
        else {
            sb.append('\'');
            boolean b = false;
            while (i < length) {
                final char char2 = s.charAt(i);
                if (char2 == '\'') {
                    if (i + 1 < length && s.charAt(i + 1) == '\'') {
                        ++i;
                        sb.append(char2);
                    }
                    else {
                        b = !b;
                    }
                }
                else {
                    if (!b && ((char2 >= 'A' && char2 <= 'Z') || (char2 >= 'a' && char2 <= 'z'))) {
                        --i;
                        break;
                    }
                    sb.append(char2);
                }
                ++i;
            }
        }
        array[0] = i;
        return sb.toString();
    }
    
    protected NumberRule selectNumberRule(final int n, final int n2) {
        switch (n2) {
            case 1: {
                return new UnpaddedNumberField(n);
            }
            case 2: {
                return new TwoDigitNumberField(n);
            }
            default: {
                return new PaddedNumberField(n, n2);
            }
        }
    }
    
    @Deprecated
    @Override
    public StringBuffer format(final Object o, final StringBuffer sb, final FieldPosition fieldPosition) {
        if (o instanceof Date) {
            return this.format((Date)o, sb);
        }
        if (o instanceof Calendar) {
            return this.format((Calendar)o, sb);
        }
        if (o instanceof Long) {
            return this.format((long)o, sb);
        }
        throw new IllegalArgumentException("Unknown class: " + ((o == null) ? "<null>" : o.getClass().getName()));
    }
    
    String format(final Object o) {
        if (o instanceof Date) {
            return this.format((Date)o);
        }
        if (o instanceof Calendar) {
            return this.format((Calendar)o);
        }
        if (o instanceof Long) {
            return this.format((long)o);
        }
        throw new IllegalArgumentException("Unknown class: " + ((o == null) ? "<null>" : o.getClass().getName()));
    }
    
    @Override
    public String format(final long timeInMillis) {
        final Calendar calendar = this.newCalendar();
        calendar.setTimeInMillis(timeInMillis);
        return this.applyRulesToString(calendar);
    }
    
    private String applyRulesToString(final Calendar calendar) {
        return this.applyRules(calendar, new StringBuilder(this.mMaxLengthEstimate)).toString();
    }
    
    private Calendar newCalendar() {
        return Calendar.getInstance(this.mTimeZone, this.mLocale);
    }
    
    @Override
    public String format(final Date time) {
        final Calendar calendar = this.newCalendar();
        calendar.setTime(time);
        return this.applyRulesToString(calendar);
    }
    
    @Override
    public String format(final Calendar calendar) {
        return this.format(calendar, new StringBuilder(this.mMaxLengthEstimate)).toString();
    }
    
    @Override
    public StringBuffer format(final long timeInMillis, final StringBuffer sb) {
        final Calendar calendar = this.newCalendar();
        calendar.setTimeInMillis(timeInMillis);
        return this.applyRules(calendar, sb);
    }
    
    @Override
    public StringBuffer format(final Date time, final StringBuffer sb) {
        final Calendar calendar = this.newCalendar();
        calendar.setTime(time);
        return this.applyRules(calendar, sb);
    }
    
    @Override
    public StringBuffer format(final Calendar calendar, final StringBuffer sb) {
        return this.format(calendar.getTime(), sb);
    }
    
    @Override
    public <B extends Appendable> B format(final long timeInMillis, final B b) {
        final Calendar calendar = this.newCalendar();
        calendar.setTimeInMillis(timeInMillis);
        return this.applyRules(calendar, b);
    }
    
    @Override
    public <B extends Appendable> B format(final Date time, final B b) {
        final Calendar calendar = this.newCalendar();
        calendar.setTime(time);
        return this.applyRules(calendar, b);
    }
    
    @Override
    public <B extends Appendable> B format(Calendar calendar, final B b) {
        if (!calendar.getTimeZone().equals(this.mTimeZone)) {
            calendar = (Calendar)calendar.clone();
            calendar.setTimeZone(this.mTimeZone);
        }
        return (B)this.applyRules(calendar, (Appendable)b);
    }
    
    @Deprecated
    protected StringBuffer applyRules(final Calendar calendar, final StringBuffer sb) {
        return this.applyRules(calendar, sb);
    }
    
    private <B extends Appendable> B applyRules(final Calendar calendar, final B b) {
        try {
            final Rule[] mRules = this.mRules;
            for (int length = mRules.length, i = 0; i < length; ++i) {
                mRules[i].appendTo(b, calendar);
            }
        }
        catch (final IOException ex) {
            ExceptionUtils.rethrow(ex);
        }
        return b;
    }
    
    @Override
    public String getPattern() {
        return this.mPattern;
    }
    
    @Override
    public TimeZone getTimeZone() {
        return this.mTimeZone;
    }
    
    @Override
    public Locale getLocale() {
        return this.mLocale;
    }
    
    public int getMaxLengthEstimate() {
        return this.mMaxLengthEstimate;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (!(o instanceof FastDatePrinter)) {
            return false;
        }
        final FastDatePrinter fastDatePrinter = (FastDatePrinter)o;
        return this.mPattern.equals(fastDatePrinter.mPattern) && this.mTimeZone.equals(fastDatePrinter.mTimeZone) && this.mLocale.equals(fastDatePrinter.mLocale);
    }
    
    @Override
    public int hashCode() {
        return this.mPattern.hashCode() + 13 * (this.mTimeZone.hashCode() + 13 * this.mLocale.hashCode());
    }
    
    @Override
    public String toString() {
        return "FastDatePrinter[" + this.mPattern + "," + this.mLocale + "," + this.mTimeZone.getID() + "]";
    }
    
    private void readObject(final ObjectInputStream objectInputStream) {
        objectInputStream.defaultReadObject();
        this.init();
    }
    
    private static void appendDigits(final Appendable appendable, final int n) {
        appendable.append((char)(n / 10 + 48));
        appendable.append((char)(n % 10 + 48));
    }
    
    private static void appendFullDigits(final Appendable appendable, int i, int n) {
        if (i < 10000) {
            int n2 = 4;
            if (i < 1000) {
                --n2;
                if (i < 100) {
                    --n2;
                    if (i < 10) {
                        --n2;
                    }
                }
            }
            for (int j = n - n2; j > 0; --j) {
                appendable.append('0');
            }
            switch (n2) {
                case 4: {
                    appendable.append((char)(i / 1000 + 48));
                    i %= 1000;
                }
                case 3:
                    Label_0152: {
                        if (i >= 100) {
                            appendable.append((char)(i / 100 + 48));
                            i %= 100;
                            break Label_0152;
                        }
                        appendable.append('0');
                        break Label_0152;
                    }
                case 2:
                    Label_0190: {
                        if (i >= 10) {
                            appendable.append((char)(i / 10 + 48));
                            i %= 10;
                            break Label_0190;
                        }
                        appendable.append('0');
                        break Label_0190;
                    }
                case 1: {
                    appendable.append((char)(i + 48));
                    break;
                }
            }
        }
        else {
            final char[] array = new char[10];
            int k = 0;
            while (i != 0) {
                array[k++] = (char)(i % 10 + 48);
                i /= 10;
            }
            while (k < n) {
                appendable.append('0');
                --n;
            }
            while (--k >= 0) {
                appendable.append(array[k]);
            }
        }
    }
    
    static String getTimeZoneDisplay(final TimeZone timeZone, final boolean daylight, final int style, final Locale locale) {
        final TimeZoneDisplayKey timeZoneDisplayKey = new TimeZoneDisplayKey(timeZone, daylight, style, locale);
        String displayName = FastDatePrinter.cTimeZoneDisplayCache.get(timeZoneDisplayKey);
        if (displayName == null) {
            displayName = timeZone.getDisplayName(daylight, style, locale);
            final String s = FastDatePrinter.cTimeZoneDisplayCache.putIfAbsent(timeZoneDisplayKey, displayName);
            if (s != null) {
                displayName = s;
            }
        }
        return displayName;
    }
    
    static {
        EMPTY_RULE_ARRAY = new Rule[0];
        cTimeZoneDisplayCache = new ConcurrentHashMap<TimeZoneDisplayKey, String>(7);
    }
    
    private static class CharacterLiteral implements Rule
    {
        private final char mValue;
        
        CharacterLiteral(final char mValue) {
            this.mValue = mValue;
        }
        
        @Override
        public int estimateLength() {
            return 1;
        }
        
        @Override
        public void appendTo(final Appendable appendable, final Calendar calendar) {
            appendable.append(this.mValue);
        }
    }
    
    private static class StringLiteral implements Rule
    {
        private final String mValue;
        
        StringLiteral(final String mValue) {
            this.mValue = mValue;
        }
        
        @Override
        public int estimateLength() {
            return this.mValue.length();
        }
        
        @Override
        public void appendTo(final Appendable appendable, final Calendar calendar) {
            appendable.append(this.mValue);
        }
    }
    
    private static class TextField implements Rule
    {
        private final int mField;
        private final String[] mValues;
        
        TextField(final int mField, final String[] mValues) {
            this.mField = mField;
            this.mValues = mValues;
        }
        
        @Override
        public int estimateLength() {
            int n = 0;
            int length = this.mValues.length;
            while (--length >= 0) {
                final int length2 = this.mValues[length].length();
                if (length2 > n) {
                    n = length2;
                }
            }
            return n;
        }
        
        @Override
        public void appendTo(final Appendable appendable, final Calendar calendar) {
            appendable.append(this.mValues[calendar.get(this.mField)]);
        }
    }
    
    private static class UnpaddedNumberField implements NumberRule
    {
        private final int mField;
        
        UnpaddedNumberField(final int mField) {
            this.mField = mField;
        }
        
        @Override
        public int estimateLength() {
            return 4;
        }
        
        @Override
        public void appendTo(final Appendable appendable, final Calendar calendar) {
            this.appendTo(appendable, calendar.get(this.mField));
        }
        
        @Override
        public final void appendTo(final Appendable appendable, final int n) {
            if (n < 10) {
                appendable.append((char)(n + 48));
            }
            else if (n < 100) {
                appendDigits(appendable, n);
            }
            else {
                appendFullDigits(appendable, n, 1);
            }
        }
    }
    
    private static class UnpaddedMonthField implements NumberRule
    {
        static final UnpaddedMonthField INSTANCE;
        
        UnpaddedMonthField() {
        }
        
        @Override
        public int estimateLength() {
            return 2;
        }
        
        @Override
        public void appendTo(final Appendable appendable, final Calendar calendar) {
            this.appendTo(appendable, calendar.get(2) + 1);
        }
        
        @Override
        public final void appendTo(final Appendable appendable, final int n) {
            if (n < 10) {
                appendable.append((char)(n + 48));
            }
            else {
                appendDigits(appendable, n);
            }
        }
        
        static {
            INSTANCE = new UnpaddedMonthField();
        }
    }
    
    private static class PaddedNumberField implements NumberRule
    {
        private final int mField;
        private final int mSize;
        
        PaddedNumberField(final int mField, final int mSize) {
            if (mSize < 3) {
                throw new IllegalArgumentException();
            }
            this.mField = mField;
            this.mSize = mSize;
        }
        
        @Override
        public int estimateLength() {
            return this.mSize;
        }
        
        @Override
        public void appendTo(final Appendable appendable, final Calendar calendar) {
            this.appendTo(appendable, calendar.get(this.mField));
        }
        
        @Override
        public final void appendTo(final Appendable appendable, final int n) {
            appendFullDigits(appendable, n, this.mSize);
        }
    }
    
    private static class TwoDigitNumberField implements NumberRule
    {
        private final int mField;
        
        TwoDigitNumberField(final int mField) {
            this.mField = mField;
        }
        
        @Override
        public int estimateLength() {
            return 2;
        }
        
        @Override
        public void appendTo(final Appendable appendable, final Calendar calendar) {
            this.appendTo(appendable, calendar.get(this.mField));
        }
        
        @Override
        public final void appendTo(final Appendable appendable, final int n) {
            if (n < 100) {
                appendDigits(appendable, n);
            }
            else {
                appendFullDigits(appendable, n, 2);
            }
        }
    }
    
    private static class TwoDigitYearField implements NumberRule
    {
        static final TwoDigitYearField INSTANCE;
        
        TwoDigitYearField() {
        }
        
        @Override
        public int estimateLength() {
            return 2;
        }
        
        @Override
        public void appendTo(final Appendable appendable, final Calendar calendar) {
            this.appendTo(appendable, calendar.get(1) % 100);
        }
        
        @Override
        public final void appendTo(final Appendable appendable, final int n) {
            appendDigits(appendable, n % 100);
        }
        
        static {
            INSTANCE = new TwoDigitYearField();
        }
    }
    
    private static class TwoDigitMonthField implements NumberRule
    {
        static final TwoDigitMonthField INSTANCE;
        
        TwoDigitMonthField() {
        }
        
        @Override
        public int estimateLength() {
            return 2;
        }
        
        @Override
        public void appendTo(final Appendable appendable, final Calendar calendar) {
            this.appendTo(appendable, calendar.get(2) + 1);
        }
        
        @Override
        public final void appendTo(final Appendable appendable, final int n) {
            appendDigits(appendable, n);
        }
        
        static {
            INSTANCE = new TwoDigitMonthField();
        }
    }
    
    private static class TwelveHourField implements NumberRule
    {
        private final NumberRule mRule;
        
        TwelveHourField(final NumberRule mRule) {
            this.mRule = mRule;
        }
        
        @Override
        public int estimateLength() {
            return this.mRule.estimateLength();
        }
        
        @Override
        public void appendTo(final Appendable appendable, final Calendar calendar) {
            int value = calendar.get(10);
            if (value == 0) {
                value = calendar.getLeastMaximum(10) + 1;
            }
            this.mRule.appendTo(appendable, value);
        }
        
        @Override
        public void appendTo(final Appendable appendable, final int n) {
            this.mRule.appendTo(appendable, n);
        }
    }
    
    private static class TwentyFourHourField implements NumberRule
    {
        private final NumberRule mRule;
        
        TwentyFourHourField(final NumberRule mRule) {
            this.mRule = mRule;
        }
        
        @Override
        public int estimateLength() {
            return this.mRule.estimateLength();
        }
        
        @Override
        public void appendTo(final Appendable appendable, final Calendar calendar) {
            int value = calendar.get(11);
            if (value == 0) {
                value = calendar.getMaximum(11) + 1;
            }
            this.mRule.appendTo(appendable, value);
        }
        
        @Override
        public void appendTo(final Appendable appendable, final int n) {
            this.mRule.appendTo(appendable, n);
        }
    }
    
    private static class DayInWeekField implements NumberRule
    {
        private final NumberRule mRule;
        
        DayInWeekField(final NumberRule mRule) {
            this.mRule = mRule;
        }
        
        @Override
        public int estimateLength() {
            return this.mRule.estimateLength();
        }
        
        @Override
        public void appendTo(final Appendable appendable, final Calendar calendar) {
            final int value = calendar.get(7);
            this.mRule.appendTo(appendable, (value == 1) ? 7 : (value - 1));
        }
        
        @Override
        public void appendTo(final Appendable appendable, final int n) {
            this.mRule.appendTo(appendable, n);
        }
    }
    
    private static class WeekYear implements NumberRule
    {
        private final NumberRule mRule;
        
        WeekYear(final NumberRule mRule) {
            this.mRule = mRule;
        }
        
        @Override
        public int estimateLength() {
            return this.mRule.estimateLength();
        }
        
        @Override
        public void appendTo(final Appendable appendable, final Calendar calendar) {
            this.mRule.appendTo(appendable, calendar.getWeekYear());
        }
        
        @Override
        public void appendTo(final Appendable appendable, final int n) {
            this.mRule.appendTo(appendable, n);
        }
    }
    
    private static class TimeZoneNameRule implements Rule
    {
        private final Locale mLocale;
        private final int mStyle;
        private final String mStandard;
        private final String mDaylight;
        
        TimeZoneNameRule(final TimeZone timeZone, final Locale locale, final int mStyle) {
            this.mLocale = LocaleUtils.toLocale(locale);
            this.mStyle = mStyle;
            this.mStandard = FastDatePrinter.getTimeZoneDisplay(timeZone, false, mStyle, locale);
            this.mDaylight = FastDatePrinter.getTimeZoneDisplay(timeZone, true, mStyle, locale);
        }
        
        @Override
        public int estimateLength() {
            return Math.max(this.mStandard.length(), this.mDaylight.length());
        }
        
        @Override
        public void appendTo(final Appendable appendable, final Calendar calendar) {
            final TimeZone timeZone = calendar.getTimeZone();
            if (calendar.get(16) == 0) {
                appendable.append(FastDatePrinter.getTimeZoneDisplay(timeZone, false, this.mStyle, this.mLocale));
            }
            else {
                appendable.append(FastDatePrinter.getTimeZoneDisplay(timeZone, true, this.mStyle, this.mLocale));
            }
        }
    }
    
    private static class TimeZoneNumberRule implements Rule
    {
        static final TimeZoneNumberRule INSTANCE_COLON;
        static final TimeZoneNumberRule INSTANCE_NO_COLON;
        final boolean mColon;
        
        TimeZoneNumberRule(final boolean mColon) {
            this.mColon = mColon;
        }
        
        @Override
        public int estimateLength() {
            return 5;
        }
        
        @Override
        public void appendTo(final Appendable appendable, final Calendar calendar) {
            int n = calendar.get(15) + calendar.get(16);
            if (n < 0) {
                appendable.append('-');
                n = -n;
            }
            else {
                appendable.append('+');
            }
            final int n2 = n / 3600000;
            appendDigits(appendable, n2);
            if (this.mColon) {
                appendable.append(':');
            }
            appendDigits(appendable, n / 60000 - 60 * n2);
        }
        
        static {
            INSTANCE_COLON = new TimeZoneNumberRule(true);
            INSTANCE_NO_COLON = new TimeZoneNumberRule(false);
        }
    }
    
    private static class Iso8601_Rule implements Rule
    {
        static final Iso8601_Rule ISO8601_HOURS;
        static final Iso8601_Rule ISO8601_HOURS_MINUTES;
        static final Iso8601_Rule ISO8601_HOURS_COLON_MINUTES;
        final int length;
        
        static Iso8601_Rule getRule(final int n) {
            switch (n) {
                case 1: {
                    return Iso8601_Rule.ISO8601_HOURS;
                }
                case 2: {
                    return Iso8601_Rule.ISO8601_HOURS_MINUTES;
                }
                case 3: {
                    return Iso8601_Rule.ISO8601_HOURS_COLON_MINUTES;
                }
                default: {
                    throw new IllegalArgumentException("invalid number of X");
                }
            }
        }
        
        Iso8601_Rule(final int length) {
            this.length = length;
        }
        
        @Override
        public int estimateLength() {
            return this.length;
        }
        
        @Override
        public void appendTo(final Appendable appendable, final Calendar calendar) {
            int n = calendar.get(15) + calendar.get(16);
            if (n == 0) {
                appendable.append("Z");
                return;
            }
            if (n < 0) {
                appendable.append('-');
                n = -n;
            }
            else {
                appendable.append('+');
            }
            final int n2 = n / 3600000;
            appendDigits(appendable, n2);
            if (this.length < 5) {
                return;
            }
            if (this.length == 6) {
                appendable.append(':');
            }
            appendDigits(appendable, n / 60000 - 60 * n2);
        }
        
        static {
            ISO8601_HOURS = new Iso8601_Rule(3);
            ISO8601_HOURS_MINUTES = new Iso8601_Rule(5);
            ISO8601_HOURS_COLON_MINUTES = new Iso8601_Rule(6);
        }
    }
    
    private static class TimeZoneDisplayKey
    {
        private final TimeZone mTimeZone;
        private final int mStyle;
        private final Locale mLocale;
        
        TimeZoneDisplayKey(final TimeZone mTimeZone, final boolean b, final int mStyle, final Locale locale) {
            this.mTimeZone = mTimeZone;
            if (b) {
                this.mStyle = (mStyle | Integer.MIN_VALUE);
            }
            else {
                this.mStyle = mStyle;
            }
            this.mLocale = LocaleUtils.toLocale(locale);
        }
        
        @Override
        public int hashCode() {
            return (this.mStyle * 31 + this.mLocale.hashCode()) * 31 + this.mTimeZone.hashCode();
        }
        
        @Override
        public boolean equals(final Object o) {
            if (this == o) {
                return true;
            }
            if (o instanceof TimeZoneDisplayKey) {
                final TimeZoneDisplayKey timeZoneDisplayKey = (TimeZoneDisplayKey)o;
                return this.mTimeZone.equals(timeZoneDisplayKey.mTimeZone) && this.mStyle == timeZoneDisplayKey.mStyle && this.mLocale.equals(timeZoneDisplayKey.mLocale);
            }
            return false;
        }
    }
    
    private interface Rule
    {
        int estimateLength();
        
        void appendTo(final Appendable p0, final Calendar p1) throws IOException;
    }
    
    private interface NumberRule extends Rule
    {
        void appendTo(final Appendable p0, final int p1) throws IOException;
    }
}
