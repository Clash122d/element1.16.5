// 
// Decompiled by Procyon v0.6.0
// 

package org.enginehub.piston.exception;

import org.enginehub.piston.Command;
import com.google.common.collect.ImmutableList;
import com.sk89q.worldedit.util.formatting.text.Component;

public class StopExecutionException extends CommandException
{
    public StopExecutionException(final Component message) {
        this(message, (ImmutableList<Command>)ImmutableList.of());
    }
    
    public StopExecutionException(final Component message, final ImmutableList<Command> commands) {
        super(message, commands);
    }
}
