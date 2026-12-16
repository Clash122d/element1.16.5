// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.execution;

import javax.annotation.Nullable;
import java.util.Objects;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.context.CommandContext;
import javax.annotation.concurrent.Immutable;
import org.immutables.value.Generated;
import org.apiguardian.api.API;
import javax.annotation.CheckReturnValue;
import javax.annotation.ParametersAreNonnullByDefault;

@ParametersAreNonnullByDefault
@CheckReturnValue
@API(status = API.Status.INTERNAL, consumers = { "xyz.jpenilla.announcerplus.lib.org.incendo.cloud.*" })
@Generated(from = "CommandResult", generator = "Immutables")
@Immutable
final class CommandResultImpl<C> implements CommandResult<C>
{
    private final CommandContext<C> commandContext;
    
    private CommandResultImpl(final CommandContext<C> commandContext) {
        this.commandContext = Objects.requireNonNull(commandContext, "commandContext");
    }
    
    private CommandResultImpl(final CommandResultImpl<C> original, final CommandContext<C> commandContext) {
        this.commandContext = commandContext;
    }
    
    @Override
    public CommandContext<C> commandContext() {
        return this.commandContext;
    }
    
    public final CommandResultImpl<C> withCommandContext(final CommandContext<C> value) {
        if (this.commandContext == value) {
            return this;
        }
        final CommandContext<C> newValue = Objects.requireNonNull(value, "commandContext");
        return new CommandResultImpl<C>(this, newValue);
    }
    
    @Override
    public boolean equals(@Nullable final Object another) {
        return this == another || (another instanceof CommandResultImpl && this.equalTo(0, (CommandResultImpl<?>)another));
    }
    
    private boolean equalTo(final int synthetic, final CommandResultImpl<?> another) {
        return this.commandContext.equals(another.commandContext);
    }
    
    @Override
    public int hashCode() {
        int h = 5381;
        h += (h << 5) + this.commandContext.hashCode();
        return h;
    }
    
    @Override
    public String toString() {
        return "CommandResult{commandContext=" + this.commandContext + "}";
    }
    
    public static <C> CommandResultImpl<C> of(final CommandContext<C> commandContext) {
        return new CommandResultImpl<C>(commandContext);
    }
    
    public static <C> CommandResultImpl<C> copyOf(final CommandResult<C> instance) {
        if (instance instanceof CommandResultImpl) {
            return (CommandResultImpl)instance;
        }
        return of(instance.commandContext());
    }
}
