// 
// Decompiled by Procyon v0.6.0
// 

package net.axay.antidisconnectspam.commands;

import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.command.CommandExecutor;

public class GeneralCommand implements CommandExecutor
{
    public boolean onCommand(final CommandSender sender, final Command cmd, final String label, final String[] args) {
        if (args.length == 1) {
            final String s = args[0];
            switch (s) {
                case "gui": {
                    if (sender.hasPermission("antidisconnectspam.gui")) {
                        OpenGUI.onCommand(sender);
                        break;
                    }
                    this.permissionDenied(sender);
                    break;
                }
                case "reloadconfig": {
                    if (sender.hasPermission("antidisconnectspam.reloadconfig")) {
                        ConfigCommand.reload();
                        sender.sendMessage("§aThe config has been reloaded!");
                        break;
                    }
                    this.permissionDenied(sender);
                    break;
                }
                case "saveconfig": {
                    if (sender.hasPermission("antidisconnectspam.saveconfig")) {
                        ConfigCommand.save();
                        sender.sendMessage("§aThe current config state (from ingame edits) has been saved!");
                        break;
                    }
                    this.permissionDenied(sender);
                    break;
                }
                default: {
                    this.sendUsage(sender);
                    break;
                }
            }
        }
        else {
            this.sendUsage(sender);
        }
        return true;
    }
    
    public void sendUsage(final CommandSender sender) {
        if (sender.hasPermission("antidisconnectspam.antids")) {
            final String usage = "§cThe following commands exist:\n §7- /antids §egui\n  §8 -> opens the plugins config gui\n §7- /antids §ereloadconfig\n  §8 -> reloads the configs state from disk\n §7- /antids §esaveconfig\n  §8 -> saves the current state of the config (needed for ingame edits with the gui)\n";
            sender.sendMessage(usage);
        }
        else {
            this.permissionDenied(sender);
        }
    }
    
    public void permissionDenied(final CommandSender sender) {
        sender.sendMessage("You do not have the required permission to execute this command!");
    }
}
