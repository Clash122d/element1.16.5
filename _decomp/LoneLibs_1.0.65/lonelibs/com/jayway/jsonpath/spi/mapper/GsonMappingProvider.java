// 
// Decompiled by Procyon v0.6.0
// 

package lonelibs.com.jayway.jsonpath.spi.mapper;

import org.slf4j.LoggerFactory;
import com.google.gson.reflect.TypeToken;
import lonelibs.com.jayway.jsonpath.TypeRef;
import com.google.gson.JsonElement;
import lonelibs.com.jayway.jsonpath.Configuration;
import lonelibs.com.jayway.jsonpath.JsonPathException;
import com.google.gson.Gson;
import java.util.concurrent.Callable;
import org.slf4j.Logger;

public class GsonMappingProvider implements MappingProvider
{
    private static final Logger logger;
    private final Callable<Gson> factory;
    
    public GsonMappingProvider(final Gson gson) {
        this(new Callable<Gson>() {
            @Override
            public Gson call() {
                return gson;
            }
        });
    }
    
    public GsonMappingProvider(final Callable<Gson> factory) {
        this.factory = factory;
    }
    
    public GsonMappingProvider() {
        try {
            Class.forName("com.google.gson.Gson");
            this.factory = new Callable<Gson>() {
                @Override
                public Gson call() {
                    return new Gson();
                }
            };
        }
        catch (final ClassNotFoundException e) {
            GsonMappingProvider.logger.error("Gson not found on class path. No converters configured.");
            throw new JsonPathException("Gson not found on path", e);
        }
    }
    
    @Override
    public <T> T map(final Object source, final Class<T> targetType, final Configuration configuration) {
        if (source == null) {
            return null;
        }
        try {
            return this.factory.call().getAdapter(targetType).fromJsonTree((JsonElement)source);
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
        try {
            return (T)this.factory.call().getAdapter(TypeToken.get(targetType.getType())).fromJsonTree((JsonElement)source);
        }
        catch (final Exception e) {
            throw new MappingException(e);
        }
    }
    
    static {
        logger = LoggerFactory.getLogger(GsonMappingProvider.class);
    }
}
