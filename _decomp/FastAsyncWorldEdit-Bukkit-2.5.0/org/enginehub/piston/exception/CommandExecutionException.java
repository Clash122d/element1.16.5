// 
// Decompiled by Procyon v0.6.0
// 

package org.enginehub.piston.exception;

import org.enginehub.piston.Command;
import com.google.common.collect.ImmutableList;

public class CommandExecutionException extends CommandException
{
    public CommandExecutionException(final Throwable cause, final ImmutableList<Command> commands) {
        super(cause, commands);
    }
}
