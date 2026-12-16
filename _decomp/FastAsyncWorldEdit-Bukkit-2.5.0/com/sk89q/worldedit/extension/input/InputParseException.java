// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.extension.input;

import com.sk89q.worldedit.util.formatting.text.Component;
import com.sk89q.worldedit.WorldEditException;

public class InputParseException extends WorldEditException
{
    public InputParseException(final Component message) {
        super(message);
    }
    
    @Deprecated
    public InputParseException(final String message) {
        super(message);
    }
    
    public InputParseException(final Component message, final Throwable cause) {
        super(message, cause);
    }
    
    @Deprecated
    public InputParseException(final String message, final Throwable cause) {
        super(message, cause);
    }
}
