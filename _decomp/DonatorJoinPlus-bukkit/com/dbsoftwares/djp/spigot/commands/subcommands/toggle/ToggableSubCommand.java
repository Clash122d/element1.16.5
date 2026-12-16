// 
// Decompiled by Procyon v0.6.0
// 

package com.dbsoftwares.djp.spigot.commands.subcommands.toggle;

import ru.elementcraft.commons.__libraries__.com.google.common.collect.ImmutableList;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import com.dbsoftwares.djp.spigot.DonatorJoinPlus;
import org.bukkit.Bukkit;
import com.dbsoftwares.djp.utils.Utils;
import java.util.UUID;
import org.bukkit.command.CommandSender;
import com.dbsoftwares.djp.spigot.utils.SpigotUtils;
import com.dbsoftwares.djp.user.User;
import org.bukkit.entity.Player;
import com.dbsoftwares.commandapi.command.SubCommand;

public class ToggableSubCommand extends SubCommand
{
    public ToggableSubCommand(final String name) {
        this(name, 0, 0);
    }
    
    public ToggableSubCommand(final String name, final int minimumArgs) {
        this(name, minimumArgs, minimumArgs);
    }
    
    public ToggableSubCommand(final String name, final int minimumArgs, final int maximumArgs) {
        super(name, minimumArgs, maximumArgs);
    }
    
    @Override
    public String getUsage() {
        return "/djp toggle [player]";
    }
    
    @Override
    public String getPermission() {
        return "donatorjoinplus.toggle";
    }
    
    @Override
    public void onExecute(final Player player, final String[] args) {
        if (args.length == 0) {
            final UUID uuid = player.getUniqueId();
            final User user = (User)SpigotUtils.getMetaData(player, "DJP_USER", null);
            if (user == null) {
                return;
            }
            final boolean toggled = user.isToggled();
            if (toggled) {
                this.enable(uuid);
            }
            else {
                this.disable(uuid);
            }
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
            final Player target = Bukkit.getPlayer(uuid);
            final User user = (User)SpigotUtils.getMetaData(target, "DJP_USER", null);
            boolean toggled;
            if (target == null || user == null) {
                toggled = DonatorJoinPlus.i().getStorage().isToggled(uuid);
            }
            else {
                toggled = user.isToggled();
            }
            if (toggled) {
                this.enable(uuid);
            }
            else {
                this.disable(uuid);
            }
        }
    }
    
    protected void enable(final UUID uuid) {
        final CompletableFuture<Void> future = CompletableFuture.runAsync(() -> DonatorJoinPlus.i().getStorage().toggle(uuid, false));
        future.thenRun(() -> {
            final Player player = Bukkit.getPlayer(uuid);
            if (player != null && player.isOnline()) {
                final User user = (User)SpigotUtils.getMetaData(player, "DJP_USER", null);
                if (user != null) {
                    user.setToggled(false);
                    player.sendMessage(Utils.getMessage("enabled"));
                }
            }
        });
    }
    
    protected void disable(final UUID uuid) {
        final CompletableFuture<Void> future = CompletableFuture.runAsync(() -> DonatorJoinPlus.i().getStorage().toggle(uuid, true));
        future.thenRun(() -> {
            final Player player = Bukkit.getPlayer(uuid);
            if (player != null && player.isOnline()) {
                final User user = (User)SpigotUtils.getMetaData(player, "DJP_USER", null);
                if (user != null) {
                    user.setToggled(true);
                    player.sendMessage(Utils.getMessage("disabled"));
                }
            }
        });
    }
    
    @Override
    public List<String> getCompletions(final Player player, final String[] args) {
        return this.getCompletions((CommandSender)player, args);
    }
    
    @Override
    public List<String> getCompletions(final CommandSender sender, final String[] args) {
        if (sender.hasPermission(this.getPermission() + ".others")) {
            return null;
        }
        return (List<String>)ImmutableList.of();
    }
}
