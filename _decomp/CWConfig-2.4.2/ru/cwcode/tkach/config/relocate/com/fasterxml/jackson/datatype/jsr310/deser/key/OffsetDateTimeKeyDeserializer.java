// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.datatype.jsr310.deser.key;

import java.io.IOException;
import java.time.DateTimeException;
import java.time.format.DateTimeFormatter;
import java.time.OffsetDateTime;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.DeserializationContext;

public class OffsetDateTimeKeyDeserializer extends Jsr310KeyDeserializer
{
    public static final OffsetDateTimeKeyDeserializer INSTANCE;
    
    private OffsetDateTimeKeyDeserializer() {
    }
    
    @Override
    protected OffsetDateTime deserialize(final String key, final DeserializationContext ctxt) throws IOException {
        try {
            return OffsetDateTime.parse(key, DateTimeFormatter.ISO_OFFSET_DATE_TIME);
        }
        catch (final DateTimeException e) {
            return this._handleDateTimeException(ctxt, OffsetDateTime.class, e, key);
        }
    }
    
    static {
        INSTANCE = new OffsetDateTimeKeyDeserializer();
    }
}
