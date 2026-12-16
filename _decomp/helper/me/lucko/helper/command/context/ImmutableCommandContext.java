// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.command.context;

import javax.annotation.Nullable;
import me.lucko.helper.command.argument.SimpleArgument;
import me.lucko.helper.command.argument.Argument;
import javax.annotation.Nonnull;
import java.util.Collection;
import java.util.List;
import com.google.common.collect.ImmutableList;
import org.bukkit.command.CommandSender;

public class ImmutableCommandContext<T extends CommandSender> implements CommandContext<T>
{
    private final T sender;
    private final String label;
    private final ImmutableList<String> args;
    private final ImmutableList<String> aliases;
    
    public ImmutableCommandContext(final T sender, final String label, final String[] args, final List<String> aliases) {
        this.sender = sender;
        this.label = label;
        this.args = (ImmutableList<String>)ImmutableList.copyOf((Object[])args);
        this.aliases = (ImmutableList<String>)ImmutableList.copyOf((Collection)aliases);
    }
    
    @Nonnull
    @Override
    public T sender() {
        return this.sender;
    }
    
    @Nonnull
    @Override
    public ImmutableList<String> args() {
        return this.args;
    }
    
    @Nonnull
    @Override
    public Argument arg(final int index) {
        return new SimpleArgument(index, this.rawArg(index));
    }
    
    @Nullable
    @Override
    public String rawArg(final int index) {
        if (index < 0 || index >= this.args.size()) {
            return null;
        }
        return (String)this.args.get(index);
    }
    
    @Nonnull
    @Override
    public String label() {
        return this.label;
    }
    
    @Nonnull
    public ImmutableList<String> aliases() {
        return this.aliases;
    }
}
