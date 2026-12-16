// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.configuration;

public class InvalidConfigurationException extends Exception
{
    public InvalidConfigurationException() {
    }
    
    public InvalidConfigurationException(final String msg) {
        super(msg);
    }
    
    public InvalidConfigurationException(final Throwable cause) {
        super(cause);
    }
    
    public InvalidConfigurationException(final String msg, final Throwable cause) {
        super(msg, cause);
    }
}
