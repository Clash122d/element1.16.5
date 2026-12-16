// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.command;

import java.util.List;
import me.lucko.helper.command.context.CommandContext;
import me.lucko.helper.terminable.TerminableConsumer;
import javax.annotation.Nonnull;
import me.lucko.helper.terminable.Terminable;

public interface Command extends Terminable
{
    void register(@Nonnull final String... p0);
    
    default void registerAndBind(@Nonnull final TerminableConsumer consumer, @Nonnull final String... aliases) {
        this.register(aliases);
        this.bindWith(consumer);
    }
    
    void call(@Nonnull final CommandContext<?> p0) throws CommandInterruptException;
    
    List<String> callTabCompleter(@Nonnull final CommandContext<?> p0) throws CommandInterruptException;
}
