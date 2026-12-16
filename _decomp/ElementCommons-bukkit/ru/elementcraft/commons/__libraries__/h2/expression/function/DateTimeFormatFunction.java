// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.expression.function;

import java.util.Objects;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.h2.expression.TypedValueExpression;
import ru.elementcraft.commons.__libraries__.h2.value.TypeInfo;
import java.util.Locale;
import java.time.format.DateTimeFormatter;
import ru.elementcraft.commons.__libraries__.h2.value.ValueTime;
import java.time.temporal.TemporalAdjuster;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.LocalDate;
import java.time.Instant;
import java.time.temporal.TemporalField;
import java.time.temporal.ChronoField;
import java.time.temporal.TemporalQueries;
import java.time.ZonedDateTime;
import java.time.ZoneOffset;
import java.time.OffsetDateTime;
import java.time.temporal.TemporalAccessor;
import java.time.ZoneId;
import ru.elementcraft.commons.__libraries__.h2.engine.CastDataProvider;
import ru.elementcraft.commons.__libraries__.h2.util.JSR310Utils;
import ru.elementcraft.commons.__libraries__.h2.value.ValueTimestampTimeZone;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.value.ValueVarchar;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.expression.Expression;
import java.util.LinkedHashMap;

public final class DateTimeFormatFunction extends FunctionN
{
    public static final int FORMATDATETIME = 0;
    public static final int PARSEDATETIME = 1;
    private static final String[] NAMES;
    private static final LinkedHashMap<CacheKey, CacheValue> CACHE;
    private final int function;
    
    public DateTimeFormatFunction(final int function) {
        super(new Expression[4]);
        this.function = function;
    }
    
    public Value getValue(final SessionLocal sessionLocal, Value value, final Value value2, final Value value3) {
        final String string = value2.getString();
        String string2;
        String s;
        if (value3 != null) {
            string2 = value3.getString();
            s = ((this.args.length > 3) ? this.args[3].getValue(sessionLocal).getString() : null);
        }
        else {
            string2 = (s = null);
        }
        switch (this.function) {
            case 0: {
                value = ValueVarchar.get(formatDateTime(sessionLocal, value, string, string2, s));
                break;
            }
            case 1: {
                value = parseDateTime(sessionLocal, value.getString(), string, string2, s);
                break;
            }
            default: {
                throw DbException.getInternalError("function=" + this.function);
            }
        }
        return value;
    }
    
    public static String formatDateTime(final SessionLocal sessionLocal, final Value value, final String s, final String s2, final String s3) {
        final CacheValue dateFormat = getDateFormat(s, s2, s3);
        final ZoneId zoneId = dateFormat.zoneId;
        ZonedDateTime temporal;
        if (value instanceof ValueTimestampTimeZone) {
            final OffsetDateTime valueToOffsetDateTime = JSR310Utils.valueToOffsetDateTime(value, sessionLocal);
            ZoneId ofOffset;
            if (zoneId != null) {
                ofOffset = zoneId;
            }
            else {
                final ZoneOffset offset = valueToOffsetDateTime.getOffset();
                ofOffset = ZoneId.ofOffset((offset.getTotalSeconds() == 0) ? "UTC" : "GMT", offset);
            }
            temporal = valueToOffsetDateTime.atZoneSameInstant(ofOffset);
        }
        else {
            temporal = JSR310Utils.valueToLocalDateTime(value, sessionLocal).atZone((zoneId != null) ? zoneId : ZoneId.of(sessionLocal.currentTimeZone().getId()));
        }
        return dateFormat.formatter.format(temporal);
    }
    
    public static ValueTimestampTimeZone parseDateTime(final SessionLocal sessionLocal, final String text, final String s, final String s2, final String s3) {
        final CacheValue dateFormat = getDateFormat(s, s2, s3);
        try {
            final TemporalAccessor parse = dateFormat.formatter.parse(text);
            ZoneId zone = parse.query(TemporalQueries.zoneId());
            ValueTimestampTimeZone valueTimestampTimeZone;
            if (parse.isSupported(ChronoField.OFFSET_SECONDS)) {
                valueTimestampTimeZone = JSR310Utils.offsetDateTimeToValue(OffsetDateTime.from(parse));
            }
            else if (parse.isSupported(ChronoField.INSTANT_SECONDS)) {
                final Instant from = Instant.from(parse);
                if (zone == null) {
                    zone = dateFormat.zoneId;
                }
                if (zone != null) {
                    valueTimestampTimeZone = JSR310Utils.zonedDateTimeToValue(from.atZone(zone));
                }
                else {
                    valueTimestampTimeZone = JSR310Utils.offsetDateTimeToValue(from.atOffset(ZoneOffset.ofTotalSeconds(sessionLocal.currentTimeZone().getTimeZoneOffsetUTC(from.getEpochSecond()))));
                }
            }
            else {
                final LocalDate date = parse.query(TemporalQueries.localDate());
                final LocalTime localTime = parse.query(TemporalQueries.localTime());
                if (zone == null) {
                    zone = dateFormat.zoneId;
                }
                if (date != null) {
                    final LocalDateTime localDateTime = (localTime != null) ? LocalDateTime.of(date, localTime) : date.atStartOfDay();
                    valueTimestampTimeZone = (ValueTimestampTimeZone)((zone != null) ? JSR310Utils.zonedDateTimeToValue(localDateTime.atZone(zone)) : JSR310Utils.localDateTimeToValue(localDateTime).convertTo(21, sessionLocal));
                }
                else {
                    valueTimestampTimeZone = (ValueTimestampTimeZone)((zone != null) ? JSR310Utils.zonedDateTimeToValue(JSR310Utils.valueToInstant(sessionLocal.currentTimestamp(), sessionLocal).atZone(zone).with((TemporalAdjuster)localTime)) : ValueTime.fromNanos(localTime.toNanoOfDay()).convertTo(21, sessionLocal));
                }
            }
            return valueTimestampTimeZone;
        }
        catch (final RuntimeException ex) {
            throw DbException.get(90014, ex, text);
        }
    }
    
    private static CacheValue getDateFormat(final String str, final String s, final String s2) {
        Throwable t = null;
        if (str.length() <= 100) {
            try {
                final CacheKey cacheKey = new CacheKey(str, s, s2);
                CacheValue value;
                synchronized (DateTimeFormatFunction.CACHE) {
                    value = DateTimeFormatFunction.CACHE.get(cacheKey);
                    if (value == null) {
                        DateTimeFormatter dateTimeFormatter;
                        if (s == null) {
                            dateTimeFormatter = DateTimeFormatter.ofPattern(str);
                        }
                        else {
                            dateTimeFormatter = DateTimeFormatter.ofPattern(str, new Locale(s));
                        }
                        ZoneId zoneId;
                        if (s2 != null) {
                            zoneId = getZoneId(s2);
                            dateTimeFormatter = dateTimeFormatter.withZone(zoneId);
                        }
                        else {
                            zoneId = null;
                        }
                        value = new CacheValue(dateTimeFormatter, zoneId);
                        DateTimeFormatFunction.CACHE.put(cacheKey, value);
                    }
                }
                return value;
            }
            catch (final Exception ex) {
                t = ex;
            }
        }
        throw DbException.get(90014, t, str + '/' + s);
    }
    
    private static ZoneId getZoneId(final String zoneId) {
        try {
            return ZoneId.of(zoneId, ZoneId.SHORT_IDS);
        }
        catch (final RuntimeException ex) {
            throw DbException.getInvalidValueException("TIME ZONE", zoneId);
        }
    }
    
    @Override
    public Expression optimize(final SessionLocal sessionLocal) {
        final boolean optimizeArguments = this.optimizeArguments(sessionLocal, true);
        switch (this.function) {
            case 0: {
                this.type = TypeInfo.TYPE_VARCHAR;
                break;
            }
            case 1: {
                this.type = TypeInfo.TYPE_TIMESTAMP_TZ;
                break;
            }
            default: {
                throw DbException.getInternalError("function=" + this.function);
            }
        }
        if (optimizeArguments) {
            return TypedValueExpression.getTypedIfNull(this.getValue(sessionLocal), this.type);
        }
        return this;
    }
    
    @Override
    public String getName() {
        return DateTimeFormatFunction.NAMES[this.function];
    }
    
    static {
        NAMES = new String[] { "FORMATDATETIME", "PARSEDATETIME" };
        CACHE = new LinkedHashMap<CacheKey, CacheValue>() {
            private static final long serialVersionUID = 1L;
            
            @Override
            protected boolean removeEldestEntry(final Map.Entry<CacheKey, CacheValue> entry) {
                return this.size() > 100;
            }
        };
    }
    
    private static final class CacheKey
    {
        private final String format;
        private final String locale;
        private final String timeZone;
        
        CacheKey(final String format, final String locale, final String timeZone) {
            this.format = format;
            this.locale = locale;
            this.timeZone = timeZone;
        }
        
        @Override
        public int hashCode() {
            return 31 * (31 * (31 * 1 + this.format.hashCode()) + ((this.locale == null) ? 0 : this.locale.hashCode())) + ((this.timeZone == null) ? 0 : this.timeZone.hashCode());
        }
        
        @Override
        public boolean equals(final Object o) {
            if (this == o) {
                return true;
            }
            if (!(o instanceof CacheKey)) {
                return false;
            }
            final CacheKey cacheKey = (CacheKey)o;
            return this.format.equals(cacheKey.format) && Objects.equals(this.locale, cacheKey.locale) && Objects.equals(this.timeZone, cacheKey.timeZone);
        }
    }
    
    private static final class CacheValue
    {
        final DateTimeFormatter formatter;
        final ZoneId zoneId;
        
        CacheValue(final DateTimeFormatter formatter, final ZoneId zoneId) {
            this.formatter = formatter;
            this.zoneId = zoneId;
        }
    }
}
