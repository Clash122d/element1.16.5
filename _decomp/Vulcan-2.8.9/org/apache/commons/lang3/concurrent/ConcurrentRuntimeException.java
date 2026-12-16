// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.commons.lang3.concurrent;

public class ConcurrentRuntimeException extends RuntimeException
{
    private static final long serialVersionUID = -6582182735562919670L;
    
    protected ConcurrentRuntimeException() {
    }
    
    public ConcurrentRuntimeException(final Throwable t) {
        super(ConcurrentUtils.checkedException(t));
    }
    
    public ConcurrentRuntimeException(final String message, final Throwable t) {
        super(message, ConcurrentUtils.checkedException(t));
    }
}
