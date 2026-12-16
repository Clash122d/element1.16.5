// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.command;

import com.sk89q.worldedit.util.formatting.text.Component;
import com.sk89q.worldedit.WorldEditException;

public class InsufficientArgumentsException extends WorldEditException
{
    @Deprecated
    public InsufficientArgumentsException(final String error) {
        super(error);
    }
    
    public InsufficientArgumentsException(final Component error) {
        super(error);
    }
}
