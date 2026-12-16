// 
// Decompiled by Procyon v0.6.0
// 

package lonelibs.com.jayway.jsonpath.spi.mapper;

import com.fasterxml.jackson.databind.JavaType;
import lonelibs.com.jayway.jsonpath.TypeRef;
import lonelibs.com.jayway.jsonpath.Configuration;
import com.fasterxml.jackson.databind.ObjectMapper;

public class JacksonMappingProvider implements MappingProvider
{
    private final ObjectMapper objectMapper;
    
    public JacksonMappingProvider() {
        this(new ObjectMapper());
    }
    
    public JacksonMappingProvider(final ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }
    
    @Override
    public <T> T map(final Object source, final Class<T> targetType, final Configuration configuration) {
        if (source == null) {
            return null;
        }
        try {
            return (T)this.objectMapper.convertValue(source, (Class)targetType);
        }
        catch (final Exception e) {
            throw new MappingException(e);
        }
    }
    
    @Override
    public <T> T map(final Object source, final TypeRef<T> targetType, final Configuration configuration) {
        if (source == null) {
            return null;
        }
        final JavaType type = this.objectMapper.getTypeFactory().constructType(targetType.getType());
        try {
            return (T)this.objectMapper.convertValue(source, type);
        }
        catch (final Exception e) {
            throw new MappingException(e);
        }
    }
}
