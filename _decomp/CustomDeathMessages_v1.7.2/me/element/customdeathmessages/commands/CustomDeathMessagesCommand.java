// 
// Decompiled by Procyon v0.6.0
// 

package me.element.customdeathmessages.commands;

import java.util.Iterator;
import java.util.Collections;
import java.util.Collection;
import org.bukkit.util.StringUtil;
import java.util.Arrays;
import java.util.List;
import java.util.ArrayList;
import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import me.element.customdeathmessages.CustomDeathMessages;
import org.bukkit.command.TabCompleter;
import org.bukkit.command.CommandExecutor;

public class CustomDeathMessagesCommand implements CommandExecutor, TabCompleter
{
    private CustomDeathMessages plugin;
    
    public CustomDeathMessagesCommand(final CustomDeathMessages plugin) {
        this.plugin = plugin;
    }
    
    public boolean onCommand(final CommandSender sender, final Command command, final String label, final String[] args) {
        if (sender.hasPermission("cdm.reload")) {
            if (args.length == 1) {
                if (args[0].equalsIgnoreCase("reload")) {
                    this.plugin.reloadConfig();
                    this.plugin.saveConfig();
                    sender.sendMessage(ChatColor.GREEN + "Configuration has been reloaded.");
                }
                else {
                    sender.sendMessage(ChatColor.RED + "Incorrect Syntax. Correct Usage:");
                    sender.sendMessage(ChatColor.RED + "To reload: /cdm reload");
                    sender.sendMessage(ChatColor.RED + "To add messages to config: /cdm add [path] [message]");
                    sender.sendMessage(ChatColor.RED + "To list messages: /cdm list [path]");
                    sender.sendMessage(ChatColor.RED + "To remove messages: /cdm remove [path] [number]");
                }
            }
            else if (args.length >= 3) {
                if (sender.hasPermission("cdm.add.message")) {
                    if (args[0].equalsIgnoreCase("add")) {
                        final String path = args[1];
                        final String[] deathMessage = String.join(" ", (CharSequence[])args).split(" ", 3);
                        final String message = deathMessage[2];
                        if (this.plugin.getConfig().getString(path) != null) {
                            final List<String> messages = this.plugin.getConfig().getStringList(path);
                            messages.add(message);
                            this.plugin.getConfig().set(path, (Object)messages);
                            this.plugin.saveConfig();
                            this.plugin.reloadConfig();
                        }
                        else {
                            sender.sendMessage(ChatColor.translateAlternateColorCodes('&', "&cThis is an invalid path!"));
                        }
                        sender.sendMessage(ChatColor.translateAlternateColorCodes('&', "&cYour message: \"" + message + "\" &chas been added to config under &4" + path));
                        return true;
                    }
                    if (args[0].equalsIgnoreCase("remove")) {
                        if (sender.hasPermission("cdm.remove.message")) {
                            final String path = args[1];
                            try {
                                final int listNumber = Integer.valueOf(args[2]) - 1;
                                if (this.plugin.getConfig().getString(path) != null) {
                                    final List<Integer> list = new ArrayList<Integer>();
                                    for (int i = 0; i < this.plugin.getConfig().getStringList(path).size(); ++i) {
                                        list.add(i + 1);
                                    }
                                    try {
                                        final List<String> messages = this.plugin.getConfig().getStringList(path);
                                        final String removed = messages.get(listNumber);
                                        if (messages.size() > 1) {
                                            messages.remove(listNumber);
                                            this.plugin.getConfig().set(path, (Object)messages);
                                            this.plugin.saveConfig();
                                            this.plugin.reloadConfig();
                                            sender.sendMessage(ChatColor.translateAlternateColorCodes('&', "&cThe message \"" + removed + "\" &c has been removed from &4" + path));
                                        }
                                        else {
                                            sender.sendMessage(ChatColor.translateAlternateColorCodes('&', "&cYou must add a message before you can remove the last one!"));
                                        }
                                    }
                                    catch (final IndexOutOfBoundsException e) {
                                        sender.sendMessage(ChatColor.translateAlternateColorCodes('&', "&cThis is an invalid number! Options are " + list.toString()));
                                    }
                                }
                                else {
                                    sender.sendMessage(ChatColor.translateAlternateColorCodes('&', "&cThis is an invalid path!"));
                                }
                            }
                            catch (final NumberFormatException e2) {
                                if (this.plugin.getConfig().getString(path) != null) {
                                    final List<Integer> list = new ArrayList<Integer>();
                                    for (int i = 0; i < this.plugin.getConfig().getStringList(path).size(); ++i) {
                                        list.add(i + 1);
                                    }
                                    sender.sendMessage(ChatColor.translateAlternateColorCodes('&', "&cThis is an invalid number! Options are " + list.toString()));
                                }
                                else {
                                    sender.sendMessage(ChatColor.translateAlternateColorCodes('&', "&cThis is an invalid path!"));
                                }
                            }
                        }
                        else {
                            sender.sendMessage(ChatColor.RED + "You do not have permission.");
                        }
                        return true;
                    }
                    sender.sendMessage(ChatColor.RED + "Incorrect Syntax. Correct Usage:");
                    sender.sendMessage(ChatColor.RED + "To reload: /cdm reload");
                    sender.sendMessage(ChatColor.RED + "To add messages to config: /cdm add [path] [message]");
                    sender.sendMessage(ChatColor.RED + "To list messages: /cdm list [path]");
                    sender.sendMessage(ChatColor.RED + "To remove messages: /cdm remove [path] [number]");
                }
                else {
                    sender.sendMessage(ChatColor.RED + "You do not have permission.");
                }
            }
            else if (args.length == 2) {
                if (sender.hasPermission("cdm.list")) {
                    if (args[0].equalsIgnoreCase("list")) {
                        final String path = args[1];
                        if (this.plugin.getConfig().getStringList(path).size() != 0) {
                            final int listSize = this.plugin.getConfig().getStringList(path).size();
                            sender.sendMessage(ChatColor.translateAlternateColorCodes('&', "&6-- Messages --"));
                            for (int j = 0; j < listSize; ++j) {
                                final int number = j + 1;
                                sender.sendMessage(ChatColor.translateAlternateColorCodes('&', "&6" + number + ". " + (String)this.plugin.getConfig().getStringList(path).get(j)));
                            }
                        }
                        else {
                            sender.sendMessage(ChatColor.translateAlternateColorCodes('&', "&cThis is an invalid path!"));
                        }
                        return true;
                    }
                }
                else {
                    sender.sendMessage(ChatColor.RED + "You do not have permission.");
                }
                if (sender.hasPermission("cdm.toggle")) {
                    if (args[0].equalsIgnoreCase("toggle")) {
                        final String path = args[1];
                        final boolean value = !this.plugin.getConfig().getBoolean(path);
                        if (this.plugin.getConfig().isSet(path)) {
                            this.plugin.getConfig().set(path, (Object)value);
                            this.plugin.saveConfig();
                            this.plugin.reloadConfig();
                            sender.sendMessage(ChatColor.translateAlternateColorCodes('&', "&6Set " + path + " to &c" + value));
                        }
                        else {
                            sender.sendMessage(ChatColor.translateAlternateColorCodes('&', "&cThis is an invalid path!"));
                        }
                        return true;
                    }
                    sender.sendMessage(ChatColor.RED + "Incorrect Syntax. Correct Usage:");
                    sender.sendMessage(ChatColor.RED + "To reload: /cdm reload");
                    sender.sendMessage(ChatColor.RED + "To add messages to config: /cdm add [path] [message]");
                    sender.sendMessage(ChatColor.RED + "To list messages: /cdm list [path]");
                    sender.sendMessage(ChatColor.RED + "To remove messages: /cdm remove [path] [number]");
                }
                else {
                    sender.sendMessage(ChatColor.RED + "You do not have permission.");
                }
            }
            else {
                sender.sendMessage(ChatColor.RED + "Incorrect Syntax. Correct Usage:");
                sender.sendMessage(ChatColor.RED + "To reload: /cdm reload");
                sender.sendMessage(ChatColor.RED + "To add messages to config: /cdm add [path] [message]");
                sender.sendMessage(ChatColor.RED + "To list messages: /cdm list [path]");
                sender.sendMessage(ChatColor.RED + "To remove messages: /cdm remove [path] [number]");
            }
            return false;
        }
        sender.sendMessage(ChatColor.RED + "You do not have permission");
        return false;
    }
    
    public List<String> onTabComplete(final CommandSender arg0, final Command arg1, final String arg2, final String[] args) {
        final List<String> completionsOne = new ArrayList<String>();
        final List<String> completionsTwo = new ArrayList<String>();
        final List<String> completionsTwoTwo = new ArrayList<String>();
        final List<String> completionsThreeOne = new ArrayList<String>();
        final List<String> completionsThreeTwo = new ArrayList<String>();
        final List<String> paths = new ArrayList<String>();
        final List<String> booleans = new ArrayList<String>();
        final String[] one = { "reload", "add", "list", "remove", "toggle" };
        final String[] threeOne = { "<message>" };
        final String[] threeTwo = { "<number>" };
        for (final String path : this.plugin.getConfig().getKeys(false)) {
            if (path.contains("message") && !path.equalsIgnoreCase("enable-global-messages") && !path.equalsIgnoreCase("killer-message") && !path.equalsIgnoreCase("victim-message")) {
                paths.add(path);
            }
            booleans.add("enable-update-messages");
            booleans.add("enable-pvp-messages");
            booleans.add("do-lightning");
            booleans.add("enable-global-messages");
            booleans.add("original-hover-message");
            booleans.add("enable-item-hover");
            booleans.add("enable-custom-name-entity-messages");
        }
        final String[] two = paths.toArray(new String[paths.size()]);
        final String[] twoTwo = booleans.toArray(new String[paths.size()]);
        if (args.length == 1) {
            StringUtil.copyPartialMatches(args[0], (Iterable)Arrays.asList(one), (Collection)completionsOne);
            Collections.sort(completionsOne);
            return completionsOne;
        }
        if (args.length == 2) {
            if (!args[0].equalsIgnoreCase("reload")) {
                if (args[0].equalsIgnoreCase("toggle")) {
                    StringUtil.copyPartialMatches(args[1], (Iterable)Arrays.asList(twoTwo), (Collection)completionsTwoTwo);
                    Collections.sort(completionsTwoTwo);
                    return completionsTwoTwo;
                }
                StringUtil.copyPartialMatches(args[1], (Iterable)Arrays.asList(two), (Collection)completionsTwo);
                Collections.sort(completionsTwo);
                return completionsTwo;
            }
        }
        else if (args.length == 3 && !args[0].equalsIgnoreCase("reload") && !args[0].equalsIgnoreCase("list")) {
            if (args[0].equalsIgnoreCase("add")) {
                StringUtil.copyPartialMatches(args[2], (Iterable)Arrays.asList(threeOne), (Collection)completionsThreeOne);
                Collections.sort(completionsThreeOne);
                return completionsThreeOne;
            }
            if (args[0].equalsIgnoreCase("remove")) {
                StringUtil.copyPartialMatches(args[2], (Iterable)Arrays.asList(threeTwo), (Collection)completionsThreeTwo);
                Collections.sort(completionsThreeTwo);
                return completionsThreeTwo;
            }
        }
        return null;
    }
}
