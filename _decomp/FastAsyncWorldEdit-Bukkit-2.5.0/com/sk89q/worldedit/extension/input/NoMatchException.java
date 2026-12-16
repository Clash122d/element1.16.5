// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.extension.input;

import com.sk89q.worldedit.util.formatting.text.Component;

public class NoMatchException extends InputParseException
{
    public NoMatchException(final Component message) {
        super(message);
    }
    
    @Deprecated
    public NoMatchException(final String message) {
        super(message);
    }
    
    public NoMatchException(final Component message, final Throwable cause) {
        super(message, cause);
    }
    
    @Deprecated
    public NoMatchException(final String message, final Throwable cause) {
        super(message, cause);
    }
}
