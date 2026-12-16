// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.execution.postprocessor;

import javax.annotation.Nullable;
import java.util.Objects;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.Command;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.context.CommandContext;
import javax.annotation.concurrent.Immutable;
import org.immutables.value.Generated;
import org.apiguardian.api.API;
import javax.annotation.CheckReturnValue;
import javax.annotation.ParametersAreNonnullByDefault;

@ParametersAreNonnullByDefault
@CheckReturnValue
@API(status = API.Status.INTERNAL, consumers = { "xyz.jpenilla.announcerplus.lib.org.incendo.cloud.*" })
@Generated(from = "CommandPostprocessingContext", generator = "Immutables")
@Immutable
final class CommandPostprocessingContextImpl<C> implements CommandPostprocessingContext<C>
{
    private final CommandContext<C> commandContext;
    private final Command<C> command;
    
    private CommandPostprocessingContextImpl(final CommandContext<C> commandContext, final Command<C> command) {
        this.commandContext = Objects.requireNonNull(commandContext, "commandContext");
        this.command = Objects.requireNonNull(command, "command");
    }
    
    private CommandPostprocessingContextImpl(final CommandPostprocessingContextImpl<C> original, final CommandContext<C> commandContext, final Command<C> command) {
        this.commandContext = commandContext;
        this.command = command;
    }
    
    @Override
    public CommandContext<C> commandContext() {
        return this.commandContext;
    }
    
    @Override
    public Command<C> command() {
        return this.command;
    }
    
    public final CommandPostprocessingContextImpl<C> withCommandContext(final CommandContext<C> value) {
        if (this.commandContext == value) {
            return this;
        }
        final CommandContext<C> newValue = Objects.requireNonNull(value, "commandContext");
        return new CommandPostprocessingContextImpl<C>(this, newValue, this.command);
    }
    
    public final CommandPostprocessingContextImpl<C> withCommand(final Command<C> value) {
        if (this.command == value) {
            return this;
        }
        final Command<C> newValue = Objects.requireNonNull(value, "command");
        return new CommandPostprocessingContextImpl<C>(this, this.commandContext, newValue);
    }
    
    @Override
    public boolean equals(@Nullable final Object another) {
        return this == another || (another instanceof CommandPostprocessingContextImpl && this.equalTo(0, (CommandPostprocessingContextImpl<?>)another));
    }
    
    private boolean equalTo(final int synthetic, final CommandPostprocessingContextImpl<?> another) {
        return this.commandContext.equals(another.commandContext) && this.command.equals(another.command);
    }
    
    @Override
    public int hashCode() {
        int h = 5381;
        h += (h << 5) + this.commandContext.hashCode();
        h += (h << 5) + this.command.hashCode();
        return h;
    }
    
    @Override
    public String toString() {
        return "CommandPostprocessingContext{commandContext=" + this.commandContext + ", command=" + this.command + "}";
    }
    
    public static <C> CommandPostprocessingContextImpl<C> of(final CommandContext<C> commandContext, final Command<C> command) {
        return new CommandPostprocessingContextImpl<C>(commandContext, command);
    }
    
    public static <C> CommandPostprocessingContextImpl<C> copyOf(final CommandPostprocessingContext<C> instance) {
        if (instance instanceof CommandPostprocessingContextImpl) {
            return (CommandPostprocessingContextImpl)instance;
        }
        return of(instance.commandContext(), instance.command());
    }
}
