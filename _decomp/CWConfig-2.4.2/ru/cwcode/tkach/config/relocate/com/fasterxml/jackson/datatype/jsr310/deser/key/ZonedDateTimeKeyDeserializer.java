// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.datatype.jsr310.deser.key;

import java.io.IOException;
import java.time.DateTimeException;
import java.time.ZonedDateTime;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.DeserializationContext;

public class ZonedDateTimeKeyDeserializer extends Jsr310KeyDeserializer
{
    public static final ZonedDateTimeKeyDeserializer INSTANCE;
    
    private ZonedDateTimeKeyDeserializer() {
    }
    
    @Override
    protected ZonedDateTime deserialize(final String key, final DeserializationContext ctxt) throws IOException {
        try {
            return ZonedDateTime.parse(key);
        }
        catch (final DateTimeException e) {
            return this._handleDateTimeException(ctxt, ZonedDateTime.class, e, key);
        }
    }
    
    static {
        INSTANCE = new ZonedDateTimeKeyDeserializer();
    }
}
