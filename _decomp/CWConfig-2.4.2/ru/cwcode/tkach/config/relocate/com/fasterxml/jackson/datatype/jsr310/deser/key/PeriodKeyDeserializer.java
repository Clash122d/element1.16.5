// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.datatype.jsr310.deser.key;

import java.io.IOException;
import java.time.DateTimeException;
import java.time.Period;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.DeserializationContext;

public class PeriodKeyDeserializer extends Jsr310KeyDeserializer
{
    public static final PeriodKeyDeserializer INSTANCE;
    
    private PeriodKeyDeserializer() {
    }
    
    @Override
    protected Period deserialize(final String key, final DeserializationContext ctxt) throws IOException {
        try {
            return Period.parse(key);
        }
        catch (final DateTimeException e) {
            return this._handleDateTimeException(ctxt, Period.class, e, key);
        }
    }
    
    static {
        INSTANCE = new PeriodKeyDeserializer();
    }
}
