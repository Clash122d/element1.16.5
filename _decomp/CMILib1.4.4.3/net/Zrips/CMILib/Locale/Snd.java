// 
// Decompiled by Procyon v0.6.0
// 

package net.Zrips.CMILib.Locale;

import org.bukkit.command.RemoteConsoleCommandSender;
import org.bukkit.Bukkit;
import org.bukkit.command.BlockCommandSender;
import org.bukkit.command.CommandSender;
import org.bukkit.command.ConsoleCommandSender;
import org.bukkit.entity.Player;

public class Snd
{
    private Player sender;
    private String senderName;
    private ConsoleCommandSender console;
    private Player target;
    private String targetName;
    private ConsoleCommandSender targetConsole;
    private Player source;
    private ConsoleCommandSender sourceConsole;
    
    public Snd() {
    }
    
    public Snd(final Player sender, final Player target) {
        this.sender = sender;
        if (sender != null) {
            this.senderName = sender.getName();
        }
        if ((this.target = target) != null) {
            this.targetName = target.getName();
        }
    }
    
    public Player getPlayerSender() {
        return this.sender;
    }
    
    public ConsoleCommandSender getConsoleSender() {
        return this.console;
    }
    
    public Snd setSender(final Player sender) {
        this.sender = sender;
        if (sender != null) {
            this.senderName = sender.getName();
        }
        return this;
    }
    
    public Snd setSender(final CommandSender sender) {
        if (sender instanceof Player) {
            this.sender = (Player)sender;
            this.senderName = sender.getName();
        }
        else if (sender instanceof ConsoleCommandSender) {
            this.console = (ConsoleCommandSender)sender;
        }
        else if (sender instanceof BlockCommandSender) {
            this.console = Bukkit.getConsoleSender();
        }
        else if (sender instanceof RemoteConsoleCommandSender) {
            this.console = Bukkit.getConsoleSender();
        }
        return this;
    }
    
    public Snd setSender(final ConsoleCommandSender console) {
        this.console = console;
        return this;
    }
    
    public Player getPlayerTarget() {
        return this.target;
    }
    
    public ConsoleCommandSender getConsoleTarget() {
        return this.targetConsole;
    }
    
    public Snd setTarget(final Player sender) {
        this.target = sender;
        return this;
    }
    
    public Snd setTarget(final CommandSender sender) {
        if (sender instanceof Player) {
            this.target = (Player)sender;
        }
        else if (sender instanceof ConsoleCommandSender) {
            this.targetConsole = (ConsoleCommandSender)sender;
        }
        else if (sender instanceof BlockCommandSender) {
            this.targetConsole = Bukkit.getConsoleSender();
        }
        else if (sender instanceof RemoteConsoleCommandSender) {
            this.targetConsole = Bukkit.getConsoleSender();
        }
        return this;
    }
    
    public Snd setTarget(final ConsoleCommandSender console) {
        this.targetConsole = console;
        return this;
    }
    
    public Player getPlayerSource() {
        return this.source;
    }
    
    public ConsoleCommandSender getConsoleSource() {
        return this.sourceConsole;
    }
    
    public Snd setSource(final Player sender) {
        this.source = sender;
        return this;
    }
    
    public Snd setSource(final CommandSender sender) {
        if (sender instanceof Player) {
            this.source = (Player)sender;
        }
        else if (sender instanceof ConsoleCommandSender) {
            this.sourceConsole = (ConsoleCommandSender)sender;
        }
        else if (sender instanceof BlockCommandSender) {
            this.sourceConsole = Bukkit.getConsoleSender();
        }
        else if (sender instanceof RemoteConsoleCommandSender) {
            this.sourceConsole = Bukkit.getConsoleSender();
        }
        return this;
    }
    
    public Snd setSource(final ConsoleCommandSender console) {
        this.sourceConsole = console;
        return this;
    }
    
    public String getSenderName() {
        return this.senderName;
    }
    
    public Snd setSenderName(final String senderName) {
        this.senderName = senderName;
        return this;
    }
    
    public String getTargetName() {
        return this.targetName;
    }
    
    public Snd setTargetName(final String targetName) {
        this.targetName = targetName;
        return this;
    }
}
