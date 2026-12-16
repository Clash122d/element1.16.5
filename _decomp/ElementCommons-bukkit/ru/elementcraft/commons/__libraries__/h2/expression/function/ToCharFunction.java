// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.expression.function;

import ru.elementcraft.commons.__libraries__.h2.expression.TypedValueExpression;
import ru.elementcraft.commons.__libraries__.h2.value.ValueVarchar;
import ru.elementcraft.commons.__libraries__.h2.expression.Expression;
import java.text.DecimalFormat;
import ru.elementcraft.commons.__libraries__.h2.util.TimeZoneProvider;
import ru.elementcraft.commons.__libraries__.h2.engine.CastDataProvider;
import ru.elementcraft.commons.__libraries__.h2.value.TypeInfo;
import ru.elementcraft.commons.__libraries__.h2.value.ValueTimestamp;
import ru.elementcraft.commons.__libraries__.h2.value.ValueTimeTimeZone;
import ru.elementcraft.commons.__libraries__.h2.util.DateTimeUtils;
import ru.elementcraft.commons.__libraries__.h2.value.ValueTimestampTimeZone;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import java.text.DateFormatSymbols;
import java.util.Arrays;
import java.util.Locale;
import java.util.Currency;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import java.math.RoundingMode;
import java.text.DecimalFormatSymbols;
import ru.elementcraft.commons.__libraries__.h2.util.StringUtils;
import java.math.BigDecimal;

public final class ToCharFunction extends FunctionN
{
    public static final int JULIAN_EPOCH = -2440588;
    private static final int[] ROMAN_VALUES;
    private static final String[] ROMAN_NUMERALS;
    public static final int MONTHS = 0;
    public static final int SHORT_MONTHS = 1;
    public static final int WEEKDAYS = 2;
    public static final int SHORT_WEEKDAYS = 3;
    static final int AM_PM = 4;
    private static volatile String[][] NAMES;
    
    public static String toChar(BigDecimal bigDecimal, String s, final String s2) {
        final String s3 = (s != null) ? StringUtils.toUpperEnglish(s) : null;
        if (s3 == null || s3.equals("TM") || s3.equals("TM9")) {
            final String plainString = bigDecimal.toPlainString();
            return plainString.startsWith("0.") ? plainString.substring(1) : plainString;
        }
        if (s3.equals("TME")) {
            final int a = bigDecimal.precision() - bigDecimal.scale() - 1;
            bigDecimal = bigDecimal.movePointLeft(a);
            return bigDecimal.toPlainString() + "E" + (char)((a < 0) ? 45 : 43) + ((Math.abs(a) < 10) ? "0" : "") + Math.abs(a);
        }
        if (s3.equals("RN")) {
            final boolean startsWith = s.startsWith("r");
            final String pad = StringUtils.pad(toRomanNumeral(bigDecimal.intValue()), 15, " ", false);
            return startsWith ? pad.toLowerCase() : pad;
        }
        if (s3.equals("FMRN")) {
            final boolean b = s.charAt(2) == 'r';
            final String romanNumeral = toRomanNumeral(bigDecimal.intValue());
            return b ? romanNumeral.toLowerCase() : romanNumeral;
        }
        if (s3.endsWith("X")) {
            return toHex(bigDecimal, s);
        }
        final String s4 = s;
        final DecimalFormatSymbols instance = DecimalFormatSymbols.getInstance();
        final char groupingSeparator = instance.getGroupingSeparator();
        final char decimalSeparator = instance.getDecimalSeparator();
        final boolean startsWith2 = s3.startsWith("S");
        if (startsWith2) {
            s = s.substring(1);
        }
        final boolean endsWith = s3.endsWith("S");
        if (endsWith) {
            s = s.substring(0, s.length() - 1);
        }
        final boolean endsWith2 = s3.endsWith("MI");
        if (endsWith2) {
            s = s.substring(0, s.length() - 2);
        }
        final boolean endsWith3 = s3.endsWith("PR");
        if (endsWith3) {
            s = s.substring(0, s.length() - 2);
        }
        final int index = s3.indexOf(86);
        if (index >= 0) {
            int n = 0;
            for (int i = index + 1; i < s.length(); ++i) {
                final char char1 = s.charAt(i);
                if (char1 == '0' || char1 == '9') {
                    ++n;
                }
            }
            bigDecimal = bigDecimal.movePointRight(n);
            s = s.substring(0, index) + s.substring(index + 1);
        }
        Integer value;
        if (s.endsWith("EEEE")) {
            value = bigDecimal.precision() - bigDecimal.scale() - 1;
            bigDecimal = bigDecimal.movePointLeft(value);
            s = s.substring(0, s.length() - 4);
        }
        else {
            value = null;
        }
        int n2 = 1;
        final boolean b2 = !s3.startsWith("FM");
        if (!b2) {
            s = s.substring(2);
        }
        s = s.replaceAll("[Bb]", "");
        final int decimalSeparator2 = findDecimalSeparator(s);
        final int calculateScale = calculateScale(s, decimalSeparator2);
        final int scale = bigDecimal.scale();
        if (calculateScale < scale) {
            bigDecimal = bigDecimal.setScale(calculateScale, RoundingMode.HALF_UP);
        }
        else if (scale < 0) {
            bigDecimal = bigDecimal.setScale(0);
        }
        for (int index2 = s.indexOf(48); index2 >= 0 && index2 < decimalSeparator2; ++index2) {
            if (s.charAt(index2) == '9') {
                s = s.substring(0, index2) + "0" + s.substring(index2 + 1);
            }
        }
        final StringBuilder sb = new StringBuilder();
        final String string = ((bigDecimal.abs().compareTo(BigDecimal.ONE) < 0) ? zeroesAfterDecimalSeparator(bigDecimal) : "") + bigDecimal.unscaledValue().abs().toString();
        int j = decimalSeparator2 - 1;
        int index3 = string.length() - bigDecimal.scale() - 1;
        while (j >= 0) {
            final char char2 = s.charAt(j);
            ++n2;
            if (char2 == '9' || char2 == '0') {
                if (index3 >= 0) {
                    sb.insert(0, string.charAt(index3));
                    --index3;
                }
                else if (char2 == '0' && value == null) {
                    sb.insert(0, '0');
                }
            }
            else if (char2 == ',') {
                if (index3 >= 0 || (j > 0 && s.charAt(j - 1) == '0')) {
                    sb.insert(0, char2);
                }
            }
            else if (char2 == 'G' || char2 == 'g') {
                if (index3 >= 0 || (j > 0 && s.charAt(j - 1) == '0')) {
                    sb.insert(0, groupingSeparator);
                }
            }
            else if (char2 == 'C' || char2 == 'c') {
                sb.insert(0, getCurrency().getCurrencyCode());
                n2 += 6;
            }
            else if (char2 == 'L' || char2 == 'l' || char2 == 'U' || char2 == 'u') {
                sb.insert(0, getCurrency().getSymbol());
                n2 += 9;
            }
            else {
                if (char2 != '$') {
                    throw DbException.get(90010, s4);
                }
                sb.insert(0, getCurrency().getSymbol());
            }
            --j;
        }
        if (index3 >= 0) {
            return StringUtils.pad("", s.length() + 1, "#", true);
        }
        if (decimalSeparator2 < s.length()) {
            ++n2;
            final char char3 = s.charAt(decimalSeparator2);
            if (char3 == 'd' || char3 == 'D') {
                sb.append(decimalSeparator);
            }
            else {
                sb.append(char3);
            }
            int k = decimalSeparator2 + 1;
            int index4 = string.length() - bigDecimal.scale();
            while (k < s.length()) {
                final char char4 = s.charAt(k);
                ++n2;
                if (char4 != '9' && char4 != '0') {
                    throw DbException.get(90010, s4);
                }
                if (index4 < string.length()) {
                    sb.append(string.charAt(index4));
                    ++index4;
                }
                else if (char4 == '0' || b2) {
                    sb.append('0');
                }
                ++k;
            }
        }
        addSign(sb, bigDecimal.signum(), startsWith2, endsWith, endsWith2, endsWith3, b2);
        if (value != null) {
            sb.append('E');
            sb.append((value < 0) ? '-' : '+');
            sb.append((Math.abs(value) < 10) ? "0" : "");
            sb.append(Math.abs(value));
        }
        if (b2) {
            if (value != null) {
                sb.insert(0, ' ');
            }
            else {
                while (sb.length() < n2) {
                    sb.insert(0, ' ');
                }
            }
        }
        return sb.toString();
    }
    
    private static Currency getCurrency() {
        final Locale default1 = Locale.getDefault();
        return Currency.getInstance((default1.getCountry().length() == 2) ? default1 : Locale.US);
    }
    
    private static String zeroesAfterDecimalSeparator(final BigDecimal bigDecimal) {
        final String plainString = bigDecimal.toPlainString();
        final int index = plainString.indexOf(46);
        if (index < 0) {
            return "";
        }
        int i = index + 1;
        boolean b = true;
        int length;
        for (length = plainString.length(); i < length; ++i) {
            if (plainString.charAt(i) != '0') {
                b = false;
                break;
            }
        }
        final char[] array = new char[b ? (length - index - 1) : (i - 1 - index)];
        Arrays.fill(array, '0');
        return String.valueOf(array);
    }
    
    private static void addSign(final StringBuilder sb, final int n, final boolean b, final boolean b2, final boolean b3, final boolean b4, final boolean b5) {
        if (b4) {
            if (n < 0) {
                sb.insert(0, '<');
                sb.append('>');
            }
            else if (b5) {
                sb.insert(0, ' ');
                sb.append(' ');
            }
        }
        else {
            String s;
            if (n == 0) {
                s = "";
            }
            else if (n < 0) {
                s = "-";
            }
            else if (b || b2) {
                s = "+";
            }
            else if (b5) {
                s = " ";
            }
            else {
                s = "";
            }
            if (b3 || b2) {
                sb.append(s);
            }
            else {
                sb.insert(0, s);
            }
        }
    }
    
    private static int findDecimalSeparator(final String s) {
        int n = s.indexOf(46);
        if (n == -1) {
            n = s.indexOf(68);
            if (n == -1) {
                n = s.indexOf(100);
                if (n == -1) {
                    n = s.length();
                }
            }
        }
        return n;
    }
    
    private static int calculateScale(final String s, final int n) {
        int n2 = 0;
        for (int i = n; i < s.length(); ++i) {
            final char char1 = s.charAt(i);
            if (char1 == '0' || char1 == '9') {
                ++n2;
            }
        }
        return n2;
    }
    
    private static String toRomanNumeral(int i) {
        final StringBuilder sb = new StringBuilder();
        for (int j = 0; j < ToCharFunction.ROMAN_VALUES.length; ++j) {
            final int n = ToCharFunction.ROMAN_VALUES[j];
            final String str = ToCharFunction.ROMAN_NUMERALS[j];
            while (i >= n) {
                sb.append(str);
                i -= n;
            }
        }
        return sb.toString();
    }
    
    private static String toHex(final BigDecimal bigDecimal, final String s) {
        final boolean b = !StringUtils.toUpperEnglish(s).startsWith("FM");
        final boolean b2 = !s.contains("x");
        final boolean startsWith = s.startsWith("0");
        int n = 0;
        for (int i = 0; i < s.length(); ++i) {
            final char char1 = s.charAt(i);
            if (char1 == '0' || char1 == 'X' || char1 == 'x') {
                ++n;
            }
        }
        String s2 = Integer.toHexString(bigDecimal.setScale(0, RoundingMode.HALF_UP).intValue());
        if (n < s2.length()) {
            s2 = StringUtils.pad("", n + 1, "#", true);
        }
        else {
            if (b2) {
                s2 = StringUtils.toUpperEnglish(s2);
            }
            if (startsWith) {
                s2 = StringUtils.pad(s2, n, "0", false);
            }
            if (b) {
                s2 = StringUtils.pad(s2, s.length() + 1, " ", false);
            }
        }
        return s2;
    }
    
    public static String[] getDateNames(final int n) {
        String[][] names = ToCharFunction.NAMES;
        if (names == null) {
            names = new String[5][];
            final DateFormatSymbols instance = DateFormatSymbols.getInstance();
            names[0] = instance.getMonths();
            final String[] shortMonths = instance.getShortMonths();
            for (int i = 0; i < 12; ++i) {
                final String s = shortMonths[i];
                if (s.endsWith(".")) {
                    shortMonths[i] = s.substring(0, s.length() - 1);
                }
            }
            names[1] = shortMonths;
            names[2] = instance.getWeekdays();
            names[3] = instance.getShortWeekdays();
            names[4] = instance.getAmPmStrings();
            ToCharFunction.NAMES = names;
        }
        return names[n];
    }
    
    public static void clearNames() {
        ToCharFunction.NAMES = null;
    }
    
    private static String getTimeZone(final SessionLocal sessionLocal, final Value value, final boolean b) {
        if (value instanceof ValueTimestampTimeZone) {
            return DateTimeUtils.timeZoneNameFromOffsetSeconds(((ValueTimestampTimeZone)value).getTimeZoneOffsetSeconds());
        }
        if (value instanceof ValueTimeTimeZone) {
            return DateTimeUtils.timeZoneNameFromOffsetSeconds(((ValueTimeTimeZone)value).getTimeZoneOffsetSeconds());
        }
        final TimeZoneProvider currentTimeZone = sessionLocal.currentTimeZone();
        if (b) {
            final ValueTimestamp valueTimestamp = (ValueTimestamp)value.convertTo(TypeInfo.TYPE_TIMESTAMP, sessionLocal);
            return currentTimeZone.getShortId(currentTimeZone.getEpochSecondsFromLocal(valueTimestamp.getDateValue(), valueTimestamp.getTimeNanos()));
        }
        return currentTimeZone.getId();
    }
    
    public static String toCharDateTime(final SessionLocal sessionLocal, final Value value, String s, final String s2) {
        final long[] dateAndTimeFromValue = DateTimeUtils.dateAndTimeFromValue(value, sessionLocal);
        final long n = dateAndTimeFromValue[0];
        final long n2 = dateAndTimeFromValue[1];
        final int yearFromDateValue = DateTimeUtils.yearFromDateValue(n);
        final int monthFromDateValue = DateTimeUtils.monthFromDateValue(n);
        final int dayFromDateValue = DateTimeUtils.dayFromDateValue(n);
        final int abs = Math.abs(yearFromDateValue);
        final int n3 = (int)(n2 / 1000000000L);
        final int n4 = (int)(n2 - n3 * 1000000000);
        final int n5 = n3 / 60;
        final int n6 = n3 - n5 * 60;
        final int n7 = n5 / 60;
        final int n8 = n5 - n7 * 60;
        final int i = (n7 + 11) % 12 + 1;
        final boolean b = n7 < 12;
        if (s == null) {
            s = "DD-MON-YY HH.MI.SS.FF PM";
        }
        final StringBuilder sb = new StringBuilder();
        boolean b2 = true;
        int j = 0;
        while (j < s.length()) {
            final Capitalization contains;
            if ((contains = containsAt(s, j, "A.D.", "B.C.")) != null) {
                sb.append(contains.apply((yearFromDateValue > 0) ? "A.D." : "B.C."));
                j += 4;
            }
            else {
                final Capitalization contains2;
                if ((contains2 = containsAt(s, j, "AD", "BC")) != null) {
                    sb.append(contains2.apply((yearFromDateValue > 0) ? "AD" : "BC"));
                    j += 2;
                }
                else {
                    final Capitalization contains3;
                    if ((contains3 = containsAt(s, j, "A.M.", "P.M.")) != null) {
                        sb.append(contains3.apply(b ? "A.M." : "P.M."));
                        j += 4;
                    }
                    else {
                        final Capitalization contains4;
                        if ((contains4 = containsAt(s, j, "AM", "PM")) != null) {
                            sb.append(contains4.apply(b ? "AM" : "PM"));
                            j += 2;
                        }
                        else if (containsAt(s, j, "DL") != null) {
                            sb.append(getDateNames(2)[DateTimeUtils.getSundayDayOfWeek(n)]).append(", ").append(getDateNames(0)[monthFromDateValue - 1]).append(' ').append(dayFromDateValue).append(", ");
                            StringUtils.appendZeroPadded(sb, 4, abs);
                            j += 2;
                        }
                        else if (containsAt(s, j, "DS") != null) {
                            StringUtils.appendTwoDigits(sb, monthFromDateValue).append('/');
                            StringUtils.appendTwoDigits(sb, dayFromDateValue).append('/');
                            StringUtils.appendZeroPadded(sb, 4, abs);
                            j += 2;
                        }
                        else if (containsAt(s, j, "TS") != null) {
                            sb.append(i).append(':');
                            StringUtils.appendTwoDigits(sb, n8).append(':');
                            StringUtils.appendTwoDigits(sb, n6).append(' ').append(getDateNames(4)[!b]);
                            j += 2;
                        }
                        else if (containsAt(s, j, "DDD") != null) {
                            sb.append(DateTimeUtils.getDayOfYear(n));
                            j += 3;
                        }
                        else if (containsAt(s, j, "DD") != null) {
                            StringUtils.appendTwoDigits(sb, dayFromDateValue);
                            j += 2;
                        }
                        else {
                            final Capitalization contains5;
                            if ((contains5 = containsAt(s, j, "DY")) != null) {
                                sb.append(contains5.apply(getDateNames(3)[DateTimeUtils.getSundayDayOfWeek(n)]));
                                j += 2;
                            }
                            else {
                                final Capitalization contains6;
                                if ((contains6 = containsAt(s, j, "DAY")) != null) {
                                    String pad = getDateNames(2)[DateTimeUtils.getSundayDayOfWeek(n)];
                                    if (b2) {
                                        pad = StringUtils.pad(pad, "Wednesday".length(), " ", true);
                                    }
                                    sb.append(contains6.apply(pad));
                                    j += 3;
                                }
                                else if (containsAt(s, j, "D") != null) {
                                    sb.append(DateTimeUtils.getSundayDayOfWeek(n));
                                    ++j;
                                }
                                else if (containsAt(s, j, "J") != null) {
                                    sb.append(DateTimeUtils.absoluteDayFromDateValue(n) + 2440588L);
                                    ++j;
                                }
                                else if (containsAt(s, j, "HH24") != null) {
                                    StringUtils.appendTwoDigits(sb, n7);
                                    j += 4;
                                }
                                else if (containsAt(s, j, "HH12") != null) {
                                    StringUtils.appendTwoDigits(sb, i);
                                    j += 4;
                                }
                                else if (containsAt(s, j, "HH") != null) {
                                    StringUtils.appendTwoDigits(sb, i);
                                    j += 2;
                                }
                                else if (containsAt(s, j, "MI") != null) {
                                    StringUtils.appendTwoDigits(sb, n8);
                                    j += 2;
                                }
                                else if (containsAt(s, j, "SSSSS") != null) {
                                    sb.append((int)(n2 / 1000000000L));
                                    j += 5;
                                }
                                else if (containsAt(s, j, "SS") != null) {
                                    StringUtils.appendTwoDigits(sb, n6);
                                    j += 2;
                                }
                                else if (containsAt(s, j, "FF1", "FF2", "FF3", "FF4", "FF5", "FF6", "FF7", "FF8", "FF9") != null) {
                                    final int n9 = s.charAt(j + 2) - '0';
                                    StringUtils.appendZeroPadded(sb, n9, (int)(n4 * Math.pow(10.0, n9 - 9)));
                                    j += 3;
                                }
                                else if (containsAt(s, j, "FF") != null) {
                                    StringUtils.appendZeroPadded(sb, 9, n4);
                                    j += 2;
                                }
                                else if (containsAt(s, j, "TZR") != null) {
                                    sb.append(getTimeZone(sessionLocal, value, false));
                                    j += 3;
                                }
                                else if (containsAt(s, j, "TZD") != null) {
                                    sb.append(getTimeZone(sessionLocal, value, true));
                                    j += 3;
                                }
                                else if (containsAt(s, j, "TZH") != null) {
                                    final int dateTime = DateTimeFunction.extractDateTime(sessionLocal, value, 6);
                                    sb.append((char)((dateTime < 0) ? 45 : 43));
                                    StringUtils.appendTwoDigits(sb, Math.abs(dateTime));
                                    j += 3;
                                }
                                else if (containsAt(s, j, "TZM") != null) {
                                    StringUtils.appendTwoDigits(sb, Math.abs(DateTimeFunction.extractDateTime(sessionLocal, value, 7)));
                                    j += 3;
                                }
                                else if (containsAt(s, j, "WW") != null) {
                                    StringUtils.appendTwoDigits(sb, (DateTimeUtils.getDayOfYear(n) - 1) / 7 + 1);
                                    j += 2;
                                }
                                else if (containsAt(s, j, "IW") != null) {
                                    StringUtils.appendTwoDigits(sb, DateTimeUtils.getIsoWeekOfYear(n));
                                    j += 2;
                                }
                                else if (containsAt(s, j, "W") != null) {
                                    sb.append((dayFromDateValue - 1) / 7 + 1);
                                    ++j;
                                }
                                else if (containsAt(s, j, "Y,YYY") != null) {
                                    sb.append(new DecimalFormat("#,###").format(abs));
                                    j += 5;
                                }
                                else if (containsAt(s, j, "SYYYY") != null) {
                                    if (yearFromDateValue < 0) {
                                        sb.append('-');
                                    }
                                    StringUtils.appendZeroPadded(sb, 4, abs);
                                    j += 5;
                                }
                                else if (containsAt(s, j, "YYYY", "RRRR") != null) {
                                    StringUtils.appendZeroPadded(sb, 4, abs);
                                    j += 4;
                                }
                                else if (containsAt(s, j, "IYYY") != null) {
                                    StringUtils.appendZeroPadded(sb, 4, Math.abs(DateTimeUtils.getIsoWeekYear(n)));
                                    j += 4;
                                }
                                else if (containsAt(s, j, "YYY") != null) {
                                    StringUtils.appendZeroPadded(sb, 3, abs % 1000);
                                    j += 3;
                                }
                                else if (containsAt(s, j, "IYY") != null) {
                                    StringUtils.appendZeroPadded(sb, 3, Math.abs(DateTimeUtils.getIsoWeekYear(n)) % 1000);
                                    j += 3;
                                }
                                else if (containsAt(s, j, "YY", "RR") != null) {
                                    StringUtils.appendTwoDigits(sb, abs % 100);
                                    j += 2;
                                }
                                else if (containsAt(s, j, "IY") != null) {
                                    StringUtils.appendTwoDigits(sb, Math.abs(DateTimeUtils.getIsoWeekYear(n)) % 100);
                                    j += 2;
                                }
                                else if (containsAt(s, j, "Y") != null) {
                                    sb.append(abs % 10);
                                    ++j;
                                }
                                else if (containsAt(s, j, "I") != null) {
                                    sb.append(Math.abs(DateTimeUtils.getIsoWeekYear(n)) % 10);
                                    ++j;
                                }
                                else {
                                    final Capitalization contains7;
                                    if ((contains7 = containsAt(s, j, "MONTH")) != null) {
                                        String pad2 = getDateNames(0)[monthFromDateValue - 1];
                                        if (b2) {
                                            pad2 = StringUtils.pad(pad2, "September".length(), " ", true);
                                        }
                                        sb.append(contains7.apply(pad2));
                                        j += 5;
                                    }
                                    else {
                                        final Capitalization contains8;
                                        if ((contains8 = containsAt(s, j, "MON")) != null) {
                                            sb.append(contains8.apply(getDateNames(1)[monthFromDateValue - 1]));
                                            j += 3;
                                        }
                                        else if (containsAt(s, j, "MM") != null) {
                                            StringUtils.appendTwoDigits(sb, monthFromDateValue);
                                            j += 2;
                                        }
                                        else {
                                            final Capitalization contains9;
                                            if ((contains9 = containsAt(s, j, "RM")) != null) {
                                                sb.append(contains9.apply(toRomanNumeral(monthFromDateValue)));
                                                j += 2;
                                            }
                                            else if (containsAt(s, j, "Q") != null) {
                                                sb.append(1 + (monthFromDateValue - 1) / 3);
                                                ++j;
                                            }
                                            else if (containsAt(s, j, "X") != null) {
                                                sb.append(DecimalFormatSymbols.getInstance().getDecimalSeparator());
                                                ++j;
                                            }
                                            else if (containsAt(s, j, "FM") != null) {
                                                b2 = !b2;
                                                j += 2;
                                            }
                                            else if (containsAt(s, j, "FX") != null) {
                                                j += 2;
                                            }
                                            else if (containsAt(s, j, "\"") != null) {
                                                for (++j; j < s.length(); ++j) {
                                                    final char char1 = s.charAt(j);
                                                    if (char1 == '\"') {
                                                        ++j;
                                                        break;
                                                    }
                                                    sb.append(char1);
                                                }
                                            }
                                            else {
                                                if (s.charAt(j) != '-' && s.charAt(j) != '/' && s.charAt(j) != ',' && s.charAt(j) != '.' && s.charAt(j) != ';' && s.charAt(j) != ':' && s.charAt(j) != ' ') {
                                                    throw DbException.get(90010, s);
                                                }
                                                sb.append(s.charAt(j));
                                                ++j;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return sb.toString();
    }
    
    private static Capitalization containsAt(final String s, final int n, final String... array) {
        for (final String s2 : array) {
            if (n + s2.length() <= s.length()) {
                boolean b = true;
                Boolean value = null;
                Boolean value2 = null;
                for (int j = 0; j < s2.length(); ++j) {
                    final char char1 = s.charAt(n + j);
                    final char char2 = s2.charAt(j);
                    if (char1 != char2 && Character.toUpperCase(char1) != Character.toUpperCase(char2)) {
                        b = false;
                        break;
                    }
                    if (Character.isLetter(char1)) {
                        if (value == null) {
                            value = Character.isUpperCase(char1);
                        }
                        else if (value2 == null) {
                            value2 = Character.isUpperCase(char1);
                        }
                    }
                }
                if (b) {
                    return Capitalization.toCapitalization(value, value2);
                }
            }
        }
        return null;
    }
    
    public ToCharFunction(final Expression expression, final Expression expression2, final Expression expression3) {
        super((expression2 == null) ? new Expression[] { expression } : ((expression3 == null) ? new Expression[] { expression, expression2 } : new Expression[] { expression, expression2, expression3 }));
    }
    
    public Value getValue(final SessionLocal sessionLocal, Value value, final Value value2, final Value value3) {
        switch (value.getValueType()) {
            case 17:
            case 18:
            case 20:
            case 21: {
                value = ValueVarchar.get(toCharDateTime(sessionLocal, value, (value2 == null) ? null : value2.getString(), (value3 == null) ? null : value3.getString()), sessionLocal);
                break;
            }
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15: {
                value = ValueVarchar.get(toChar(value.getBigDecimal(), (value2 == null) ? null : value2.getString(), (value3 == null) ? null : value3.getString()), sessionLocal);
                break;
            }
            default: {
                value = ValueVarchar.get(value.getString(), sessionLocal);
                break;
            }
        }
        return value;
    }
    
    @Override
    public Expression optimize(final SessionLocal sessionLocal) {
        final boolean optimizeArguments = this.optimizeArguments(sessionLocal, true);
        this.type = TypeInfo.TYPE_VARCHAR;
        if (optimizeArguments) {
            return TypedValueExpression.getTypedIfNull(this.getValue(sessionLocal), this.type);
        }
        return this;
    }
    
    @Override
    public String getName() {
        return "TO_CHAR";
    }
    
    static {
        ROMAN_VALUES = new int[] { 1000, 900, 500, 400, 100, 90, 50, 40, 10, 9, 5, 4, 1 };
        ROMAN_NUMERALS = new String[] { "M", "CM", "D", "CD", "C", "XC", "L", "XL", "X", "IX", "V", "IV", "I" };
    }
    
    public enum Capitalization
    {
        UPPERCASE, 
        LOWERCASE, 
        CAPITALIZE;
        
        static Capitalization toCapitalization(final Boolean b, final Boolean b2) {
            if (b == null) {
                return Capitalization.CAPITALIZE;
            }
            if (b2 == null) {
                return b ? Capitalization.UPPERCASE : Capitalization.LOWERCASE;
            }
            if (b) {
                return b2 ? Capitalization.UPPERCASE : Capitalization.CAPITALIZE;
            }
            return Capitalization.LOWERCASE;
        }
        
        public String apply(final String s) {
            if (s == null || s.isEmpty()) {
                return s;
            }
            switch (this) {
                case UPPERCASE: {
                    return StringUtils.toUpperEnglish(s);
                }
                case LOWERCASE: {
                    return StringUtils.toLowerEnglish(s);
                }
                case CAPITALIZE: {
                    return Character.toUpperCase(s.charAt(0)) + ((s.length() > 1) ? StringUtils.toLowerEnglish(s).substring(1) : "");
                }
                default: {
                    throw new IllegalArgumentException("Unknown capitalization strategy: " + this);
                }
            }
        }
    }
}
