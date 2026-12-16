// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.plugin.format;

import me.filoghost.holographicdisplays.api.Position;
import me.filoghost.holographicdisplays.plugin.internal.hologram.InternalHologram;
import java.util.Iterator;
import net.md_5.bungee.api.chat.TextComponent;
import net.md_5.bungee.api.chat.HoverEvent;
import net.md_5.bungee.api.chat.ClickEvent;
import net.md_5.bungee.api.chat.ComponentBuilder;
import java.util.ArrayList;
import org.bukkit.entity.Player;
import java.util.List;
import net.md_5.bungee.api.ChatColor;
import org.bukkit.command.CommandSender;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.Colors;
import me.filoghost.holographicdisplays.plugin.config.StaticReplacements;

public class DisplayFormat
{
    public static String apply(final String input) {
        return apply(input, true);
    }
    
    public static String apply(String input, final boolean addColors) {
        if (input == null) {
            return null;
        }
        input = StaticReplacements.searchAndReplace(input);
        input = input.replace("&u", "{rainbow}");
        if (addColors) {
            input = Colors.colorize(input);
        }
        return input;
    }
    
    public static void sendTitle(final CommandSender recipient, final String title) {
        recipient.sendMessage("");
        recipient.sendMessage("" + ColorScheme.PRIMARY_DARK + ChatColor.BOLD + "----- " + title + ColorScheme.PRIMARY_DARK + ChatColor.BOLD + " -----");
    }
    
    public static void sendTip(final CommandSender recipient, final String tip) {
        recipient.sendMessage("" + ChatColor.YELLOW + ChatColor.BOLD + "TIP:" + ColorScheme.SECONDARY_DARK + " " + tip);
    }
    
    public static void sendWarning(final CommandSender recipient, final String warning) {
        recipient.sendMessage(ChatColor.RED + "( " + ChatColor.DARK_RED + ChatColor.BOLD + "!" + ChatColor.RED + " ) " + ColorScheme.SECONDARY_DARK + warning);
    }
    
    public static void sendCommandDescription(final CommandSender sender, final String usage, final List<String> description) {
        if (sender instanceof Player) {
            final List<String> tooltipLines = new ArrayList<String>();
            tooltipLines.add(ColorScheme.PRIMARY + usage);
            for (final String descriptionLine : description) {
                tooltipLines.add(ColorScheme.SECONDARY_DARK + descriptionLine);
            }
            ((Player)sender).spigot().sendMessage(new ComponentBuilder(usage).color(ColorScheme.PRIMARY).event(new ClickEvent(ClickEvent.Action.SUGGEST_COMMAND, usage)).event(new HoverEvent(HoverEvent.Action.SHOW_TEXT, TextComponent.fromLegacyText(String.join("\n", tooltipLines)))).create());
        }
        else {
            sender.sendMessage(ColorScheme.PRIMARY + usage);
        }
    }
    
    public static void sendHoverCommandDescriptionTip(final Player player) {
        player.sendMessage("");
        player.spigot().sendMessage(new ComponentBuilder("TIP:").color(ChatColor.YELLOW).bold(true).append(" Try to ", ComponentBuilder.FormatRetention.NONE).color(ColorScheme.SECONDARY_DARK).append("hover").color(ColorScheme.SECONDARY).underlined(true).event(new HoverEvent(HoverEvent.Action.SHOW_TEXT, TextComponent.fromLegacyText(ChatColor.LIGHT_PURPLE + "Hover on the commands to see the description."))).append(" or ", ComponentBuilder.FormatRetention.NONE).color(ColorScheme.SECONDARY_DARK).append("click").color(ColorScheme.SECONDARY).underlined(true).event(new HoverEvent(HoverEvent.Action.SHOW_TEXT, TextComponent.fromLegacyText(ChatColor.LIGHT_PURPLE + "Click on the commands to insert them in the chat."))).append(" on the commands.", ComponentBuilder.FormatRetention.NONE).color(ColorScheme.SECONDARY_DARK).create());
    }
    
    public static void sendHologramSummary(final CommandSender sender, final InternalHologram hologram, final boolean showWorld) {
        final Position position = hologram.getPosition();
        sender.sendMessage(ColorScheme.SECONDARY_DARK + "- " + ColorScheme.SECONDARY_BOLD + hologram.getName() + ColorScheme.SECONDARY_DARK + " (" + hologram.getLines().size() + " lines) at " + (showWorld ? ("world: \"" + position.getWorldName() + "\", ") : "") + "x: " + position.getBlockX() + ", y: " + position.getBlockY() + ", z: " + position.getBlockZ());
    }
}
