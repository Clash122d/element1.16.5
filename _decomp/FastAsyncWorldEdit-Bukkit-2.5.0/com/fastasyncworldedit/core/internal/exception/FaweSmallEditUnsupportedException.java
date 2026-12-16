// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.internal.exception;

import com.sk89q.worldedit.util.formatting.text.TextComponent;
import com.sk89q.worldedit.util.formatting.text.Component;

public class FaweSmallEditUnsupportedException extends FaweException
{
    private static final Component message;
    
    public FaweSmallEditUnsupportedException() {
        super(FaweSmallEditUnsupportedException.message, Type.HISTORY);
    }
    
    static {
        message = TextComponent.of("y cannot be outside range 0-255 for small-edits=true. History will NOT work on edits outside this range.");
    }
}
