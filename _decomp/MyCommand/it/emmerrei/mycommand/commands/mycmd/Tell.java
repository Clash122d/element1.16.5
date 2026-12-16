// 
// Decompiled by Procyon v0.6.0
// 

package it.emmerrei.mycommand.commands.mycmd;

import java.util.Iterator;
import it.emmerrei.mycommand.utilities.Misc;
import org.bukkit.plugin.Plugin;
import org.bukkit.NamespacedKey;
import it.emmerrei.mycommand.Main;
import it.emmerrei.mycommand.execute.types.DispatchText;
import it.emmerrei.mycommand.utilities.Language;
import org.bukkit.Bukkit;
import it.emmerrei.mycommand.utilities.ReplaceVariables;
import org.bukkit.entity.Player;
import org.bukkit.command.CommandSender;

public class Tell
{
    public static boolean Run(final CommandSender sender, final String[] args) {
        Player player = null;
        if (sender instanceof Player) {
            player = (Player)sender;
        }
        if (args.length > 1) {
            if (args[0].equalsIgnoreCase("tell") || args[0].equalsIgnoreCase("btell")) {
                String message = args[1];
                for (int x = 2; x < args.length; ++x) {
                    message = String.valueOf(message) + " " + args[x];
                }
                message = ReplaceVariables.Replace(player, message, "", ReplaceVariables.ReplaceExceptions.NORMAL_MODE, 0, true);
                if (args[0].equalsIgnoreCase("btell")) {
                    Bukkit.broadcastMessage(message);
                }
                else {
                    sender.sendMessage(message);
                }
            }
            else if (args[0].equalsIgnoreCase("tellto")) {
                if (args.length <= 2) {
                    sender.sendMessage("§cNot enough arguments. Correct usage: /mycmd tellto <playername> <message>");
                    return false;
                }
                final String playername = args[1];
                Player newPlayertoSendText = null;
                for (final Player p : Bukkit.getOnlinePlayers()) {
                    if (p.getName().equalsIgnoreCase(playername)) {
                        newPlayertoSendText = p;
                        break;
                    }
                }
                if (newPlayertoSendText == null) {
                    sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§cNo player found with this name :" + playername);
                    return false;
                }
                String message2 = args[2];
                for (int x2 = 3; x2 < args.length; ++x2) {
                    message2 = String.valueOf(message2) + " " + args[x2];
                }
                message2 = ReplaceVariables.Replace(player, message2, "", ReplaceVariables.ReplaceExceptions.NORMAL_MODE, 0, true);
                newPlayertoSendText.sendMessage(message2);
                sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§aMessage sent.");
                return true;
            }
            else if (args[0].equalsIgnoreCase("tellnear")) {
                if (player == null) {
                    sender.sendMessage("§cSorry bu you can't use this command from the console.");
                    return false;
                }
                if (args.length > 2) {
                    int radius = 0;
                    try {
                        radius = Integer.valueOf(args[1]);
                        String message3 = args[2];
                        for (int x3 = 3; x3 < args.length; ++x3) {
                            message3 = String.valueOf(message3) + " " + args[x3];
                        }
                        message3 = ReplaceVariables.Replace(player, message3, "", ReplaceVariables.ReplaceExceptions.NORMAL_MODE, 0, true);
                        DispatchText.broadcastNearbyPlayers(player, message3, radius, false, null);
                        return true;
                    }
                    catch (final NumberFormatException e) {
                        sender.sendMessage("§cDistance must be a number! Correct usage: /mycmd tellnear 100 <message>");
                        return false;
                    }
                }
                sender.sendMessage("§cNot enough arguments. Correct usage: /mycmd tellnear <distance> <message>");
                return false;
            }
            else if (args[0].equalsIgnoreCase("telltoast")) {
                if (Main.FIX_FOR_OLD_VERSION_ITEMNAMES) {
                    sender.sendMessage("§cThis feature isn't supported on this server version");
                    return false;
                }
                if (args.length > 2) {
                    final String playername = args[1];
                    Player targetPlayer = null;
                    for (final Player p : Bukkit.getOnlinePlayers()) {
                        if (p.getName().equalsIgnoreCase(playername)) {
                            targetPlayer = p;
                            break;
                        }
                    }
                    if (targetPlayer == null) {
                        sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§cNo player found with this name : " + playername);
                        return false;
                    }
                    String message2 = args[2];
                    for (int x2 = 3; x2 < args.length; ++x2) {
                        message2 = String.valueOf(message2) + " " + args[x2];
                    }
                    final String formatted_message = message2.replaceAll("[^A-Za-z0-9]", "_");
                    final NamespacedKey nk = new NamespacedKey((Plugin)Main.instance, formatted_message);
                    message2 = ReplaceVariables.Replace(player, message2, "", ReplaceVariables.ReplaceExceptions.NORMAL_MODE, 0, true);
                    Misc.AddAdvancement(nk, message2);
                    if (targetPlayer.getAdvancementProgress(Bukkit.getAdvancement(nk)).isDone()) {
                        targetPlayer.getAdvancementProgress(Bukkit.getAdvancement(nk)).revokeCriteria("IMPOSSIBLE");
                    }
                    targetPlayer.getAdvancementProgress(Bukkit.getAdvancement(nk)).awardCriteria("IMPOSSIBLE");
                    Misc.RevokeAdvancementFromPlayer(nk, targetPlayer);
                }
                else {
                    sender.sendMessage("§3/§bmycmd telltoast <player> <message>");
                }
                return true;
            }
            return true;
        }
        if (args[0].equalsIgnoreCase("tellto")) {
            sender.sendMessage("§cNot enough arguments. Correct usage: /mycmd tellto <playername> <message>");
        }
        else {
            sender.sendMessage("§cNot enough arguments. Correct usage: /mycmd " + args[0] + " <message>");
        }
        return false;
    }
}
