// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.plugin.lib.fcommons.command.validation;

import me.filoghost.holographicdisplays.plugin.lib.fcommons.Preconditions;

public class CommandException extends Exception
{
    public CommandException(final String message) {
        super(message);
        Preconditions.notEmpty(message, "message");
    }
}
