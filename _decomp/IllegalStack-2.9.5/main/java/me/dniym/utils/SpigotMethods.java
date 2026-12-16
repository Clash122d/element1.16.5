// 
// Decompiled by Procyon v0.6.0
// 

package main.java.me.dniym.utils;

import org.bukkit.entity.LivingEntity;
import net.md_5.bungee.api.chat.hover.content.Text;
import net.md_5.bungee.api.chat.hover.content.Content;
import net.md_5.bungee.api.chat.ComponentBuilder;
import net.md_5.bungee.api.chat.HoverEvent;
import net.md_5.bungee.api.chat.ClickEvent;
import net.md_5.bungee.api.chat.TextComponent;
import net.md_5.bungee.api.ChatColor;
import net.md_5.bungee.api.chat.BaseComponent;
import main.java.me.dniym.enums.Protections;

public class SpigotMethods
{
    public static BaseComponent makeParentText(final Protections protections, final String status, final boolean children, final int catId) {
        String sTag = "     ";
        if (!protections.isList()) {
            sTag = ChatColor.DARK_AQUA + "[" + status + ChatColor.DARK_AQUA + "]";
        }
        TextComponent cLink = new TextComponent(sTag);
        if (!protections.isList()) {
            cLink.setClickEvent(new ClickEvent(ClickEvent.Action.RUN_COMMAND, "/istack toggle " + protections.name()));
            cLink.setHoverEvent(new HoverEvent(HoverEvent.Action.SHOW_TEXT, new ComponentBuilder("Toggle This Protection On/Off").create()));
        }
        else {
            cLink = new TextComponent(ChatColor.GRAY + "[" + ChatColor.GREEN + "A");
            String cmd = "/istack value add " + protections.name();
            cLink.setClickEvent(new ClickEvent(ClickEvent.Action.SUGGEST_COMMAND, cmd));
            cLink.setHoverEvent(new HoverEvent(HoverEvent.Action.SHOW_TEXT, new ComponentBuilder("Add a value to this list").create()));
            if (!protections.getTxtSet().isEmpty()) {
                final TextComponent opt = new TextComponent(ChatColor.RED + "R");
                cmd = "/istack value remove " + protections.name();
                opt.setClickEvent(new ClickEvent(ClickEvent.Action.SUGGEST_COMMAND, cmd));
                opt.setHoverEvent(new HoverEvent(HoverEvent.Action.SHOW_TEXT, new ComponentBuilder("Remove a value from this list").create()));
                cLink.addExtra((BaseComponent)opt);
            }
            else {
                cLink.addExtra(" ");
            }
            final TextComponent opt = new TextComponent(ChatColor.AQUA + "L");
            opt.setHoverEvent(new HoverEvent(HoverEvent.Action.SHOW_TEXT, new ComponentBuilder(ChatColor.AQUA + protections.findValue()).create()));
            cLink.addExtra((BaseComponent)opt);
            cLink.addExtra(ChatColor.GRAY + "] ");
        }
        cLink.addExtra(ChatColor.GOLD + " " + protections.getDisplayName());
        final TextComponent info = new TextComponent(ChatColor.GREEN + " *");
        if (!protections.getDescription().equalsIgnoreCase("")) {
            final String desc = protections.getDescription() + ChatColor.AQUA + " " + protections.getVersion() + ChatColor.RESET;
            info.setHoverEvent(new HoverEvent(HoverEvent.Action.SHOW_TEXT, new ComponentBuilder(desc).create()));
        }
        cLink.addExtra((BaseComponent)info);
        if (children) {
            final TextComponent opt = new TextComponent(ChatColor.YELLOW + "(more options)");
            opt.setClickEvent(new ClickEvent(ClickEvent.Action.RUN_COMMAND, "/istack prot " + catId + " " + protections.getProtId()));
            opt.setHoverEvent(new HoverEvent(HoverEvent.Action.SHOW_TEXT, new ComponentBuilder("Click to show/hide more options").create()));
            cLink.addExtra((BaseComponent)opt);
        }
        return (BaseComponent)cLink;
    }
    
    public static BaseComponent makeCategoryText(final String category, final Boolean show, final int catID) {
        final TextComponent cLink = new TextComponent(ChatColor.AQUA + "-     " + category + "     -");
        String sText = ChatColor.GRAY + " (" + ChatColor.GREEN + "SHOW" + ChatColor.GRAY + ")";
        if (show) {
            sText = ChatColor.GRAY + " (" + ChatColor.RED + "HIDE" + ChatColor.GRAY + ")";
        }
        final TextComponent option = new TextComponent(sText);
        option.setHoverEvent(new HoverEvent(HoverEvent.Action.SHOW_TEXT, new ComponentBuilder(ChatColor.GRAY + "Click to activate").create()));
        String command = "/istack prot ";
        if (!show) {
            if (catID == 1) {
                ++command;
            }
            if (catID == 2) {
                command += 2;
            }
        }
        option.setClickEvent(new ClickEvent(ClickEvent.Action.RUN_COMMAND, command));
        cLink.addExtra((BaseComponent)option);
        return (BaseComponent)cLink;
    }
    
    public static BaseComponent makeChildText(final Protections p, final int catId) {
        final TextComponent cLink = new TextComponent(ChatColor.GRAY + "  -> ");
        cLink.setHoverEvent(new HoverEvent(HoverEvent.Action.SHOW_TEXT, new Content[] { (Content)new Text(p.getDescription()) }));
        if (p.isList()) {
            TextComponent option = new TextComponent(ChatColor.GOLD + " [" + ChatColor.GREEN + "A");
            if (p == Protections.EnchantedItemWhitelist) {
                option.setClickEvent(new ClickEvent(ClickEvent.Action.RUN_COMMAND, "/istack enchantwhitelistmode"));
                option.setHoverEvent(new HoverEvent(HoverEvent.Action.SHOW_TEXT, new Content[] { (Content)new Text("Click to toggle adding EnchantedItemWhitelist add mode on/off") }));
            }
            else {
                option.setClickEvent(new ClickEvent(ClickEvent.Action.SUGGEST_COMMAND, "/istack value add " + p.name()));
                option.setHoverEvent(new HoverEvent(HoverEvent.Action.SHOW_TEXT, new Content[] { (Content)new Text("Click to add a value to this list.") }));
            }
            cLink.addExtra((BaseComponent)option);
            if (!p.getTxtSet().isEmpty()) {
                option = new TextComponent(ChatColor.RED + "R");
                option.setClickEvent(new ClickEvent(ClickEvent.Action.SUGGEST_COMMAND, "/istack value remove " + p.name()));
                option.setHoverEvent(new HoverEvent(HoverEvent.Action.SHOW_TEXT, new Content[] { (Content)new Text("Click to remove a value from this list.") }));
                cLink.addExtra((BaseComponent)option);
            }
            else {
                cLink.addExtra(" ");
            }
            option = new TextComponent(ChatColor.GRAY + "L" + ChatColor.GOLD + "] ");
            option.setHoverEvent(new HoverEvent(HoverEvent.Action.SHOW_TEXT, new Content[] { (Content)new Text(p.findValue()) }));
            cLink.addExtra((BaseComponent)option);
        }
        else if (p.getIntValue() >= 0) {
            int val = 0;
            if (p.getConfigValue() instanceof Integer) {
                val = (int)p.getConfigValue();
            }
            String pad = "";
            if (val <= 9) {
                pad = "   ";
            }
            else if (val <= 99) {
                pad = " ";
            }
            final TextComponent option2 = new TextComponent(ChatColor.GRAY + " [" + p.findValue() + pad + "] ");
            option2.setHoverEvent(new HoverEvent(HoverEvent.Action.SHOW_TEXT, new Content[] { (Content)new Text(p.findValue()) }));
            option2.setHoverEvent(new HoverEvent(HoverEvent.Action.SHOW_TEXT, new Content[] { (Content)new Text(ChatColor.GREEN + "(Click to change)") }));
            final String command = "/istack value set " + p.name();
            option2.setClickEvent(new ClickEvent(ClickEvent.Action.SUGGEST_COMMAND, command));
            cLink.addExtra((BaseComponent)option2);
        }
        else if (!p.getTxtValue().isEmpty()) {
            final TextComponent option = new TextComponent(ChatColor.GRAY + " [" + ChatColor.GREEN + "TXT" + ChatColor.GRAY + "] ");
            option.setHoverEvent(new HoverEvent(HoverEvent.Action.SHOW_TEXT, new Content[] { (Content)new Text(p.findValue()) }));
            option.setHoverEvent(new HoverEvent(HoverEvent.Action.SHOW_TEXT, new Content[] { (Content)new Text(ChatColor.GRAY + p.findValue() + ChatColor.GREEN + " (Click to change)") }));
            final String command2 = "/istack value set " + p.name() + " " + p.getConfigValue();
            option.setClickEvent(new ClickEvent(ClickEvent.Action.SUGGEST_COMMAND, command2));
            cLink.addExtra((BaseComponent)option);
        }
        else {
            String status = ChatColor.GREEN + " ON";
            if (!p.isEnabled()) {
                status = ChatColor.DARK_RED + "OFF";
            }
            final TextComponent option3 = new TextComponent(ChatColor.GOLD + " [" + status + ChatColor.GOLD + "] ");
            option3.setHoverEvent(new HoverEvent(HoverEvent.Action.SHOW_TEXT, new Content[] { (Content)new Text("Click to toggle") }));
            final String command3 = "/istack toggle " + p.name();
            option3.setClickEvent(new ClickEvent(ClickEvent.Action.RUN_COMMAND, command3 + " " + catId));
            cLink.addExtra((BaseComponent)option3);
        }
        cLink.addExtra(ChatColor.DARK_AQUA + p.getDisplayName());
        if (!p.getDescription().equalsIgnoreCase("")) {
            final String desc = p.getDescription();
            cLink.setHoverEvent(new HoverEvent(HoverEvent.Action.SHOW_TEXT, new Content[] { (Content)new Text(desc) }));
        }
        return (BaseComponent)cLink;
    }
    
    public static String wordWrap(final String text, final int length) {
        StringBuilder newString = new StringBuilder();
        if (text.length() <= length) {
            return text;
        }
        final String[] words = text.split(" ");
        if (words.length == 0) {
            newString = new StringBuilder(longWord(text, length));
        }
        if (words.length > 1) {
            String temp1 = "";
            for (final String word : words) {
                if (temp1.length() > length) {
                    newString.append("\n").append(temp1);
                    temp1 = word;
                }
                else if (!temp1.equalsIgnoreCase("")) {
                    temp1 = temp1 + " " + word;
                }
                else {
                    temp1 = word;
                }
            }
            newString.append(" ").append(words[words.length - 1]);
        }
        return newString.toString();
    }
    
    public static String longWord(final String text, final int length) {
        final String[] words = text.split(" ");
        int counter = 0;
        final StringBuilder newString = new StringBuilder();
        for (int i = 0; i < words[0].length(); ++i) {
            if (counter == length - 2) {
                newString.append(words[0].charAt(i)).append("-\n");
                counter = 0;
            }
            else {
                newString.append(words[0].charAt(i));
                ++counter;
            }
        }
        return newString.toString();
    }
    
    public static boolean isNPC(final LivingEntity ent) {
        return ent != null && (ent.hasMetadata("shopkeeper") || ent.hasMetadata("NPC"));
    }
    
    private static final class FlagFontInfo
    {
        static int getPxLength(final char c) {
            switch (c) {
                case ':':
                case 'i': {
                    return 1;
                }
                case 'l': {
                    return 2;
                }
                case '*':
                case 't': {
                    return 3;
                }
                case 'f':
                case 'k': {
                    return 4;
                }
                default: {
                    return 5;
                }
            }
        }
        
        static int getPxLength(final String string) {
            return string.chars().reduce(0, (p, i) -> p + getPxLength((char)i) + 1);
        }
    }
}
