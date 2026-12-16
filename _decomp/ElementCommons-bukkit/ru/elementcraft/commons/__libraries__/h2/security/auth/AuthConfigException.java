// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.security.auth;

public class AuthConfigException extends RuntimeException
{
    private static final long serialVersionUID = 1L;
    
    public AuthConfigException() {
    }
    
    public AuthConfigException(final String message) {
        super(message);
    }
    
    public AuthConfigException(final Throwable cause) {
        super(cause);
    }
    
    public AuthConfigException(final String message, final Throwable cause) {
        super(message, cause);
    }
}
