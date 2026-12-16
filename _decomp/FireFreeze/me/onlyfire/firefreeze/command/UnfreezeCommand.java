// 
// Decompiled by Procyon v0.6.0
// 

package me.onlyfire.firefreeze.command;

import me.onlyfire.firefreeze.objects.FreezeProfile;
import me.onlyfire.firefreeze.utils.ColorUtil;
import org.bukkit.entity.Player;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import me.onlyfire.firefreeze.Firefreeze;
import org.bukkit.command.CommandExecutor;

public class UnfreezeCommand implements CommandExecutor
{
    private final Firefreeze plugin;
    
    public UnfreezeCommand(final Firefreeze plugin) {
        this.plugin = plugin;
    }
    
    public boolean onCommand(final CommandSender sender, final Command command, final String label, final String[] args) {
        if (!(sender instanceof Player)) {
            sender.sendMessage(ColorUtil.colorize(this.plugin.getPrefix() + this.plugin.getMessagesFile().getString("errors.only_players")));
            return true;
        }
        if (!sender.hasPermission("firefreeze.unfreeze")) {
            sender.sendMessage(ColorUtil.colorize(this.plugin.getPrefix() + this.plugin.getMessagesFile().getString("errors.not_permission")));
            return true;
        }
        if (args.length != 1) {
            sender.sendMessage(ColorUtil.colorize(this.plugin.getPrefix() + this.plugin.getMessagesFile().getString("errors.incorrect_usage").replace("{COMMAND}", "/unfreeze (\u043d\u0438\u043a)")));
            return true;
        }
        final Player target = this.plugin.getServer().getPlayerExact(args[0]);
        if (target == null) {
            sender.sendMessage(ColorUtil.colorize(Firefreeze.getInstance().getPrefix() + this.plugin.getMessagesFile().getString("errors.player_not_found")));
            return true;
        }
        if (target.equals(sender)) {
            sender.sendMessage(ColorUtil.colorize(Firefreeze.getInstance().getPrefix() + this.plugin.getMessagesFile().getString("errors.cannot_freeze_yourself")));
            return true;
        }
        if (target.hasPermission("firefreeze.exempt")) {
            sender.sendMessage(ColorUtil.colorize(this.plugin.getPrefix() + this.plugin.getMessagesFile().getString("errors.cannot_freeze_player")));
            return true;
        }
        final Player player = (Player)sender;
        final FreezeProfile profile = new FreezeProfile(target);
        if (!profile.isFrozen()) {
            player.sendMessage(ColorUtil.colorizePAPI(player, Firefreeze.getInstance().getPrefix() + this.plugin.getMessagesFile().getString("errors.player_already_unfrozen").replace("{PLAYER}", target.getName())));
            return true;
        }
        profile.unfreeze(player);
        return true;
    }
}
