// 
// Decompiled by Procyon v0.6.0
// 

package com.onarandombox.MultiverseCore.exceptions;

public class PropertyDoesNotExistException extends Exception
{
    public PropertyDoesNotExistException(final String name) {
        super(name);
    }
    
    public PropertyDoesNotExistException(final String name, final Throwable cause) {
        super(name, cause);
    }
}
