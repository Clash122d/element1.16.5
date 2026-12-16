// 
// Decompiled by Procyon v0.6.0
// 

package lonelibs.com.jayway.jsonpath;

import lonelibs.com.jayway.jsonpath.spi.mapper.MappingException;

public interface Predicate
{
    boolean apply(final PredicateContext p0);
    
    public interface PredicateContext
    {
        Object item();
        
         <T> T item(final Class<T> p0) throws MappingException;
        
        Object root();
        
        Configuration configuration();
    }
}
