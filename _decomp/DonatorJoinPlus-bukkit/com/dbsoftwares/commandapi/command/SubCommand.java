// 
// Decompiled by Procyon v0.6.0
// 

package com.dbsoftwares.commandapi.command;

import java.util.List;
import java.util.Arrays;
import org.bukkit.ChatColor;
import com.dbsoftwares.commandapi.utils.MessageConfig;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public abstract class SubCommand
{
    private String name;
    private int minimumArgs;
    private int maximumArgs;
    
    public SubCommand(final String name) {
        this(name, 0, 0);
    }
    
    public SubCommand(final String name, final int minimumArgs) {
        this(name, minimumArgs, minimumArgs);
    }
    
    public SubCommand(final String name, final int minimumArgs, final int maximumArgs) {
        this.name = name;
        this.minimumArgs = minimumArgs;
        this.maximumArgs = maximumArgs;
    }
    
    public abstract String getUsage();
    
    public abstract String getPermission();
    
    public abstract void onExecute(final Player p0, final String[] p1);
    
    public abstract void onExecute(final CommandSender p0, final String[] p1);
    
    private ConditionResult checkConditions(final CommandSender sender, final String[] args) {
        if (!args[0].equalsIgnoreCase(this.name)) {
            return ConditionResult.FAILURE_WRONG_NAME;
        }
        final int length = args.length - 1;
        if (length < this.minimumArgs || length > this.maximumArgs) {
            return ConditionResult.FAILURE_WRONG_ARGS_LENGTH;
        }
        if (!this.getPermission().isEmpty() && !sender.hasPermission(this.getPermission()) && !sender.hasPermission("*")) {
            return ConditionResult.FAILURE_PERMISSION;
        }
        return ConditionResult.SUCCESS;
    }
    
    public boolean execute(final CommandSender sender, final String[] args, final MessageConfig config) {
        final ConditionResult result = this.checkConditions(sender, args);
        if (result == ConditionResult.FAILURE_WRONG_ARGS_LENGTH) {
            sender.sendMessage(ChatColor.translateAlternateColorCodes('&', config.getUsageMessage().replace("{usage}", this.getUsage())));
            return true;
        }
        if (result == ConditionResult.FAILURE_PERMISSION) {
            sender.sendMessage(ChatColor.translateAlternateColorCodes('&', config.getNoPermissionMessage().replace("{permission}", this.getPermission())));
            return true;
        }
        if (result == ConditionResult.SUCCESS) {
            if (sender instanceof Player) {
                this.onExecute((Player)sender, Arrays.copyOfRange(args, 1, args.length));
            }
            else {
                this.onExecute(sender, Arrays.copyOfRange(args, 1, args.length));
            }
            return true;
        }
        return false;
    }
    
    public abstract List<String> getCompletions(final CommandSender p0, final String[] p1);
    
    public abstract List<String> getCompletions(final Player p0, final String[] p1);
    
    public String getName() {
        return this.name;
    }
    
    public int getMinimumArgs() {
        return this.minimumArgs;
    }
    
    public int getMaximumArgs() {
        return this.maximumArgs;
    }
    
    public void setName(final String name) {
        this.name = name;
    }
    
    public void setMinimumArgs(final int minimumArgs) {
        this.minimumArgs = minimumArgs;
    }
    
    public void setMaximumArgs(final int maximumArgs) {
        this.maximumArgs = maximumArgs;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof SubCommand)) {
            return false;
        }
        final SubCommand other = (SubCommand)o;
        if (!other.canEqual(this)) {
            return false;
        }
        if (this.getMinimumArgs() != other.getMinimumArgs()) {
            return false;
        }
        if (this.getMaximumArgs() != other.getMaximumArgs()) {
            return false;
        }
        final Object this$name = this.getName();
        final Object other$name = other.getName();
        if (this$name == null) {
            if (other$name == null) {
                return true;
            }
        }
        else if (this$name.equals(other$name)) {
            return true;
        }
        return false;
    }
    
    protected boolean canEqual(final Object other) {
        return other instanceof SubCommand;
    }
    
    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = result * 59 + this.getMinimumArgs();
        result = result * 59 + this.getMaximumArgs();
        final Object $name = this.getName();
        result = result * 59 + (($name == null) ? 43 : $name.hashCode());
        return result;
    }
    
    @Override
    public String toString() {
        return "SubCommand(name=" + this.getName() + ", minimumArgs=" + this.getMinimumArgs() + ", maximumArgs=" + this.getMaximumArgs() + ")";
    }
    
    public enum ConditionResult
    {
        FAILURE_PERMISSION, 
        FAILURE_WRONG_NAME, 
        FAILURE_WRONG_ARGS_LENGTH, 
        SUCCESS;
    }
}
