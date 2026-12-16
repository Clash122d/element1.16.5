// 
// Decompiled by Procyon v0.6.0
// 

package splug.slib.commands;

import lombok.Generated;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import org.bukkit.OfflinePlayer;
import org.bukkit.Bukkit;
import java.util.Collection;
import java.util.ArrayList;
import java.util.List;
import splug.slib.commands.args.ExecutableArgument;
import java.util.Iterator;
import splug.slib.commands.exception.HandleArgumentDataException;
import splug.slib.commands.exception.ArgumentUseException;
import splug.slib.commands.content.ArgumentHandleData;
import org.bukkit.command.CommandSender;
import java.util.HashSet;
import splug.slib.commands.content.ArgumentContent;
import java.util.Set;
import splug.slib.commands.data.CommandData;
import org.bukkit.plugin.java.JavaPlugin;

public abstract class AbstractArgument<P extends JavaPlugin, T extends CommandData>
{
    private final P plugin;
    private final int ordinal;
    private final Set<ArgumentContent<T>> contentSet;
    private final Set<AbstractArgument<P, T>> argumentSet;
    private String permission;
    private String noPermissionMessage;
    
    public void addContent(final ArgumentContent<T> argumentContent) {
        this.contentSet.add(argumentContent);
    }
    
    public void addArgument(final AbstractArgument<P, T> abstractArgument) {
        this.argumentSet.add(abstractArgument);
    }
    
    AbstractArgument(final P plugin, final int ordinal) {
        this(plugin, ordinal, null);
    }
    
    public AbstractArgument(final P plugin, final int ordinal, final String permission) {
        this(plugin, ordinal, permission, plugin.getName());
    }
    
    public AbstractArgument(final P plugin, final int ordinal, final String permission, final String pluginName) {
        this.contentSet = new HashSet<ArgumentContent<T>>();
        this.argumentSet = new HashSet<AbstractArgument<P, T>>();
        this.noPermissionMessage = "§8[§6%s§8] §c\u0418\u0437\u0432\u0438\u043d\u0438\u0442\u0435, \u043d\u043e \u0443 \u0432\u0430\u0441 \u043d\u0435\u0434\u043e\u0441\u0442\u0430\u0442\u043e\u0447\u043d\u043e \u043f\u0440\u0430\u0432 \u0434\u043b\u044f \u044d\u0442\u043e\u0433\u043e";
        this.plugin = plugin;
        this.ordinal = ordinal;
        this.permission = permission;
        this.noPermissionMessage = this.noPermissionMessage.formatted(pluginName);
    }
    
    protected boolean commandExecute(final CommandSender sender, final String[] args, final T data) {
        if (args.length < this.ordinal) {
            return false;
        }
        this.handleContent(sender, args, data);
        return (args.length > this.ordinal && this.commandExecuteNext(sender, args, data)) || !data.isValid(args) || this.commandExecuteThis(sender, args, data);
    }
    
    private void handleContent(final CommandSender sender, final String[] args, final T data) {
        final Iterator<ArgumentContent<T>> contentIterator = this.contentSet.iterator();
        while (contentIterator.hasNext()) {
            final ArgumentContent<T> content = contentIterator.next();
            try {
                content.handleArgumentData(new ArgumentHandleData<T>(sender, args, data, this.ordinal, contentIterator.hasNext()));
            }
            catch (final HandleArgumentDataException exception) {
                if (exception.isSendUsage()) {
                    throw new ArgumentUseException();
                }
                continue;
            }
        }
    }
    
    private boolean commandExecuteThis(final CommandSender sender, final String[] args, final T data) {
        try {
            if (!(this instanceof ExecutableArgument)) {
                return false;
            }
            final ExecutableArgument<T> executableArgument = (ExecutableArgument<T>)this;
            executableArgument.execute(sender, args, data);
        }
        catch (final ClassCastException exception) {
            this.plugin.getLogger().warning("§8[§6AbstractArgument§8] §f\u041a\u0430\u043a \u043e\u043d\u043e \u0442\u0430\u043a \u0441\u043b\u0443\u0447\u0438\u043b\u0430\u0441\u044f \u0445\u0437 | \u043e\u0448\u0438\u0431\u043a\u0430: §c%s".formatted(exception.getMessage()));
        }
        return true;
    }
    
    private boolean commandExecuteNext(final CommandSender sender, final String[] args, final T data) {
        for (final AbstractArgument<P, T> argument : this.argumentSet) {
            if (!argument.isTargetArgument(args[this.ordinal])) {
                continue;
            }
            if (argument.senderNoPermission(sender)) {
                return true;
            }
            if (argument.commandExecute(sender, args, data)) {
                return true;
            }
        }
        return false;
    }
    
    protected List<String> tabComplete(final CommandSender sender, final String[] args) {
        if (args.length == this.ordinal) {
            return this.tabCompleteThis(sender, args);
        }
        return this.tabCompleteNext(sender, args);
    }
    
    private List<String> tabCompleteThis(final CommandSender sender, final String[] args) {
        final List<String> out = new ArrayList<String>();
        for (final ArgumentContent<T> content : this.contentSet) {
            if (!content.hasPermission(sender)) {
                continue;
            }
            final Set<String> contentArgs = content.getTapCompleteArgs(args[this.ordinal - 1]);
            if (contentArgs == null) {
                if (this.contentSet.size() == 1) {
                    return null;
                }
                out.addAll(Bukkit.getOnlinePlayers().stream().map((Function<? super Object, ?>)OfflinePlayer::getName).collect((Collector<? super Object, ?, Collection<? extends String>>)Collectors.toSet()));
            }
            else {
                out.addAll(contentArgs);
            }
        }
        return out;
    }
    
    private List<String> tabCompleteNext(final CommandSender sender, final String[] args) {
        final List<String> out = new ArrayList<String>();
        for (final AbstractArgument<P, T> argument : this.argumentSet) {
            if (!sender.hasPermission(this.permission)) {
                continue;
            }
            if (!argument.isTargetArgumentTabComplete(args[this.ordinal])) {
                continue;
            }
            final List<String> argumentArgs = argument.tabComplete(sender, args);
            if (argumentArgs == null) {
                return null;
            }
            out.addAll(argumentArgs);
        }
        return out;
    }
    
    private boolean isTargetArgumentTabComplete(final String arg) {
        if (arg.isEmpty()) {
            return true;
        }
        for (final ArgumentContent<T> content : this.contentSet) {
            if (content.getArgs() == null) {
                return true;
            }
            if (!content.getTapCompleteArgs(arg).isEmpty()) {
                return true;
            }
        }
        return false;
    }
    
    private boolean isTargetArgument(final String arg) {
        if (arg.isEmpty()) {
            return true;
        }
        for (final ArgumentContent<T> content : this.contentSet) {
            if (content.getArgs() == null) {
                return true;
            }
            if (content.isTargetArg(arg)) {
                return true;
            }
        }
        return false;
    }
    
    protected boolean senderNoPermission(final CommandSender sender) {
        if (sender.hasPermission(this.permission)) {
            return false;
        }
        sender.sendMessage(this.noPermissionMessage);
        return true;
    }
    
    @Generated
    public P getPlugin() {
        return this.plugin;
    }
    
    @Generated
    public int getOrdinal() {
        return this.ordinal;
    }
    
    @Generated
    public Set<ArgumentContent<T>> getContentSet() {
        return this.contentSet;
    }
    
    @Generated
    public Set<AbstractArgument<P, T>> getArgumentSet() {
        return this.argumentSet;
    }
    
    @Generated
    public String getPermission() {
        return this.permission;
    }
    
    @Generated
    public String getNoPermissionMessage() {
        return this.noPermissionMessage;
    }
    
    @Generated
    public void setPermission(final String permission) {
        this.permission = permission;
    }
    
    @Generated
    public void setNoPermissionMessage(final String noPermissionMessage) {
        this.noPermissionMessage = noPermissionMessage;
    }
    
    @Generated
    @Override
    public String toString() {
        return "AbstractArgument(plugin=" + String.valueOf(this.getPlugin()) + ", ordinal=" + this.getOrdinal() + ", contentSet=" + String.valueOf(this.getContentSet()) + ", argumentSet=" + String.valueOf(this.getArgumentSet()) + ", permission=" + this.getPermission() + ", noPermissionMessage=" + this.getNoPermissionMessage();
    }
    
    @Generated
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof AbstractArgument)) {
            return false;
        }
        final AbstractArgument<?, ?> other = (AbstractArgument<?, ?>)o;
        if (!other.canEqual(this)) {
            return false;
        }
        if (this.getOrdinal() != other.getOrdinal()) {
            return false;
        }
        final Object this$plugin = this.getPlugin();
        final Object other$plugin = other.getPlugin();
        Label_0078: {
            if (this$plugin == null) {
                if (other$plugin == null) {
                    break Label_0078;
                }
            }
            else if (this$plugin.equals(other$plugin)) {
                break Label_0078;
            }
            return false;
        }
        final Object this$contentSet = this.getContentSet();
        final Object other$contentSet = other.getContentSet();
        Label_0115: {
            if (this$contentSet == null) {
                if (other$contentSet == null) {
                    break Label_0115;
                }
            }
            else if (this$contentSet.equals(other$contentSet)) {
                break Label_0115;
            }
            return false;
        }
        final Object this$argumentSet = this.getArgumentSet();
        final Object other$argumentSet = other.getArgumentSet();
        Label_0152: {
            if (this$argumentSet == null) {
                if (other$argumentSet == null) {
                    break Label_0152;
                }
            }
            else if (this$argumentSet.equals(other$argumentSet)) {
                break Label_0152;
            }
            return false;
        }
        final Object this$permission = this.getPermission();
        final Object other$permission = other.getPermission();
        Label_0189: {
            if (this$permission == null) {
                if (other$permission == null) {
                    break Label_0189;
                }
            }
            else if (this$permission.equals(other$permission)) {
                break Label_0189;
            }
            return false;
        }
        final Object this$noPermissionMessage = this.getNoPermissionMessage();
        final Object other$noPermissionMessage = other.getNoPermissionMessage();
        if (this$noPermissionMessage == null) {
            if (other$noPermissionMessage == null) {
                return true;
            }
        }
        else if (this$noPermissionMessage.equals(other$noPermissionMessage)) {
            return true;
        }
        return false;
    }
    
    @Generated
    protected boolean canEqual(final Object other) {
        return other instanceof AbstractArgument;
    }
    
    @Generated
    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = result * 59 + this.getOrdinal();
        final Object $plugin = this.getPlugin();
        result = result * 59 + (($plugin == null) ? 43 : $plugin.hashCode());
        final Object $contentSet = this.getContentSet();
        result = result * 59 + (($contentSet == null) ? 43 : $contentSet.hashCode());
        final Object $argumentSet = this.getArgumentSet();
        result = result * 59 + (($argumentSet == null) ? 43 : $argumentSet.hashCode());
        final Object $permission = this.getPermission();
        result = result * 59 + (($permission == null) ? 43 : $permission.hashCode());
        final Object $noPermissionMessage = this.getNoPermissionMessage();
        result = result * 59 + (($noPermissionMessage == null) ? 43 : $noPermissionMessage.hashCode());
        return result;
    }
}
