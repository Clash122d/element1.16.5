// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.ss.util;

import java.util.regex.Pattern;
import java.util.Calendar;
import java.util.List;
import java.util.regex.MatchResult;
import java.util.regex.Matcher;
import org.apache.poi.ss.formula.eval.EvaluationException;
import org.apache.poi.ss.formula.eval.ErrorEval;
import java.time.DateTimeException;
import java.util.ArrayList;
import java.time.LocalDate;
import java.text.DateFormatSymbols;
import org.apache.poi.util.LocaleUtil;

public class DateParser
{
    protected DateParser() {
    }
    
    private static int parseMonth(final String monthPart) {
        try {
            return Integer.parseInt(monthPart);
        }
        catch (final NumberFormatException ex) {
            final String[] months = DateFormatSymbols.getInstance(LocaleUtil.getUserLocale()).getMonths();
            for (int month = 0; month < months.length; ++month) {
                if (months[month].toLowerCase(LocaleUtil.getUserLocale()).startsWith(monthPart.toLowerCase(LocaleUtil.getUserLocale()))) {
                    return month + 1;
                }
            }
            return -1;
        }
    }
    
    public static LocalDate parseLocalDate(final String strVal) throws EvaluationException {
        for (final Format format : Format.values()) {
            final Matcher matcher = format.pattern.matcher(strVal);
            if (matcher.find()) {
                final MatchResult matchResult = matcher.toMatchResult();
                final List<String> groups = new ArrayList<String>();
                for (int i = 1; i <= matchResult.groupCount(); ++i) {
                    groups.add(matchResult.group(i));
                }
                final int year = format.hasYear ? Integer.parseInt(groups.get(format.yearIndex)) : LocalDate.now(LocaleUtil.getUserTimeZone().toZoneId()).getYear();
                final int month = parseMonth(groups.get(format.monthIndex));
                final int day = Integer.parseInt(groups.get(format.dayIndex));
                try {
                    return LocalDate.of(year, month, day);
                }
                catch (final DateTimeException e) {
                    throw new DateTimeException("Failed to parse date-string " + strVal);
                }
            }
        }
        throw new EvaluationException(ErrorEval.VALUE_INVALID);
    }
    
    public static Calendar parseDate(final String strVal) throws EvaluationException {
        final LocalDate date = parseLocalDate(strVal);
        return makeDate(date.getYear(), date.getMonthValue(), date.getDayOfMonth());
    }
    
    private static Calendar makeDate(final int year, final int month, final int day) throws EvaluationException {
        if (month < 1 || month > 12) {
            throw new EvaluationException(ErrorEval.VALUE_INVALID);
        }
        final Calendar cal = LocaleUtil.getLocaleCalendar(year, month - 1, 1, 0, 0, 0);
        if (day < 1 || day > cal.getActualMaximum(5)) {
            throw new EvaluationException(ErrorEval.VALUE_INVALID);
        }
        cal.set(5, day);
        return cal;
    }
    
    private enum Format
    {
        YMD_DASHES("^(\\d{4})-(\\w+)-(\\d{1,2})( .*)?$", "ymd"), 
        DMY_DASHES("^(\\d{1,2})-(\\w+)-(\\d{4})( .*)?$", "dmy"), 
        MD_DASHES("^(\\w+)-(\\d{1,2})( .*)?$", "md"), 
        MDY_SLASHES("^(\\w+)/(\\d{1,2})/(\\d{4})( .*)?$", "mdy"), 
        YMD_SLASHES("^(\\d{4})/(\\w+)/(\\d{1,2})( .*)?$", "ymd"), 
        MD_SLASHES("^(\\w+)/(\\d{1,2})( .*)?$", "md");
        
        private Pattern pattern;
        private boolean hasYear;
        private int yearIndex;
        private int monthIndex;
        private int dayIndex;
        
        private Format(final String patternString, final String groupOrder) {
            this.pattern = Pattern.compile(patternString);
            this.hasYear = groupOrder.contains("y");
            if (this.hasYear) {
                this.yearIndex = groupOrder.indexOf("y");
            }
            this.monthIndex = groupOrder.indexOf("m");
            this.dayIndex = groupOrder.indexOf("d");
        }
    }
}
