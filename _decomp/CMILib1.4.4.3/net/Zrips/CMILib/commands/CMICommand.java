// 
// Decompiled by Procyon v0.6.0
// 

package net.Zrips.CMILib.commands;

import org.bukkit.event.player.PlayerCommandPreprocessEvent;
import net.Zrips.CMILib.Messages.CMIMessages;
import java.util.Iterator;
import java.util.logging.Level;
import org.bukkit.event.Event;
import org.bukkit.Bukkit;
import org.bukkit.event.server.ServerCommandEvent;
import org.bukkit.entity.Player;
import java.util.List;
import java.util.Arrays;
import net.Zrips.CMILib.Container.CommandType;
import org.bukkit.command.CommandSender;
import net.Zrips.CMILib.CMILib;

public class CMICommand
{
    private Cmd cmdClass;
    private String name;
    private CAnnotation anottation;
    private Boolean enabled;
    
    public CMICommand(final Cmd cmdClass, final String name, final CAnnotation anottation) {
        this.enabled = null;
        this.cmdClass = cmdClass;
        this.name = name;
        this.anottation = anottation;
    }
    
    public Cmd getCmdClass() {
        return this.cmdClass;
    }
    
    public CMICommand setCmdClass(final Cmd cmdClass) {
        this.cmdClass = cmdClass;
        return this;
    }
    
    public String getName() {
        return this.name;
    }
    
    public CMICommand setName(final String name) {
        this.name = name;
        return this;
    }
    
    public CAnnotation getAnottation() {
        return this.anottation;
    }
    
    public String getTranslatedArgs() {
        String cmdString = "";
        final String key = "command." + this.cmdClass.getClass().getSimpleName() + ".help.args";
        if (CMILib.getInstance().getLM().containsKey(key) && !CMILib.getInstance().getLM().getMessage(key, new Object[0]).isEmpty()) {
            cmdString = CMILib.getInstance().getLM().getMessage(key, new Object[0]);
        }
        return cmdString;
    }
    
    public void setAnottation(final CAnnotation anottation) {
        this.anottation = anottation;
    }
    
    public Boolean getEnabled() {
        return this.enabled;
    }
    
    public void setEnabled(final Boolean enabled) {
        this.enabled = enabled;
    }
    
    public static void performCommand(final CommandSender sender, final String command, final CommandType type) {
        performCommand(sender, Arrays.asList(command), type);
    }
    
    public static void performCommand(final CommandSender sender, final List<String> commands, final CommandType type) {
        for (final String command : commands) {
            if (sender instanceof Player) {
                performCommand((Player)sender, command, type);
            }
            else {
                final ServerCommandEvent event = new ServerCommandEvent(sender, command.startsWith("/") ? command : ("/" + command));
                Bukkit.getServer().getPluginManager().callEvent((Event)event);
                if (!event.isCancelled()) {
                    Bukkit.dispatchCommand((CommandSender)Bukkit.getConsoleSender(), event.getCommand().startsWith("/") ? event.getCommand().substring(1, event.getCommand().length()) : event.getCommand());
                }
                if (type.equals(CommandType.silent)) {
                    continue;
                }
                Bukkit.getLogger().log(Level.INFO, sender.getName() + " issued " + type.name() + " command: /" + command);
            }
        }
    }
    
    public static void performCommand(final Player player, final String command, final CommandType type) {
        performCommand(player, Arrays.asList(command), type);
    }
    
    public static void performCommand(final Player player, final List<String> commands, final CommandType type) {
        for (final String command : commands) {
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
            if (type.equals(CommandType.silent)) {
                continue;
            }
            Bukkit.getLogger().log(Level.INFO, player.getName() + " issued " + type.name() + " command: /" + command);
        }
    }
}
