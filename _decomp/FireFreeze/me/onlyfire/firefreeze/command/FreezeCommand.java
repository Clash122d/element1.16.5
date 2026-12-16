// 
// Decompiled by Procyon v0.6.0
// 

package me.onlyfire.firefreeze.command;

import me.onlyfire.firefreeze.objects.FreezeProfile;
import me.onlyfire.firefreeze.utils.ColorUtil;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import me.onlyfire.firefreeze.Firefreeze;
import org.bukkit.command.CommandExecutor;

public class FreezeCommand implements CommandExecutor
{
    private final Firefreeze plugin;
    
    public FreezeCommand(final Firefreeze plugin) {
        this.plugin = plugin;
    }
    
    public boolean onCommand(final CommandSender sender, final Command command, final String label, final String[] args) {
        if (!(sender instanceof Player)) {
            sender.sendMessage(ChatColor.translateAlternateColorCodes('&', this.plugin.getPrefix() + this.plugin.getMessagesFile().getString("errors.only_players")));
            return true;
        }
        final Player player = (Player)sender;
        if (!player.hasPermission("firefreeze.freeze")) {
            player.sendMessage(ChatColor.translateAlternateColorCodes('&', this.plugin.getPrefix() + this.plugin.getMessagesFile().getString("errors.not_permission")));
            return true;
        }
        if (args.length != 1) {
            player.sendMessage(ChatColor.translateAlternateColorCodes('&', this.plugin.getPrefix() + this.plugin.getMessagesFile().getString("errors.incorrect_usage").replace("{COMMAND}", "/freeze (\u043d\u0438\u043a)")));
            return true;
        }
        final Player target = this.plugin.getServer().getPlayerExact(args[0]);
        if (target == null) {
            player.sendMessage(ColorUtil.colorize(Firefreeze.getInstance().getPrefix() + this.plugin.getMessagesFile().getString("errors.player_not_found")));
            return true;
        }
        if (target.equals(player)) {
            player.sendMessage(ColorUtil.colorize(Firefreeze.getInstance().getPrefix() + this.plugin.getMessagesFile().getString("errors.cannot_freeze_yourself")));
            return true;
        }
        if (target.hasPermission("firefreeze.exempt")) {
            player.sendMessage(ColorUtil.colorize(this.plugin.getPrefix() + this.plugin.getMessagesFile().getString("errors.cannot_freeze_player")));
            return true;
        }
        final FreezeProfile profile = new FreezeProfile(target);
        if (profile.isFrozen()) {
            if (this.plugin.getConfigFile().getBoolean("command_settings.merge_freeze_with_unfreeeze")) {
                profile.unfreeze(player);
            }
            else {
                player.sendMessage(ColorUtil.colorize(Firefreeze.getInstance().getPrefix() + this.plugin.getMessagesFile().getString("errors.player_already_frozen").replace("{PLAYER}", target.getName())));
            }
            return true;
        }
        if (this.plugin.getConfigFile().getBoolean("freeze_methods.freeze_chat.enable") && this.plugin.getFrozenPlayers().containsValue(player.getUniqueId())) {
            player.sendMessage(ColorUtil.colorize(this.plugin.getPrefix() + this.plugin.getMessagesFile().getString("errors.cannot_freeze_more")));
            return true;
        }
        profile.freeze(player);
        return true;
    }
}
