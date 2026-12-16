// 
// Decompiled by Procyon v0.6.0
// 

package fr.k0bus.creativemanager.commands;

import org.bukkit.conversations.Conversable;
import java.util.Arrays;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import java.util.HashMap;
import fr.k0bus.creativemanager.CreativeManager;
import org.bukkit.command.CommandExecutor;

public abstract class CustomCommands implements CommandExecutor
{
    private final CreativeManager plugin;
    private final HashMap<String, SubCommands> subCommands;
    private String defaultSubCmd;
    
    public CustomCommands(final CreativeManager instance) {
        this.subCommands = new HashMap<String, SubCommands>();
        this.defaultSubCmd = null;
        this.plugin = instance;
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
    
    public CreativeManager getPlugin() {
        return this.plugin;
    }
    
    public HashMap<String, SubCommands> getSubCommands() {
        return this.subCommands;
    }
    
    public boolean onCommand(final CommandSender sender, final Command cmd, final String label, final String[] args) {
        if (args.length > 0) {
            if (this.subCommands.containsKey(args[0])) {
                this.subCommands.get(args[0]).onCommand(sender, Arrays.copyOfRange(args, 1, args.length));
            }
            else if (sender instanceof Conversable) {
                sender.sendMessage(CreativeManager.TAG + "&cUnknown subcommands !");
            }
        }
        else if (this.defaultSubCmd != null) {
            this.subCommands.get(this.defaultSubCmd).onCommand(sender, args);
        }
        else {
            sender.sendMessage(CreativeManager.TAG + " &cMissing arguments !");
        }
        return true;
    }
}
