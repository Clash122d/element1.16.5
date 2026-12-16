// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.datatype.jsr310.deser.key;

import java.io.IOException;
import java.time.DateTimeException;
import java.time.Duration;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.DeserializationContext;

public class DurationKeyDeserializer extends Jsr310KeyDeserializer
{
    public static final DurationKeyDeserializer INSTANCE;
    
    private DurationKeyDeserializer() {
    }
    
    @Override
    protected Duration deserialize(final String key, final DeserializationContext ctxt) throws IOException {
        try {
            return Duration.parse(key);
        }
        catch (final DateTimeException e) {
            return this._handleDateTimeException(ctxt, Duration.class, e, key);
        }
    }
    
    static {
        INSTANCE = new DurationKeyDeserializer();
    }
}
