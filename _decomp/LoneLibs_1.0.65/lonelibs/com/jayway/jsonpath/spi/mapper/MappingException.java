// 
// Decompiled by Procyon v0.6.0
// 

package lonelibs.com.jayway.jsonpath.spi.mapper;

import lonelibs.com.jayway.jsonpath.JsonPathException;

public class MappingException extends JsonPathException
{
    public MappingException(final Throwable cause) {
        super(cause);
    }
    
    public MappingException(final String message) {
        super(message);
    }
}
