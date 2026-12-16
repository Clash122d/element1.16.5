// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.datatype.jsr310.deser.key;

import java.io.IOException;
import java.time.DateTimeException;
import java.time.ZoneOffset;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.DeserializationContext;

public class ZoneOffsetKeyDeserializer extends Jsr310KeyDeserializer
{
    public static final ZoneOffsetKeyDeserializer INSTANCE;
    
    private ZoneOffsetKeyDeserializer() {
    }
    
    @Override
    protected ZoneOffset deserialize(final String key, final DeserializationContext ctxt) throws IOException {
        try {
            return ZoneOffset.of(key);
        }
        catch (final DateTimeException e) {
            return this._handleDateTimeException(ctxt, ZoneOffset.class, e, key);
        }
    }
    
    static {
        INSTANCE = new ZoneOffsetKeyDeserializer();
    }
}
