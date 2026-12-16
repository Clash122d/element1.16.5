// 
// Decompiled by Procyon v0.6.0
// 

package me.onlyfire.firefreeze.command;

import me.onlyfire.firefreeze.objects.FreezeHistory;
import me.onlyfire.firefreeze.utils.ColorUtil;
import org.bukkit.entity.Player;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import me.onlyfire.firefreeze.Firefreeze;
import org.bukkit.command.CommandExecutor;

public class FreezeHistoryCommand implements CommandExecutor
{
    private final Firefreeze plugin;
    
    public FreezeHistoryCommand(final Firefreeze plugin) {
        this.plugin = plugin;
    }
    
    public boolean onCommand(final CommandSender sender, final Command command, final String label, final String[] args) {
        if (!(sender instanceof Player)) {
            sender.sendMessage(ColorUtil.colorize(this.plugin.getPrefix() + this.plugin.getMessagesFile().getString("errors.only_players")));
            return true;
        }
        if (!sender.hasPermission("firefreeze.freezehistory")) {
            sender.sendMessage(ColorUtil.colorize(this.plugin.getPrefix() + this.plugin.getMessagesFile().getString("errors.not_permission")));
            return true;
        }
        if (args.length != 1) {
            sender.sendMessage(ColorUtil.colorize(this.plugin.getPrefix() + this.plugin.getMessagesFile().getString("errors.incorrect_usage").replace("{COMMAND}", "/freezehistory (\u043d\u0438\u043a)")));
            return true;
        }
        final FreezeHistory history = this.plugin.getConnection().searchFreezeHistoryFor(args[0]);
        history.sendTo((Player)sender);
        return true;
    }
}
