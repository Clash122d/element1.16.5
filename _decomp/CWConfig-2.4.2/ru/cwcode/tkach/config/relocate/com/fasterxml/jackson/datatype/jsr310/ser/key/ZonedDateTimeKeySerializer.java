// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.datatype.jsr310.ser.key;

import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.core.JsonProcessingException;
import java.io.IOException;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.datatype.jsr310.DecimalUtils;
import java.time.temporal.TemporalAccessor;
import java.time.format.DateTimeFormatter;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.SerializationFeature;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.SerializerProvider;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.core.JsonGenerator;
import java.time.ZonedDateTime;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.JsonSerializer;

public class ZonedDateTimeKeySerializer extends JsonSerializer<ZonedDateTime>
{
    public static final ZonedDateTimeKeySerializer INSTANCE;
    
    private ZonedDateTimeKeySerializer() {
    }
    
    @Override
    public void serialize(final ZonedDateTime value, final JsonGenerator gen, final SerializerProvider serializers) throws IOException, JsonProcessingException {
        if (serializers.isEnabled(SerializationFeature.WRITE_DATES_WITH_ZONE_ID)) {
            gen.writeFieldName(DateTimeFormatter.ISO_ZONED_DATE_TIME.format(value));
        }
        else if (useTimestamps(serializers)) {
            if (useNanos(serializers)) {
                gen.writeFieldName(DecimalUtils.toBigDecimal(value.toEpochSecond(), value.getNano()).toString());
            }
            else {
                gen.writeFieldName(String.valueOf(value.toInstant().toEpochMilli()));
            }
        }
        else {
            gen.writeFieldName(DateTimeFormatter.ISO_OFFSET_DATE_TIME.format(value));
        }
    }
    
    private static boolean useNanos(final SerializerProvider serializers) {
        return serializers.isEnabled(SerializationFeature.WRITE_DATE_TIMESTAMPS_AS_NANOSECONDS);
    }
    
    private static boolean useTimestamps(final SerializerProvider serializers) {
        return serializers.isEnabled(SerializationFeature.WRITE_DATE_KEYS_AS_TIMESTAMPS);
    }
    
    static {
        INSTANCE = new ZonedDateTimeKeySerializer();
    }
}
