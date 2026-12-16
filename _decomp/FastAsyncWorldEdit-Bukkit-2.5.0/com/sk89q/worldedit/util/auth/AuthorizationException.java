// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.util.auth;

import com.sk89q.worldedit.util.formatting.text.Component;
import com.sk89q.worldedit.WorldEditException;

public class AuthorizationException extends WorldEditException
{
    public AuthorizationException() {
    }
    
    public AuthorizationException(final Component message) {
        super(message);
    }
    
    @Deprecated
    public AuthorizationException(final String message) {
        super(message);
    }
    
    public AuthorizationException(final Component message, final Throwable cause) {
        super(message, cause);
    }
    
    @Deprecated
    public AuthorizationException(final String message, final Throwable cause) {
        super(message, cause);
    }
    
    public AuthorizationException(final Throwable cause) {
        super(cause);
    }
}
