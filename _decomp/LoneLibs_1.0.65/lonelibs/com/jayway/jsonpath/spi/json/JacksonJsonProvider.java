// 
// Decompiled by Procyon v0.6.0
// 

package lonelibs.com.jayway.jsonpath.spi.json;

import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import com.fasterxml.jackson.core.JsonGenerator;
import java.io.Writer;
import java.io.StringWriter;
import java.io.Reader;
import java.io.InputStreamReader;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.io.IOException;
import lonelibs.com.jayway.jsonpath.InvalidJsonException;
import com.fasterxml.jackson.databind.ObjectReader;
import com.fasterxml.jackson.databind.ObjectMapper;

public class JacksonJsonProvider extends AbstractJsonProvider
{
    private static final ObjectMapper defaultObjectMapper;
    private static final ObjectReader defaultObjectReader;
    protected ObjectMapper objectMapper;
    protected ObjectReader objectReader;
    
    public ObjectMapper getObjectMapper() {
        return this.objectMapper;
    }
    
    public JacksonJsonProvider() {
        this(JacksonJsonProvider.defaultObjectMapper, JacksonJsonProvider.defaultObjectReader);
    }
    
    public JacksonJsonProvider(final ObjectMapper objectMapper) {
        this(objectMapper, objectMapper.reader().forType((Class)Object.class));
    }
    
    public JacksonJsonProvider(final ObjectMapper objectMapper, final ObjectReader objectReader) {
        this.objectMapper = objectMapper;
        this.objectReader = objectReader;
    }
    
    @Override
    public Object parse(final String json) throws InvalidJsonException {
        try {
            return this.objectReader.readValue(json);
        }
        catch (final IOException e) {
            throw new InvalidJsonException(e, json);
        }
    }
    
    @Override
    public Object parse(final byte[] json) throws InvalidJsonException {
        try {
            return this.objectReader.readValue(json);
        }
        catch (final IOException e) {
            throw new InvalidJsonException(e, new String(json, StandardCharsets.UTF_8));
        }
    }
    
    @Override
    public Object parse(final InputStream jsonStream, final String charset) throws InvalidJsonException {
        try {
            return this.objectReader.readValue((Reader)new InputStreamReader(jsonStream, charset));
        }
        catch (final IOException e) {
            throw new InvalidJsonException(e);
        }
    }
    
    @Override
    public String toJson(final Object obj) {
        final StringWriter writer = new StringWriter();
        try {
            final JsonGenerator generator = this.objectMapper.getFactory().createGenerator((Writer)writer);
            this.objectMapper.writeValue(generator, obj);
            writer.flush();
            writer.close();
            generator.close();
            return writer.getBuffer().toString();
        }
        catch (final IOException e) {
            throw new InvalidJsonException(e);
        }
    }
    
    @Override
    public List<Object> createArray() {
        return new LinkedList<Object>();
    }
    
    @Override
    public Object createMap() {
        return new LinkedHashMap();
    }
    
    static {
        defaultObjectMapper = new ObjectMapper();
        defaultObjectReader = JacksonJsonProvider.defaultObjectMapper.reader().forType((Class)Object.class);
    }
}
