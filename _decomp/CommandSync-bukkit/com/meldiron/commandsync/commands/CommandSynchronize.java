// 
// Decompiled by Procyon v0.6.0
// 

package com.meldiron.commandsync.commands;

import lombok.Generated;
import org.apache.commons.lang.WordUtils;
import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import com.meldiron.commandsync.CommandSync;
import org.bukkit.command.CommandExecutor;

public class CommandSynchronize implements CommandExecutor
{
    private final CommandSync plugin;
    
    public boolean onCommand(final CommandSender sender, final Command cmd, final String label, final String[] args) {
        if (sender.hasPermission("sync.use")) {
            if (args.length >= 0) {
                if (args.length <= 2) {
                    sender.sendMessage(String.valueOf(ChatColor.BLUE) + "CommandSync by YoFuzzy3");
                    if (args.length >= 1) {
                        if (args[0].equalsIgnoreCase("console")) {
                            sender.sendMessage(String.valueOf(ChatColor.GREEN) + "/sync console <server> <command args...>");
                            sender.sendMessage(String.valueOf(ChatColor.GREEN) + "/sync console all <command args...>");
                            sender.sendMessage(String.valueOf(ChatColor.GREEN) + "/sync console bungee <command args...>");
                        }
                        else if (args[0].equalsIgnoreCase("player")) {
                            sender.sendMessage(String.valueOf(ChatColor.GREEN) + "/sync player <player> <command args...>");
                            sender.sendMessage(String.valueOf(ChatColor.GREEN) + "/sync player all <command args...>");
                        }
                        else {
                            sender.sendMessage(String.valueOf(ChatColor.RED) + "Type /sync for help.");
                        }
                    }
                    else {
                        sender.sendMessage(String.valueOf(ChatColor.GREEN) + "/sync console");
                        sender.sendMessage(String.valueOf(ChatColor.GREEN) + "/sync player");
                        sender.sendMessage(String.valueOf(ChatColor.BLUE) + "Type the command for more info.");
                    }
                    sender.sendMessage(String.valueOf(ChatColor.BLUE) + "Visit www.spigotmc.org/resources/commandsync.115 for help.");
                }
                else if (args.length >= 3) {
                    if (args[0].equalsIgnoreCase("console") || args[0].equalsIgnoreCase("player")) {
                        final String[] newArgs = { args[0], args[1], null };
                        final StringBuilder sb = new StringBuilder();
                        for (int i = 2; i < args.length; ++i) {
                            sb.append(args[i]);
                            if (i < args.length - 1) {
                                sb.append("+");
                            }
                        }
                        newArgs[2] = sb.toString();
                        if (args[1].equalsIgnoreCase("all") || args[1].equalsIgnoreCase("bungee")) {
                            this.makeData(newArgs, false, sender);
                        }
                        else {
                            this.makeData(newArgs, true, sender);
                        }
                    }
                    else {
                        sender.sendMessage(String.valueOf(ChatColor.RED) + "Type /sync for help!");
                    }
                }
            }
        }
        else {
            sender.sendMessage(String.valueOf(ChatColor.RED) + "You do not have permission to use that command.");
        }
        return true;
    }
    
    private void makeData(final String[] args, final boolean single, final CommandSender sender) {
        String message = String.valueOf(ChatColor.GREEN) + "Syncing command /" + args[2].replaceAll("\\+", " ") + " to " + args[0];
        String data;
        if (single) {
            data = args[0].toLowerCase() + this.plugin.getSpacer() + "single" + this.plugin.getSpacer() + args[2] + this.plugin.getSpacer() + args[1];
            message = message + " [" + args[1] + "]...";
        }
        else {
            data = args[0].toLowerCase() + this.plugin.getSpacer() + args[1].toLowerCase() + this.plugin.getSpacer() + args[2];
            message = message + " [" + WordUtils.capitalizeFully(args[1]) + "]...";
        }
        this.plugin.getCommonCommandsQueue().add(data);
        sender.sendMessage(message);
    }
    
    @Generated
    public CommandSynchronize(final CommandSync plugin) {
        this.plugin = plugin;
    }
}
