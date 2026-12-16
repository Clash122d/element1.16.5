// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.session;

public class MissingSessionException extends Exception
{
    public MissingSessionException() {
    }
    
    public MissingSessionException(final String message) {
        super(message);
    }
    
    public MissingSessionException(final String message, final Throwable cause) {
        super(message, cause);
    }
    
    public MissingSessionException(final Throwable cause) {
        super(cause);
    }
}
