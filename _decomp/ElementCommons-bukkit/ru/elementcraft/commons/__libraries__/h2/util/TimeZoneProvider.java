// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.util;

import java.util.Locale;
import java.time.ZonedDateTime;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.zone.ZoneRules;
import java.time.Instant;
import java.time.ZoneOffset;
import java.time.ZoneId;

public abstract class TimeZoneProvider
{
    public static final TimeZoneProvider UTC;
    public static TimeZoneProvider[] CACHE;
    private static final int CACHE_SIZE = 32;
    
    public static TimeZoneProvider ofOffset(final int i) {
        if (i == 0) {
            return TimeZoneProvider.UTC;
        }
        if (i < -64800 || i > 64800) {
            throw new IllegalArgumentException("Time zone offset " + i + " seconds is out of range");
        }
        return new Simple(i);
    }
    
    public static TimeZoneProvider ofId(final String zoneId) throws RuntimeException {
        final int length = zoneId.length();
        if (length == 1 && zoneId.charAt(0) == 'Z') {
            return TimeZoneProvider.UTC;
        }
        int n = 0;
        if (zoneId.startsWith("GMT") || zoneId.startsWith("UTC")) {
            if (length == 3) {
                return TimeZoneProvider.UTC;
            }
            n = 3;
        }
        if (length > n) {
            boolean b = false;
            char c = zoneId.charAt(n);
            if (length > n + 1) {
                if (c == '+') {
                    c = zoneId.charAt(++n);
                }
                else if (c == '-') {
                    b = true;
                    c = zoneId.charAt(++n);
                }
            }
            if (n != 3 && c >= '0' && c <= '9') {
                int n2 = c - '0';
                if (++n < length) {
                    final char char1 = zoneId.charAt(n);
                    if (char1 >= '0' && char1 <= '9') {
                        n2 = n2 * 10 + char1 - 48;
                        ++n;
                    }
                }
                if (n == length) {
                    final int n3 = n2 * 3600;
                    return ofOffset(b ? (-n3) : n3);
                }
                if (zoneId.charAt(n) == ':' && ++n < length) {
                    final char char2 = zoneId.charAt(n);
                    if (char2 >= '0' && char2 <= '9') {
                        int n4 = char2 - '0';
                        if (++n < length) {
                            final char char3 = zoneId.charAt(n);
                            if (char3 >= '0' && char3 <= '9') {
                                n4 = n4 * 10 + char3 - 48;
                                ++n;
                            }
                        }
                        if (n == length) {
                            final int n5 = (n2 * 60 + n4) * 60;
                            return ofOffset(b ? (-n5) : n5);
                        }
                        if (zoneId.charAt(n) == ':' && ++n < length) {
                            final char char4 = zoneId.charAt(n);
                            if (char4 >= '0' && char4 <= '9') {
                                int n6 = char4 - '0';
                                if (++n < length) {
                                    final char char5 = zoneId.charAt(n);
                                    if (char5 >= '0' && char5 <= '9') {
                                        n6 = n6 * 10 + char5 - 48;
                                        ++n;
                                    }
                                }
                                if (n == length) {
                                    final int n7 = (n2 * 60 + n4) * 60 + n6;
                                    return ofOffset(b ? (-n7) : n7);
                                }
                            }
                        }
                    }
                }
            }
            if (n > 0) {
                throw new IllegalArgumentException(zoneId);
            }
        }
        final int n8 = zoneId.hashCode() & 0x1F;
        TimeZoneProvider[] cache = TimeZoneProvider.CACHE;
        if (cache != null) {
            final TimeZoneProvider timeZoneProvider = cache[n8];
            if (timeZoneProvider != null && timeZoneProvider.getId().equals(zoneId)) {
                return timeZoneProvider;
            }
        }
        final WithTimeZone withTimeZone = new WithTimeZone(ZoneId.of(zoneId, ZoneId.SHORT_IDS));
        if (cache == null) {
            cache = (TimeZoneProvider.CACHE = new TimeZoneProvider[32]);
        }
        return cache[n8] = withTimeZone;
    }
    
    public static TimeZoneProvider getDefault() {
        final ZoneId systemDefault = ZoneId.systemDefault();
        ZoneOffset offset;
        if (systemDefault instanceof ZoneOffset) {
            offset = (ZoneOffset)systemDefault;
        }
        else {
            final ZoneRules rules = systemDefault.getRules();
            if (!rules.isFixedOffset()) {
                return new WithTimeZone(systemDefault);
            }
            offset = rules.getOffset(Instant.EPOCH);
        }
        return ofOffset(offset.getTotalSeconds());
    }
    
    public abstract int getTimeZoneOffsetUTC(final long p0);
    
    public abstract int getTimeZoneOffsetLocal(final long p0, final long p1);
    
    public abstract long getEpochSecondsFromLocal(final long p0, final long p1);
    
    public abstract String getId();
    
    public abstract String getShortId(final long p0);
    
    public boolean hasFixedOffset() {
        return false;
    }
    
    static {
        UTC = new Simple(0);
    }
    
    private static final class Simple extends TimeZoneProvider
    {
        private final int offset;
        private volatile String id;
        
        Simple(final int offset) {
            this.offset = offset;
        }
        
        @Override
        public int hashCode() {
            return this.offset + 129607;
        }
        
        @Override
        public boolean equals(final Object o) {
            return this == o || (o != null && o.getClass() == Simple.class && this.offset == ((Simple)o).offset);
        }
        
        @Override
        public int getTimeZoneOffsetUTC(final long n) {
            return this.offset;
        }
        
        @Override
        public int getTimeZoneOffsetLocal(final long n, final long n2) {
            return this.offset;
        }
        
        @Override
        public long getEpochSecondsFromLocal(final long n, final long n2) {
            return DateTimeUtils.getEpochSeconds(n, n2, this.offset);
        }
        
        @Override
        public String getId() {
            String id = this.id;
            if (id == null) {
                id = (this.id = DateTimeUtils.timeZoneNameFromOffsetSeconds(this.offset));
            }
            return id;
        }
        
        @Override
        public String getShortId(final long n) {
            return this.getId();
        }
        
        @Override
        public boolean hasFixedOffset() {
            return true;
        }
        
        @Override
        public String toString() {
            return "TimeZoneProvider " + this.getId();
        }
    }
    
    static final class WithTimeZone extends TimeZoneProvider
    {
        static final long SECONDS_PER_PERIOD = 12622780800L;
        static final long SECONDS_PER_YEAR = 31556952L;
        private static volatile DateTimeFormatter TIME_ZONE_FORMATTER;
        private final ZoneId zoneId;
        
        WithTimeZone(final ZoneId zoneId) {
            this.zoneId = zoneId;
        }
        
        @Override
        public int hashCode() {
            return this.zoneId.hashCode() + 951689;
        }
        
        @Override
        public boolean equals(final Object o) {
            return this == o || (o != null && o.getClass() == WithTimeZone.class && this.zoneId.equals(((WithTimeZone)o).zoneId));
        }
        
        @Override
        public int getTimeZoneOffsetUTC(long epochSecond) {
            if (epochSecond > 31556889832715999L) {
                epochSecond -= 12622780800L;
            }
            else if (epochSecond < -31557014135532000L) {
                epochSecond += 12622780800L;
            }
            return this.zoneId.getRules().getOffset(Instant.ofEpochSecond(epochSecond)).getTotalSeconds();
        }
        
        @Override
        public int getTimeZoneOffsetLocal(final long n, final long n2) {
            final int n3 = (int)(n2 / 1000000000L);
            final int n4 = n3 / 60;
            final int second = n3 - n4 * 60;
            final int hour = n4 / 60;
            return ZonedDateTime.of(LocalDateTime.of(yearForCalendar(DateTimeUtils.yearFromDateValue(n)), DateTimeUtils.monthFromDateValue(n), DateTimeUtils.dayFromDateValue(n), hour, n4 - hour * 60, second), this.zoneId).getOffset().getTotalSeconds();
        }
        
        @Override
        public long getEpochSecondsFromLocal(final long n, final long n2) {
            final int n3 = (int)(n2 / 1000000000L);
            final int n4 = n3 / 60;
            final int second = n3 - n4 * 60;
            final int hour = n4 / 60;
            final int minute = n4 - hour * 60;
            final int yearFromDateValue = DateTimeUtils.yearFromDateValue(n);
            final int yearForCalendar = yearForCalendar(yearFromDateValue);
            return ZonedDateTime.of(LocalDateTime.of(yearForCalendar, DateTimeUtils.monthFromDateValue(n), DateTimeUtils.dayFromDateValue(n), hour, minute, second), this.zoneId).toOffsetDateTime().toEpochSecond() + (yearFromDateValue - yearForCalendar) * 31556952L;
        }
        
        @Override
        public String getId() {
            return this.zoneId.getId();
        }
        
        @Override
        public String getShortId(final long epochSecond) {
            DateTimeFormatter time_ZONE_FORMATTER = WithTimeZone.TIME_ZONE_FORMATTER;
            if (time_ZONE_FORMATTER == null) {
                time_ZONE_FORMATTER = (WithTimeZone.TIME_ZONE_FORMATTER = DateTimeFormatter.ofPattern("z", Locale.ENGLISH));
            }
            return ZonedDateTime.ofInstant(Instant.ofEpochSecond(epochSecond), this.zoneId).format(time_ZONE_FORMATTER);
        }
        
        private static int yearForCalendar(int n) {
            if (n > 999999999) {
                n -= 400;
            }
            else if (n < -999999999) {
                n += 400;
            }
            return n;
        }
        
        @Override
        public String toString() {
            return "TimeZoneProvider " + this.zoneId.getId();
        }
    }
}
