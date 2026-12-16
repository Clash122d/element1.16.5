// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.format.jackson;

import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.JacksonException;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.JsonToken;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.DeserializationContext;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.JsonParser;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.JsonProcessingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.Module;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.JsonDeserializer;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.module.SimpleModule;
import com.fasterxml.jackson.dataformat.xml.ser.ToXmlGenerator;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.dataformat.xml.XmlMapper;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.ObjectMapper;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.format.FormatMapper;

public final class JacksonXmlFormatMapper implements FormatMapper
{
    public static final String SHORT_NAME = "jackson-xml";
    private final ObjectMapper objectMapper;
    
    public JacksonXmlFormatMapper() {
        this((ObjectMapper)createXmlMapper());
    }
    
    public JacksonXmlFormatMapper(final ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }
    
    private static XmlMapper createXmlMapper() {
        final XmlMapper xmlMapper = new XmlMapper();
        xmlMapper.findAndRegisterModules();
        xmlMapper.configure(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS, false);
        xmlMapper.enable(ToXmlGenerator.Feature.WRITE_NULLS_AS_XSI_NIL);
        final SimpleModule module = new SimpleModule();
        module.addDeserializer(String[].class, new StringArrayDeserializer());
        xmlMapper.registerModule((Module)module);
        return xmlMapper;
    }
    
    @Override
    public <T> T fromString(final CharSequence charSequence, final JavaType<T> javaType, final WrapperOptions wrapperOptions) {
        if (javaType.getJavaType() == String.class || javaType.getJavaType() == Object.class) {
            return (T)charSequence.toString();
        }
        try {
            return this.objectMapper.readValue(charSequence.toString(), this.objectMapper.constructType(javaType.getJavaType()));
        }
        catch (final JsonProcessingException e) {
            throw new IllegalArgumentException("Could not deserialize string to java type: " + javaType, (Throwable)e);
        }
    }
    
    @Override
    public <T> String toString(final T value, final JavaType<T> javaType, final WrapperOptions wrapperOptions) {
        if (javaType.getJavaType() == String.class || javaType.getJavaType() == Object.class) {
            return (String)value;
        }
        return this.writeValueAsString(value, javaType, javaType.getJavaType());
    }
    
    private <T> String writeValueAsString(final Object value, final JavaType<T> javaType, final Type type) {
        try {
            return this.objectMapper.writerFor(this.objectMapper.constructType(type)).writeValueAsString(value);
        }
        catch (final JsonProcessingException e) {
            throw new IllegalArgumentException("Could not serialize object of java type: " + javaType, (Throwable)e);
        }
    }
    
    private static class StringArrayDeserializer extends JsonDeserializer<String[]>
    {
        @Override
        public String[] deserialize(final JsonParser jp, final DeserializationContext deserializationContext) throws IOException {
            final ArrayList<String> result = new ArrayList<String>();
            JsonToken token;
            while ((token = jp.nextValue()) != JsonToken.END_OBJECT) {
                if (token.isScalarValue()) {
                    result.add(jp.getValueAsString());
                }
            }
            return result.toArray(String[]::new);
        }
    }
}
