// 
// Decompiled by Procyon v0.6.0
// 

package com.dbsoftwares.djp.spigot.commands.subcommands.toggle;

import com.dbsoftwares.djp.spigot.utils.SpigotUtils;
import com.dbsoftwares.djp.utils.Utils;
import java.util.UUID;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class EnableSubCommand extends ToggableSubCommand
{
    public EnableSubCommand() {
        super("enable", 0, 1);
    }
    
    @Override
    public String getUsage() {
        return "/djp enable [player]";
    }
    
    @Override
    public void onExecute(final Player player, final String[] args) {
        if (args.length == 0) {
            final UUID uuid = player.getUniqueId();
            this.enable(uuid);
        }
        else {
            this.onExecute((CommandSender)player, args);
        }
    }
    
    @Override
    public void onExecute(final CommandSender sender, final String[] args) {
        if (args.length == 0) {
            sender.sendMessage(Utils.getMessage("not-for-console"));
        }
        else {
            if (!sender.hasPermission(this.getPermission() + ".others")) {
                sender.sendMessage(Utils.getMessage("no-perm"));
                return;
            }
            final UUID uuid = SpigotUtils.getUuid(args[0]);
            if (uuid == null) {
                sender.sendMessage(Utils.getMessage("never-joined"));
                return;
            }
            this.enable(uuid);
            sender.sendMessage(Utils.getMessage("enabled-other").replace("{player}", args[0]));
        }
    }
}
