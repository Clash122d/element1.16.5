// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.extension.platform;

public class NoCapablePlatformException extends RuntimeException
{
    public NoCapablePlatformException() {
    }
    
    public NoCapablePlatformException(final String message) {
        super(message);
    }
    
    public NoCapablePlatformException(final String message, final Throwable cause) {
        super(message, cause);
    }
    
    public NoCapablePlatformException(final Throwable cause) {
        super(cause);
    }
}
