// 
// Decompiled by Procyon v0.6.0
// 

package fr.k0bus.creativemanager_libs.k0buscore.commands;

import org.bukkit.command.CommandSender;
import java.util.function.BiConsumer;

public abstract class SubCommands extends Command
{
    BiConsumer<CommandSender, String[]> consumer;
    
    public SubCommands(final String command, final String permission, final Class senderClass) {
        super(command, permission, senderClass);
    }
    
    public SubCommands(final String command, final String permission) {
        super(command, permission);
    }
    
    public SubCommands(final String command) {
        super(command);
    }
}
