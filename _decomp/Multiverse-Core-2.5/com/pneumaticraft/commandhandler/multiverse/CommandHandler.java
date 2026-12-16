// 
// Decompiled by Procyon v0.6.0
// 

package com.pneumaticraft.commandhandler.multiverse;

import org.bukkit.ChatColor;
import java.util.Calendar;
import com.lithium3141.shellparser.ShellParser;
import java.util.Collection;
import java.util.Iterator;
import org.bukkit.command.CommandSender;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.Properties;
import java.util.List;
import org.bukkit.plugin.Plugin;

public class CommandHandler
{
    protected Plugin plugin;
    protected List<QueuedCommand> queuedCommands;
    protected List<Command> allCommands;
    protected PermissionsInterface permissions;
    private Properties props;
    private double version;
    
    public CommandHandler(final Plugin plugin, final PermissionsInterface permissions) {
        this.props = new Properties();
        try {
            if (this.getClass().getResourceAsStream("commandhandler.properties") == null) {
                plugin.getLogger().log(Level.SEVERE, String.format("Failed to enable CommandHandler. Maybe restarting your server will fix that", new Object[0]), plugin.getDescription().getName());
                this.version = 7.0;
            }
            else {
                this.props.load(this.getClass().getResourceAsStream("commandhandler.properties"));
                this.version = Integer.parseInt(this.props.getProperty("version", "-1"));
            }
        }
        catch (final Exception e) {
            this.logBadCH(plugin);
        }
        this.plugin = plugin;
        this.allCommands = new ArrayList<Command>();
        this.queuedCommands = new ArrayList<QueuedCommand>();
        this.permissions = permissions;
    }
    
    private void logBadCH(final Plugin plugin) {
        plugin.getLogger().log(Level.SEVERE, String.format("CommandHandler looks corrupted, meaning this plugin (%s) is corrupted too!", plugin.getDescription().getName()));
    }
    
    public double getVersion() {
        return this.version;
    }
    
    public List<Command> getCommands(final CommandSender sender) {
        final List<Command> permissiveCommands = new ArrayList<Command>();
        for (final Command c : this.allCommands) {
            if (this.permissions.hasAnyPermission(sender, c.getAllPermissionStrings(), c.isOpRequired())) {
                permissiveCommands.add(c);
            }
        }
        return permissiveCommands;
    }
    
    public List<Command> getAllCommands() {
        return this.allCommands;
    }
    
    public boolean locateAndRunCommand(final CommandSender sender, final List<String> args) {
        return this.locateAndRunCommand(sender, args, true);
    }
    
    public boolean locateAndRunCommand(final CommandSender sender, final List<String> args, final boolean notifySender) {
        final List<String> parsedArgs = this.parseAllQuotedStrings(args);
        CommandKey key = null;
        final Iterator<Command> iterator = this.allCommands.iterator();
        Command foundCommand = null;
        final List<Command> foundCommands = new ArrayList<Command>();
        final List<CommandKey> foundKeys = new ArrayList<CommandKey>();
        while (iterator.hasNext()) {
            foundCommand = iterator.next();
            key = foundCommand.getKey(parsedArgs);
            if (key != null) {
                foundCommands.add(foundCommand);
                foundKeys.add(key);
            }
        }
        this.processFoundCommands(foundCommands, foundKeys, sender, parsedArgs, notifySender);
        return true;
    }
    
    private void processFoundCommands(final List<Command> foundCommands, final List<CommandKey> foundKeys, final CommandSender sender, final List<String> parsedArgs) {
        this.processFoundCommands(foundCommands, foundKeys, sender, parsedArgs, true);
    }
    
    private void processFoundCommands(final List<Command> foundCommands, final List<CommandKey> foundKeys, final CommandSender sender, final List<String> parsedArgs, final boolean notifySender) {
        if (foundCommands.size() == 0) {
            return;
        }
        Command bestMatch = null;
        CommandKey matchingKey = null;
        int bestMatchInt = 0;
        for (int i = 0; i < foundCommands.size(); ++i) {
            final List<String> parsedCopy = new ArrayList<String>(parsedArgs);
            foundCommands.get(i).removeKeyArgs(parsedCopy, foundKeys.get(i).getKey());
            if (foundCommands.get(i).getNumKeyArgs(foundKeys.get(i).getKey()) > bestMatchInt) {
                bestMatch = foundCommands.get(i);
                matchingKey = foundKeys.get(i);
                bestMatchInt = bestMatch.getNumKeyArgs(matchingKey.getKey());
            }
            else if (foundCommands.get(i).getNumKeyArgs(foundKeys.get(i).getKey()) == bestMatchInt && foundKeys.get(i).hasValidNumberOfArgs(parsedCopy.size())) {
                bestMatch = foundCommands.get(i);
                matchingKey = foundKeys.get(i);
            }
        }
        if (bestMatch != null) {
            bestMatch.removeKeyArgs(parsedArgs, matchingKey.getKey());
            if (parsedArgs.size() == 1 && parsedArgs.get(0).equals("?") && this.permissions.hasAnyPermission(sender, bestMatch.getAllPermissionStrings(), bestMatch.isOpRequired())) {
                bestMatch.showHelp(sender);
            }
            else {
                this.checkAndRunCommand(sender, parsedArgs, bestMatch, notifySender);
            }
        }
    }
    
    public void registerCommand(final Command command) {
        this.allCommands.add(command);
    }
    
    private List<String> parseAllQuotedStrings(final List<String> args) {
        String arg = null;
        if (args.size() == 0) {
            arg = "";
        }
        else {
            arg = args.get(0);
            for (int i = 1; i < args.size(); ++i) {
                arg = String.valueOf(arg) + " " + args.get(i);
            }
        }
        final List<String> result = ShellParser.safeParseString(arg);
        if (result == null) {
            return new ArrayList<String>();
        }
        return result;
    }
    
    public void queueCommand(final CommandSender sender, final String commandName, final String methodName, final List<?> args, final Class<?>[] paramTypes, String message, String message2, final String success, final String fail, final int seconds) {
        this.cancelQueuedCommand(sender);
        this.queuedCommands.add(new QueuedCommand(methodName, args, paramTypes, sender, Calendar.getInstance(), this.plugin, success, fail, seconds));
        if (message == null) {
            message = "The command " + ChatColor.RED + commandName + ChatColor.WHITE + " has been halted due to the fact that it could break something!";
        }
        else {
            message = message.replace("{CMD}", ChatColor.RED + commandName + ChatColor.WHITE);
        }
        if (message2 == null) {
            message2 = "If you still wish to execute " + ChatColor.RED + commandName + ChatColor.WHITE;
        }
        else {
            message2 = message2.replace("{CMD}", ChatColor.RED + commandName + ChatColor.WHITE);
        }
        sender.sendMessage(message);
        sender.sendMessage(message2);
        sender.sendMessage("please type: " + ChatColor.GREEN + "/mvconfirm");
        sender.sendMessage(ChatColor.GREEN + "/mvconfirm" + ChatColor.WHITE + " will only be available for " + seconds + " seconds.");
    }
    
    public void queueCommand(final CommandSender sender, final String commandName, final String methodName, final List<?> args, final Class<?>[] paramTypes, final String success, final String fail) {
        this.queueCommand(sender, commandName, methodName, args, paramTypes, null, null, success, fail, 10);
    }
    
    public boolean confirmQueuedCommand(final CommandSender sender) {
        for (final QueuedCommand com : this.queuedCommands) {
            if (com.getSender().equals(sender)) {
                if (com.execute()) {
                    if (com.getSuccess() != null && com.getSuccess().length() > 0) {
                        sender.sendMessage(com.getSuccess());
                    }
                    return true;
                }
                if (com.getFail() != null && com.getFail().length() > 0) {
                    sender.sendMessage(com.getFail());
                    return false;
                }
                continue;
            }
        }
        return false;
    }
    
    public void cancelQueuedCommand(final CommandSender sender) {
        QueuedCommand c = null;
        for (final QueuedCommand com : this.queuedCommands) {
            if (com.getSender().equals(sender)) {
                c = com;
            }
        }
        if (c != null) {
            this.queuedCommands.remove(c);
        }
    }
    
    public static String getFlag(final String flag, final List<String> args) {
        int i = 0;
        try {
            for (final String s : args) {
                if (s.equalsIgnoreCase(flag)) {
                    return args.get(i + 1);
                }
                ++i;
            }
        }
        catch (final IndexOutOfBoundsException ex) {}
        return null;
    }
    
    private void checkAndRunCommand(final CommandSender sender, final List<String> parsedArgs, final Command foundCommand, final boolean notifySender) {
        if (this.permissions.hasAnyPermission(sender, foundCommand.getAllPermissionStrings(), foundCommand.isOpRequired())) {
            if (foundCommand.checkArgLength(parsedArgs)) {
                foundCommand.runCommand(sender, parsedArgs);
            }
            else {
                foundCommand.showHelp(sender);
            }
        }
        else if (notifySender) {
            sender.sendMessage("You do not have any of the required permission(s):");
            for (final String perm : foundCommand.getAllPermissionStrings()) {
                sender.sendMessage(" - " + ChatColor.GREEN + perm);
            }
        }
    }
    
    private void checkAndRunCommand(final CommandSender sender, final List<String> parsedArgs, final Command foundCommand) {
        this.checkAndRunCommand(sender, parsedArgs, foundCommand, true);
    }
}
