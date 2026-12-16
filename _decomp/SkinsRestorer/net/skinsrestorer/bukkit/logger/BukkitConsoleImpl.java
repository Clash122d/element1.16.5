// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.bukkit.logger;

import org.bukkit.command.ConsoleCommandSender;
import net.skinsrestorer.shared.log.SRConsole;

public class BukkitConsoleImpl implements SRConsole
{
    private final ConsoleCommandSender consoleCommandSender;
    
    @Override
    public void sendMessage(final String message) {
        this.consoleCommandSender.sendMessage(message);
    }
    
    public BukkitConsoleImpl(final ConsoleCommandSender consoleCommandSender) {
        this.consoleCommandSender = consoleCommandSender;
    }
}
