// 
// Decompiled by Procyon v0.6.0
// 

package a4.papers.chatfilter.chatfilter.commands;

import java.util.List;
import java.util.Iterator;
import net.md_5.bungee.api.chat.TextComponent;
import net.md_5.bungee.api.chat.HoverEvent;
import net.md_5.bungee.api.chat.ClickEvent;
import net.md_5.bungee.api.ChatColor;
import net.md_5.bungee.api.chat.ComponentBuilder;
import java.util.Collections;
import a4.papers.chatfilter.chatfilter.shared.lang.EnumStrings;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import a4.papers.chatfilter.chatfilter.ChatFilter;
import org.bukkit.command.CommandExecutor;

public class WhitelistCommand implements CommandExecutor
{
    ChatFilter chatFilter;
    
    public WhitelistCommand(final ChatFilter instance) {
        this.chatFilter = instance;
    }
    
    public boolean onCommand(final CommandSender sender, final Command cmd, final String label, final String[] args) {
        if (!sender.hasPermission("chatfilter.whitelist")) {
            sender.sendMessage(this.chatFilter.colour(this.chatFilter.getLang().mapToString(EnumStrings.NO_PERMISSION.s)));
            return true;
        }
        if (args.length == 1) {
            sender.sendMessage(this.chatFilter.colour(this.chatFilter.getLang().mapToString(EnumStrings.CMD_WHITELIST_ARGS.s)));
            return true;
        }
        final String s = args[1];
        switch (s) {
            case "list": {
                if (args.length == 2) {
                    sender.sendMessage(this.chatFilter.colour(this.chatFilter.getLang().mapToString(EnumStrings.CMD_WHITELIST_ARGS_LIST.s)));
                    return true;
                }
                if (args[2].equals("word")) {
                    Collections.sort(this.chatFilter.byPassWords);
                    if (this.chatFilter.manager.supported("text-component")) {
                        final ComponentBuilder message = new ComponentBuilder("");
                        for (final String words : this.chatFilter.byPassWords) {
                            message.append(ChatColor.WHITE + " " + words + ", ");
                            message.event(new ClickEvent(ClickEvent.Action.RUN_COMMAND, "/cf whitelist remove word " + words));
                            message.event(new HoverEvent(HoverEvent.Action.SHOW_TEXT, TextComponent.fromLegacyText(this.chatFilter.colour(this.chatFilter.getLang().mapToString(EnumStrings.CMD_WHITELIST_LIST_WORD_1.s).replace("%word%", words)))));
                        }
                        sender.sendMessage(this.chatFilter.colour(this.chatFilter.getLang().mapToString(EnumStrings.CMD_WHITELIST_LIST_WORD_2.s)));
                        sender.spigot().sendMessage(message.create());
                        sender.sendMessage(this.chatFilter.colour(this.chatFilter.getLang().mapToString(EnumStrings.CMD_WHITELIST_LIST_WORD_3.s)));
                        return true;
                    }
                    sender.sendMessage(this.chatFilter.colour(this.chatFilter.getLang().mapToString(EnumStrings.CMD_WHITELIST_LIST_WORD_2.s)));
                    sender.sendMessage(String.join(", ", this.chatFilter.byPassWords));
                    return true;
                }
                else {
                    if (!args[2].equals("ip")) {
                        break;
                    }
                    Collections.sort(this.chatFilter.byPassDNS);
                    if (this.chatFilter.manager.supported("text-component")) {
                        final ComponentBuilder message = new ComponentBuilder("");
                        for (final String words : this.chatFilter.byPassDNS) {
                            message.append(ChatColor.WHITE + " " + words + ", ");
                            message.event(new ClickEvent(ClickEvent.Action.RUN_COMMAND, "/cf whitelist remove ip " + words));
                            message.event(new HoverEvent(HoverEvent.Action.SHOW_TEXT, TextComponent.fromLegacyText(this.chatFilter.colour(this.chatFilter.getLang().mapToString(EnumStrings.CMD_WHITELIST_LIST_WORD_1.s).replace("%ip%", words)))));
                        }
                        sender.sendMessage(this.chatFilter.colour(this.chatFilter.getLang().mapToString(EnumStrings.CMD_WHITELIST_LIST_IP_2.s)));
                        sender.spigot().sendMessage(message.create());
                        sender.sendMessage(this.chatFilter.colour(this.chatFilter.getLang().mapToString(EnumStrings.CMD_WHITELIST_LIST_IP_3.s)));
                        return true;
                    }
                    sender.sendMessage(this.chatFilter.colour(this.chatFilter.getLang().mapToString(EnumStrings.CMD_WHITELIST_LIST_IP_2.s)));
                    sender.sendMessage(String.join(", ", this.chatFilter.byPassDNS));
                    break;
                }
                break;
            }
            case "add": {
                if (args.length == 2) {
                    sender.sendMessage(this.chatFilter.colour(this.chatFilter.getLang().mapToString(EnumStrings.CMD_WHITELIST_ADD_ARG.s)));
                    return true;
                }
                if (args[2].equals("word") && args.length == 3) {
                    sender.sendMessage(this.chatFilter.colour(this.chatFilter.getLang().mapToString(EnumStrings.CMD_WHITELIST_ADD_WORD_ARG.s)));
                    return true;
                }
                if (args[2].equals("ip") && args.length == 3) {
                    sender.sendMessage(this.chatFilter.colour(this.chatFilter.getLang().mapToString(EnumStrings.CMD_WHITELIST_ADD_IP_ARG.s)));
                    return true;
                }
                if (args[2].equals("ip") && args.length > 3) {
                    final String ArgsString = String.join(" ", (CharSequence[])args).toLowerCase().replaceAll("whitelist add ip ", "");
                    final List<String> list = this.chatFilter.getWhitelistConfig().getStringList("bypassIP");
                    if (list.contains(ArgsString)) {
                        sender.sendMessage(this.chatFilter.colour(this.chatFilter.getLang().mapToString(EnumStrings.CMD_WHITELIST_ADD_IP_NO.s).replace("%ip%", ArgsString)));
                        return true;
                    }
                    sender.sendMessage(this.chatFilter.colour(this.chatFilter.getLang().mapToString(EnumStrings.CMD_WHITELIST_ADD_IP_ADDED.s).replace("%ip%", ArgsString)));
                    this.chatFilter.byPassDNS.add(ArgsString);
                    list.add(ArgsString);
                    this.chatFilter.getWhitelistConfig().set("bypassIP", (Object)list);
                    this.chatFilter.save();
                    return true;
                }
                else {
                    if (!args[2].equals("word") || args.length <= 3) {
                        break;
                    }
                    final String ArgsString = String.join(" ", (CharSequence[])args).toLowerCase().replaceAll("whitelist add word ", "");
                    final List<String> list = this.chatFilter.getWhitelistConfig().getStringList("bypassWords");
                    if (list.contains(ArgsString)) {
                        sender.sendMessage(this.chatFilter.colour(this.chatFilter.getLang().mapToString(EnumStrings.CMD_WHITELIST_ADD_WORD_NO.s).replace("%word%", ArgsString)));
                        return true;
                    }
                    sender.sendMessage(this.chatFilter.colour(this.chatFilter.getLang().mapToString(EnumStrings.CMD_WHITELIST_ADD_WORD_ADDED.s).replace("%word%", ArgsString)));
                    this.chatFilter.byPassWords.add(ArgsString);
                    list.add(ArgsString);
                    this.chatFilter.getWhitelistConfig().set("bypassWords", (Object)list);
                    this.chatFilter.save();
                    return true;
                }
                break;
            }
            case "remove": {
                if (args.length == 2) {
                    sender.sendMessage(this.chatFilter.colour(this.chatFilter.getLang().mapToString(EnumStrings.CMD_WHITELIST_REMOVE_ARG.s)));
                    return true;
                }
                if (args[2].equals("word") && args.length == 3) {
                    sender.sendMessage(this.chatFilter.colour(this.chatFilter.getLang().mapToString(EnumStrings.CMD_WHITELIST_REMOVE_WORD_ARG.s)));
                    return true;
                }
                if (args[2].equals("ip") && args.length == 3) {
                    sender.sendMessage(this.chatFilter.colour(this.chatFilter.getLang().mapToString(EnumStrings.CMD_WHITELIST_REMOVE_IP_ARG.s)));
                    return true;
                }
                if (args[2].equals("word") && args.length > 3) {
                    if (!sender.hasPermission("chatfilter.whitelist.remove")) {
                        sender.sendMessage(this.chatFilter.colour(this.chatFilter.getLang().mapToString(EnumStrings.NO_PERMISSION.s)));
                        return true;
                    }
                    final String ArgsString = String.join(" ", (CharSequence[])args).toLowerCase().replaceAll("whitelist remove word ", "");
                    final List<String> list = this.chatFilter.getWhitelistConfig().getStringList("bypassWords");
                    if (list.contains(ArgsString)) {
                        sender.sendMessage(this.chatFilter.colour(this.chatFilter.getLang().mapToString(EnumStrings.CMD_WHITELIST_REMOVE_WORD_REMOVED.s).replace("%word%", ArgsString)));
                        this.chatFilter.byPassWords.remove(ArgsString);
                        list.remove(ArgsString);
                        this.chatFilter.getWhitelistConfig().set("bypassWords", (Object)list);
                        this.chatFilter.save();
                        return true;
                    }
                    sender.sendMessage(this.chatFilter.colour(this.chatFilter.getLang().mapToString(EnumStrings.CMD_WHITELIST_REMOVE_WORD_NO.s).replace("%word%", ArgsString)));
                }
                if (!args[2].equals("ip") || args.length <= 3) {
                    break;
                }
                final List<String> list2 = this.chatFilter.getWhitelistConfig().getStringList("bypassIP");
                if (!list2.contains(args[3])) {
                    sender.sendMessage(this.chatFilter.colour(this.chatFilter.getLang().mapToString(EnumStrings.CMD_WHITELIST_REMOVE_IP_NO.s).replace("%ip%", args[3])));
                    return true;
                }
                sender.sendMessage(this.chatFilter.colour(this.chatFilter.getLang().mapToString(EnumStrings.CMD_WHITELIST_REMOVE_IP_REMOVED.s).replace("%ip%", args[3])));
                this.chatFilter.byPassDNS.remove(args[3].toLowerCase());
                list2.remove(args[3].toLowerCase());
                this.chatFilter.getWhitelistConfig().set("bypassIP", (Object)list2);
                this.chatFilter.save();
                return true;
            }
            default: {
                sender.sendMessage(this.chatFilter.colour(this.chatFilter.getLang().mapToString(EnumStrings.CMD_WHITELIST_ARGS.s)));
                break;
            }
        }
        return false;
    }
}
