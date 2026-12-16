// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.extension.input;

import com.sk89q.worldedit.util.formatting.text.Component;

public class DisallowedUsageException extends InputParseException
{
    public DisallowedUsageException(final Component message) {
        super(message);
    }
    
    @Deprecated
    public DisallowedUsageException(final String message) {
        super(message);
    }
    
    public DisallowedUsageException(final Component message, final Throwable cause) {
        super(message, cause);
    }
    
    @Deprecated
    public DisallowedUsageException(final String message, final Throwable cause) {
        super(message, cause);
    }
}
