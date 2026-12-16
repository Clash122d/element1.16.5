// 
// Decompiled by Procyon v0.6.0
// 

package dev.lone.LoneLibs.chat;

import java.util.Iterator;
import org.bukkit.entity.Player;
import lonelibs.org.jetbrains.annotations.Nullable;
import org.bukkit.ChatColor;
import java.util.logging.Level;
import org.bukkit.Bukkit;
import org.bukkit.command.CommandSender;

public class Msg
{
    String PREFIX;
    String PREFIX_CONSOLE;
    final ColorLog LOG;
    
    public Msg(final String prefix) {
        this.PREFIX = "[LoneLibs] ";
        this.PREFIX_CONSOLE = "[LoneLibs] ";
        this.LOG = new ColorLog(this.PREFIX);
        this.setPrefix(prefix, prefix);
    }
    
    public void setPrefix(final String prefix) {
        this.PREFIX = prefix;
    }
    
    public void setPrefixConsole(final String prefix) {
        this.PREFIX_CONSOLE = prefix;
        this.LOG.setPrefix(prefix);
    }
    
    public void setPrefix(final String chat, final String console) {
        this.PREFIX = chat;
        this.setPrefixConsole(console);
    }
    
    public void messageConsoleAndSender(final CommandSender sender, final String message) {
        this.log(message);
        if (sender != null && sender != Bukkit.getConsoleSender()) {
            sender.sendMessage(this.PREFIX + message);
        }
    }
    
    public void log(final String message) {
        this.LOG.log(Level.INFO, message);
    }
    
    public void log(final String error, final Level level) {
        this.LOG.log(level, error);
    }
    
    public void error(final String error) {
        if (ChatColor.stripColor(error).equals(error)) {
            this.LOG.log(Level.SEVERE, ChatColor.RED + error);
        }
        else {
            this.LOG.log(Level.SEVERE, error);
        }
    }
    
    public void error(final String error, @Nullable final Throwable e) {
        if (ChatColor.stripColor(error).equals(error)) {
            this.LOG.log(Level.SEVERE, ChatColor.RED + error);
        }
        else {
            this.LOG.log(Level.SEVERE, error);
        }
        if (e != null) {
            e.printStackTrace();
        }
    }
    
    public void warn(final String error) {
        if (ChatColor.stripColor(error).equals(error)) {
            this.LOG.log(Level.WARNING, ChatColor.YELLOW + error);
        }
        else {
            this.LOG.log(Level.WARNING, error);
        }
    }
    
    public void warn(final String error, @Nullable final Throwable e) {
        this.warn(error);
        if (e != null) {
            e.printStackTrace();
        }
    }
    
    public void sendNoPrefix(final CommandSender commandSender, final String message) {
        commandSender.sendMessage(message);
    }
    
    public void send(final Player player, final String message) {
        player.sendMessage(this.PREFIX + message);
    }
    
    public void send(final CommandSender sender, final String message) {
        sender.sendMessage(this.PREFIX + message);
    }
    
    public void sendAllOp(final String message) {
        this.log(message);
        for (final Player sender : Bukkit.getOnlinePlayers()) {
            if (sender.isOp()) {
                sender.sendMessage(this.PREFIX + message);
            }
        }
    }
}
