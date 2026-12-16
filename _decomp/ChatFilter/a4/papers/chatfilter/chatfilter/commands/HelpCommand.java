// 
// Decompiled by Procyon v0.6.0
// 

package a4.papers.chatfilter.chatfilter.commands;

import net.md_5.bungee.api.chat.BaseComponent;
import net.md_5.bungee.api.chat.ClickEvent;
import net.md_5.bungee.api.chat.ComponentBuilder;
import net.md_5.bungee.api.chat.HoverEvent;
import net.md_5.bungee.api.chat.TextComponent;
import a4.papers.chatfilter.chatfilter.shared.lang.EnumStrings;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import a4.papers.chatfilter.chatfilter.ChatFilter;
import org.bukkit.command.CommandExecutor;

public class HelpCommand implements CommandExecutor
{
    ChatFilter chatFilter;
    
    public HelpCommand(final ChatFilter instance) {
        this.chatFilter = instance;
    }
    
    public boolean onCommand(final CommandSender sender, final Command cmd, final String label, final String[] args) {
        sender.sendMessage(this.chatFilter.colour(this.chatFilter.getLang().mapToString(EnumStrings.HELP_VERSION.s).replace("%version%", this.chatFilter.getDescription().getVersion())));
        if (this.chatFilter.manager.supported("text-component")) {
            sender.sendMessage(this.chatFilter.colour(this.chatFilter.getLang().mapToString(EnumStrings.HOVER_OVER_COMMAND_TITLE.s)));
            final TextComponent clearchat = new TextComponent(this.chatFilter.colour(this.chatFilter.getLang().mapToString(EnumStrings.CMD_CLEAR.s)));
            clearchat.setHoverEvent(new HoverEvent(HoverEvent.Action.SHOW_TEXT, new ComponentBuilder(this.chatFilter.colour(this.chatFilter.getLang().mapToString(EnumStrings.CMD_CLEAR_HOVER.s))).create()));
            final TextComponent messageblacklistw = new TextComponent(this.chatFilter.colour(this.chatFilter.getLang().mapToString(EnumStrings.CMD_BLACKLIST_WORD.s)));
            messageblacklistw.setHoverEvent(new HoverEvent(HoverEvent.Action.SHOW_TEXT, new ComponentBuilder(this.chatFilter.colour(this.chatFilter.getLang().mapToString(EnumStrings.CMD_BLACKLIST_WORD_HOVER.s))).create()));
            messageblacklistw.setClickEvent(new ClickEvent(ClickEvent.Action.SUGGEST_COMMAND, "/chatfilter blacklist add word "));
            final TextComponent messageblacklistip = new TextComponent(this.chatFilter.colour(this.chatFilter.getLang().mapToString(EnumStrings.CMD_BLACKLIST_IP.s)));
            messageblacklistip.setHoverEvent(new HoverEvent(HoverEvent.Action.SHOW_TEXT, new ComponentBuilder(this.chatFilter.colour(this.chatFilter.getLang().mapToString(EnumStrings.CMD_BLACKLIST_IP_HOVER.s))).create()));
            messageblacklistip.setClickEvent(new ClickEvent(ClickEvent.Action.SUGGEST_COMMAND, "/chatfilter blacklist add ip "));
            final TextComponent messageblacklistlist = new TextComponent(this.chatFilter.colour(this.chatFilter.getLang().mapToString(EnumStrings.CMD_BLACKLIST_LIST.s)));
            messageblacklistlist.setHoverEvent(new HoverEvent(HoverEvent.Action.SHOW_TEXT, new ComponentBuilder(this.chatFilter.colour(this.chatFilter.getLang().mapToString(EnumStrings.CMD_BLACKLIST_IP_HOVER.s))).create()));
            messageblacklistlist.setClickEvent(new ClickEvent(ClickEvent.Action.SUGGEST_COMMAND, "/chatfilter blacklist list "));
            final TextComponent messagewhitelistword = new TextComponent(this.chatFilter.colour(this.chatFilter.getLang().mapToString(EnumStrings.CMD_WHITELIST_WORD.s)));
            messagewhitelistword.setHoverEvent(new HoverEvent(HoverEvent.Action.SHOW_TEXT, new ComponentBuilder(this.chatFilter.colour(this.chatFilter.getLang().mapToString(EnumStrings.CMD_WHITELIST_WORD_HOVER.s))).create()));
            messagewhitelistword.setClickEvent(new ClickEvent(ClickEvent.Action.SUGGEST_COMMAND, "/chatfilter whitelist add word "));
            final TextComponent messagewhitelistip = new TextComponent(this.chatFilter.colour(this.chatFilter.getLang().mapToString(EnumStrings.CMD_WHITELIST_IP.s)));
            messagewhitelistip.setHoverEvent(new HoverEvent(HoverEvent.Action.SHOW_TEXT, new ComponentBuilder(this.chatFilter.colour(this.chatFilter.getLang().mapToString(EnumStrings.CMD_WHITELIST_IP_HOVER.s))).create()));
            messagewhitelistip.setClickEvent(new ClickEvent(ClickEvent.Action.SUGGEST_COMMAND, "/chatfilter whitelist add ip "));
            final TextComponent messagewhitelistlist = new TextComponent(this.chatFilter.colour(this.chatFilter.getLang().mapToString(EnumStrings.CMD_WHITELIST_LIST.s)));
            messagewhitelistlist.setHoverEvent(new HoverEvent(HoverEvent.Action.SHOW_TEXT, new ComponentBuilder(this.chatFilter.colour(this.chatFilter.getLang().mapToString(EnumStrings.CMD_WHITELIST_LIST_HOVER.s))).create()));
            messagewhitelistlist.setClickEvent(new ClickEvent(ClickEvent.Action.SUGGEST_COMMAND, "/chatfilter whitelist list "));
            final TextComponent messageblacklistremove = new TextComponent(this.chatFilter.colour(this.chatFilter.getLang().mapToString(EnumStrings.CMD_BLACKLIST_REMOVE.s)));
            messageblacklistremove.setHoverEvent(new HoverEvent(HoverEvent.Action.SHOW_TEXT, new ComponentBuilder(this.chatFilter.colour(this.chatFilter.getLang().mapToString(EnumStrings.CMD_BLACKLIST_REMOVE_HOVER.s))).create()));
            messageblacklistremove.setClickEvent(new ClickEvent(ClickEvent.Action.SUGGEST_COMMAND, "/chatfilter blacklist remove "));
            final TextComponent messagewhitelistremove = new TextComponent(this.chatFilter.colour(this.chatFilter.getLang().mapToString(EnumStrings.CMD_WHITELIST_REMOVE.s)));
            messagewhitelistremove.setHoverEvent(new HoverEvent(HoverEvent.Action.SHOW_TEXT, new ComponentBuilder(this.chatFilter.colour(this.chatFilter.getLang().mapToString(EnumStrings.CMD_WHITELIST_REMOVE_HOVER.s))).create()));
            messagewhitelistremove.setClickEvent(new ClickEvent(ClickEvent.Action.SUGGEST_COMMAND, "/chatfilter whitelist remove "));
            final TextComponent messagepause = new TextComponent(this.chatFilter.colour(this.chatFilter.getLang().mapToString(EnumStrings.CMD_PAUSE.s)));
            messagepause.setHoverEvent(new HoverEvent(HoverEvent.Action.SHOW_TEXT, new ComponentBuilder(this.chatFilter.colour(this.chatFilter.getLang().mapToString(EnumStrings.CMD_PAUSE_HOVER.s))).create()));
            messagepause.setClickEvent(new ClickEvent(ClickEvent.Action.SUGGEST_COMMAND, "/chatfilter pause"));
            sender.spigot().sendMessage((BaseComponent)clearchat);
            sender.spigot().sendMessage((BaseComponent)messagepause);
            sender.spigot().sendMessage((BaseComponent)messageblacklistw);
            sender.spigot().sendMessage((BaseComponent)messageblacklistip);
            sender.spigot().sendMessage((BaseComponent)messagewhitelistword);
            sender.spigot().sendMessage((BaseComponent)messagewhitelistip);
            sender.spigot().sendMessage((BaseComponent)messageblacklistlist);
            sender.spigot().sendMessage((BaseComponent)messagewhitelistlist);
            sender.spigot().sendMessage((BaseComponent)messageblacklistremove);
            sender.spigot().sendMessage((BaseComponent)messagewhitelistremove);
        }
        else {
            sender.sendMessage(this.chatFilter.colour(this.chatFilter.getLang().mapToString(EnumStrings.CMD_CLEAR.s)));
            sender.sendMessage(this.chatFilter.colour(this.chatFilter.getLang().mapToString(EnumStrings.CMD_PAUSE.s)));
            sender.sendMessage(this.chatFilter.colour(this.chatFilter.getLang().mapToString(EnumStrings.CMD_BLACKLIST_LIST.s)));
            sender.sendMessage(this.chatFilter.colour(this.chatFilter.getLang().mapToString(EnumStrings.CMD_BLACKLIST_WORD.s)));
            sender.sendMessage(this.chatFilter.colour(this.chatFilter.getLang().mapToString(EnumStrings.CMD_BLACKLIST_IP.s)));
            sender.sendMessage(this.chatFilter.colour(this.chatFilter.getLang().mapToString(EnumStrings.CMD_WHITELIST_LIST.s)));
            sender.sendMessage(this.chatFilter.colour(this.chatFilter.getLang().mapToString(EnumStrings.CMD_WHITELIST_WORD.s)));
            sender.sendMessage(this.chatFilter.colour(this.chatFilter.getLang().mapToString(EnumStrings.CMD_WHITELIST_IP.s)));
            sender.sendMessage(this.chatFilter.colour(this.chatFilter.getLang().mapToString(EnumStrings.CMD_BLACKLIST_REMOVE.s)));
            sender.sendMessage(this.chatFilter.colour(this.chatFilter.getLang().mapToString(EnumStrings.CMD_WHITELIST_REMOVE.s)));
        }
        return true;
    }
}
