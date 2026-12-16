// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.command;

import me.lucko.helper.command.context.CommandContext;
import java.util.List;
import me.lucko.helper.command.context.ImmutableCommandContext;
import org.bukkit.command.CommandSender;
import me.lucko.helper.utils.CommandMapUtil;
import me.lucko.helper.internal.LoaderUtils;
import javax.annotation.Nullable;
import me.lucko.helper.utils.annotation.NonnullByDefault;
import org.bukkit.command.TabCompleter;
import org.bukkit.command.CommandExecutor;

@NonnullByDefault
public abstract class AbstractCommand implements Command, CommandExecutor, TabCompleter
{
    @Nullable
    protected String permission;
    @Nullable
    protected String permissionMessage;
    @Nullable
    protected String description;
    
    @Override
    public void register(final String... aliases) {
        LoaderUtils.getPlugin().registerCommand(this, this.permission, this.permissionMessage, this.description, aliases);
    }
    
    public void close() {
        CommandMapUtil.unregisterCommand(this);
    }
    
    public boolean onCommand(final CommandSender sender, final org.bukkit.command.Command command, final String label, final String[] args) {
        final CommandContext<CommandSender> context = new ImmutableCommandContext<CommandSender>(sender, label, args, command.getAliases());
        try {
            this.call(context);
        }
        catch (final CommandInterruptException e) {
            e.getAction().accept(context.sender());
        }
        return true;
    }
    
    public List<String> onTabComplete(final CommandSender sender, final org.bukkit.command.Command command, final String label, final String[] args) {
        final CommandContext<CommandSender> context = new ImmutableCommandContext<CommandSender>(sender, label, args, command.getAliases());
        try {
            return this.callTabCompleter(context);
        }
        catch (final CommandInterruptException e) {
            e.getAction().accept(context.sender());
            return null;
        }
    }
}
