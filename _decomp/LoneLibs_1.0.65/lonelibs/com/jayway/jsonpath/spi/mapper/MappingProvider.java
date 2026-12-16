// 
// Decompiled by Procyon v0.6.0
// 

package lonelibs.com.jayway.jsonpath.spi.mapper;

import lonelibs.com.jayway.jsonpath.TypeRef;
import lonelibs.com.jayway.jsonpath.Configuration;

public interface MappingProvider
{
     <T> T map(final Object p0, final Class<T> p1, final Configuration p2);
    
     <T> T map(final Object p0, final TypeRef<T> p1, final Configuration p2);
}
