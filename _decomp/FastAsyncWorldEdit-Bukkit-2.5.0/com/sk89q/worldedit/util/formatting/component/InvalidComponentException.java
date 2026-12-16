// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.util.formatting.component;

import com.sk89q.worldedit.util.formatting.text.Component;
import com.sk89q.worldedit.WorldEditException;

public class InvalidComponentException extends WorldEditException
{
    @Deprecated
    public InvalidComponentException(final String message) {
        super(message);
    }
    
    public InvalidComponentException(final Component message) {
        super(message);
    }
}
