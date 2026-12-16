// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.command;

import net.citizensnpcs.api.command.exception.CommandException;

public interface CommandConfigurable
{
    void configure(final CommandContext p0) throws CommandException;
}
