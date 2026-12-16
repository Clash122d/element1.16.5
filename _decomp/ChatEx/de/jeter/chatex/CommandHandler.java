// 
// Decompiled by Procyon v0.6.0
// 

package de.jeter.chatex;

import java.util.ArrayList;
import java.util.List;
import java.util.Iterator;
import org.bukkit.command.BlockCommandSender;
import org.bukkit.command.ConsoleCommandSender;
import de.jeter.chatex.utils.Utils;
import org.bukkit.Bukkit;
import de.jeter.chatex.utils.Config;
import org.bukkit.entity.Player;
import de.jeter.chatex.utils.Locales;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.command.CommandExecutor;

public class CommandHandler implements CommandExecutor, TabCompleter
{
    public boolean onCommand(final CommandSender sender, final Command command, final String label, final String[] args) {
        if (args.length == 0) {
            sender.sendMessage("§aChatEx plugin by " + String.valueOf(ChatEx.getInstance().getDescription().getAuthors()));
            return true;
        }
        if (args.length > 1) {
            sender.sendMessage(Locales.COMMAND_RESULT_WRONG_USAGE.getString(null).replaceAll("%cmd", command.getName()));
            return true;
        }
        if (args[0].equalsIgnoreCase("reload")) {
            if (sender.hasPermission("chatex.reload")) {
                ChatEx.getInstance().onDisable();
                ChatEx.getInstance().onEnable();
                sender.sendMessage(Locales.MESSAGES_RELOAD.getString(null));
                if (Config.CHANGE_TABLIST_NAME.getBoolean()) {
                    for (final Player p : Bukkit.getOnlinePlayers()) {
                        String name = Config.TABLIST_FORMAT.getString();
                        name = Utils.replacePlayerPlaceholders(p, name);
                        p.setPlayerListName(name);
                    }
                }
            }
            else {
                sender.sendMessage(Locales.COMMAND_RESULT_NO_PERM.getString(null).replaceAll("%perm", "chatex.reload"));
            }
            return true;
        }
        if (args[0].equalsIgnoreCase("clear")) {
            if (sender.hasPermission("chatex.clear")) {
                for (int i = 0; i < 50; ++i) {
                    Bukkit.broadcastMessage("\n");
                }
                Player clearer = null;
                String who = Locales.COMMAND_CLEAR_UNKNOWN.getString(null);
                if (sender instanceof ConsoleCommandSender || sender instanceof BlockCommandSender) {
                    who = Locales.COMMAND_CLEAR_CONSOLE.getString(null);
                }
                else if (sender instanceof Player) {
                    who = sender.getName();
                    clearer = (Player)sender;
                }
                Bukkit.broadcastMessage(Locales.MESSAGES_CLEAR.getString(clearer) + who);
            }
            else {
                sender.sendMessage(Locales.COMMAND_RESULT_NO_PERM.getString(null).replaceAll("%perm", "chatex.clear"));
            }
            return true;
        }
        if (args[0].equalsIgnoreCase("help") || args[0].equalsIgnoreCase("?")) {
            sender.sendMessage("§a/" + command.getName() + " reload - " + Locales.COMMAND_RELOAD_DESCRIPTION.getString(null));
            sender.sendMessage("§a/" + command.getName() + " clear - " + Locales.COMMAND_CLEAR_DESCRIPTION.getString(null));
            return true;
        }
        sender.sendMessage(Locales.COMMAND_RESULT_WRONG_USAGE.getString(null).replaceAll("%cmd", "/chatex"));
        return true;
    }
    
    public List<String> onTabComplete(final CommandSender commandSender, final Command command, final String s, final String[] strings) {
        final List<String> possibleTabs = new ArrayList<String>();
        if (commandSender.hasPermission("chatex.clear")) {
            possibleTabs.add("clear");
        }
        if (commandSender.hasPermission("chatex.reload")) {
            possibleTabs.add("reload");
        }
        return possibleTabs;
    }
}
