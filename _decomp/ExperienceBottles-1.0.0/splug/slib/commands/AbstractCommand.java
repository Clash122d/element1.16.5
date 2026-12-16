// 
// Decompiled by Procyon v0.6.0
// 

package splug.slib.commands;

import lombok.Generated;
import java.util.List;
import splug.slib.commands.content.ArgumentHandleData;
import splug.slib.commands.exception.ArgsUpdateException;
import splug.slib.commands.exception.ArgumentUseException;
import org.bukkit.command.Command;
import lombok.NonNull;
import org.bukkit.command.CommandSender;
import org.bukkit.command.PluginCommand;
import org.bukkit.command.CommandExecutor;
import splug.slib.commands.usage.CommandUsageExecutor;
import splug.slib.commands.args.ExecutableArgument;
import org.bukkit.command.TabExecutor;
import splug.slib.commands.data.CommandData;
import org.bukkit.plugin.java.JavaPlugin;

public abstract class AbstractCommand<P extends JavaPlugin, T extends CommandData> extends AbstractArgument<P, T> implements TabExecutor, ExecutableArgument<T>
{
    private final CommandUsageExecutor cmdUsage;
    
    public AbstractCommand(final P plugin, final String command) {
        super(plugin, 0);
        this.cmdUsage = new CommandUsageExecutor(plugin.getName());
        this.registerCommand(command);
    }
    
    private void registerCommand(final String command) {
        final PluginCommand pluginCMD = this.getPlugin().getCommand(command);
        if (pluginCMD != null) {
            this.setPermission(pluginCMD.getPermission());
            pluginCMD.setExecutor((CommandExecutor)this);
        }
        else {
            this.setPermission("%s.null-permission".formatted(this.getPlugin().getName()));
            this.getPlugin().getLogger().warning("§f[§6CommandManager§f] §\u0441\u041a\u043e\u043c\u0430\u043d\u0434\u0430 §6%s §c\u043d\u0435 \u0437\u0430\u0440\u0435\u0433\u0438\u0441\u0442\u0440\u0438\u0440\u043e\u0432\u0430\u043d\u0430 §f| \u0417\u0430\u0440\u0435\u0433\u0438\u0441\u0442\u0440\u0438\u0440\u0443\u0439\u0442\u0435 \u043a\u043e\u043c\u0430\u043d\u0434\u0443 \u0432 plugin.yml".formatted(command));
        }
    }
    
    protected void sendUsageMSG(final CommandSender sender) {
        sender.sendMessage(this.cmdUsage.getUsageMessage());
    }
    
    protected abstract T getNewData();
    
    public boolean onCommand(@NonNull final CommandSender sender, @NonNull final Command command, @NonNull final String label, @NonNull final String[] args) {
        if (sender == null) {
            throw new NullPointerException("sender is marked non-null but is null");
        }
        if (command == null) {
            throw new NullPointerException("command is marked non-null but is null");
        }
        if (label == null) {
            throw new NullPointerException("label is marked non-null but is null");
        }
        if (args == null) {
            throw new NullPointerException("args is marked non-null but is null");
        }
        try {
            return this.commandExecute(sender, args, this.getNewData());
        }
        catch (final ArgumentUseException e) {
            this.sendUsageMSG(sender);
        }
        catch (final ArgsUpdateException e2) {
            final ArgumentHandleData<?> handleData = e2.getHandleData();
            return this.onCommand(handleData.getSender(), command, label, handleData.getArgs());
        }
        return true;
    }
    
    public List<String> onTabComplete(@NonNull final CommandSender sender, @NonNull final Command command, @NonNull final String alias, @NonNull final String[] args) {
        if (sender == null) {
            throw new NullPointerException("sender is marked non-null but is null");
        }
        if (command == null) {
            throw new NullPointerException("command is marked non-null but is null");
        }
        if (alias == null) {
            throw new NullPointerException("alias is marked non-null but is null");
        }
        if (args == null) {
            throw new NullPointerException("args is marked non-null but is null");
        }
        return this.tabComplete(sender, args);
    }
    
    public void execute(final CommandSender sender, final String[] args, final T data) {
        this.sendUsageMSG(sender);
    }
    
    @Generated
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof AbstractCommand)) {
            return false;
        }
        final AbstractCommand<?, ?> other = (AbstractCommand<?, ?>)o;
        if (!other.canEqual(this)) {
            return false;
        }
        if (!super.equals(o)) {
            return false;
        }
        final Object this$cmdUsage = this.getCmdUsage();
        final Object other$cmdUsage = other.getCmdUsage();
        if (this$cmdUsage == null) {
            if (other$cmdUsage == null) {
                return true;
            }
        }
        else if (this$cmdUsage.equals(other$cmdUsage)) {
            return true;
        }
        return false;
    }
    
    @Generated
    @Override
    protected boolean canEqual(final Object other) {
        return other instanceof AbstractCommand;
    }
    
    @Generated
    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = super.hashCode();
        final Object $cmdUsage = this.getCmdUsage();
        result = result * 59 + (($cmdUsage == null) ? 43 : $cmdUsage.hashCode());
        return result;
    }
    
    @Generated
    @Override
    public String toString() {
        return "AbstractCommand(cmdUsage=" + String.valueOf(this.getCmdUsage());
    }
    
    @Generated
    public CommandUsageExecutor getCmdUsage() {
        return this.cmdUsage;
    }
}
