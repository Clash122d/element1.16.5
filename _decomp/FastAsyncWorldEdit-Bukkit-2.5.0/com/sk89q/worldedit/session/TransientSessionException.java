// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.session;

public class TransientSessionException extends Exception
{
    public TransientSessionException() {
    }
    
    public TransientSessionException(final String message) {
        super(message);
    }
    
    public TransientSessionException(final String message, final Throwable cause) {
        super(message, cause);
    }
    
    public TransientSessionException(final Throwable cause) {
        super(cause);
    }
}
