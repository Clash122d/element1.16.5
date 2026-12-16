// 
// Decompiled by Procyon v0.6.0
// 

package me.jasperjh.animatedscoreboard.commands.subcommands;

import me.jasperjh.animatedscoreboard.enums.Messages;
import me.jasperjh.animatedscoreboard.commands.data.PlaceholderData;
import org.bukkit.command.CommandSender;
import me.jasperjh.animatedscoreboard.AnimatedScoreboard;
import me.jasperjh.animatedscoreboard.commands.data.SubCommandExecutor;

public class ReloadCommand implements SubCommandExecutor
{
    private final AnimatedScoreboard plugin;
    
    @Override
    public void run(final CommandSender sender, final String label, final String[] args, final PlaceholderData placeholderData) {
        Messages.RELOAD_STARTING.send(sender, new String[0]);
        final long before = System.currentTimeMillis();
        this.plugin.getMessagesFile().reloadConfig();
        this.plugin.loadScoreboards();
        this.plugin.loadTriggers();
        this.plugin.getHookManager().reload();
        Messages.reloadMessages();
        final long after = System.currentTimeMillis();
        Messages.RELOAD_COMPLETED.send(sender, "%MS%", String.valueOf(after - before));
    }
    
    public ReloadCommand(final AnimatedScoreboard plugin) {
        this.plugin = plugin;
    }
}
