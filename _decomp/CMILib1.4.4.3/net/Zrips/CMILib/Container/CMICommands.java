// 
// Decompiled by Procyon v0.6.0
// 

package net.Zrips.CMILib.Container;

import org.bukkit.event.player.PlayerCommandPreprocessEvent;
import net.Zrips.CMILib.Messages.CMIMessages;
import java.util.logging.Level;
import org.bukkit.event.Event;
import org.bukkit.event.server.ServerCommandEvent;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import net.Zrips.CMILib.commands.CommandsHandler;
import org.bukkit.command.CommandSender;

public class CMICommands
{
    public static void performCommand(final CommandSender sender, final Object cls) {
        performCommand(sender, cls, "");
    }
    
    public static void performCommand(final CommandSender sender, final Object cls, String cmd) {
        cmd = CommandsHandler.getLabel() + " " + cls.getClass().getSimpleName() + (cmd.isEmpty() ? "" : (" " + cmd));
        performCommand(sender, cmd);
    }
    
    public static void performCommand(final CommandSender sender, final String cmd) {
        if (sender instanceof Player) {
            if (((Player)sender).isOnline()) {
                performCommand(sender, cmd, CommandType.silent);
            }
        }
        else {
            Bukkit.dispatchCommand((CommandSender)Bukkit.getConsoleSender(), cmd);
        }
    }
    
    public static void performCommand(final CommandSender sender, final String command, final CommandType type) {
        if (sender instanceof Player) {
            performCommand((Player)sender, command, type);
        }
        else {
            final ServerCommandEvent event = new ServerCommandEvent(sender, command.startsWith("/") ? command : ("/" + command));
            Bukkit.getServer().getPluginManager().callEvent((Event)event);
            if (!event.isCancelled()) {
                Bukkit.dispatchCommand((CommandSender)Bukkit.getConsoleSender(), event.getCommand().startsWith("/") ? event.getCommand().substring(1, event.getCommand().length()) : event.getCommand());
            }
            if (!type.equals(CommandType.silent)) {
                Bukkit.getLogger().log(Level.INFO, String.format("%s issued %s  command: /%s", sender.getName(), type.name(), command));
            }
        }
    }
    
    public static void performCommand(final Player player, final String command, final CommandType type) {
        if (player == null) {
            CMIMessages.consoleMessage("&cCant perform command (" + command + "). Player is NULL");
            return;
        }
        if (command == null) {
            CMIMessages.consoleMessage("&cCant perform command (" + command + "). Command is NULL");
            return;
        }
        final PlayerCommandPreprocessEvent event = new PlayerCommandPreprocessEvent(player, command.startsWith("/") ? command : ("/" + command));
        Bukkit.getServer().getPluginManager().callEvent((Event)event);
        if (!event.isCancelled()) {
            player.performCommand(event.getMessage().startsWith("/") ? event.getMessage().substring(1, event.getMessage().length()) : event.getMessage());
        }
        if (!type.equals(CommandType.silent)) {
            Bukkit.getLogger().log(Level.INFO, player.getName() + " issued " + type.name() + " command: /" + command);
        }
    }
}
