// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.util.service;

public class ServiceConfigurationError extends Error
{
    ServiceConfigurationError(final Throwable cause) {
        super(cause);
    }
    
    ServiceConfigurationError(final String message) {
        super(message);
    }
    
    ServiceConfigurationError(final String message, final Throwable cause) {
        super(message, cause);
    }
}
