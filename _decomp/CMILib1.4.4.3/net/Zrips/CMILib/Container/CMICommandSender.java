// 
// Decompiled by Procyon v0.6.0
// 

package net.Zrips.CMILib.Container;

import net.Zrips.CMILib.CMILib;
import java.util.UUID;
import org.bukkit.Location;
import org.bukkit.command.ProxiedCommandSender;
import org.bukkit.command.BlockCommandSender;
import org.bukkit.command.ConsoleCommandSender;
import org.bukkit.entity.Player;
import org.bukkit.command.CommandSender;

public class CMICommandSender
{
    private commandSenderType type;
    private CommandSender sender;
    
    public CMICommandSender(final CommandSender sender) {
        this.type = commandSenderType.invalid;
        this.sender = sender;
        if (sender == null) {
            return;
        }
        if (sender instanceof Player) {
            this.type = commandSenderType.player;
        }
        else if (sender instanceof ConsoleCommandSender) {
            this.type = commandSenderType.console;
        }
        else {
            try {
                if (Class.forName("org.bukkit.command.BlockCommandSender") != null && sender instanceof BlockCommandSender) {
                    this.type = commandSenderType.commandblock;
                }
            }
            catch (final Exception ex) {}
            try {
                if (Class.forName("org.bukkit.command.ProxiedCommandSender") != null && sender instanceof ProxiedCommandSender) {
                    this.type = commandSenderType.rcon;
                }
            }
            catch (final Exception ex2) {}
        }
    }
    
    public boolean isPlayer() {
        return this.type.equals(commandSenderType.player);
    }
    
    public boolean isConsole() {
        return this.type.equals(commandSenderType.console);
    }
    
    public boolean isCommandBlock() {
        return this.type.equals(commandSenderType.commandblock);
    }
    
    public Player getPlayer() {
        if (!this.isPlayer()) {
            return null;
        }
        return (Player)this.sender;
    }
    
    public boolean isValid() {
        return this.sender != null && !this.type.equals(commandSenderType.invalid);
    }
    
    public Location getLocation() {
        if (!this.isValid()) {
            return null;
        }
        if (this.isPlayer()) {
            return this.getPlayer().getLocation();
        }
        if (this.isCommandBlock()) {
            return ((BlockCommandSender)this.sender).getBlock().getLocation();
        }
        return null;
    }
    
    public UUID getUUID() {
        if (!this.isValid()) {
            return null;
        }
        if (this.isPlayer()) {
            return this.getPlayer().getUniqueId();
        }
        if (this.isConsole()) {
            return CMILib.getInstance().getServerUUID();
        }
        return null;
    }
    
    public commandSenderType getType() {
        return this.type;
    }
    
    public CommandSender getSender() {
        return this.sender;
    }
    
    public void setSender(final CommandSender sender) {
        this.sender = sender;
    }
    
    public void sendMessage(final String message) {
        this.getSender().sendMessage(message);
    }
    
    public void performCommand(final String command) {
        CMICommands.performCommand(this.getSender(), command);
    }
    
    public enum commandSenderType
    {
        player, 
        console, 
        commandblock, 
        rcon, 
        invalid;
    }
}
