// 
// Decompiled by Procyon v0.6.0
// 

package eu.decentsoftware.holograms.api.utils.message;

import lombok.Generated;
import org.bukkit.command.CommandSender;
import java.util.function.Function;
import org.apache.commons.lang.Validate;
import java.util.List;
import java.util.Collection;
import java.util.Arrays;
import eu.decentsoftware.holograms.api.utils.Common;
import java.util.ArrayList;
import net.md_5.bungee.api.chat.BaseComponent;
import net.md_5.bungee.api.chat.ClickEvent;
import net.md_5.bungee.api.chat.TextComponent;
import net.md_5.bungee.api.chat.HoverEvent;
import net.md_5.bungee.api.chat.ComponentBuilder;
import org.bukkit.entity.Player;

public final class Message
{
    public static void sendHoverSuggest(final Player player, final String text, final String hoverText, final String suggest) {
        player.spigot().sendMessage(new ComponentBuilder(text).event(new HoverEvent(HoverEvent.Action.SHOW_TEXT, TextComponent.fromLegacyText(hoverText))).event(new ClickEvent(ClickEvent.Action.SUGGEST_COMMAND, suggest)).create());
    }
    
    public static void sendHoverURL(final Player player, final String text, final String hoverText, final String url) {
        player.spigot().sendMessage(new ComponentBuilder(text).event(new HoverEvent(HoverEvent.Action.SHOW_TEXT, TextComponent.fromLegacyText(hoverText))).event(new ClickEvent(ClickEvent.Action.OPEN_URL, url)).create());
    }
    
    public static BaseComponent[] getPagesComponents(final int page, final boolean maxPage, final String commandFormat) {
        final List<BaseComponent> baseComponents = new ArrayList<BaseComponent>();
        if (page == 0 && maxPage) {
            baseComponents.addAll(Arrays.asList(TextComponent.fromLegacyText(Common.colorize(String.format(" &b««« &8| &3Page #%d &8| &b»»»", page + 1)))));
        }
        else if (page == 0) {
            baseComponents.addAll(Arrays.asList(TextComponent.fromLegacyText(Common.colorize(String.format(" &b««« &8| &3Page #%d &8| ", page + 1)))));
            baseComponents.addAll(Arrays.asList(new ComponentBuilder(Common.colorize("&b»»»")).event(new HoverEvent(HoverEvent.Action.SHOW_TEXT, TextComponent.fromLegacyText(Common.colorize("Next page")))).event(new ClickEvent(ClickEvent.Action.RUN_COMMAND, String.format(commandFormat, page + 2))).create()));
        }
        else if (maxPage) {
            baseComponents.addAll(Arrays.asList(new ComponentBuilder(" ").reset().append(Common.colorize("&b«««")).event(new HoverEvent(HoverEvent.Action.SHOW_TEXT, TextComponent.fromLegacyText(Common.colorize("Previous page")))).event(new ClickEvent(ClickEvent.Action.RUN_COMMAND, String.format(commandFormat, page))).create()));
            baseComponents.addAll(Arrays.asList(TextComponent.fromLegacyText(Common.colorize(String.format(" &8| &3Page #%d &8| &b»»»", page + 1)))));
        }
        else {
            baseComponents.addAll(Arrays.asList(new ComponentBuilder(" ").reset().append(Common.colorize("&b«««")).event(new HoverEvent(HoverEvent.Action.SHOW_TEXT, TextComponent.fromLegacyText(Common.colorize("Previous page")))).event(new ClickEvent(ClickEvent.Action.RUN_COMMAND, String.format(commandFormat, page))).create()));
            baseComponents.addAll(Arrays.asList(TextComponent.fromLegacyText(Common.colorize(String.format(" &8| &3Page #%d &8| ", page + 1)))));
            baseComponents.addAll(Arrays.asList(new ComponentBuilder(Common.colorize("&b»»»")).event(new HoverEvent(HoverEvent.Action.SHOW_TEXT, TextComponent.fromLegacyText(Common.colorize("Next page")))).event(new ClickEvent(ClickEvent.Action.RUN_COMMAND, String.format(commandFormat, page + 2))).create()));
        }
        return baseComponents.toArray(new BaseComponent[0]);
    }
    
    public static void sendPaginatedMessage(final Player player, final int currentPage, final String commandFormat, final int itemsPerPage, final List<String> header, final List<String> footer, final List<String> items) {
        Validate.notNull((Object)player);
        Validate.notNull((Object)items);
        sendPaginatedMessage(player, currentPage, commandFormat, itemsPerPage, header, footer, items, s -> s);
    }
    
    public static <T> void sendPaginatedMessage(final Player player, int currentPage, final String commandFormat, final int itemsPerPage, final List<String> header, final List<String> footer, final List<T> objects, final Function<T, String> parseItem) {
        Validate.notNull((Object)player);
        Validate.notNull((Object)objects);
        Validate.notNull((Object)parseItem);
        final int itemsTotal = objects.size();
        final int maxPage = (itemsTotal % itemsPerPage == 0) ? (itemsTotal / itemsPerPage - 1) : (itemsTotal / itemsPerPage);
        if (currentPage > maxPage) {
            currentPage = maxPage;
        }
        final int startIndex = currentPage * itemsPerPage;
        final int endIndex = Math.min(startIndex + itemsPerPage, itemsTotal);
        if (header != null && !header.isEmpty()) {
            final int finalCurrentPage = currentPage;
            header.forEach(line -> Common.tell((CommandSender)player, line.replace("{page}", String.valueOf(finalCurrentPage + 1))));
        }
        for (int i = startIndex; i < endIndex; ++i) {
            final T object = objects.get(i);
            Common.tell((CommandSender)player, parseItem.apply(object));
        }
        if (footer != null && !footer.isEmpty()) {
            footer.forEach(line -> Common.tell((CommandSender)player, line));
        }
        player.sendMessage("");
        if (maxPage > 0) {
            player.spigot().sendMessage(getPagesComponents(currentPage, maxPage == currentPage, commandFormat));
            player.sendMessage("");
        }
    }
    
    @Generated
    private Message() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }
}
