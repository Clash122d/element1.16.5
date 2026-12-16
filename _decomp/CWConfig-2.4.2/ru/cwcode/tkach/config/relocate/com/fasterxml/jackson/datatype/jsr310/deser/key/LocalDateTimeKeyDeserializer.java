// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.datatype.jsr310.deser.key;

import java.io.IOException;
import java.time.DateTimeException;
import java.time.format.DateTimeFormatter;
import java.time.LocalDateTime;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.DeserializationContext;

public class LocalDateTimeKeyDeserializer extends Jsr310KeyDeserializer
{
    public static final LocalDateTimeKeyDeserializer INSTANCE;
    
    private LocalDateTimeKeyDeserializer() {
    }
    
    @Override
    protected LocalDateTime deserialize(final String key, final DeserializationContext ctxt) throws IOException {
        try {
            return LocalDateTime.parse(key, DateTimeFormatter.ISO_LOCAL_DATE_TIME);
        }
        catch (final DateTimeException e) {
            return this._handleDateTimeException(ctxt, LocalDateTime.class, e, key);
        }
    }
    
    static {
        INSTANCE = new LocalDateTimeKeyDeserializer();
    }
}
