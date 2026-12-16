// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.datatype.jsr310.ser.key;

import java.io.IOException;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.JsonMappingException;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.SerializerProvider;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.core.JsonGenerator;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.JsonSerializer;

@Deprecated
public class Jsr310NullKeySerializer extends JsonSerializer<Object>
{
    public static final String NULL_KEY = "";
    
    @Override
    public void serialize(final Object value, final JsonGenerator gen, final SerializerProvider serializers) throws IOException {
        if (value != null) {
            throw JsonMappingException.from(gen, "Jsr310NullKeySerializer is only for serializing null values.");
        }
        gen.writeFieldName("");
    }
}
