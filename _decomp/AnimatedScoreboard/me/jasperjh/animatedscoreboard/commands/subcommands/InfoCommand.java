// 
// Decompiled by Procyon v0.6.0
// 

package me.jasperjh.animatedscoreboard.commands.subcommands;

import me.jasperjh.animatedscoreboard.enums.Messages;
import me.jasperjh.animatedscoreboard.commands.data.PlaceholderData;
import org.bukkit.command.CommandSender;
import me.jasperjh.animatedscoreboard.AnimatedScoreboard;
import me.jasperjh.animatedscoreboard.commands.data.SubCommandExecutor;

public class InfoCommand implements SubCommandExecutor
{
    private final AnimatedScoreboard plugin;
    
    @Override
    public void run(final CommandSender sender, final String label, final String[] args, final PlaceholderData placeholderData) {
        Messages.INFORMATION.send(sender, "%version%", this.plugin.getDescription().getVersion());
    }
    
    public InfoCommand(final AnimatedScoreboard plugin) {
        this.plugin = plugin;
    }
}
