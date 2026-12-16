// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.mode;

import java.util.Collections;
import java.util.ArrayList;
import java.util.List;
import ru.elementcraft.commons.__libraries__.h2.util.TimeZoneProvider;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.h2.expression.function.ToCharFunction;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

final class ToDateTokenizer
{
    static final Pattern PATTERN_INLINE;
    static final Pattern PATTERN_NUMBER;
    static final Pattern PATTERN_FOUR_DIGITS;
    static final Pattern PATTERN_TWO_TO_FOUR_DIGITS;
    static final Pattern PATTERN_THREE_DIGITS;
    static final Pattern PATTERN_TWO_DIGITS;
    static final Pattern PATTERN_TWO_DIGITS_OR_LESS;
    static final Pattern PATTERN_ONE_DIGIT;
    static final Pattern PATTERN_FF;
    static final Pattern PATTERN_AM_PM;
    static final Pattern PATTERN_BC_AD;
    static final YearParslet PARSLET_YEAR;
    static final MonthParslet PARSLET_MONTH;
    static final DayParslet PARSLET_DAY;
    static final TimeParslet PARSLET_TIME;
    static final InlineParslet PARSLET_INLINE;
    
    static String matchStringOrThrow(final Pattern pattern, final ToDateParser toDateParser, final Enum<?> enum1) {
        final Matcher matcher = pattern.matcher(toDateParser.getInputStr());
        if (!matcher.find()) {
            throwException(toDateParser, String.format("Issue happened when parsing token '%s'", enum1.name()));
        }
        return matcher.group(1);
    }
    
    static String setByName(final ToDateParser toDateParser, final int n) {
        String s = null;
        final String inputStr = toDateParser.getInputStr();
        final String[] dateNames = ToCharFunction.getDateNames(n);
        for (int i = 0; i < dateNames.length; ++i) {
            final String s2 = dateNames[i];
            if (s2 != null) {
                if (s2.equalsIgnoreCase(inputStr.substring(0, s2.length()))) {
                    switch (n) {
                        case 0:
                        case 1: {
                            toDateParser.setMonth(i + 1);
                            break;
                        }
                        case 2:
                        case 3: {
                            break;
                        }
                        default: {
                            throw new IllegalArgumentException();
                        }
                    }
                    s = s2;
                    break;
                }
            }
        }
        if (s == null || s.isEmpty()) {
            throwException(toDateParser, String.format("Tried to parse one of '%s' but failed (may be an internal error?)", Arrays.toString(dateNames)));
        }
        return s;
    }
    
    static void throwException(final ToDateParser toDateParser, final String s) {
        throw DbException.get(90056, toDateParser.getFunctionName(), String.format(" %s. Details: %s", s, toDateParser));
    }
    
    private ToDateTokenizer() {
    }
    
    static {
        PATTERN_INLINE = Pattern.compile("(\"[^\"]*\")");
        PATTERN_NUMBER = Pattern.compile("^([+-]?[0-9]+)");
        PATTERN_FOUR_DIGITS = Pattern.compile("^([+-]?[0-9]{4})");
        PATTERN_TWO_TO_FOUR_DIGITS = Pattern.compile("^([+-]?[0-9]{2,4})");
        PATTERN_THREE_DIGITS = Pattern.compile("^([+-]?[0-9]{3})");
        PATTERN_TWO_DIGITS = Pattern.compile("^([+-]?[0-9]{2})");
        PATTERN_TWO_DIGITS_OR_LESS = Pattern.compile("^([+-]?[0-9][0-9]?)");
        PATTERN_ONE_DIGIT = Pattern.compile("^([+-]?[0-9])");
        PATTERN_FF = Pattern.compile("^(FF[0-9]?)", 2);
        PATTERN_AM_PM = Pattern.compile("^(AM|A\\.M\\.|PM|P\\.M\\.)", 2);
        PATTERN_BC_AD = Pattern.compile("^(BC|B\\.C\\.|AD|A\\.D\\.)", 2);
        PARSLET_YEAR = new YearParslet();
        PARSLET_MONTH = new MonthParslet();
        PARSLET_DAY = new DayParslet();
        PARSLET_TIME = new TimeParslet();
        PARSLET_INLINE = new InlineParslet();
    }
    
    static class YearParslet implements ToDateParslet
    {
        @Override
        public void parse(final ToDateParser toDateParser, final FormatTokenEnum formatTokenEnum, final String s) {
            String s2 = null;
            switch (formatTokenEnum) {
                case SYYYY:
                case YYYY: {
                    s2 = ToDateTokenizer.matchStringOrThrow(ToDateTokenizer.PATTERN_FOUR_DIGITS, toDateParser, formatTokenEnum);
                    final int int1 = Integer.parseInt(s2);
                    if (int1 == 0) {
                        ToDateTokenizer.throwException(toDateParser, "Year may not be zero");
                    }
                    toDateParser.setYear((int1 >= 0) ? int1 : (int1 + 1));
                    break;
                }
                case YYY: {
                    s2 = ToDateTokenizer.matchStringOrThrow(ToDateTokenizer.PATTERN_THREE_DIGITS, toDateParser, formatTokenEnum);
                    final int int2 = Integer.parseInt(s2);
                    if (int2 > 999) {
                        ToDateTokenizer.throwException(toDateParser, "Year may have only three digits with specified format");
                    }
                    final int n = int2 + toDateParser.getCurrentYear() / 1000 * 1000;
                    toDateParser.setYear((n >= 0) ? n : (n + 1));
                    break;
                }
                case RRRR: {
                    s2 = ToDateTokenizer.matchStringOrThrow(ToDateTokenizer.PATTERN_TWO_TO_FOUR_DIGITS, toDateParser, formatTokenEnum);
                    int int3 = Integer.parseInt(s2);
                    if (s2.length() < 4) {
                        if (int3 < 50) {
                            int3 += 2000;
                        }
                        else if (int3 < 100) {
                            int3 += 1900;
                        }
                    }
                    if (int3 == 0) {
                        ToDateTokenizer.throwException(toDateParser, "Year may not be zero");
                    }
                    toDateParser.setYear(int3);
                    break;
                }
                case RR: {
                    final int n2 = toDateParser.getCurrentYear() / 100;
                    s2 = ToDateTokenizer.matchStringOrThrow(ToDateTokenizer.PATTERN_TWO_DIGITS, toDateParser, formatTokenEnum);
                    toDateParser.setYear(Integer.parseInt(s2) + n2 * 100);
                    break;
                }
                case EE: {
                    ToDateTokenizer.throwException(toDateParser, String.format("token '%s' not supported yet.", formatTokenEnum.name()));
                    break;
                }
                case E: {
                    ToDateTokenizer.throwException(toDateParser, String.format("token '%s' not supported yet.", formatTokenEnum.name()));
                    break;
                }
                case YY: {
                    s2 = ToDateTokenizer.matchStringOrThrow(ToDateTokenizer.PATTERN_TWO_DIGITS, toDateParser, formatTokenEnum);
                    final int int4 = Integer.parseInt(s2);
                    if (int4 > 99) {
                        ToDateTokenizer.throwException(toDateParser, "Year may have only two digits with specified format");
                    }
                    final int n3 = int4 + toDateParser.getCurrentYear() / 100 * 100;
                    toDateParser.setYear((n3 >= 0) ? n3 : (n3 + 1));
                    break;
                }
                case SCC:
                case CC: {
                    s2 = ToDateTokenizer.matchStringOrThrow(ToDateTokenizer.PATTERN_TWO_DIGITS, toDateParser, formatTokenEnum);
                    toDateParser.setYear(Integer.parseInt(s2) * 100);
                    break;
                }
                case Y: {
                    s2 = ToDateTokenizer.matchStringOrThrow(ToDateTokenizer.PATTERN_ONE_DIGIT, toDateParser, formatTokenEnum);
                    final int int5 = Integer.parseInt(s2);
                    if (int5 > 9) {
                        ToDateTokenizer.throwException(toDateParser, "Year may have only two digits with specified format");
                    }
                    final int n4 = int5 + toDateParser.getCurrentYear() / 10 * 10;
                    toDateParser.setYear((n4 >= 0) ? n4 : (n4 + 1));
                    break;
                }
                case BC_AD: {
                    s2 = ToDateTokenizer.matchStringOrThrow(ToDateTokenizer.PATTERN_BC_AD, toDateParser, formatTokenEnum);
                    toDateParser.setBC(s2.toUpperCase().startsWith("B"));
                    break;
                }
                default: {
                    throw new IllegalArgumentException(String.format("%s: Internal Error. Unhandled case: %s", this.getClass().getSimpleName(), formatTokenEnum));
                }
            }
            toDateParser.remove(s2, s);
        }
    }
    
    static class MonthParslet implements ToDateParslet
    {
        private static final String[] ROMAN_MONTH;
        
        @Override
        public void parse(final ToDateParser toDateParser, final FormatTokenEnum formatTokenEnum, final String s) {
            final String inputStr = toDateParser.getInputStr();
            String s2 = null;
            switch (formatTokenEnum) {
                case MONTH: {
                    s2 = ToDateTokenizer.setByName(toDateParser, 0);
                    break;
                }
                case Q: {
                    ToDateTokenizer.throwException(toDateParser, String.format("token '%s' not supported yet.", formatTokenEnum.name()));
                    break;
                }
                case MON: {
                    s2 = ToDateTokenizer.setByName(toDateParser, 1);
                    break;
                }
                case MM: {
                    s2 = ToDateTokenizer.matchStringOrThrow(ToDateTokenizer.PATTERN_TWO_DIGITS_OR_LESS, toDateParser, formatTokenEnum);
                    toDateParser.setMonth(Integer.parseInt(s2));
                    break;
                }
                case RM: {
                    int n = 0;
                    for (final String s3 : MonthParslet.ROMAN_MONTH) {
                        ++n;
                        final int length2 = s3.length();
                        if (inputStr.length() >= length2 && s3.equalsIgnoreCase(inputStr.substring(0, length2))) {
                            toDateParser.setMonth(n + 1);
                            s2 = s3;
                            break;
                        }
                    }
                    if (s2 == null || s2.isEmpty()) {
                        ToDateTokenizer.throwException(toDateParser, String.format("Issue happened when parsing token '%s'. Expected one of: %s", formatTokenEnum.name(), Arrays.toString(MonthParslet.ROMAN_MONTH)));
                        break;
                    }
                    break;
                }
                default: {
                    throw new IllegalArgumentException(String.format("%s: Internal Error. Unhandled case: %s", this.getClass().getSimpleName(), formatTokenEnum));
                }
            }
            toDateParser.remove(s2, s);
        }
        
        static {
            ROMAN_MONTH = new String[] { "I", "II", "III", "IV", "V", "VI", "VII", "VIII", "IX", "X", "XI", "XII" };
        }
    }
    
    static class DayParslet implements ToDateParslet
    {
        @Override
        public void parse(final ToDateParser toDateParser, final FormatTokenEnum formatTokenEnum, final String s) {
            String s2 = null;
            switch (formatTokenEnum) {
                case DDD: {
                    s2 = ToDateTokenizer.matchStringOrThrow(ToDateTokenizer.PATTERN_NUMBER, toDateParser, formatTokenEnum);
                    toDateParser.setDayOfYear(Integer.parseInt(s2));
                    break;
                }
                case DD: {
                    s2 = ToDateTokenizer.matchStringOrThrow(ToDateTokenizer.PATTERN_TWO_DIGITS_OR_LESS, toDateParser, formatTokenEnum);
                    toDateParser.setDay(Integer.parseInt(s2));
                    break;
                }
                case D: {
                    s2 = ToDateTokenizer.matchStringOrThrow(ToDateTokenizer.PATTERN_ONE_DIGIT, toDateParser, formatTokenEnum);
                    toDateParser.setDay(Integer.parseInt(s2));
                    break;
                }
                case DAY: {
                    s2 = ToDateTokenizer.setByName(toDateParser, 2);
                    break;
                }
                case DY: {
                    s2 = ToDateTokenizer.setByName(toDateParser, 3);
                    break;
                }
                case J: {
                    s2 = ToDateTokenizer.matchStringOrThrow(ToDateTokenizer.PATTERN_NUMBER, toDateParser, formatTokenEnum);
                    toDateParser.setAbsoluteDay(Integer.parseInt(s2) - 2440588);
                    break;
                }
                default: {
                    throw new IllegalArgumentException(String.format("%s: Internal Error. Unhandled case: %s", this.getClass().getSimpleName(), formatTokenEnum));
                }
            }
            toDateParser.remove(s2, s);
        }
    }
    
    static class TimeParslet implements ToDateParslet
    {
        @Override
        public void parse(final ToDateParser toDateParser, final FormatTokenEnum formatTokenEnum, final String s) {
            String s2 = null;
            switch (formatTokenEnum) {
                case HH24: {
                    s2 = ToDateTokenizer.matchStringOrThrow(ToDateTokenizer.PATTERN_TWO_DIGITS_OR_LESS, toDateParser, formatTokenEnum);
                    toDateParser.setHour(Integer.parseInt(s2));
                    break;
                }
                case HH12:
                case HH: {
                    s2 = ToDateTokenizer.matchStringOrThrow(ToDateTokenizer.PATTERN_TWO_DIGITS_OR_LESS, toDateParser, formatTokenEnum);
                    toDateParser.setHour12(Integer.parseInt(s2));
                    break;
                }
                case MI: {
                    s2 = ToDateTokenizer.matchStringOrThrow(ToDateTokenizer.PATTERN_TWO_DIGITS_OR_LESS, toDateParser, formatTokenEnum);
                    toDateParser.setMinute(Integer.parseInt(s2));
                    break;
                }
                case SS: {
                    s2 = ToDateTokenizer.matchStringOrThrow(ToDateTokenizer.PATTERN_TWO_DIGITS_OR_LESS, toDateParser, formatTokenEnum);
                    toDateParser.setSecond(Integer.parseInt(s2));
                    break;
                }
                case SSSSS: {
                    s2 = ToDateTokenizer.matchStringOrThrow(ToDateTokenizer.PATTERN_NUMBER, toDateParser, formatTokenEnum);
                    final int int1 = Integer.parseInt(s2);
                    final int second = int1 % 60;
                    final int n = int1 / 60;
                    final int minute = n % 60;
                    toDateParser.setHour(n / 60 % 24);
                    toDateParser.setMinute(minute);
                    toDateParser.setSecond(second);
                    break;
                }
                case FF: {
                    s2 = ToDateTokenizer.matchStringOrThrow(ToDateTokenizer.PATTERN_NUMBER, toDateParser, formatTokenEnum);
                    toDateParser.setNanos((int)Double.parseDouble(String.format("%-9s", s2).replace(' ', '0').substring(0, 9)));
                    break;
                }
                case AM_PM: {
                    s2 = ToDateTokenizer.matchStringOrThrow(ToDateTokenizer.PATTERN_AM_PM, toDateParser, formatTokenEnum);
                    if (s2.toUpperCase().startsWith("A")) {
                        toDateParser.setAmPm(true);
                        break;
                    }
                    toDateParser.setAmPm(false);
                    break;
                }
                case TZH: {
                    s2 = ToDateTokenizer.matchStringOrThrow(ToDateTokenizer.PATTERN_TWO_DIGITS_OR_LESS, toDateParser, formatTokenEnum);
                    toDateParser.setTimeZoneHour(Integer.parseInt(s2));
                    break;
                }
                case TZM: {
                    s2 = ToDateTokenizer.matchStringOrThrow(ToDateTokenizer.PATTERN_TWO_DIGITS_OR_LESS, toDateParser, formatTokenEnum);
                    toDateParser.setTimeZoneMinute(Integer.parseInt(s2));
                    break;
                }
                case TZR:
                case TZD: {
                    final String inputStr = toDateParser.getInputStr();
                    toDateParser.setTimeZone(TimeZoneProvider.ofId(inputStr));
                    s2 = inputStr;
                    break;
                }
                default: {
                    throw new IllegalArgumentException(String.format("%s: Internal Error. Unhandled case: %s", this.getClass().getSimpleName(), formatTokenEnum));
                }
            }
            toDateParser.remove(s2, s);
        }
    }
    
    static class InlineParslet implements ToDateParslet
    {
        @Override
        public void parse(final ToDateParser toDateParser, final FormatTokenEnum formatTokenEnum, final String s) {
            switch (formatTokenEnum) {
                case INLINE: {
                    toDateParser.remove(s.replace("\"", ""), s);
                    return;
                }
                default: {
                    throw new IllegalArgumentException(String.format("%s: Internal Error. Unhandled case: %s", this.getClass().getSimpleName(), formatTokenEnum));
                }
            }
        }
    }
    
    public enum FormatTokenEnum
    {
        YYYY((ToDateParslet)ToDateTokenizer.PARSLET_YEAR), 
        SYYYY((ToDateParslet)ToDateTokenizer.PARSLET_YEAR), 
        YYY((ToDateParslet)ToDateTokenizer.PARSLET_YEAR), 
        YY((ToDateParslet)ToDateTokenizer.PARSLET_YEAR), 
        SCC((ToDateParslet)ToDateTokenizer.PARSLET_YEAR), 
        CC((ToDateParslet)ToDateTokenizer.PARSLET_YEAR), 
        RRRR((ToDateParslet)ToDateTokenizer.PARSLET_YEAR), 
        RR((ToDateParslet)ToDateTokenizer.PARSLET_YEAR), 
        BC_AD((ToDateParslet)ToDateTokenizer.PARSLET_YEAR, ToDateTokenizer.PATTERN_BC_AD), 
        MONTH((ToDateParslet)ToDateTokenizer.PARSLET_MONTH), 
        MON((ToDateParslet)ToDateTokenizer.PARSLET_MONTH), 
        MM((ToDateParslet)ToDateTokenizer.PARSLET_MONTH), 
        RM((ToDateParslet)ToDateTokenizer.PARSLET_MONTH), 
        DDD((ToDateParslet)ToDateTokenizer.PARSLET_DAY), 
        DAY((ToDateParslet)ToDateTokenizer.PARSLET_DAY), 
        DD((ToDateParslet)ToDateTokenizer.PARSLET_DAY), 
        DY((ToDateParslet)ToDateTokenizer.PARSLET_DAY), 
        HH24((ToDateParslet)ToDateTokenizer.PARSLET_TIME), 
        HH12((ToDateParslet)ToDateTokenizer.PARSLET_TIME), 
        HH((ToDateParslet)ToDateTokenizer.PARSLET_TIME), 
        MI((ToDateParslet)ToDateTokenizer.PARSLET_TIME), 
        SSSSS((ToDateParslet)ToDateTokenizer.PARSLET_TIME), 
        SS((ToDateParslet)ToDateTokenizer.PARSLET_TIME), 
        FF((ToDateParslet)ToDateTokenizer.PARSLET_TIME, ToDateTokenizer.PATTERN_FF), 
        TZH((ToDateParslet)ToDateTokenizer.PARSLET_TIME), 
        TZM((ToDateParslet)ToDateTokenizer.PARSLET_TIME), 
        TZR((ToDateParslet)ToDateTokenizer.PARSLET_TIME), 
        TZD((ToDateParslet)ToDateTokenizer.PARSLET_TIME), 
        AM_PM((ToDateParslet)ToDateTokenizer.PARSLET_TIME, ToDateTokenizer.PATTERN_AM_PM), 
        EE((ToDateParslet)ToDateTokenizer.PARSLET_YEAR), 
        E((ToDateParslet)ToDateTokenizer.PARSLET_YEAR), 
        Y((ToDateParslet)ToDateTokenizer.PARSLET_YEAR), 
        Q((ToDateParslet)ToDateTokenizer.PARSLET_MONTH), 
        D((ToDateParslet)ToDateTokenizer.PARSLET_DAY), 
        J((ToDateParslet)ToDateTokenizer.PARSLET_DAY), 
        INLINE((ToDateParslet)ToDateTokenizer.PARSLET_INLINE, ToDateTokenizer.PATTERN_INLINE);
        
        private static final List<FormatTokenEnum> INLINE_LIST;
        private static List<FormatTokenEnum>[] TOKENS;
        private final ToDateParslet toDateParslet;
        private final Pattern patternToUse;
        
        private FormatTokenEnum(final ToDateParslet toDateParslet, final Pattern patternToUse) {
            this.toDateParslet = toDateParslet;
            this.patternToUse = patternToUse;
        }
        
        private FormatTokenEnum(final ToDateParslet toDateParslet) {
            this.toDateParslet = toDateParslet;
            this.patternToUse = Pattern.compile(String.format("^(%s)", this.name()), 2);
        }
        
        static List<FormatTokenEnum> getTokensInQuestion(final String s) {
            if (s != null && !s.isEmpty()) {
                final char upperCase = Character.toUpperCase(s.charAt(0));
                if (upperCase >= 'A' && upperCase <= 'Y') {
                    List<FormatTokenEnum>[] array = FormatTokenEnum.TOKENS;
                    if (array == null) {
                        array = initTokens();
                    }
                    return array[upperCase - 'A'];
                }
                if (upperCase == '\"') {
                    return FormatTokenEnum.INLINE_LIST;
                }
            }
            return null;
        }
        
        private static List<FormatTokenEnum>[] initTokens() {
            final List[] tokens = new List[25];
            for (final FormatTokenEnum formatTokenEnum : values()) {
                final String name = formatTokenEnum.name();
                if (name.indexOf(95) >= 0) {
                    final String[] split = name.split("_");
                    for (int length2 = split.length, j = 0; j < length2; ++j) {
                        putToCache(tokens, formatTokenEnum, split[j]);
                    }
                }
                else {
                    putToCache(tokens, formatTokenEnum, name);
                }
            }
            return FormatTokenEnum.TOKENS = tokens;
        }
        
        private static void putToCache(final List<FormatTokenEnum>[] array, final FormatTokenEnum formatTokenEnum, final String s) {
            final int n = Character.toUpperCase(s.charAt(0)) - 'A';
            List<FormatTokenEnum> list = array[n];
            if (list == null) {
                list = new ArrayList<FormatTokenEnum>(1);
                array[n] = list;
            }
            list.add(formatTokenEnum);
        }
        
        boolean parseFormatStrWithToken(final ToDateParser toDateParser) {
            final Matcher matcher = this.patternToUse.matcher(toDateParser.getFormatStr());
            final boolean find = matcher.find();
            if (find) {
                this.toDateParslet.parse(toDateParser, this, matcher.group(1));
            }
            return find;
        }
        
        static {
            INLINE_LIST = Collections.singletonList(FormatTokenEnum.INLINE);
        }
    }
    
    interface ToDateParslet
    {
        void parse(final ToDateParser p0, final FormatTokenEnum p1, final String p2);
    }
}
