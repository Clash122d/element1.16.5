// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.datatype.jsr310.deser.key;

import java.io.IOException;
import java.time.DateTimeException;
import java.time.format.DateTimeFormatter;
import java.time.LocalTime;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.DeserializationContext;

public class LocalTimeKeyDeserializer extends Jsr310KeyDeserializer
{
    public static final LocalTimeKeyDeserializer INSTANCE;
    
    private LocalTimeKeyDeserializer() {
    }
    
    @Override
    protected LocalTime deserialize(final String key, final DeserializationContext ctxt) throws IOException {
        try {
            return LocalTime.parse(key, DateTimeFormatter.ISO_LOCAL_TIME);
        }
        catch (final DateTimeException e) {
            return this._handleDateTimeException(ctxt, LocalTime.class, e, key);
        }
    }
    
    static {
        INSTANCE = new LocalTimeKeyDeserializer();
    }
}
