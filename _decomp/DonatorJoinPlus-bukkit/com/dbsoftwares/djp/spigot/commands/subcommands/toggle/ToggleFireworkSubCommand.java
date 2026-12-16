// 
// Decompiled by Procyon v0.6.0
// 

package com.dbsoftwares.djp.spigot.commands.subcommands.toggle;

import java.util.List;
import java.util.UUID;
import org.bukkit.Bukkit;
import com.dbsoftwares.djp.spigot.utils.SpigotUtils;
import com.dbsoftwares.djp.user.User;
import com.dbsoftwares.djp.spigot.DonatorJoinPlus;
import org.bukkit.command.CommandSender;
import com.dbsoftwares.djp.utils.Utils;
import org.bukkit.entity.Player;
import com.dbsoftwares.djp.spigot.commands.DJSubCommand;

public class ToggleFireworkSubCommand extends DJSubCommand
{
    public ToggleFireworkSubCommand() {
        super("togglefirework", 0, 1);
    }
    
    @Override
    public String getUsage() {
        return "/djp togglefirework [player]";
    }
    
    @Override
    public String getPermission() {
        return "donatorjoinplus.togglefirework";
    }
    
    @Override
    public void onExecute(final Player player, final String[] args) {
        if (args.length > 1) {
            player.sendMessage(Utils.getMessage("firework.toggle.usage"));
            return;
        }
        if (args.length == 1) {
            this.onExecute((CommandSender)player, args);
            return;
        }
        final User user = DonatorJoinPlus.i().getUser(player.getUniqueId());
        final boolean toggled = !user.isFireworkToggled();
        user.setFireworkToggled(toggled);
        DonatorJoinPlus.i().getStorage().toggleFirework(player.getUniqueId(), toggled);
        player.sendMessage(Utils.getMessage("firework.toggle." + (toggled ? "disabled" : "enabled")));
    }
    
    @Override
    public void onExecute(final CommandSender sender, final String[] args) {
        if (args.length != 1) {
            sender.sendMessage(Utils.getMessage("firework.toggle.console-usage"));
            return;
        }
        if (!sender.hasPermission("donatorjoinplus.togglefirework.other")) {
            sender.sendMessage(Utils.getMessage("no-perm"));
            return;
        }
        final String playerName = args[0];
        final UUID uuid = SpigotUtils.getUuid(args[0]);
        if (uuid == null) {
            sender.sendMessage(Utils.getMessage("never-joined"));
            return;
        }
        final Player target = Bukkit.getPlayer(uuid);
        boolean toggled;
        if (target == null) {
            toggled = !DonatorJoinPlus.i().getStorage().isFireworkToggled(uuid);
        }
        else {
            final User user = DonatorJoinPlus.i().getUser(uuid);
            if (user != null) {
                toggled = !user.isFireworkToggled();
                user.setFireworkToggled(toggled);
            }
            else {
                toggled = !DonatorJoinPlus.i().getStorage().isFireworkToggled(uuid);
            }
            target.sendMessage(Utils.getMessage("firework.toggle." + (toggled ? "disabled" : "enabled")));
        }
        DonatorJoinPlus.i().getStorage().toggleFirework(uuid, toggled);
        sender.sendMessage(Utils.getMessage("firework.toggle." + (toggled ? "disabled" : "enabled") + "-other").replace("{player}", args[0]));
    }
    
    @Override
    public List<String> getCompletions(final CommandSender sender, final String[] args) {
        return this.getPlayerCompletions(args);
    }
    
    @Override
    public List<String> getCompletions(final Player player, final String[] args) {
        return this.getCompletions((CommandSender)player, args);
    }
}
