// 
// Decompiled by Procyon v0.6.0
// 

package org.enginehub.piston.exception;

import org.enginehub.piston.Command;
import com.sk89q.worldedit.util.formatting.text.Component;
import com.google.common.collect.ImmutableList;
import com.sk89q.worldedit.util.formatting.text.TextComponent;

public class NoSuchCommandException extends CommandException
{
    private final String requestedCommand;
    
    public NoSuchCommandException(final String requestedCommand) {
        super(TextComponent.of("No such command: " + requestedCommand), (ImmutableList<Command>)ImmutableList.of());
        this.requestedCommand = requestedCommand;
    }
    
    public String getRequestedCommand() {
        return this.requestedCommand;
    }
}
