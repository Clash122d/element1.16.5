// 
// Decompiled by Procyon v0.6.0
// 

package eu.decentsoftware.holograms.api.commands;

import org.bukkit.command.CommandSender;

@FunctionalInterface
public interface CommandHandler
{
    boolean handle(final CommandSender p0, final String[] p1) throws DecentCommandException;
}
