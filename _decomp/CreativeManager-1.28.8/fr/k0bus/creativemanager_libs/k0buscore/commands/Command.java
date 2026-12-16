// 
// Decompiled by Procyon v0.6.0
// 

package fr.k0bus.creativemanager_libs.k0buscore.commands;

import org.jetbrains.annotations.Nullable;
import java.util.Iterator;
import java.util.Collection;
import java.util.Map;
import java.util.Arrays;
import org.jetbrains.annotations.NotNull;
import org.bukkit.command.CommandSender;
import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;
import org.bukkit.command.TabCompleter;
import org.bukkit.command.CommandExecutor;

public class Command implements CommandExecutor, TabCompleter
{
    HashMap<String, SubCommands> subCommands;
    String permission;
    String command;
    Class senderClass;
    List<String> completer;
    
    public Command(final String command, final String permission, final Class senderClass) {
        this.subCommands = new HashMap<String, SubCommands>();
        this.completer = new ArrayList<String>();
        this.command = command;
        this.permission = permission;
        this.senderClass = senderClass;
    }
    
    public Command(final String command, final String permission) {
        this(command, permission, CommandSender.class);
    }
    
    public Command(final String command) {
        this(command, null, CommandSender.class);
    }
    
    public void addSubCommands(final SubCommands subCommands) {
        this.subCommands.put(subCommands.command, subCommands);
    }
    
    public HashMap<String, SubCommands> getSubCommands() {
        return this.subCommands;
    }
    
    public String getCommand() {
        return this.command;
    }
    
    public String getPermission() {
        return this.permission;
    }
    
    public Class getSenderClass() {
        return this.senderClass;
    }
    
    public boolean isAllowed(final CommandSender sender) {
        return this.senderClass.isInstance(sender) && (this.permission == null || sender.hasPermission(this.permission));
    }
    
    public void run(final CommandSender sender, final String[] args) {
    }
    
    public boolean onCommand(@NotNull final CommandSender sender, @NotNull final org.bukkit.command.Command command, @NotNull final String label, @NotNull final String[] args) {
        if (!this.isAllowed(sender)) {
            sender.sendMessage("Not allowed");
        }
        if (this.subCommands.size() > 0) {
            if (args.length > 0) {
                if (this.subCommands.containsKey(args[0])) {
                    this.subCommands.get(args[0]).onCommand(sender, command, label, Arrays.copyOfRange(args, 1, args.length));
                }
                else {
                    sender.sendMessage("Bad commands");
                }
            }
            else {
                sender.sendMessage("Bad commands");
            }
            this.run(sender, args);
        }
        return true;
    }
    
    @Nullable
    public List<String> onTabComplete(@NotNull final CommandSender sender, @NotNull final org.bukkit.command.Command command, @NotNull final String label, @NotNull final String[] args) {
        final List<String> complete = new ArrayList<String>();
        if (this.subCommands.size() > 0) {
            if (args.length == 1) {
                for (final Map.Entry<String, SubCommands> e : this.subCommands.entrySet()) {
                    if (e.getKey() != null && e.getKey().startsWith(args[0].toLowerCase()) && e.getValue().isAllowed(sender)) {
                        complete.add(e.getValue().getCommand());
                    }
                }
            }
            else if (args.length == 0) {
                for (final SubCommands sub : this.subCommands.values()) {
                    if (sub.isAllowed(sender)) {
                        complete.add(sub.getCommand());
                    }
                }
            }
            else if (this.subCommands.containsKey(args[0])) {
                final SubCommands sc = this.subCommands.get(args[0]);
                if (sc != null) {
                    complete.addAll(sc.onTabComplete(sender, command, label, Arrays.copyOfRange(args, 1, args.length)));
                }
            }
        }
        return complete;
    }
}
