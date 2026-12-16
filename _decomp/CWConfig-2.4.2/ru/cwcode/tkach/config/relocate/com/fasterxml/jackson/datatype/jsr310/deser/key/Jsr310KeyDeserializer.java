// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.datatype.jsr310.deser.key;

import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.JsonMappingException;
import java.time.DateTimeException;
import java.io.IOException;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.DeserializationContext;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.KeyDeserializer;

abstract class Jsr310KeyDeserializer extends KeyDeserializer
{
    @Override
    public final Object deserializeKey(final String key, final DeserializationContext ctxt) throws IOException {
        if ("".equals(key)) {
            return null;
        }
        return this.deserialize(key, ctxt);
    }
    
    protected abstract Object deserialize(final String p0, final DeserializationContext p1) throws IOException;
    
    protected <T> T _handleDateTimeException(final DeserializationContext ctxt, final Class<?> type, final DateTimeException e0, final String value) throws IOException {
        try {
            return (T)ctxt.handleWeirdKey(type, value, "Failed to deserialize %s: (%s) %s", type.getName(), e0.getClass().getName(), e0.getMessage());
        }
        catch (final JsonMappingException e) {
            e.initCause(e0);
            throw e;
        }
        catch (final IOException e2) {
            if (null == e2.getCause()) {
                e2.initCause(e0);
            }
            throw JsonMappingException.fromUnexpectedIOE(e2);
        }
    }
}
