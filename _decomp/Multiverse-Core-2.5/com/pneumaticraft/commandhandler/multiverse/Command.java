// 
// Decompiled by Procyon v0.6.0
// 

package com.pneumaticraft.commandhandler.multiverse;

import org.bukkit.entity.Player;
import org.bukkit.ChatColor;
import java.util.Comparator;
import java.util.Collections;
import org.bukkit.permissions.PermissionDefault;
import org.bukkit.command.CommandSender;
import java.util.Iterator;
import java.util.ArrayList;
import org.bukkit.permissions.Permission;
import java.util.List;
import org.bukkit.plugin.Plugin;

public abstract class Command
{
    protected Plugin plugin;
    private int minimumArgLength;
    private int maximumArgLength;
    private String commandName;
    private String commandUsage;
    private List<CommandKey> commandKeys;
    private List<String> examples;
    private Permission permission;
    private List<Permission> auxPerms;
    
    public Command(final Plugin plugin) {
        this.plugin = plugin;
        this.auxPerms = new ArrayList<Permission>();
        this.commandKeys = new ArrayList<CommandKey>();
        this.examples = new ArrayList<String>();
    }
    
    public List<String> getKeyStrings() {
        final List<String> returnList = new ArrayList<String>();
        for (final CommandKey ck : this.commandKeys) {
            returnList.add(ck.getKey());
        }
        return returnList;
    }
    
    public List<CommandKey> getKeys() {
        return this.commandKeys;
    }
    
    public abstract void runCommand(final CommandSender p0, final List<String> p1);
    
    public boolean checkArgLength(final List<String> args) {
        return (this.minimumArgLength == -1 || this.minimumArgLength <= args.size()) && (args.size() <= this.maximumArgLength || this.maximumArgLength == -1);
    }
    
    private String getArgsString(final List<String> args) {
        String returnString = "";
        for (final String s : args) {
            returnString = String.valueOf(returnString) + s + " ";
        }
        if (returnString.length() > 0) {
            return returnString.substring(0, returnString.length() - 1);
        }
        return "";
    }
    
    public void addAdditonalPermission(final Permission otherPerm) {
        if (this.plugin.getServer().getPluginManager().getPermission(otherPerm.getName()) == null) {
            this.plugin.getServer().getPluginManager().addPermission(otherPerm);
            this.addToParentPerms(otherPerm.getName());
        }
        this.auxPerms.add(otherPerm);
    }
    
    public CommandKey getKey(final List<String> parsedArgs) {
        final String argsString = this.getArgsString(parsedArgs);
        for (final CommandKey ck : this.commandKeys) {
            final String identifier = ck.getKey().toLowerCase();
            if (argsString.matches(String.valueOf(identifier) + "(\\s+.*|\\s*)")) {
                return ck;
            }
        }
        return null;
    }
    
    public List<String> removeKeyArgs(final List<String> args, final String key) {
        for (int identifierLength = key.split(" ").length, i = 0; i < identifierLength; ++i) {
            args.remove(0);
        }
        return args;
    }
    
    public int getNumKeyArgs(final String key) {
        final int identifierLength = key.split(" ").length;
        return identifierLength;
    }
    
    public String getPermissionString() {
        return this.permission.getName();
    }
    
    public Permission getPermission() {
        return this.permission;
    }
    
    public void setPermission(final String p, final String desc, final PermissionDefault defaultPerm) {
        this.setPermission(new Permission(p, desc, defaultPerm));
    }
    
    public void setPermission(final Permission perm) {
        this.permission = perm;
        try {
            this.plugin.getServer().getPluginManager().addPermission(this.permission);
            this.addToParentPerms(this.permission.getName());
        }
        catch (final IllegalArgumentException ex) {}
    }
    
    private void addToParentPerms(final String permString) {
        final String permStringChopped = permString.replace(".*", "");
        final String[] seperated = permStringChopped.split("\\.");
        final String parentPermString = this.getParentPerm(seperated);
        if (parentPermString == null) {
            this.addToRootPermission("*", permStringChopped);
            this.addToRootPermission("*.*", permStringChopped);
            return;
        }
        Permission parentPermission = this.plugin.getServer().getPluginManager().getPermission(parentPermString);
        if (parentPermission == null) {
            parentPermission = new Permission(parentPermString);
            this.plugin.getServer().getPluginManager().addPermission(parentPermission);
            this.addToParentPerms(parentPermString);
        }
        Permission actualPermission = this.plugin.getServer().getPluginManager().getPermission(permString);
        if (actualPermission == null) {
            actualPermission = new Permission(permString);
            this.plugin.getServer().getPluginManager().addPermission(actualPermission);
        }
        if (!parentPermission.getChildren().containsKey(permString)) {
            parentPermission.getChildren().put(actualPermission.getName(), true);
            this.plugin.getServer().getPluginManager().recalculatePermissionDefaults(parentPermission);
        }
    }
    
    private void addToRootPermission(final String rootPerm, final String permStringChopped) {
        Permission rootPermission = this.plugin.getServer().getPluginManager().getPermission(rootPerm);
        if (rootPermission == null) {
            rootPermission = new Permission(rootPerm);
            this.plugin.getServer().getPluginManager().addPermission(rootPermission);
        }
        rootPermission.getChildren().put(String.valueOf(permStringChopped) + ".*", true);
        this.plugin.getServer().getPluginManager().recalculatePermissionDefaults(rootPermission);
    }
    
    private String getParentPerm(final String[] seperated) {
        if (seperated.length == 1) {
            return null;
        }
        String returnString = "";
        for (int i = 0; i < seperated.length - 1; ++i) {
            returnString = String.valueOf(returnString) + seperated[i] + ".";
        }
        return String.valueOf(returnString) + "*";
    }
    
    public boolean isOpRequired() {
        return this.permission.getDefault() == PermissionDefault.OP;
    }
    
    public String getCommandName() {
        return this.commandName;
    }
    
    public String getCommandDesc() {
        return this.permission.getDescription();
    }
    
    public List<String> getCommandExamples() {
        return this.examples;
    }
    
    public String getCommandUsage() {
        return this.commandUsage;
    }
    
    public void addCommandExample(final String example) {
        this.examples.add(example);
    }
    
    public void setCommandUsage(final String usage) {
        this.commandUsage = usage;
    }
    
    public void setArgRange(final int min, final int max) {
        this.minimumArgLength = min;
        this.maximumArgLength = max;
    }
    
    public void setName(final String name) {
        this.commandName = name;
    }
    
    public void addKey(final String key) {
        this.commandKeys.add(new CommandKey(key, this));
        Collections.sort(this.commandKeys, new ReverseLengthSorter());
    }
    
    public void addKey(final String key, final int minArgs, final int maxArgs) {
        this.commandKeys.add(new CommandKey(key, this, minArgs, maxArgs));
        Collections.sort(this.commandKeys, new ReverseLengthSorter());
    }
    
    protected Plugin getPlugin() {
        return this.plugin;
    }
    
    public Integer getMaxArgs() {
        return this.maximumArgLength;
    }
    
    public Integer getMinArgs() {
        return this.minimumArgLength;
    }
    
    public List<String> getAllPermissionStrings() {
        final List<String> permStrings = new ArrayList<String>();
        permStrings.add(this.permission.getName());
        for (final Permission p : this.auxPerms) {
            permStrings.add(p.getName());
        }
        return permStrings;
    }
    
    public void showHelp(final CommandSender sender) {
        sender.sendMessage(ChatColor.AQUA + "--- " + this.getCommandName() + " ---");
        sender.sendMessage(ChatColor.YELLOW + this.getCommandDesc());
        sender.sendMessage(ChatColor.DARK_AQUA + this.getCommandUsage());
        sender.sendMessage("Permission: " + ChatColor.GREEN + this.getPermissionString());
        String keys = "";
        for (final String key : this.getKeyStrings()) {
            keys = String.valueOf(keys) + key + ", ";
        }
        keys = keys.substring(0, keys.length() - 2);
        sender.sendMessage(ChatColor.BLUE + "Aliases: " + ChatColor.RED + keys);
        if (this.getCommandExamples().size() > 0) {
            sender.sendMessage(ChatColor.LIGHT_PURPLE + "Examples:");
            if (sender instanceof Player) {
                for (int i = 0; i < 4; ++i) {
                    if (i >= this.getCommandExamples().size()) {
                        break;
                    }
                    sender.sendMessage((String)this.getCommandExamples().get(i));
                }
            }
            else {
                for (final String c : this.getCommandExamples()) {
                    sender.sendMessage(c);
                }
            }
        }
    }
}
