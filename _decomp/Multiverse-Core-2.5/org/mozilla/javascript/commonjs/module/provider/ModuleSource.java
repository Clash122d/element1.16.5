// 
// Decompiled by Procyon v0.6.0
// 

package org.mozilla.javascript.commonjs.module.provider;

import java.net.URI;
import java.io.Reader;
import java.io.Serializable;

public class ModuleSource implements Serializable
{
    private static final long serialVersionUID = 1L;
    private final Reader reader;
    private final Object securityDomain;
    private final URI uri;
    private final URI base;
    private final Object validator;
    
    public ModuleSource(final Reader reader, final Object securityDomain, final URI uri, final URI base, final Object validator) {
        this.reader = reader;
        this.securityDomain = securityDomain;
        this.uri = uri;
        this.base = base;
        this.validator = validator;
    }
    
    public Reader getReader() {
        return this.reader;
    }
    
    public Object getSecurityDomain() {
        return this.securityDomain;
    }
    
    public URI getUri() {
        return this.uri;
    }
    
    public URI getBase() {
        return this.base;
    }
    
    public Object getValidator() {
        return this.validator;
    }
}
