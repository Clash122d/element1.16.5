// 
// Decompiled by Procyon v0.6.0
// 

package splug.slib.commands.content;

import lombok.Generated;
import org.bukkit.command.CommandSender;
import java.util.Iterator;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.Set;
import splug.slib.commands.data.CommandData;
import org.bukkit.plugin.java.JavaPlugin;

public abstract class AbstractArgumentContent<P extends JavaPlugin, T extends CommandData> implements ArgumentContent<T>
{
    private final P plugin;
    private String permission;
    private Set<String> args;
    
    public AbstractArgumentContent(final P plugin, final String permission, final String... args) {
        this(plugin, permission, Set.of(args));
    }
    
    public AbstractArgumentContent(final P plugin, final String permission, final Set<String> args) {
        this.plugin = plugin;
        this.permission = permission;
        this.args = args;
    }
    
    @Override
    public Set<String> getArgs(final String prefix) {
        final String lowerCasePrefix = prefix.toLowerCase();
        if (this.args == null) {
            return null;
        }
        return this.args.stream().filter(s -> s.toLowerCase().startsWith(lowerCasePrefix)).collect((Collector<? super Object, ?, Set<String>>)Collectors.toSet());
    }
    
    @Override
    public Set<String> getTapCompleteArgs(final String prefix) {
        final String lowerCasePrefix = prefix.toLowerCase();
        if (this.args == null) {
            return null;
        }
        return this.args.stream().filter(s -> s.toLowerCase().startsWith(lowerCasePrefix)).collect((Collector<? super Object, ?, Set<String>>)Collectors.toSet());
    }
    
    @Override
    public boolean isTargetArg(final String s) {
        for (final String arg : this.getArgs()) {
            if (arg.equalsIgnoreCase(s)) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public boolean hasPermission(final CommandSender sender) {
        return sender.hasPermission(this.permission);
    }
    
    @Generated
    public P getPlugin() {
        return this.plugin;
    }
    
    @Generated
    public String getPermission() {
        return this.permission;
    }
    
    @Generated
    @Override
    public Set<String> getArgs() {
        return this.args;
    }
    
    @Generated
    public void setPermission(final String permission) {
        this.permission = permission;
    }
    
    @Generated
    public void setArgs(final Set<String> args) {
        this.args = args;
    }
    
    @Generated
    @Override
    public String toString() {
        return "AbstractArgumentContent(plugin=" + String.valueOf(this.getPlugin()) + ", permission=" + this.getPermission() + ", args=" + String.valueOf(this.getArgs());
    }
    
    @Generated
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof AbstractArgumentContent)) {
            return false;
        }
        final AbstractArgumentContent<?, ?> other = (AbstractArgumentContent<?, ?>)o;
        if (!other.canEqual(this)) {
            return false;
        }
        final Object this$plugin = this.getPlugin();
        final Object other$plugin = other.getPlugin();
        Label_0065: {
            if (this$plugin == null) {
                if (other$plugin == null) {
                    break Label_0065;
                }
            }
            else if (this$plugin.equals(other$plugin)) {
                break Label_0065;
            }
            return false;
        }
        final Object this$permission = this.getPermission();
        final Object other$permission = other.getPermission();
        Label_0102: {
            if (this$permission == null) {
                if (other$permission == null) {
                    break Label_0102;
                }
            }
            else if (this$permission.equals(other$permission)) {
                break Label_0102;
            }
            return false;
        }
        final Object this$args = this.getArgs();
        final Object other$args = other.getArgs();
        if (this$args == null) {
            if (other$args == null) {
                return true;
            }
        }
        else if (this$args.equals(other$args)) {
            return true;
        }
        return false;
    }
    
    @Generated
    protected boolean canEqual(final Object other) {
        return other instanceof AbstractArgumentContent;
    }
    
    @Generated
    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final Object $plugin = this.getPlugin();
        result = result * 59 + (($plugin == null) ? 43 : $plugin.hashCode());
        final Object $permission = this.getPermission();
        result = result * 59 + (($permission == null) ? 43 : $permission.hashCode());
        final Object $args = this.getArgs();
        result = result * 59 + (($args == null) ? 43 : $args.hashCode());
        return result;
    }
}
