// 
// Decompiled by Procyon v0.6.0
// 

package de.jeter.chatex.utils;

import de.jeter.chatex.ChatEx;
import de.jeter.chatex.plugins.PluginManager;
import me.clip.placeholderapi.PlaceholderAPI;
import java.util.Iterator;
import org.bukkit.Location;
import java.util.ArrayList;
import java.util.List;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;

public class Utils
{
    public static String translateColorCodes(final String string, final Player p) {
        final char[] mess = string.toCharArray();
        for (int i = 0; i < mess.length - 1; ++i) {
            final char ic = mess[i];
            final char icp = mess[i + 1];
            if (ic == '&') {
                if (icp == 'l' || icp == 'm' || icp == 'n') {
                    if (p.hasPermission("chatex.chat.formatting")) {
                        mess[i] = '§';
                    }
                }
                else if (p.hasPermission("chatex.chat.color")) {
                    mess[i] = '§';
                }
            }
        }
        return new String(mess);
    }
    
    public static String replaceColors(String message) {
        message = RGBColors.translateCustomColorCodes(message);
        return ChatColor.translateAlternateColorCodes('&', message);
    }
    
    public static List<Player> getLocalRecipients(final Player sender) {
        final Location playerLocation = sender.getLocation();
        final List<Player> recipients = new ArrayList<Player>();
        final double squaredDistance = Math.pow(Config.RANGE.getInt(), 2.0);
        for (final Player recipient : sender.getWorld().getPlayers()) {
            if (Config.RANGE.getInt() > 0 && playerLocation.distanceSquared(recipient.getLocation()) > squaredDistance) {
                continue;
            }
            recipients.add(recipient);
        }
        return recipients;
    }
    
    public static String replacePlayerPlaceholders(final Player player, final String format) {
        if (player == null) {
            return format;
        }
        String result = format;
        if (HookManager.checkPlaceholderAPI()) {
            result = PlaceholderAPI.setPlaceholders(player, result);
        }
        if (HookManager.checkEssentials() && Config.AFK_PLACEHOLDER.getBoolean()) {
            result = result.replace("%afk", "");
        }
        result = result.replace("%displayname", player.getDisplayName());
        result = result.replace("%prefix", PluginManager.getInstance().getPrefix(player));
        result = result.replace("%suffix", PluginManager.getInstance().getSuffix(player));
        result = result.replace("%player", player.getName());
        result = result.replace("%world", player.getWorld().getName());
        result = result.replace("%group", (PluginManager.getInstance().getGroupNames(player).length > 0) ? PluginManager.getInstance().getGroupNames(player)[0] : "none");
        result = replaceColors(result);
        return result;
    }
    
    public static String escape(final String string) {
        return string.replace("%", "%%");
    }
    
    public static boolean checkForBypassString(final String message) {
        for (final String block : Config.ADS_BYPASS.getStringList()) {
            if (message.toLowerCase().contains(block.toLowerCase())) {
                return true;
            }
        }
        return false;
    }
    
    public static void notifyOps(final String msg) {
        for (final Player op : ChatEx.getInstance().getServer().getOnlinePlayers()) {
            if (!op.hasPermission("chatex.notifyad")) {
                continue;
            }
            op.sendMessage(msg);
        }
    }
}
