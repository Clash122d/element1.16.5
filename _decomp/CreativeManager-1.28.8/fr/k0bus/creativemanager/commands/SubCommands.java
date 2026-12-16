// 
// Decompiled by Procyon v0.6.0
// 

package fr.k0bus.creativemanager.commands;

import org.bukkit.conversations.Conversable;
import java.util.Arrays;
import org.bukkit.entity.Player;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import java.util.HashMap;
import fr.k0bus.creativemanager.CreativeManager;
import org.bukkit.command.CommandExecutor;

public abstract class SubCommands implements CommandExecutor
{
    public final String permissions;
    public final boolean playerOnly;
    public final CreativeManager plugin;
    private final HashMap<String, SubCommands> subCommands;
    private String defaultSubCmd;
    
    public SubCommands(final CreativeManager instance) {
        this.subCommands = new HashMap<String, SubCommands>();
        this.defaultSubCmd = null;
        this.plugin = instance;
        this.permissions = null;
        this.playerOnly = false;
    }
    
    public SubCommands(final CreativeManager instance, final String perms) {
        this.subCommands = new HashMap<String, SubCommands>();
        this.defaultSubCmd = null;
        this.plugin = instance;
        this.permissions = perms;
        this.playerOnly = false;
    }
    
    public SubCommands(final CreativeManager instance, final boolean playerOnly) {
        this.subCommands = new HashMap<String, SubCommands>();
        this.defaultSubCmd = null;
        this.plugin = instance;
        this.permissions = null;
        this.playerOnly = playerOnly;
    }
    
    public SubCommands(final CreativeManager instance, final String perms, final boolean playerOnly) {
        this.subCommands = new HashMap<String, SubCommands>();
        this.defaultSubCmd = null;
        this.plugin = instance;
        this.permissions = perms;
        this.playerOnly = playerOnly;
    }
    
    public void registerCommands(final String cmd, final SubCommands commands) {
        if (cmd != null && commands != null) {
            this.subCommands.put(cmd, commands);
        }
    }
    
    public void setDefaultSubCmd(final String cmd) {
        if (this.subCommands.containsKey(cmd)) {
            this.defaultSubCmd = cmd;
        }
    }
    
    protected void run(final CommandSender sender, final String[] args) {
    }
    
    public boolean onCommand(final CommandSender sender, final Command cmd, final String label, final String[] args) {
        if (this.subCmd(sender, args)) {
            return true;
        }
        if (this.cantUse(sender)) {
            return true;
        }
        this.run(sender, args);
        return true;
    }
    
    public void onCommand(final CommandSender sender, final String[] args) {
        if (this.subCmd(sender, args)) {
            return;
        }
        if (this.cantUse(sender)) {
            return;
        }
        this.run(sender, args);
    }
    
    public boolean canUse(final CommandSender sender, final boolean sendMessage) {
        return this.checkPlayer(sender, sendMessage) && this.checkPermission(sender, sendMessage);
    }
    
    public boolean cantUse(final CommandSender sender) {
        return !this.canUse(sender, true);
    }
    
    private boolean checkPermission(final CommandSender sender, final boolean sendMessage) {
        if (this.permissions != null && !sender.hasPermission(this.permissions)) {
            if (sendMessage) {
                sender.sendMessage(CreativeManager.TAG + CreativeManager.getLang().getString("permission.general"));
            }
            return false;
        }
        return true;
    }
    
    private boolean checkPlayer(final CommandSender sender, final boolean sendMessage) {
        if (this.playerOnly && !(sender instanceof Player)) {
            if (sendMessage) {
                sender.sendMessage(CreativeManager.TAG + CreativeManager.getLang().getString("permission.general"));
            }
            return false;
        }
        return true;
    }
    
    private boolean subCmd(final CommandSender sender, final String[] args) {
        if (this.subCommands.size() == 0) {
            return false;
        }
        if (args.length > 0) {
            if (this.subCommands.containsKey(args[0])) {
                this.subCommands.get(args[0]).onCommand(sender, Arrays.copyOfRange(args, 1, args.length));
                return true;
            }
            if (sender instanceof Conversable) {
                sender.sendMessage(CreativeManager.TAG + CreativeManager.getSettings().getTag() + " &cUnknown subcommands !");
            }
        }
        else if (this.defaultSubCmd != null) {
            this.subCommands.get(this.defaultSubCmd).onCommand(sender, args);
        }
        else {
            sender.sendMessage(CreativeManager.TAG + CreativeManager.getSettings().getTag() + " &cMissing arguments !");
        }
        return false;
    }
    
    public HashMap<String, SubCommands> getSubCommands() {
        return this.subCommands;
    }
    
    public CreativeManager getPlugin() {
        return this.plugin;
    }
}
