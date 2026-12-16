// 
// Decompiled by Procyon v0.6.0
// 

package com.dbsoftwares.commandapi.exception;

public class CommandException extends RuntimeException
{
    public CommandException(final String message) {
        super(message);
    }
    
    public CommandException(final String message, final Throwable cause) {
        super(message, cause);
    }
}
