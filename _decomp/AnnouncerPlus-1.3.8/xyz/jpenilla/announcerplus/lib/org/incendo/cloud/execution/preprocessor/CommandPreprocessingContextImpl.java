// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.execution.preprocessor;

import javax.annotation.Nullable;
import java.util.Objects;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.context.CommandInput;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.context.CommandContext;
import javax.annotation.concurrent.Immutable;
import org.immutables.value.Generated;
import org.apiguardian.api.API;
import javax.annotation.CheckReturnValue;
import javax.annotation.ParametersAreNonnullByDefault;

@ParametersAreNonnullByDefault
@CheckReturnValue
@API(status = API.Status.INTERNAL, consumers = { "xyz.jpenilla.announcerplus.lib.org.incendo.cloud.*" })
@Generated(from = "CommandPreprocessingContext", generator = "Immutables")
@Immutable
final class CommandPreprocessingContextImpl<C> implements CommandPreprocessingContext<C>
{
    private final CommandContext<C> commandContext;
    private final CommandInput commandInput;
    
    private CommandPreprocessingContextImpl(final CommandContext<C> commandContext, final CommandInput commandInput) {
        this.commandContext = Objects.requireNonNull(commandContext, "commandContext");
        this.commandInput = Objects.requireNonNull(commandInput, "commandInput");
    }
    
    private CommandPreprocessingContextImpl(final CommandPreprocessingContextImpl<C> original, final CommandContext<C> commandContext, final CommandInput commandInput) {
        this.commandContext = commandContext;
        this.commandInput = commandInput;
    }
    
    @Override
    public CommandContext<C> commandContext() {
        return this.commandContext;
    }
    
    @Override
    public CommandInput commandInput() {
        return this.commandInput;
    }
    
    public final CommandPreprocessingContextImpl<C> withCommandContext(final CommandContext<C> value) {
        if (this.commandContext == value) {
            return this;
        }
        final CommandContext<C> newValue = Objects.requireNonNull(value, "commandContext");
        return new CommandPreprocessingContextImpl<C>(this, newValue, this.commandInput);
    }
    
    public final CommandPreprocessingContextImpl<C> withCommandInput(final CommandInput value) {
        if (this.commandInput == value) {
            return this;
        }
        final CommandInput newValue = Objects.requireNonNull(value, "commandInput");
        return new CommandPreprocessingContextImpl<C>(this, this.commandContext, newValue);
    }
    
    @Override
    public boolean equals(@Nullable final Object another) {
        return this == another || (another instanceof CommandPreprocessingContextImpl && this.equalTo(0, (CommandPreprocessingContextImpl<?>)another));
    }
    
    private boolean equalTo(final int synthetic, final CommandPreprocessingContextImpl<?> another) {
        return this.commandContext.equals(another.commandContext) && this.commandInput.equals(another.commandInput);
    }
    
    @Override
    public int hashCode() {
        int h = 5381;
        h += (h << 5) + this.commandContext.hashCode();
        h += (h << 5) + this.commandInput.hashCode();
        return h;
    }
    
    @Override
    public String toString() {
        return "CommandPreprocessingContext{commandContext=" + this.commandContext + ", commandInput=" + this.commandInput + "}";
    }
    
    public static <C> CommandPreprocessingContextImpl<C> of(final CommandContext<C> commandContext, final CommandInput commandInput) {
        return new CommandPreprocessingContextImpl<C>(commandContext, commandInput);
    }
    
    public static <C> CommandPreprocessingContextImpl<C> copyOf(final CommandPreprocessingContext<C> instance) {
        if (instance instanceof CommandPreprocessingContextImpl) {
            return (CommandPreprocessingContextImpl)instance;
        }
        return of(instance.commandContext(), instance.commandInput());
    }
}
