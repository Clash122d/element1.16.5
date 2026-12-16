// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.datatype.jsr310.deser.key;

import java.io.IOException;
import java.time.DateTimeException;
import java.time.ZoneId;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.DeserializationContext;

public class ZoneIdKeyDeserializer extends Jsr310KeyDeserializer
{
    public static final ZoneIdKeyDeserializer INSTANCE;
    
    private ZoneIdKeyDeserializer() {
    }
    
    @Override
    protected Object deserialize(final String key, final DeserializationContext ctxt) throws IOException {
        try {
            return ZoneId.of(key);
        }
        catch (final DateTimeException e) {
            return this._handleDateTimeException(ctxt, ZoneId.class, e, key);
        }
    }
    
    static {
        INSTANCE = new ZoneIdKeyDeserializer();
    }
}
