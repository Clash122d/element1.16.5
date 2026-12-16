// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.datatype.jsr310.deser.key;

import java.io.IOException;
import java.time.DateTimeException;
import java.time.format.DateTimeFormatter;
import java.time.OffsetTime;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.DeserializationContext;

public class OffsetTimeKeyDeserializer extends Jsr310KeyDeserializer
{
    public static final OffsetTimeKeyDeserializer INSTANCE;
    
    private OffsetTimeKeyDeserializer() {
    }
    
    @Override
    protected OffsetTime deserialize(final String key, final DeserializationContext ctxt) throws IOException {
        try {
            return OffsetTime.parse(key, DateTimeFormatter.ISO_OFFSET_TIME);
        }
        catch (final DateTimeException e) {
            return this._handleDateTimeException(ctxt, OffsetTime.class, e, key);
        }
    }
    
    static {
        INSTANCE = new OffsetTimeKeyDeserializer();
    }
}
