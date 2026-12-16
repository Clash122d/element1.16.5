// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.config;

public class ConfigurationException extends RuntimeException
{
    public ConfigurationException() {
    }
    
    public ConfigurationException(final String message) {
        super(message);
    }
    
    public ConfigurationException(final String message, final Throwable cause) {
        super(message, cause);
    }
    
    public ConfigurationException(final Throwable cause) {
        super(cause);
    }
}
