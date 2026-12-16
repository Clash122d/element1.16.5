// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.mode;

import java.util.Iterator;
import java.util.List;
import ru.elementcraft.commons.__libraries__.h2.value.ValueTimestampTimeZone;
import ru.elementcraft.commons.__libraries__.h2.util.DateTimeUtils;
import ru.elementcraft.commons.__libraries__.h2.value.ValueTimestamp;
import ru.elementcraft.commons.__libraries__.h2.util.TimeZoneProvider;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;

public final class ToDateParser
{
    private final SessionLocal session;
    private final String unmodifiedInputStr;
    private final String unmodifiedFormatStr;
    private final ConfigParam functionName;
    private String inputStr;
    private String formatStr;
    private boolean doyValid;
    private boolean absoluteDayValid;
    private boolean hour12Valid;
    private boolean timeZoneHMValid;
    private boolean bc;
    private long absoluteDay;
    private int year;
    private int month;
    private int day;
    private int dayOfYear;
    private int hour;
    private int minute;
    private int second;
    private int nanos;
    private int hour12;
    private boolean isAM;
    private TimeZoneProvider timeZone;
    private int timeZoneHour;
    private int timeZoneMinute;
    private int currentYear;
    private int currentMonth;
    
    private ToDateParser(final SessionLocal session, final ConfigParam functionName, final String s, final String s2) {
        this.doyValid = false;
        this.absoluteDayValid = false;
        this.hour12Valid = false;
        this.timeZoneHMValid = false;
        this.day = 1;
        this.isAM = true;
        this.session = session;
        this.functionName = functionName;
        this.inputStr = s.trim();
        this.unmodifiedInputStr = this.inputStr;
        if (s2 == null || s2.isEmpty()) {
            this.formatStr = functionName.getDefaultFormatStr();
        }
        else {
            this.formatStr = s2.trim();
        }
        this.unmodifiedFormatStr = this.formatStr;
    }
    
    private static ToDateParser getTimestampParser(final SessionLocal sessionLocal, final ConfigParam configParam, final String s, final String s2) {
        final ToDateParser toDateParser = new ToDateParser(sessionLocal, configParam, s, s2);
        parse(toDateParser);
        return toDateParser;
    }
    
    private ValueTimestamp getResultingValue() {
        long n;
        if (this.absoluteDayValid) {
            n = DateTimeUtils.dateValueFromAbsoluteDay(this.absoluteDay);
        }
        else {
            int n2 = this.year;
            if (n2 == 0) {
                n2 = this.getCurrentYear();
            }
            if (this.bc) {
                n2 = 1 - n2;
            }
            if (this.doyValid) {
                n = DateTimeUtils.dateValueFromAbsoluteDay(DateTimeUtils.absoluteDayFromYear(n2) + this.dayOfYear - 1L);
            }
            else {
                int n3 = this.month;
                if (n3 == 0) {
                    n3 = this.getCurrentMonth();
                }
                n = DateTimeUtils.dateValue(n2, n3, this.day);
            }
        }
        int hour;
        if (this.hour12Valid) {
            hour = this.hour12 % 12;
            if (!this.isAM) {
                hour += 12;
            }
        }
        else {
            hour = this.hour;
        }
        return ValueTimestamp.fromDateValueAndNanos(n, ((hour * 60 + this.minute) * 60 + this.second) * 1000000000L + this.nanos);
    }
    
    private ValueTimestampTimeZone getResultingValueWithTimeZone() {
        final ValueTimestamp resultingValue = this.getResultingValue();
        final long dateValue = resultingValue.getDateValue();
        final long timeNanos = resultingValue.getTimeNanos();
        int timeZoneOffsetLocal;
        if (this.timeZoneHMValid) {
            timeZoneOffsetLocal = (this.timeZoneHour * 60 + ((this.timeZoneHour >= 0) ? this.timeZoneMinute : (-this.timeZoneMinute))) * 60;
        }
        else {
            timeZoneOffsetLocal = ((this.timeZone != null) ? this.timeZone : this.session.currentTimeZone()).getTimeZoneOffsetLocal(dateValue, timeNanos);
        }
        return ValueTimestampTimeZone.fromDateValueAndNanos(dateValue, resultingValue.getTimeNanos(), timeZoneOffsetLocal);
    }
    
    String getInputStr() {
        return this.inputStr;
    }
    
    String getFormatStr() {
        return this.formatStr;
    }
    
    String getFunctionName() {
        return this.functionName.name();
    }
    
    private void queryCurrentYearAndMonth() {
        final long dateValue = this.session.currentTimestamp().getDateValue();
        this.currentYear = DateTimeUtils.yearFromDateValue(dateValue);
        this.currentMonth = DateTimeUtils.monthFromDateValue(dateValue);
    }
    
    int getCurrentYear() {
        if (this.currentYear == 0) {
            this.queryCurrentYearAndMonth();
        }
        return this.currentYear;
    }
    
    int getCurrentMonth() {
        if (this.currentMonth == 0) {
            this.queryCurrentYearAndMonth();
        }
        return this.currentMonth;
    }
    
    void setAbsoluteDay(final int n) {
        this.doyValid = false;
        this.absoluteDayValid = true;
        this.absoluteDay = n;
    }
    
    void setBC(final boolean bc) {
        this.doyValid = false;
        this.absoluteDayValid = false;
        this.bc = bc;
    }
    
    void setYear(final int year) {
        this.doyValid = false;
        this.absoluteDayValid = false;
        this.year = year;
    }
    
    void setMonth(final int month) {
        this.doyValid = false;
        this.absoluteDayValid = false;
        this.month = month;
        if (this.year == 0) {
            this.year = 1970;
        }
    }
    
    void setDay(final int day) {
        this.doyValid = false;
        this.absoluteDayValid = false;
        this.day = day;
        if (this.year == 0) {
            this.year = 1970;
        }
    }
    
    void setDayOfYear(final int dayOfYear) {
        this.doyValid = true;
        this.absoluteDayValid = false;
        this.dayOfYear = dayOfYear;
    }
    
    void setHour(final int hour) {
        this.hour12Valid = false;
        this.hour = hour;
    }
    
    void setMinute(final int minute) {
        this.minute = minute;
    }
    
    void setSecond(final int second) {
        this.second = second;
    }
    
    void setNanos(final int nanos) {
        this.nanos = nanos;
    }
    
    void setAmPm(final boolean isAM) {
        this.hour12Valid = true;
        this.isAM = isAM;
    }
    
    void setHour12(final int hour12) {
        this.hour12Valid = true;
        this.hour12 = hour12;
    }
    
    void setTimeZone(final TimeZoneProvider timeZone) {
        this.timeZoneHMValid = false;
        this.timeZone = timeZone;
    }
    
    void setTimeZoneHour(final int timeZoneHour) {
        this.timeZoneHMValid = true;
        this.timeZoneHour = timeZoneHour;
    }
    
    void setTimeZoneMinute(final int timeZoneMinute) {
        this.timeZoneHMValid = true;
        this.timeZoneMinute = timeZoneMinute;
    }
    
    private boolean hasToParseData() {
        return !this.formatStr.isEmpty();
    }
    
    private void removeFirstChar() {
        if (!this.formatStr.isEmpty()) {
            this.formatStr = this.formatStr.substring(1);
        }
        if (!this.inputStr.isEmpty()) {
            this.inputStr = this.inputStr.substring(1);
        }
    }
    
    private static ToDateParser parse(final ToDateParser toDateParser) {
        while (toDateParser.hasToParseData()) {
            final List<ToDateTokenizer.FormatTokenEnum> tokensInQuestion = ToDateTokenizer.FormatTokenEnum.getTokensInQuestion(toDateParser.getFormatStr());
            if (tokensInQuestion == null) {
                toDateParser.removeFirstChar();
            }
            else {
                boolean b = false;
                final Iterator<ToDateTokenizer.FormatTokenEnum> iterator = tokensInQuestion.iterator();
                while (iterator.hasNext()) {
                    if (iterator.next().parseFormatStrWithToken(toDateParser)) {
                        b = true;
                        break;
                    }
                }
                if (b) {
                    continue;
                }
                toDateParser.removeFirstChar();
            }
        }
        return toDateParser;
    }
    
    void remove(final String s, final String s2) {
        if (s != null && this.inputStr.length() >= s.length()) {
            this.inputStr = this.inputStr.substring(s.length());
        }
        if (s2 != null && this.formatStr.length() >= s2.length()) {
            this.formatStr = this.formatStr.substring(s2.length());
        }
    }
    
    @Override
    public String toString() {
        final int length = this.inputStr.length();
        final int n = this.unmodifiedInputStr.length() - length;
        final int i = (length <= 0) ? length : (length - 1);
        final int j = this.unmodifiedFormatStr.length() - this.formatStr.length();
        return String.format("\n    %s('%s', '%s')", this.functionName, this.unmodifiedInputStr, this.unmodifiedFormatStr) + String.format("\n      %s^%s ,  %s^ <-- Parsing failed at this point", String.format("%" + (this.functionName.name().length() + n) + "s", ""), (i <= 0) ? "" : String.format("%" + i + "s", ""), (j <= 0) ? "" : String.format("%" + j + "s", ""));
    }
    
    public static ValueTimestamp toTimestamp(final SessionLocal sessionLocal, final String s, final String s2) {
        return getTimestampParser(sessionLocal, ConfigParam.TO_TIMESTAMP, s, s2).getResultingValue();
    }
    
    public static ValueTimestampTimeZone toTimestampTz(final SessionLocal sessionLocal, final String s, final String s2) {
        return getTimestampParser(sessionLocal, ConfigParam.TO_TIMESTAMP_TZ, s, s2).getResultingValueWithTimeZone();
    }
    
    public static ValueTimestamp toDate(final SessionLocal sessionLocal, final String s, final String s2) {
        return getTimestampParser(sessionLocal, ConfigParam.TO_DATE, s, s2).getResultingValue();
    }
    
    private enum ConfigParam
    {
        TO_DATE("DD MON YYYY"), 
        TO_TIMESTAMP("DD MON YYYY HH:MI:SS"), 
        TO_TIMESTAMP_TZ("DD MON YYYY HH:MI:SS TZR");
        
        private final String defaultFormatStr;
        
        private ConfigParam(final String defaultFormatStr) {
            this.defaultFormatStr = defaultFormatStr;
        }
        
        String getDefaultFormatStr() {
            return this.defaultFormatStr;
        }
    }
}
