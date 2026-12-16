// 
// Decompiled by Procyon v0.6.0
// 

package com.dbsoftwares.djp.spigot.commands.subcommands;

import ru.elementcraft.commons.__libraries__.com.google.common.collect.ImmutableList;
import java.util.List;
import com.dbsoftwares.djp.utils.Utils;
import com.dbsoftwares.djp.spigot.DonatorJoinPlus;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import com.dbsoftwares.commandapi.command.SubCommand;

public class ReloadSubCommand extends SubCommand
{
    public ReloadSubCommand() {
        super("reload");
    }
    
    @Override
    public String getUsage() {
        return "/djp reload";
    }
    
    @Override
    public String getPermission() {
        return "donatorjoinplus.reload";
    }
    
    @Override
    public void onExecute(final Player player, final String[] args) {
        this.onExecute((CommandSender)player, args);
    }
    
    @Override
    public void onExecute(final CommandSender sender, final String[] args) {
        final DonatorJoinPlus plugin = DonatorJoinPlus.i();
        plugin.loadConfig();
        plugin.reloadConfig();
        sender.sendMessage(Utils.getMessage("reloaded"));
    }
    
    @Override
    public List<String> getCompletions(final CommandSender sender, final String[] args) {
        return (List<String>)ImmutableList.of();
    }
    
    @Override
    public List<String> getCompletions(final Player player, final String[] args) {
        return (List<String>)ImmutableList.of();
    }
}
