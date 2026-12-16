// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.datatype.jsr310.deser;

import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.core.JacksonException;
import java.util.regex.Matcher;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.datatype.jsr310.DecimalUtils;
import java.math.BigDecimal;
import java.time.DateTimeException;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.core.io.NumberInput;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.DeserializationFeature;
import java.io.IOException;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.core.JsonToken;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.JsonDeserializer;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.core.JsonParser;
import java.util.Objects;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.BeanProperty;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.DeserializationContext;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.datatype.jsr310.JavaTimeFeature;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.core.util.JacksonFeatureSet;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.annotation.JsonFormat;
import java.time.format.DateTimeFormatter;
import java.time.ZoneId;
import java.util.function.BiFunction;
import java.time.temporal.TemporalAccessor;
import java.util.function.Function;
import java.time.ZonedDateTime;
import java.time.OffsetDateTime;
import java.time.Instant;
import java.util.regex.Pattern;
import java.time.temporal.Temporal;

public class InstantDeserializer<T extends Temporal> extends JSR310DateTimeDeserializerBase<T>
{
    private static final long serialVersionUID = 1L;
    private static final boolean DEFAULT_NORMALIZE_ZONE_ID;
    private static final boolean DEFAULT_ALWAYS_ALLOW_STRINGIFIED_DATE_TIMESTAMPS;
    protected static final Pattern ISO8601_COLONLESS_OFFSET_REGEX;
    public static final InstantDeserializer<Instant> INSTANT;
    public static final InstantDeserializer<OffsetDateTime> OFFSET_DATE_TIME;
    public static final InstantDeserializer<ZonedDateTime> ZONED_DATE_TIME;
    protected final Function<FromIntegerArguments, T> fromMilliseconds;
    protected final Function<FromDecimalArguments, T> fromNanoseconds;
    protected final Function<TemporalAccessor, T> parsedToValue;
    protected final BiFunction<T, ZoneId, T> adjust;
    protected final boolean replaceZeroOffsetAsZ;
    protected final Boolean _adjustToContextTZOverride;
    protected final Boolean _readTimestampsAsNanosOverride;
    protected final boolean _normalizeZoneId;
    protected final boolean _alwaysAllowStringifiedDateTimestamps;
    
    protected InstantDeserializer(final Class<T> supportedType, final DateTimeFormatter formatter, final Function<TemporalAccessor, T> parsedToValue, final Function<FromIntegerArguments, T> fromMilliseconds, final Function<FromDecimalArguments, T> fromNanoseconds, final BiFunction<T, ZoneId, T> adjust, final boolean replaceZeroOffsetAsZ, final boolean normalizeZoneId, final boolean readNumericStringsAsTimestamp) {
        super(supportedType, formatter);
        this.parsedToValue = parsedToValue;
        this.fromMilliseconds = fromMilliseconds;
        this.fromNanoseconds = fromNanoseconds;
        this.adjust = (BiFunction<T, ZoneId, T>)((adjust == null) ? ((d, z) -> d) : adjust);
        this.replaceZeroOffsetAsZ = replaceZeroOffsetAsZ;
        this._adjustToContextTZOverride = null;
        this._readTimestampsAsNanosOverride = null;
        this._normalizeZoneId = normalizeZoneId;
        this._alwaysAllowStringifiedDateTimestamps = readNumericStringsAsTimestamp;
    }
    
    @Deprecated
    protected InstantDeserializer(final Class<T> supportedType, final DateTimeFormatter formatter, final Function<TemporalAccessor, T> parsedToValue, final Function<FromIntegerArguments, T> fromMilliseconds, final Function<FromDecimalArguments, T> fromNanoseconds, final BiFunction<T, ZoneId, T> adjust, final boolean replaceZeroOffsetAsZ) {
        this(supportedType, formatter, parsedToValue, fromMilliseconds, fromNanoseconds, adjust, replaceZeroOffsetAsZ, InstantDeserializer.DEFAULT_NORMALIZE_ZONE_ID, InstantDeserializer.DEFAULT_ALWAYS_ALLOW_STRINGIFIED_DATE_TIMESTAMPS);
    }
    
    protected InstantDeserializer(final InstantDeserializer<T> base, final DateTimeFormatter f) {
        super(base.handledType(), f);
        this.parsedToValue = base.parsedToValue;
        this.fromMilliseconds = base.fromMilliseconds;
        this.fromNanoseconds = base.fromNanoseconds;
        this.adjust = base.adjust;
        this.replaceZeroOffsetAsZ = (this._formatter == DateTimeFormatter.ISO_INSTANT);
        this._adjustToContextTZOverride = base._adjustToContextTZOverride;
        this._readTimestampsAsNanosOverride = base._readTimestampsAsNanosOverride;
        this._normalizeZoneId = base._normalizeZoneId;
        this._alwaysAllowStringifiedDateTimestamps = base._alwaysAllowStringifiedDateTimestamps;
    }
    
    protected InstantDeserializer(final InstantDeserializer<T> base, final Boolean adjustToContextTimezoneOverride) {
        super(base.handledType(), base._formatter);
        this.parsedToValue = base.parsedToValue;
        this.fromMilliseconds = base.fromMilliseconds;
        this.fromNanoseconds = base.fromNanoseconds;
        this.adjust = base.adjust;
        this.replaceZeroOffsetAsZ = base.replaceZeroOffsetAsZ;
        this._adjustToContextTZOverride = adjustToContextTimezoneOverride;
        this._readTimestampsAsNanosOverride = base._readTimestampsAsNanosOverride;
        this._normalizeZoneId = base._normalizeZoneId;
        this._alwaysAllowStringifiedDateTimestamps = base._alwaysAllowStringifiedDateTimestamps;
    }
    
    protected InstantDeserializer(final InstantDeserializer<T> base, final DateTimeFormatter f, final Boolean leniency) {
        super(base.handledType(), f, leniency);
        this.parsedToValue = base.parsedToValue;
        this.fromMilliseconds = base.fromMilliseconds;
        this.fromNanoseconds = base.fromNanoseconds;
        this.adjust = base.adjust;
        this.replaceZeroOffsetAsZ = (this._formatter == DateTimeFormatter.ISO_INSTANT);
        this._adjustToContextTZOverride = base._adjustToContextTZOverride;
        this._readTimestampsAsNanosOverride = base._readTimestampsAsNanosOverride;
        this._normalizeZoneId = base._normalizeZoneId;
        this._alwaysAllowStringifiedDateTimestamps = base._alwaysAllowStringifiedDateTimestamps;
    }
    
    protected InstantDeserializer(final InstantDeserializer<T> base, final Boolean leniency, final DateTimeFormatter formatter, final JsonFormat.Shape shape, final Boolean adjustToContextTimezoneOverride, final Boolean readTimestampsAsNanosOverride) {
        super(base, leniency, formatter, shape);
        this.parsedToValue = base.parsedToValue;
        this.fromMilliseconds = base.fromMilliseconds;
        this.fromNanoseconds = base.fromNanoseconds;
        this.adjust = base.adjust;
        this.replaceZeroOffsetAsZ = base.replaceZeroOffsetAsZ;
        this._adjustToContextTZOverride = adjustToContextTimezoneOverride;
        this._readTimestampsAsNanosOverride = readTimestampsAsNanosOverride;
        this._normalizeZoneId = base._normalizeZoneId;
        this._alwaysAllowStringifiedDateTimestamps = base._alwaysAllowStringifiedDateTimestamps;
    }
    
    protected InstantDeserializer(final InstantDeserializer<T> base, final JacksonFeatureSet<JavaTimeFeature> features) {
        super(base.handledType(), base._formatter);
        this.parsedToValue = base.parsedToValue;
        this.fromMilliseconds = base.fromMilliseconds;
        this.fromNanoseconds = base.fromNanoseconds;
        this.adjust = base.adjust;
        this.replaceZeroOffsetAsZ = base.replaceZeroOffsetAsZ;
        this._adjustToContextTZOverride = base._adjustToContextTZOverride;
        this._readTimestampsAsNanosOverride = base._readTimestampsAsNanosOverride;
        this._normalizeZoneId = features.isEnabled(JavaTimeFeature.NORMALIZE_DESERIALIZED_ZONE_ID);
        this._alwaysAllowStringifiedDateTimestamps = features.isEnabled(JavaTimeFeature.ALWAYS_ALLOW_STRINGIFIED_DATE_TIMESTAMPS);
    }
    
    @Override
    protected InstantDeserializer<T> withDateFormat(final DateTimeFormatter dtf) {
        if (dtf == this._formatter) {
            return this;
        }
        return new InstantDeserializer<T>(this, dtf);
    }
    
    @Override
    protected InstantDeserializer<T> withLeniency(final Boolean leniency) {
        return new InstantDeserializer<T>(this, this._formatter, leniency);
    }
    
    public InstantDeserializer<T> withFeatures(final JacksonFeatureSet<JavaTimeFeature> features) {
        if (this._normalizeZoneId == features.isEnabled(JavaTimeFeature.NORMALIZE_DESERIALIZED_ZONE_ID) && this._alwaysAllowStringifiedDateTimestamps == features.isEnabled(JavaTimeFeature.ALWAYS_ALLOW_STRINGIFIED_DATE_TIMESTAMPS)) {
            return this;
        }
        return new InstantDeserializer<T>(this, features);
    }
    
    @Override
    protected JSR310DateTimeDeserializerBase<?> _withFormatOverrides(final DeserializationContext ctxt, final BeanProperty property, final JsonFormat.Value formatOverrides) {
        final InstantDeserializer<T> deser = (InstantDeserializer)super._withFormatOverrides(ctxt, property, formatOverrides);
        final Boolean adjustToContextTZOverride = formatOverrides.getFeature(JsonFormat.Feature.ADJUST_DATES_TO_CONTEXT_TIME_ZONE);
        final Boolean readTimestampsAsNanosOverride = formatOverrides.getFeature(JsonFormat.Feature.READ_DATE_TIMESTAMPS_AS_NANOSECONDS);
        if (!Objects.equals(adjustToContextTZOverride, deser._adjustToContextTZOverride) || !Objects.equals(readTimestampsAsNanosOverride, deser._readTimestampsAsNanosOverride)) {
            return new InstantDeserializer<Object>(deser, deser._isLenient, deser._formatter, deser._shape, adjustToContextTZOverride, readTimestampsAsNanosOverride);
        }
        return deser;
    }
    
    @Override
    public T deserialize(final JsonParser parser, final DeserializationContext context) throws IOException {
        switch (parser.currentTokenId()) {
            case 8: {
                return this._fromDecimal(context, parser.getDecimalValue());
            }
            case 7: {
                return this._fromLong(context, parser.getLongValue());
            }
            case 6: {
                return this._fromString(parser, context, parser.getText());
            }
            case 1: {
                return this._fromString(parser, context, context.extractScalarFromObject(parser, this, this.handledType()));
            }
            case 12: {
                return (T)parser.getEmbeddedObject();
            }
            case 3: {
                return this._deserializeFromArray(parser, context);
            }
            default: {
                return this._handleUnexpectedToken(context, parser, JsonToken.VALUE_STRING, JsonToken.VALUE_NUMBER_INT, JsonToken.VALUE_NUMBER_FLOAT);
            }
        }
    }
    
    protected boolean shouldAdjustToContextTimezone(final DeserializationContext context) {
        return (this._adjustToContextTZOverride != null) ? this._adjustToContextTZOverride : context.isEnabled(DeserializationFeature.ADJUST_DATES_TO_CONTEXT_TIME_ZONE);
    }
    
    protected boolean shouldReadTimestampsAsNanoseconds(final DeserializationContext context) {
        return (this._readTimestampsAsNanosOverride != null) ? this._readTimestampsAsNanosOverride : context.isEnabled(DeserializationFeature.READ_DATE_TIMESTAMPS_AS_NANOSECONDS);
    }
    
    protected int _countPeriods(final String str) {
        int commas = 0;
        for (int i = 0, end = str.length(); i < end; ++i) {
            final int ch = str.charAt(i);
            if (ch < 48 || ch > 57) {
                if (ch != 46) {
                    return -1;
                }
                ++commas;
            }
        }
        return commas;
    }
    
    protected T _fromString(final JsonParser p, final DeserializationContext ctxt, final String string0) throws IOException {
        String string = string0.trim();
        if (string.length() == 0) {
            return this._fromEmptyString(p, ctxt, string);
        }
        if (this._alwaysAllowStringifiedDateTimestamps || this._formatter == DateTimeFormatter.ISO_INSTANT || this._formatter == DateTimeFormatter.ISO_OFFSET_DATE_TIME || this._formatter == DateTimeFormatter.ISO_ZONED_DATE_TIME) {
            final int dots = this._countPeriods(string);
            if (dots >= 0) {
                try {
                    if (dots == 0) {
                        return this._fromLong(ctxt, NumberInput.parseLong(string));
                    }
                    if (dots == 1) {
                        return this._fromDecimal(ctxt, NumberInput.parseBigDecimal(string, false));
                    }
                }
                catch (final NumberFormatException ex) {}
            }
            string = this.replaceZeroOffsetAsZIfNecessary(string);
        }
        if (this._formatter == DateTimeFormatter.ISO_OFFSET_DATE_TIME || this._formatter == DateTimeFormatter.ISO_ZONED_DATE_TIME) {
            string = this.addInColonToOffsetIfMissing(string);
        }
        T value;
        try {
            final TemporalAccessor acc = this._formatter.parse(string);
            value = this.parsedToValue.apply(acc);
            if (this.shouldAdjustToContextTimezone(ctxt)) {
                return this.adjust.apply(value, this.getZone(ctxt));
            }
        }
        catch (final DateTimeException e) {
            value = this._handleDateTimeException(ctxt, e, string);
        }
        return value;
    }
    
    protected T _fromLong(final DeserializationContext context, final long timestamp) {
        if (this.shouldReadTimestampsAsNanoseconds(context)) {
            return this.fromNanoseconds.apply(new FromDecimalArguments(timestamp, 0, this.getZone(context)));
        }
        return this.fromMilliseconds.apply(new FromIntegerArguments(timestamp, this.getZone(context)));
    }
    
    protected T _fromDecimal(final DeserializationContext context, final BigDecimal value) {
        final FromDecimalArguments args = DecimalUtils.extractSecondsAndNanos(value, (s, ns) -> new FromDecimalArguments(s, ns, this.getZone(context)));
        return this.fromNanoseconds.apply(args);
    }
    
    private ZoneId getZone(final DeserializationContext context) {
        if (this._valueClass == Instant.class) {
            return null;
        }
        final ZoneId zoneId = context.getTimeZone().toZoneId();
        return this._normalizeZoneId ? zoneId.normalized() : zoneId;
    }
    
    private String replaceZeroOffsetAsZIfNecessary(final String text) {
        if (this.replaceZeroOffsetAsZ) {
            return replaceZeroOffsetAsZ(text);
        }
        return text;
    }
    
    private static String replaceZeroOffsetAsZ(final String text) {
        final int plusIndex = text.lastIndexOf(43);
        if (plusIndex < 0) {
            return text;
        }
        final int maybeOffsetIndex = plusIndex + 1;
        final int remaining = text.length() - maybeOffsetIndex;
        switch (remaining) {
            case 2: {
                return text.regionMatches(maybeOffsetIndex, "00", 0, remaining) ? (text.substring(0, plusIndex) + 'Z') : text;
            }
            case 4: {
                return text.regionMatches(maybeOffsetIndex, "0000", 0, remaining) ? (text.substring(0, plusIndex) + 'Z') : text;
            }
            case 5: {
                return text.regionMatches(maybeOffsetIndex, "00:00", 0, remaining) ? (text.substring(0, plusIndex) + 'Z') : text;
            }
            default: {
                return text;
            }
        }
    }
    
    private String addInColonToOffsetIfMissing(final String text) {
        final Matcher matcher = InstantDeserializer.ISO8601_COLONLESS_OFFSET_REGEX.matcher(text);
        if (matcher.find()) {
            final StringBuilder sb = new StringBuilder(matcher.group(0));
            sb.insert(3, ":");
            return matcher.replaceFirst(sb.toString());
        }
        return text;
    }
    
    static {
        DEFAULT_NORMALIZE_ZONE_ID = JavaTimeFeature.NORMALIZE_DESERIALIZED_ZONE_ID.enabledByDefault();
        DEFAULT_ALWAYS_ALLOW_STRINGIFIED_DATE_TIMESTAMPS = JavaTimeFeature.ALWAYS_ALLOW_STRINGIFIED_DATE_TIMESTAMPS.enabledByDefault();
        ISO8601_COLONLESS_OFFSET_REGEX = Pattern.compile("[+-][0-9]{4}(?=\\[|$)");
        INSTANT = new InstantDeserializer<Instant>(Instant.class, DateTimeFormatter.ISO_INSTANT, Instant::from, a -> Instant.ofEpochMilli(a.value), a -> Instant.ofEpochSecond(a.integer, a.fraction), (BiFunction<Instant, ZoneId, Instant>)null, true, InstantDeserializer.DEFAULT_NORMALIZE_ZONE_ID, InstantDeserializer.DEFAULT_ALWAYS_ALLOW_STRINGIFIED_DATE_TIMESTAMPS);
        OFFSET_DATE_TIME = new InstantDeserializer<OffsetDateTime>(OffsetDateTime.class, DateTimeFormatter.ISO_OFFSET_DATE_TIME, OffsetDateTime::from, a -> OffsetDateTime.ofInstant(Instant.ofEpochMilli(a.value), a.zoneId), a -> OffsetDateTime.ofInstant(Instant.ofEpochSecond(a.integer, a.fraction), a.zoneId), (d, z) -> (d.isEqual(OffsetDateTime.MIN) || d.isEqual(OffsetDateTime.MAX)) ? d : d.withOffsetSameInstant(z.getRules().getOffset(d.toLocalDateTime())), true, InstantDeserializer.DEFAULT_NORMALIZE_ZONE_ID, InstantDeserializer.DEFAULT_ALWAYS_ALLOW_STRINGIFIED_DATE_TIMESTAMPS);
        ZONED_DATE_TIME = new InstantDeserializer<ZonedDateTime>(ZonedDateTime.class, DateTimeFormatter.ISO_ZONED_DATE_TIME, ZonedDateTime::from, a -> ZonedDateTime.ofInstant(Instant.ofEpochMilli(a.value), a.zoneId), a -> ZonedDateTime.ofInstant(Instant.ofEpochSecond(a.integer, a.fraction), a.zoneId), ZonedDateTime::withZoneSameInstant, false, InstantDeserializer.DEFAULT_NORMALIZE_ZONE_ID, InstantDeserializer.DEFAULT_ALWAYS_ALLOW_STRINGIFIED_DATE_TIMESTAMPS);
    }
    
    public static class FromIntegerArguments
    {
        public final long value;
        public final ZoneId zoneId;
        
        FromIntegerArguments(final long value, final ZoneId zoneId) {
            this.value = value;
            this.zoneId = zoneId;
        }
    }
    
    public static class FromDecimalArguments
    {
        public final long integer;
        public final int fraction;
        public final ZoneId zoneId;
        
        FromDecimalArguments(final long integer, final int fraction, final ZoneId zoneId) {
            this.integer = integer;
            this.fraction = fraction;
            this.zoneId = zoneId;
        }
    }
}
