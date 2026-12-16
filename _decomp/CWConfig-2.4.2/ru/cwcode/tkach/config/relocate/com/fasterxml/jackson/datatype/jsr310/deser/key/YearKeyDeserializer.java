// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.datatype.jsr310.deser.key;

import java.io.IOException;
import java.time.DateTimeException;
import java.time.Year;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.DeserializationContext;

public class YearKeyDeserializer extends Jsr310KeyDeserializer
{
    public static final YearKeyDeserializer INSTANCE;
    
    protected YearKeyDeserializer() {
    }
    
    @Override
    protected Year deserialize(final String key, final DeserializationContext ctxt) throws IOException {
        try {
            return Year.of(Integer.parseInt(key));
        }
        catch (final NumberFormatException nfe) {
            return this._handleDateTimeException(ctxt, Year.class, new DateTimeException("Number format exception", nfe), key);
        }
        catch (final DateTimeException dte) {
            return this._handleDateTimeException(ctxt, Year.class, dte, key);
        }
    }
    
    static {
        INSTANCE = new YearKeyDeserializer();
    }
}
