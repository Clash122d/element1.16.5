// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.datatype.jsr310.deser.key;

import java.io.IOException;
import java.time.DateTimeException;
import java.time.format.DateTimeFormatter;
import java.time.Instant;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.DeserializationContext;

public class InstantKeyDeserializer extends Jsr310KeyDeserializer
{
    public static final InstantKeyDeserializer INSTANCE;
    
    private InstantKeyDeserializer() {
    }
    
    @Override
    protected Instant deserialize(final String key, final DeserializationContext ctxt) throws IOException {
        try {
            return DateTimeFormatter.ISO_INSTANT.parse(key, Instant::from);
        }
        catch (final DateTimeException e) {
            return this._handleDateTimeException(ctxt, Instant.class, e, key);
        }
    }
    
    static {
        INSTANCE = new InstantKeyDeserializer();
    }
}
