// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.internal.flywaydb.core.api;

public class FlywayException extends RuntimeException
{
    public FlywayException(final String message, final Throwable cause) {
        super(message, cause);
    }
    
    public FlywayException(final String message) {
        super(message);
    }
    
    public FlywayException() {
    }
}
