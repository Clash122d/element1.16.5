// 
// Decompiled by Procyon v0.6.0
// 

package org.enginehub.piston.exception;

import org.enginehub.piston.util.TextHelper;
import com.sk89q.worldedit.util.formatting.text.TextComponent;
import org.enginehub.piston.Command;
import com.google.common.collect.ImmutableList;
import com.sk89q.worldedit.util.formatting.text.Component;

public class CommandException extends RuntimeException
{
    private final Component message;
    protected final ImmutableList<Command> commands;
    
    public CommandException(final ImmutableList<Command> commands) {
        this.message = TextComponent.empty();
        this.commands = commands;
    }
    
    public CommandException(final Component message, final ImmutableList<Command> commands) {
        super(TextHelper.reduceToText(message));
        this.message = message;
        this.commands = commands;
    }
    
    public CommandException(final Component message, final Throwable cause, final ImmutableList<Command> commands) {
        super(TextHelper.reduceToText(message), cause);
        this.message = message;
        this.commands = commands;
    }
    
    public CommandException(final Throwable cause, final ImmutableList<Command> commands) {
        super(cause);
        this.message = TextComponent.empty();
        this.commands = commands;
    }
    
    public Component getRichMessage() {
        return this.message;
    }
    
    public ImmutableList<Command> getCommands() {
        return this.commands;
    }
}
