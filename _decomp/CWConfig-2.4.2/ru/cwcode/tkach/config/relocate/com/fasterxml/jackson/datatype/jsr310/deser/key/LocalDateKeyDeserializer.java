// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.datatype.jsr310.deser.key;

import java.io.IOException;
import java.time.DateTimeException;
import java.time.format.DateTimeFormatter;
import java.time.LocalDate;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.DeserializationContext;

public class LocalDateKeyDeserializer extends Jsr310KeyDeserializer
{
    public static final LocalDateKeyDeserializer INSTANCE;
    
    private LocalDateKeyDeserializer() {
    }
    
    @Override
    protected LocalDate deserialize(final String key, final DeserializationContext ctxt) throws IOException {
        try {
            return LocalDate.parse(key, DateTimeFormatter.ISO_LOCAL_DATE);
        }
        catch (final DateTimeException e) {
            return this._handleDateTimeException(ctxt, LocalDate.class, e, key);
        }
    }
    
    static {
        INSTANCE = new LocalDateKeyDeserializer();
    }
}
