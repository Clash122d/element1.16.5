// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.format.jackson;

import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.JsonProcessingException;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.ObjectMapper;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.format.AbstractJsonFormatMapper;

public final class JacksonJsonFormatMapper extends AbstractJsonFormatMapper
{
    public static final String SHORT_NAME = "jackson";
    private final ObjectMapper objectMapper;
    
    public JacksonJsonFormatMapper() {
        this(new ObjectMapper().findAndRegisterModules());
    }
    
    public JacksonJsonFormatMapper(final ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }
    
    public <T> T fromString(final CharSequence charSequence, final Type type) {
        try {
            return this.objectMapper.readValue(charSequence.toString(), this.objectMapper.constructType(type));
        }
        catch (final JsonProcessingException e) {
            throw new IllegalArgumentException("Could not deserialize string to java type: " + type, (Throwable)e);
        }
    }
    
    public <T> String toString(final T value, final Type type) {
        try {
            return this.objectMapper.writerFor(this.objectMapper.constructType(type)).writeValueAsString(value);
        }
        catch (final JsonProcessingException e) {
            throw new IllegalArgumentException("Could not serialize object of java type: " + type, (Throwable)e);
        }
    }
}
