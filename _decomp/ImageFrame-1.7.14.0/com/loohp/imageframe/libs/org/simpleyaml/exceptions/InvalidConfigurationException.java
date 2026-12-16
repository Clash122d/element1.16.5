// 
// Decompiled by Procyon v0.6.0
// 

package com.loohp.imageframe.libs.org.simpleyaml.exceptions;

import java.io.IOException;

public class InvalidConfigurationException extends IOException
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
