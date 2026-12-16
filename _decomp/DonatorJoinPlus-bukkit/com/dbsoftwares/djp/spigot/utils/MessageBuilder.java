// 
// Decompiled by Procyon v0.6.0
// 

package com.dbsoftwares.djp.spigot.utils;

import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.Iterator;
import net.md_5.bungee.api.chat.ClickEvent;
import net.md_5.bungee.api.chat.HoverEvent;
import net.md_5.bungee.api.chat.BaseComponent;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.Lists;
import be.dieterblancke.configuration.api.ISection;
import java.util.List;
import net.md_5.bungee.api.chat.TextComponent;
import org.bukkit.entity.Player;

public class MessageBuilder
{
    public static TextComponent buildMessage(final Player player, final Object message, final Object... placeholders) {
        if ((message instanceof List && ((List)message).isEmpty()) || (message instanceof String && ((String)message).isEmpty())) {
            return null;
        }
        if (message instanceof final ISection section) {
            return buildMessage(player, section, placeholders);
        }
        if (message instanceof List) {
            return new TextComponent(SpigotUtils.format(player, (List<String>)message));
        }
        final String messageString = message.toString();
        if (messageString.contains("<nl>")) {
            return buildMessage(player, (Object)Lists.newArrayList((Object[])messageString.split("<nl>")), new Object[0]);
        }
        return new TextComponent(TextComponent.fromLegacyText(SpigotUtils.formatString(player, messageString)));
    }
    
    public static TextComponent buildMessage(final Player player, final ISection section, final Object... placeholders) {
        if (section.isList("text")) {
            final TextComponent component = new TextComponent();
            final List<ISection> sections = section.getSectionList("text");
            for (final ISection text : sections) {
                component.addExtra((BaseComponent)buildMessage(player, text, placeholders));
            }
            return component;
        }
        final BaseComponent[] text2 = searchAndFormat(player, section.getString("text"), placeholders);
        final TextComponent component2 = new TextComponent(text2);
        if (section.exists("hover")) {
            final BaseComponent[] components = searchHoverMessageAndFormat(player, section, placeholders);
            if (components != null) {
                component2.setHoverEvent(new HoverEvent(HoverEvent.Action.SHOW_TEXT, components));
            }
        }
        if (section.exists("click")) {
            component2.setClickEvent(new ClickEvent(ClickEvent.Action.valueOf(section.getString("click.type")), SpigotUtils.formatString(player, SpigotUtils.c(format(section.getString("click.action"), placeholders)))));
        }
        return component2;
    }
    
    public static List<TextComponent> buildMessage(final Player player, final List<ISection> sections, final Object... placeholders) {
        final List<TextComponent> components = Lists.newArrayList();
        sections.forEach(section -> components.add(buildMessage(player, section, placeholders)));
        return components;
    }
    
    private static BaseComponent[] searchAndFormat(final Player player, final String str, final Object... placeholders) {
        return TextComponent.fromLegacyText(format(SpigotUtils.formatString(player, str), placeholders));
    }
    
    private static String formatLine(final String line) {
        final String newLine = System.lineSeparator();
        return line.replace("<nl>", newLine).replace("%nl%", newLine).replace("%newline%", newLine).replace("{nl}", newLine).replace("{newline}", newLine).replace("\r\n", newLine).replace("\n", newLine);
    }
    
    private static List<String> format(final List<String> list, final Object... placeholders) {
        return list.stream().map(str -> format(str, placeholders)).collect((Collector<? super Object, ?, List<String>>)Collectors.toList());
    }
    
    private static String format(String str, final Object... placeholders) {
        str = formatLine(str);
        for (int i = 0; i < placeholders.length - 1; i += 2) {
            str = str.replace(placeholders[i].toString(), placeholders[i + 1].toString());
        }
        return str;
    }
    
    private static BaseComponent[] searchHoverMessageAndFormat(final Player player, final ISection section, final Object... placeholders) {
        if (section.isList("hover")) {
            return SpigotUtils.format(player, format(section.getStringList("hover"), placeholders));
        }
        if (section.getString("hover").isEmpty()) {
            return null;
        }
        return searchAndFormat(player, section.getString("hover"), placeholders);
    }
}
