// 
// Decompiled by Procyon v0.6.0
// 

package lonelibs.com.jayway.jsonpath.internal.path;

import org.slf4j.LoggerFactory;
import lonelibs.com.jayway.jsonpath.spi.mapper.MappingException;
import lonelibs.com.jayway.jsonpath.internal.Path;
import java.util.HashMap;
import lonelibs.com.jayway.jsonpath.Configuration;
import org.slf4j.Logger;
import lonelibs.com.jayway.jsonpath.Predicate;

public class PredicateContextImpl implements Predicate.PredicateContext
{
    private static final Logger logger;
    private final Object contextDocument;
    private final Object rootDocument;
    private final Configuration configuration;
    private final HashMap<Path, Object> documentPathCache;
    
    public PredicateContextImpl(final Object contextDocument, final Object rootDocument, final Configuration configuration, final HashMap<Path, Object> documentPathCache) {
        this.contextDocument = contextDocument;
        this.rootDocument = rootDocument;
        this.configuration = configuration;
        this.documentPathCache = documentPathCache;
    }
    
    public Object evaluate(final Path path) {
        Object result;
        if (path.isRootPath()) {
            if (this.documentPathCache.containsKey(path)) {
                PredicateContextImpl.logger.debug("Using cached result for root path: " + path.toString());
                result = this.documentPathCache.get(path);
            }
            else {
                result = path.evaluate(this.rootDocument, this.rootDocument, this.configuration).getValue();
                this.documentPathCache.put(path, result);
            }
        }
        else {
            result = path.evaluate(this.contextDocument, this.rootDocument, this.configuration).getValue();
        }
        return result;
    }
    
    public HashMap<Path, Object> documentPathCache() {
        return this.documentPathCache;
    }
    
    @Override
    public Object item() {
        return this.contextDocument;
    }
    
    @Override
    public <T> T item(final Class<T> clazz) throws MappingException {
        return this.configuration().mappingProvider().map(this.contextDocument, clazz, this.configuration);
    }
    
    @Override
    public Object root() {
        return this.rootDocument;
    }
    
    @Override
    public Configuration configuration() {
        return this.configuration;
    }
    
    static {
        logger = LoggerFactory.getLogger(PredicateContextImpl.class);
    }
}
