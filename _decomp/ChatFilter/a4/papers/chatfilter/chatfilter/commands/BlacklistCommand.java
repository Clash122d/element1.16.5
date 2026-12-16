// 
// Decompiled by Procyon v0.6.0
// 

package a4.papers.chatfilter.chatfilter.commands;

import java.util.Set;
import org.bukkit.configuration.ConfigurationSection;
import java.util.Iterator;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.List;
import net.md_5.bungee.api.chat.TextComponent;
import net.md_5.bungee.api.chat.HoverEvent;
import net.md_5.bungee.api.chat.ClickEvent;
import net.md_5.bungee.api.ChatColor;
import net.md_5.bungee.api.chat.ComponentBuilder;
import java.util.Collections;
import a4.papers.chatfilter.chatfilter.shared.FilterWrapper;
import java.util.ArrayList;
import a4.papers.chatfilter.chatfilter.shared.lang.EnumStrings;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import a4.papers.chatfilter.chatfilter.ChatFilter;
import org.bukkit.command.CommandExecutor;

public class BlacklistCommand implements CommandExecutor
{
    ChatFilter chatFilter;
    
    public BlacklistCommand(final ChatFilter instance) {
        this.chatFilter = instance;
    }
    
    public boolean onCommand(final CommandSender sender, final Command cmd, final String label, final String[] args) {
        if (!sender.hasPermission("chatfilter.blacklist")) {
            sender.sendMessage(this.chatFilter.colour(this.chatFilter.getLang().mapToString(EnumStrings.NO_PERMISSION.s)));
            return true;
        }
        if (args.length == 1) {
            sender.sendMessage(this.chatFilter.colour(this.chatFilter.getLang().mapToString(EnumStrings.CMD_BLACKLIST_ARGS.s)));
            return true;
        }
        final String lowerCase = args[1].toLowerCase();
        switch (lowerCase) {
            case "list": {
                if (args.length == 2) {
                    sender.sendMessage(this.chatFilter.colour(this.chatFilter.getLang().mapToString(EnumStrings.CMD_BLACKLIST_ARGS_LIST.s)));
                    return true;
                }
                if (args[2].equals("ip")) {
                    final List<String> strlist = new ArrayList<String>();
                    for (final String words : this.chatFilter.regexAdvert.keySet()) {
                        strlist.add(this.chatFilter.regexAdvert.get(words).getWord());
                    }
                    Collections.sort(strlist);
                    sender.sendMessage(this.chatFilter.colour(this.chatFilter.getLang().mapToString(EnumStrings.CMD_BLACKLIST_LIST_IP_2.s)));
                    if (this.chatFilter.manager.supported("text-component")) {
                        final ComponentBuilder message = new ComponentBuilder("");
                        for (final String word : strlist) {
                            message.append(ChatColor.WHITE + " " + word + ", ");
                            message.event(new ClickEvent(ClickEvent.Action.RUN_COMMAND, "/cf blacklist remove ip " + word));
                            message.event(new HoverEvent(HoverEvent.Action.SHOW_TEXT, TextComponent.fromLegacyText(this.chatFilter.colour(this.chatFilter.getLang().mapToString(EnumStrings.CMD_BLACKLIST_LIST_IP_1.s).replace("%ip%", word)))));
                        }
                        sender.spigot().sendMessage(message.create());
                        sender.sendMessage(this.chatFilter.colour(this.chatFilter.getLang().mapToString(EnumStrings.CMD_BLACKLIST_LIST_IP_4.s)));
                        return true;
                    }
                    sender.sendMessage(String.join(", ", strlist));
                    return true;
                }
                else {
                    if (!args[2].equals("word")) {
                        sender.sendMessage(this.chatFilter.colour(this.chatFilter.getLang().mapToString(EnumStrings.CMD_BLACKLIST_ARGS_LIST.s)));
                        break;
                    }
                    final List<String> strlist = new ArrayList<String>();
                    for (final String stringlist : this.chatFilter.regexWords.keySet()) {
                        strlist.add(this.chatFilter.regexWords.get(stringlist).getWord());
                    }
                    final List<String> listWithoutDuplicates = strlist.stream().distinct().collect((Collector<? super Object, ?, List<String>>)Collectors.toList());
                    Collections.sort(listWithoutDuplicates);
                    if (this.chatFilter.manager.supported("text-component")) {
                        final ComponentBuilder message2 = new ComponentBuilder("");
                        for (final String words2 : listWithoutDuplicates) {
                            message2.append(ChatColor.WHITE + " " + words2 + ", ");
                            message2.event(new ClickEvent(ClickEvent.Action.RUN_COMMAND, "/cf blacklist remove word " + words2));
                            message2.event(new HoverEvent(HoverEvent.Action.SHOW_TEXT, TextComponent.fromLegacyText(this.chatFilter.colour(this.chatFilter.getLang().mapToString(EnumStrings.CMD_BLACKLIST_LIST_WORD_1.s).replace("%word%", words2)))));
                        }
                        sender.sendMessage(this.chatFilter.colour(this.chatFilter.getLang().mapToString(EnumStrings.CMD_BLACKLIST_LIST_WORD_2.s)));
                        sender.spigot().sendMessage(message2.create());
                        sender.sendMessage(this.chatFilter.colour(this.chatFilter.getLang().mapToString(EnumStrings.CMD_BLACKLIST_LIST_WORD_3.s)));
                        return true;
                    }
                    sender.sendMessage(this.chatFilter.colour(this.chatFilter.getLang().mapToString(EnumStrings.CMD_BLACKLIST_LIST_WORD_2.s)));
                    sender.sendMessage(String.join(", ", strlist));
                    return true;
                }
                break;
            }
            case "remove": {
                if (!sender.hasPermission("chatfilter.blacklist.remove")) {
                    sender.sendMessage(this.chatFilter.colour(this.chatFilter.getLang().mapToString(EnumStrings.NO_PERMISSION.s)));
                    return true;
                }
                if (args.length == 2) {
                    sender.sendMessage(this.chatFilter.colour(this.chatFilter.getLang().mapToString(EnumStrings.CMD_BLACKLIST_REMOVE_ARG.s)));
                    return true;
                }
                if (args[2].equals("word") && args.length == 3) {
                    sender.sendMessage(this.chatFilter.colour(this.chatFilter.getLang().mapToString(EnumStrings.CMD_BLACKLIST_REMOVE_WORD_ARG.s)));
                    return true;
                }
                if (args[2].equals("ip") && args.length == 3) {
                    sender.sendMessage(this.chatFilter.colour(this.chatFilter.getLang().mapToString(EnumStrings.CMD_BLACKLIST_REMOVE_IP_ARG.s)));
                    return true;
                }
                if (args[2].equals("word") && args.length > 3) {
                    final String ArgsString = String.join(" ", (CharSequence[])args).toLowerCase().replaceAll("blacklist remove word ", "");
                    final ConfigurationSection config = this.chatFilter.getWordConfig().getConfigurationSection("ChatFilter");
                    final Set<String> set = config.getKeys(false);
                    if (!set.contains(ArgsString)) {
                        sender.sendMessage(this.chatFilter.colour(this.chatFilter.getLang().mapToString(EnumStrings.CMD_BLACKLIST_REMOVE_WORD_NO.s).replace("%word%", ArgsString)));
                    }
                    else {
                        sender.sendMessage(this.chatFilter.colour(this.chatFilter.getLang().mapToString(EnumStrings.CMD_BLACKLIST_REMOVE_WORD_REMOVED.s).replace("%word%", ArgsString)));
                        this.chatFilter.regexWords.remove(ArgsString);
                        config.set(ArgsString, (Object)null);
                        this.chatFilter.save();
                        this.chatFilter.getFilters().reloadFilters();
                    }
                    return true;
                }
                if (!args[2].equals("ip") || args.length <= 3) {
                    break;
                }
                final ConfigurationSection config2 = this.chatFilter.getAdvertConfig().getConfigurationSection("ChatFilter");
                final Set<String> set2 = config2.getKeys(false);
                if (!set2.contains(args[3])) {
                    sender.sendMessage(this.chatFilter.colour(this.chatFilter.getLang().mapToString(EnumStrings.CMD_BLACKLIST_REMOVE_IP_NO.s).replace("%ip%", args[3])));
                    return true;
                }
                sender.sendMessage(this.chatFilter.colour(this.chatFilter.getLang().mapToString(EnumStrings.CMD_BLACKLIST_REMOVE_IP_REMOVED.s).replace("%ip%", args[3])));
                this.chatFilter.regexWords.remove(args[3].toLowerCase());
                config2.set(args[3].toLowerCase(), (Object)null);
                this.chatFilter.save();
                this.chatFilter.getFilters().reloadFilters();
                return true;
            }
            case "add": {
                if (args.length == 2) {
                    sender.sendMessage(this.chatFilter.colour(this.chatFilter.getLang().mapToString(EnumStrings.CMD_BLACKLIST_ADD_ARG.s)));
                    return true;
                }
                if (args[2].equals("word") && args.length == 3) {
                    sender.sendMessage(this.chatFilter.colour(this.chatFilter.getLang().mapToString(EnumStrings.CMD_BLACKLIST_ADD_WORD_ARG.s)));
                    return true;
                }
                if (args[2].equals("ip") && args.length == 3) {
                    sender.sendMessage(this.chatFilter.colour(this.chatFilter.getLang().mapToString(EnumStrings.CMD_BLACKLIST_ADD_IP_ARG.s)));
                    return true;
                }
                if (args[2].equals("word") && args.length > 3) {
                    final String argsString = String.join(" ", (CharSequence[])args).toLowerCase().replace("blacklist add word ", "");
                    if (this.matchStringAdd(argsString)) {
                        sender.sendMessage(this.chatFilter.colour(this.chatFilter.getLang().mapToString(EnumStrings.CMD_BLACKLIST_ADD_WORD_NO.s).replace("%word%", argsString)));
                    }
                    else {
                        sender.sendMessage(this.chatFilter.colour(this.chatFilter.getLang().mapToString(EnumStrings.CMD_BLACKLIST_ADD_WORD_ADDED.s).replace("%word%", argsString)));
                        this.chatFilter.getFilters().createWordFilter(argsString, sender.getName());
                    }
                    break;
                }
                if (args[2].equals("ip") && args.length > 3) {
                    final String argsString = String.join(" ", (CharSequence[])args).toLowerCase().replaceAll("blacklist add ip ", "");
                    sender.sendMessage(this.chatFilter.colour(this.chatFilter.getLang().mapToString(EnumStrings.CMD_BLACKLIST_ADD_IP_ADDED.s).replace("%ip%", argsString)));
                    this.chatFilter.getFilters().createAdvertFilter(argsString, sender.getName());
                    return true;
                }
                break;
            }
            default: {
                sender.sendMessage(this.chatFilter.colour(this.chatFilter.getLang().mapToString(EnumStrings.CMD_BLACKLIST_ARGS.s)));
                return true;
            }
        }
        return false;
    }
    
    private boolean matchStringAdd(final String args) {
        final ConfigurationSection config = this.chatFilter.getWordConfig().getConfigurationSection("ChatFilter");
        for (final String s : config.getKeys(false)) {
            if (s.replace("#", "").equals(args.replace("#", ""))) {
                return true;
            }
        }
        return false;
    }
}
