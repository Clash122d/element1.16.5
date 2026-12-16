// 
// Decompiled by Procyon v0.6.0
// 

package it.emmerrei.mycommand.execute.types;

import it.emmerrei.mycommand.utilities.CenteredMessage;
import org.bukkit.plugin.Plugin;
import net.kyori.adventure.text.Component;
import java.util.Iterator;
import net.kyori.adventure.audience.Audience;
import net.kyori.adventure.text.minimessage.MiniMessage;
import org.bukkit.Bukkit;
import it.emmerrei.mycommand.Main;
import it.emmerrei.mycommand.utilities.Language;
import it.emmerrei.mycommand.utilities.ReplaceVariables;
import it.emmerrei.mycommand.utilities.enums.CommandsType;
import java.util.List;
import org.bukkit.entity.Player;
import java.util.logging.Logger;

public class DispatchText
{
    static Logger log;
    public static boolean BROADCAST_SHOW_NO_PLAYER_FOUND;
    
    static {
        DispatchText.log = Logger.getLogger("Minecraft");
        DispatchText.BROADCAST_SHOW_NO_PLAYER_FOUND = true;
    }
    
    public static void PerformTextCommands(final Player player, final List<String> testo, final List<CommandsType> Types, final String ComandoIntero, final Long delaytimer, final int Typed_command_lenght, final String BroadcastPermission, final ReplaceVariables.ReplaceExceptions PLACEHOLDERS_REPLACE_MODE, final boolean send_centered_text, final int broadcast_radius) {
        if (testo == null) {
            player.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§cThis command text is empty");
            return;
        }
        if ((!Main.RUNNING_ON_SPIGOT && Types.contains(CommandsType.ACTION_BAR)) || (!Main.RUNNING_ON_SPIGOT && Types.contains(CommandsType.RAW_TEXT)) || (!Main.RUNNING_ON_SPIGOT && Types.contains(CommandsType.BROADCAST_ACTION_BAR)) || (!Main.RUNNING_ON_SPIGOT && Types.contains(CommandsType.BROADCAST_RAW_TEXT))) {
            player.sendMessage("§cThis Command can't be performed on CraftBukkit servers. §dYou can use this only on Spigot based one.");
            return;
        }
        Long texttimer = delaytimer;
        for (String s : testo) {
            if (Types.contains(CommandsType.RAW_TEXT) || Types.contains(CommandsType.BROADCAST_RAW_TEXT)) {
                s = ReplaceVariables.Replace(player, s, ComandoIntero, PLACEHOLDERS_REPLACE_MODE, Typed_command_lenght, false);
            }
            else {
                s = ReplaceVariables.Replace(player, s, ComandoIntero, PLACEHOLDERS_REPLACE_MODE, Typed_command_lenght, true);
            }
            int TimesToRepeat = 1;
            if (s.startsWith("%Repeat%") || s.startsWith("%repeat%")) {
                if (s.split("%").length > 3) {
                    try {
                        TimesToRepeat = Integer.valueOf(s.split("%")[2]);
                        s = s.split("%")[3];
                    }
                    catch (final NumberFormatException e) {
                        DispatchText.log.info("[MyCmd] Can't get the repeat value! Try with %Repeat%2%Text");
                    }
                }
                else {
                    DispatchText.log.info("[MyCmd] Can't get the repeat value! Try with %Repeat%2%Text");
                }
            }
            for (int i = 0; i < TimesToRepeat; ++i) {
                if (s.startsWith("$delay$")) {
                    final String fs = s.replace("$delay$", "");
                    final Player fplayer = player;
                    final List<CommandsType> fTypes = Types;
                    final String fBroadcastPermission = BroadcastPermission;
                    Bukkit.getServer().getScheduler().scheduleSyncDelayedTask((Plugin)Main.instance, (Runnable)new Runnable() {
                        @Override
                        public void run() {
                            if (fTypes.contains(CommandsType.TEXT)) {
                                DispatchText.sendMessage(fplayer, fs, send_centered_text);
                            }
                            else if (fTypes.contains(CommandsType.BROADCAST_TEXT)) {
                                if (broadcast_radius > 0) {
                                    DispatchText.broadcastNearbyPlayers(player, fs, broadcast_radius, send_centered_text, BroadcastPermission);
                                    DispatchText.log.info("[Broadcast " + broadcast_radius + " blocks from " + player.getName() + "] " + fs);
                                }
                                else if (fBroadcastPermission != null) {
                                    for (final Player p : Bukkit.getOnlinePlayers()) {
                                        if (Main.instance.checkPermissions(p, fBroadcastPermission)) {
                                            DispatchText.sendMessage(p, fs, send_centered_text);
                                        }
                                    }
                                    DispatchText.log.info(fs);
                                }
                                else {
                                    for (final Player p : Bukkit.getOnlinePlayers()) {
                                        DispatchText.sendMessage(p, fs, send_centered_text);
                                    }
                                }
                            }
                            else if (fTypes.contains(CommandsType.ACTION_BAR)) {
                                RawText.sendActionBar(fplayer, fs);
                            }
                            else if (fTypes.contains(CommandsType.RAW_TEXT)) {
                                RawText.sendRaw(fplayer, fs, PLACEHOLDERS_REPLACE_MODE, false, true);
                            }
                            else if (fTypes.contains(CommandsType.BROADCAST_ACTION_BAR)) {
                                for (final Player p : Bukkit.getOnlinePlayers()) {
                                    RawText.sendActionBar(p, fs);
                                }
                            }
                            else if (fTypes.contains(CommandsType.BROADCAST_RAW_TEXT)) {
                                for (final Player p : Bukkit.getOnlinePlayers()) {
                                    if (fBroadcastPermission != null) {
                                        if (!Main.instance.checkPermissions(p, fBroadcastPermission)) {
                                            continue;
                                        }
                                        RawText.sendRaw(p, fs, PLACEHOLDERS_REPLACE_MODE, false, true);
                                    }
                                    else {
                                        RawText.sendRaw(p, fs, PLACEHOLDERS_REPLACE_MODE, false, true);
                                    }
                                }
                                if (fBroadcastPermission != null) {
                                    DispatchText.log.info(fs.split(";")[0]);
                                }
                            }
                            else if (fTypes.contains(CommandsType.MINI_MESSAGE)) {
                                final MiniMessage mm = MiniMessage.miniMessage();
                                final Component parsed = mm.deserialize((Object)fs);
                                final Audience aplayer = (Audience)player;
                                aplayer.sendMessage(parsed);
                            }
                        }
                    }, (long)texttimer);
                    texttimer += delaytimer;
                }
                else if (Types.contains(CommandsType.MINI_MESSAGE)) {
                    final MiniMessage mm = MiniMessage.miniMessage();
                    final Component parsed = mm.deserialize((Object)s);
                    final Audience aplayer = (Audience)player;
                    aplayer.sendMessage(parsed);
                }
                else if (Types.contains(CommandsType.ACTION_BAR)) {
                    RawText.sendActionBar(player, s);
                }
                else if (Types.contains(CommandsType.RAW_TEXT)) {
                    RawText.sendRaw(player, s, PLACEHOLDERS_REPLACE_MODE, false, true);
                }
                else if (Types.contains(CommandsType.BROADCAST_ACTION_BAR)) {
                    for (final Player p : Bukkit.getOnlinePlayers()) {
                        RawText.sendActionBar(p, s);
                    }
                }
                else if (Types.contains(CommandsType.BROADCAST_RAW_TEXT)) {
                    if (broadcast_radius > 0) {
                        broadcastNearbyPlayers(player, s, broadcast_radius, send_centered_text, BroadcastPermission);
                        DispatchText.log.info("[Broadcast " + broadcast_radius + " blocks from " + player.getName() + "] " + s);
                    }
                    else {
                        for (final Player p : Bukkit.getOnlinePlayers()) {
                            if (BroadcastPermission != null) {
                                if (!Main.instance.checkPermissions(p, BroadcastPermission)) {
                                    continue;
                                }
                                RawText.sendRaw(p, s, PLACEHOLDERS_REPLACE_MODE, false, true);
                            }
                            else {
                                RawText.sendRaw(p, s, PLACEHOLDERS_REPLACE_MODE, false, true);
                            }
                        }
                        if (BroadcastPermission != null) {
                            DispatchText.log.info(s.split(";")[0]);
                        }
                    }
                }
                else if (Types.contains(CommandsType.BROADCAST_TEXT)) {
                    if (broadcast_radius > 0) {
                        broadcastNearbyPlayers(player, s, broadcast_radius, send_centered_text, BroadcastPermission);
                        DispatchText.log.info("[Broadcast " + broadcast_radius + " blocks from " + player.getName() + "] " + s);
                    }
                    else if (BroadcastPermission != null) {
                        for (final Player p : Bukkit.getOnlinePlayers()) {
                            if (Main.instance.checkPermissions(p, BroadcastPermission)) {
                                sendMessage(p, s, send_centered_text);
                            }
                        }
                        DispatchText.log.info(s);
                    }
                    else {
                        for (final Player p : Bukkit.getOnlinePlayers()) {
                            sendMessage(p, s, send_centered_text);
                        }
                    }
                }
                else {
                    sendMessage(player, s, send_centered_text);
                }
            }
        }
    }
    
    public static void broadcastNearbyPlayers(final Player player, String message, int radius, final boolean send_centered_text, final String BroadcastPermission) {
        if (radius > 9999) {
            radius = 9999;
        }
        final int sq = radius * radius;
        boolean found = false;
        for (final Player found_player : player.getWorld().getPlayers()) {
            if (found_player.getLocation().distanceSquared(player.getLocation()) <= sq) {
                if (!found_player.getName().equalsIgnoreCase(player.getName())) {
                    found = true;
                }
                if (BroadcastPermission != null && !Main.instance.checkPermissions(found_player, BroadcastPermission)) {
                    continue;
                }
                if (send_centered_text) {
                    message = CenteredMessage.returnCenteredMessage(found_player, message);
                }
                else {
                    found_player.sendMessage(message);
                }
            }
        }
        if (!found && DispatchText.BROADCAST_SHOW_NO_PLAYER_FOUND) {
            player.sendMessage(Language.BROADCAST_RADIUS_NOT_FOUND);
        }
    }
    
    public static void sendMessage(final Player player, String message, final boolean send_centered_text) {
        if (send_centered_text) {
            message = CenteredMessage.returnCenteredMessage(player, message);
            player.sendMessage(message);
        }
        else {
            player.sendMessage(message);
        }
    }
}
