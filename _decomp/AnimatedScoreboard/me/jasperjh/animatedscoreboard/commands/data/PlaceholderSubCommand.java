// 
// Decompiled by Procyon v0.6.0
// 

package me.jasperjh.animatedscoreboard.commands.data;

import org.bukkit.util.StringUtil;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Arrays;
import me.jasperjh.animatedscoreboard.enums.Messages;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import me.jasperjh.animatedscoreboard.AnimatedScoreboard;

public class PlaceholderSubCommand extends SubCommand
{
    private final String key;
    private final PlaceholderType<?> type;
    
    protected PlaceholderSubCommand(final AnimatedScoreboard plugin, final String label, final String permission, final SubCommandExecutor executor, final String key, final PlaceholderType<?> type) {
        super(plugin, label, permission, executor);
        this.key = key;
        this.type = type;
    }
    
    @Override
    public boolean routeCommand(final CommandSender sender, final Command command, final String label, final String[] args, final PlaceholderData placeholderData) {
        if (!this.hasPermission(sender)) {
            Messages.NO_PERMISSION.send(sender, new String[0]);
            return true;
        }
        if (!this.type.isValid(args[0])) {
            this.type.sendErrorMessage(sender, "%key%", this.key, "%value%", args[0]);
            return true;
        }
        final Object converted = this.type.convert(args[0]);
        if (converted == null) {
            this.type.sendErrorMessage(sender, "%key%", this.key, "%value%", args[0]);
            return true;
        }
        placeholderData.addData(this.key, converted);
        return super.routeCommand(sender, command, label, Arrays.copyOfRange(args, 1, args.length), placeholderData);
    }
    
    @Override
    public List<String> routeTab(final CommandSender sender, final Command command, final String[] args) {
        if (!this.hasPermission(sender)) {
            Messages.NO_PERMISSION.send(sender, new String[0]);
            return Collections.emptyList();
        }
        if (args.length == 1) {
            return this.type.tabComplete(args[0]);
        }
        return super.routeTab(sender, command, Arrays.copyOfRange(args, 1, args.length));
    }
    
    @Override
    public void addTabCompletion(final List<String> tabCompletion, final String argument) {
        tabCompletion.addAll(this.type.tabComplete(argument));
    }
    
    @Override
    public boolean isValid(final String argument) {
        return !StringUtil.startsWithIgnoreCase(this.key, argument) && this.type.isValid(argument);
    }
    
    @Override
    protected boolean overrideError(final String argument) {
        return argument != null;
    }
}
